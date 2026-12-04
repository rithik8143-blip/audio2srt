package com.rithik.academy.docs

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.pdf.PdfRenderer
import android.net.Uri
import android.os.ParcelFileDescriptor
import android.provider.OpenableColumns
import com.rithik.academy.data.AcademyDb
import com.rithik.academy.data.DocumentEntity
import com.tom_roush.pdfbox.android.PDFBoxResourceLoader
import com.tom_roush.pdfbox.pdmodel.PDDocument
import com.tom_roush.pdfbox.text.PDFTextStripper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.security.MessageDigest
import java.util.zip.ZipFile

/** Pure helpers (unit-tested). */
object DocText {
    const val PAGE_BREAK = "\u000C"

    fun kindOf(name: String, mime: String?): String = when {
        mime == "application/pdf" || name.endsWith(".pdf", true) -> "pdf"
        mime == "application/epub+zip" || name.endsWith(".epub", true) -> "epub"
        name.endsWith(".md", true) || name.endsWith(".markdown", true) -> "md"
        mime?.startsWith("text/") == true || name.endsWith(".txt", true) -> "txt"
        else -> "other"
    }

    /** Strips XHTML to readable text (for EPUB chapters). */
    fun stripHtml(html: String): String = html
        .replace(Regex("(?is)<(script|style)[^>]*>.*?</\\1>"), " ")
        .replace(Regex("(?i)<br\\s*/?>|</p>|</h[1-6]>|</li>|</div>"), "\n")
        .replace(Regex("<[^>]+>"), " ")
        .replace("&nbsp;", " ").replace("&amp;", "&").replace("&lt;", "<").replace("&gt;", ">").replace("&quot;", "\"").replace("&#39;", "'")
        .replace(Regex("[ \\t]+"), " ").replace(Regex("\\n\\s*\\n+"), "\n\n").trim()

    /** Splits long text into reading "pages" so progress and bookmarks work for non-PDF files. */
    fun paginate(text: String, size: Int = 3000): List<String> {
        if (text.contains(PAGE_BREAK)) return text.split(PAGE_BREAK)
        val out = ArrayList<String>()
        var i = 0
        while (i < text.length) {
            var end = (i + size).coerceAtMost(text.length)
            if (end < text.length) text.lastIndexOf("\n\n", end).takeIf { it > i + size / 2 }?.let { end = it }
            out += text.substring(i, end).trim()
            i = end
        }
        return out.ifEmpty { listOf("") }
    }

    /** A PDF whose pages average under 25 characters of text is almost certainly scanned images. */
    fun looksScanned(text: String, pages: Int): Boolean = pages > 0 && text.replace(PAGE_BREAK, "").trim().length < pages * 25

    fun sha256(bytes: ByteArray): String = MessageDigest.getInstance("SHA-256").digest(bytes).joinToString("") { "%02x".format(it) }
}

/** Imports documents into private storage and reads them back. Never sends files anywhere. */
class DocumentService(private val context: Context, private val db: AcademyDb) {
    private val dir = File(context.filesDir, "documents").apply { mkdirs() }

    sealed class ImportResult {
        data class Ok(val id: Long, val status: String) : ImportResult()
        data class Duplicate(val existing: DocumentEntity) : ImportResult()
        data class Failed(val reason: String) : ImportResult()
    }

    suspend fun import(uri: Uri, resourceId: String? = null): ImportResult = withContext(Dispatchers.IO) {
        try {
            val cr = context.contentResolver
            var name = "document"
            var size = -1L
            cr.query(uri, null, null, null, null)?.use { c ->
                if (c.moveToFirst()) {
                    c.getColumnIndex(OpenableColumns.DISPLAY_NAME).takeIf { it >= 0 }?.let { name = c.getString(it) ?: name }
                    c.getColumnIndex(OpenableColumns.SIZE).takeIf { it >= 0 }?.let { if (!c.isNull(it)) size = c.getLong(it) }
                }
            }
            if (size > 300L * 1024 * 1024) return@withContext ImportResult.Failed("File is larger than 300 MB.")
            val mime = cr.getType(uri)
            val kind = DocText.kindOf(name, mime)
            if (kind == "other") return@withContext ImportResult.Failed("Unsupported file type. Import PDF, EPUB, Markdown or text files.")
            val tmp = File(dir, "import.tmp")
            val md = MessageDigest.getInstance("SHA-256")
            cr.openInputStream(uri)?.use { input -> tmp.outputStream().use { out ->
                val buf = ByteArray(64 * 1024)
                while (true) { val n = input.read(buf); if (n < 0) break; md.update(buf, 0, n); out.write(buf, 0, n) }
            } } ?: return@withContext ImportResult.Failed("Could not read the file.")
            val sha = md.digest().joinToString("") { "%02x".format(it) }
            db.offline().documentByHash(sha)?.let { tmp.delete(); return@withContext ImportResult.Duplicate(it) }

            val stamp = System.currentTimeMillis()
            val file = File(dir, "$stamp.$kind")
            tmp.renameTo(file)
            var pages = 0
            var text: String? = null
            var status = "EXTRACTED"
            when (kind) {
                "pdf" -> {
                    pages = pdfPageCount(file)
                    text = runCatching { pdfText(file) }.getOrNull()
                    status = when {
                        text == null -> "UNSUPPORTED"
                        DocText.looksScanned(text, pages) -> "NO_TEXT"
                        else -> "EXTRACTED"
                    }
                }
                "epub" -> { text = runCatching { epubText(file) }.getOrNull(); if (text.isNullOrBlank()) status = "UNSUPPORTED" }
                else -> text = file.readText()
            }
            if (kind != "pdf") pages = DocText.paginate(text.orEmpty()).size
            val textFile = text?.takeIf { status == "EXTRACTED" }?.let { t -> File(dir, "$stamp.txt").apply { writeText(t) } }
            val id = db.offline().addDocument(DocumentEntity(
                title = name.substringBeforeLast('.'), fileName = name, mime = mime ?: kind, localPath = file.absolutePath,
                sizeBytes = file.length(), sha256 = sha, pages = pages, textStatus = status, textPath = textFile?.absolutePath,
                resourceId = resourceId,
            ))
            ImportResult.Ok(id, status)
        } catch (e: Exception) {
            ImportResult.Failed("Import failed: ${e.message ?: e.javaClass.simpleName}")
        }
    }

    private fun pdfPageCount(f: File): Int = ParcelFileDescriptor.open(f, ParcelFileDescriptor.MODE_READ_ONLY).use { pfd ->
        PdfRenderer(pfd).use { it.pageCount }
    }

    private fun pdfText(f: File): String {
        PDFBoxResourceLoader.init(context.applicationContext)
        PDDocument.load(f).use { doc ->
            val stripper = PDFTextStripper()
            return (1..doc.numberOfPages).joinToString(DocText.PAGE_BREAK) { p ->
                stripper.startPage = p; stripper.endPage = p
                stripper.getText(doc)
            }
        }
    }

    private fun epubText(f: File): String = ZipFile(f).use { zip ->
        val opfPath = zip.getEntry("META-INF/container.xml")?.let { e ->
            Regex("full-path=\"([^\"]+)\"").find(zip.getInputStream(e).bufferedReader().readText())?.groupValues?.get(1)
        }
        val order: List<String> = opfPath?.let { p ->
            val opf = zip.getInputStream(zip.getEntry(p)).bufferedReader().readText()
            val base = p.substringBeforeLast('/', "").let { if (it.isEmpty()) "" else "$it/" }
            val items = Regex("<item\\s[^>]*id=\"([^\"]+)\"[^>]*href=\"([^\"]+)\"").findAll(opf).associate { it.groupValues[1] to it.groupValues[2] } +
                Regex("<item\\s[^>]*href=\"([^\"]+)\"[^>]*id=\"([^\"]+)\"").findAll(opf).associate { it.groupValues[2] to it.groupValues[1] }
            Regex("<itemref\\s[^>]*idref=\"([^\"]+)\"").findAll(opf).mapNotNull { items[it.groupValues[1]]?.let { h -> base + h } }.toList()
        } ?: zip.entries().asSequence().map { it.name }.filter { it.endsWith(".xhtml") || it.endsWith(".html") }.sorted().toList()
        order.mapNotNull { zip.getEntry(it) }.joinToString(DocText.PAGE_BREAK) { DocText.stripHtml(zip.getInputStream(it).bufferedReader().readText()) }
    }

    fun text(doc: DocumentEntity): String? = doc.textPath?.let { p -> File(p).takeIf { it.exists() }?.readText() }

    /** Renders one PDF page to a bitmap for on-screen reading. */
    fun renderPage(doc: DocumentEntity, index: Int, widthPx: Int): Bitmap? = runCatching {
        ParcelFileDescriptor.open(File(doc.localPath), ParcelFileDescriptor.MODE_READ_ONLY).use { pfd ->
            PdfRenderer(pfd).use { r ->
                r.openPage(index.coerceIn(0, r.pageCount - 1)).use { page ->
                    val w = widthPx.coerceIn(400, 2000)
                    val h = (w.toFloat() * page.height / page.width).toInt()
                    Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888).also { bmp ->
                        bmp.eraseColor(Color.WHITE)
                        page.render(bmp, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                    }
                }
            }
        }
    }.getOrNull()

    suspend fun delete(doc: DocumentEntity) = withContext(Dispatchers.IO) {
        File(doc.localPath).delete()
        doc.textPath?.let { File(it).delete() }
        db.offline().deleteMarksOf(doc.id)
        db.offline().deleteDocument(doc)
    }

    fun storageBytes(): Long = dir.walkTopDown().filter { it.isFile }.sumOf { it.length() }
}
