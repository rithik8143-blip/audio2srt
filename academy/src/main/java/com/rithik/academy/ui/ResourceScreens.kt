package com.rithik.academy.ui

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.rithik.academy.data.DocMark
import com.rithik.academy.data.DocumentEntity
import com.rithik.academy.docs.DocText
import com.rithik.academy.docs.DocumentService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

// ================================================================= Resources tab

@Composable
fun ResourcesScreen(nav: NavHostController) {
    val app = app()
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val docs by app.db.offline().documents().collectAsState(emptyList())
    var importFor by remember { mutableStateOf<String?>(null) }
    var message by remember { mutableStateOf<String?>(null) }
    var storage by remember { mutableStateOf(0L) }
    LaunchedEffect(docs.size) { storage = withContext(Dispatchers.IO) { app.documents.storageBytes() } }

    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        val res = importFor
        if (uri != null) scope.launch {
            message = when (val r = app.documents.import(uri, res?.takeIf { it.isNotBlank() })) {
                is DocumentService.ImportResult.Ok -> when (r.status) {
                    "EXTRACTED" -> "Imported. Text extracted — it's searchable in the Library."
                    "NO_TEXT" -> "Imported. This PDF looks scanned (images only): you can read it, but its text isn't searchable. OCR is not included in this app."
                    else -> "Imported. Text extraction isn't supported for this file; you can still read it."
                }
                is DocumentService.ImportResult.Duplicate -> "Already in your library as “${r.existing.title}” (same file contents). Not imported twice."
                is DocumentService.ImportResult.Failed -> r.reason
            }
        }
        importFor = null
    }

    ScrollPage("Offline Resources", nav, back = false) {
        InfoCard {
            Text("Offline by design", style = MaterialTheme.typography.titleMedium)
            Muted("This app has no internet permission. Lessons, quizzes, simulations, calculators, workspace and library all live on your phone and work in airplane mode.")
        }

        SectionTitle("My documents")
        Muted("Import PDFs, EPUBs, Markdown or text files. They're copied into the app's private storage. ${docs.size} files · ${"%.1f".format(storage / 1_048_576.0)} MB")
        Button(onClick = { importFor = ""; picker.launch(arrayOf("application/pdf", "application/epub+zip", "text/markdown", "text/plain", "application/octet-stream")) },
            modifier = Modifier.padding(vertical = 6.dp)) { Text("Import a file") }
        docs.forEach { d ->
            InfoCard(Modifier.padding(bottom = 6.dp), onClick = { nav.navigate("reader/${d.id}") }) {
                Text(d.title, style = MaterialTheme.typography.titleSmall)
                Muted("${d.pages} pages · ${"%.1f".format(d.sizeBytes / 1_048_576.0)} MB · " + when (d.textStatus) {
                    "EXTRACTED" -> "searchable"; "NO_TEXT" -> "scanned — needs OCR (not included)"; else -> "not searchable"
                } + (d.resourceId?.let { id -> app.content.resources.firstOrNull { it.id == id }?.let { " · ${it.license.substringBefore(" —")}" } } ?: ""))
                if (d.pages > 0 && d.lastPage > 0) Progress((d.lastPage + 1) / d.pages.toFloat(), Modifier.padding(top = 4.dp))
            }
        }

        SectionTitle("Openly licensed reading list")
        Muted("Legally free textbooks and public-domain classics matched to the curriculum. Nothing is bundled or downloaded by the app: tap Open to get the file in your browser, then Import it here. License details come from each publisher — check them before sharing files.")
        app.content.resources.forEach { r ->
            val have = docs.any { it.resourceId == r.id }
            InfoCard(Modifier.padding(top = 8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(r.name, style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
                    if (have) Chip("Imported")
                }
                Muted("${r.author} · ${r.publisher}")
                Muted("Format: ${r.format}")
                Muted("License: ${r.license}")
                Muted("For chapters ${r.chapters.joinToString()} — ${r.note}")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 4.dp)) {
                    OutlinedButton(onClick = {
                        runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(r.url))) }
                            .onFailure { message = "No browser found to open ${r.url}" }
                    }) { Text("Open in browser") }
                    TextButton(onClick = { importFor = r.id; picker.launch(arrayOf("application/pdf", "application/epub+zip", "text/plain", "application/octet-stream")) }) {
                        Text("Import downloaded file")
                    }
                }
            }
        }

        SectionTitle("Optional local AI")
        InfoCard {
            Text("Not installed", style = MaterialTheme.typography.titleSmall)
            Muted("The app is complete without AI: teaching, Socratic questions, assessments and simulations are built in. A small on-device language model (llama.cpp, 1–3 B parameters, 0.7–2 GB) is being evaluated for a future update; it would be optional, imported by you, and never downloaded silently.")
        }
    }

    message?.let { m ->
        AlertDialog(onDismissRequest = { message = null }, title = { Text("Documents") }, text = { Text(m) },
            confirmButton = { TextButton(onClick = { message = null }) { Text("OK") } })
    }
}

// ================================================================= Document reader

@Composable
fun DocumentReaderScreen(nav: NavHostController, id: Long) {
    val app = app()
    val scope = rememberCoroutineScope()
    val docOrNull by app.db.offline().document(id).collectAsState(null)
    val marks by app.db.offline().marks(id).collectAsState(emptyList())
    val d = docOrNull ?: return Page("Document", nav) { Busy("Opening…") }
    val exists = remember(d.localPath) { File(d.localPath).exists() }
    val isPdf = d.localPath.endsWith(".pdf")
    var showText by remember { mutableStateOf(!isPdf) }
    val fullText = remember(d.id) { app.documents.text(d) ?: (if (!isPdf && exists) File(d.localPath).readText() else null) }
    val pages = remember(fullText) { fullText?.let { DocText.paginate(it) } ?: emptyList() }
    val pageCount = if (isPdf && !showText) d.pages else pages.size.coerceAtLeast(1)
    var page by remember(d.id) { mutableIntStateOf(d.lastPage.coerceIn(0, (pageCount - 1).coerceAtLeast(0))) }
    var confirmDelete by remember { mutableStateOf(false) }
    val widthPx = with(LocalDensity.current) { LocalConfiguration.current.screenWidthDp.dp.toPx().toInt() }

    LaunchedEffect(page) { if (page != d.lastPage) app.db.offline().updateDocument(d.copy(lastPage = page)) }

    Page(d.title, nav, actions = {
        IconButton(onClick = { scope.launch { app.db.offline().addMark(DocMark(docId = id, page = page, label = "Page ${page + 1}")) } }) {
            Icon(Icons.Filled.Star, "Bookmark page", tint = MaterialTheme.colorScheme.secondary)
        }
        IconButton(onClick = { confirmDelete = true }) { Icon(Icons.Filled.Delete, "Delete") }
    }, bottomBar = {
        Row(Modifier.fillMaxWidth().padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
            TextButton(enabled = page > 0, onClick = { page-- }) { Text("‹ Prev") }
            Text("${page + 1} / $pageCount", modifier = Modifier.weight(1f), style = MaterialTheme.typography.labelLarge,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center)
            TextButton(enabled = page < pageCount - 1, onClick = { page++ }) { Text("Next ›") }
        }
    }) { pad ->
        Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 12.dp)) {
            if (!exists) { ErrorBox("The file is missing from this phone (for example after restoring a backup on another device). Import it again."); return@Page }
            if (isPdf && fullText != null) Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(!showText, { showText = false; page = 0 }, { Text("Pages") })
                FilterChip(showText, { showText = true; page = 0 }, { Text("Text") })
            }
            if (d.textStatus == "NO_TEXT") Muted("Scanned PDF: pages display normally, but text search needs OCR, which isn't included.", Modifier.padding(vertical = 4.dp))
            if (isPdf && !showText) {
                var bmp by remember(page) { mutableStateOf<android.graphics.Bitmap?>(null) }
                LaunchedEffect(page) { bmp = withContext(Dispatchers.IO) { app.documents.renderPage(d, page, widthPx) } }
                bmp?.let { Image(it.asImageBitmap(), "Page ${page + 1}", Modifier.fillMaxWidth(), contentScale = ContentScale.FillWidth) } ?: Busy("Rendering page…")
            } else {
                val body = pages.getOrElse(page) { "" }
                SelectionContainer {
                    if (d.localPath.endsWith(".md")) MarkdownView(body, body = MaterialTheme.typography.bodyMedium)
                    else Text(body.ifBlank { "(No text on this page.)" }, style = MaterialTheme.typography.bodyMedium)
                }
            }
            if (marks.isNotEmpty()) {
                SectionTitle("Bookmarks")
                marks.forEach { m ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        TextButton(onClick = { page = m.page.coerceIn(0, pageCount - 1) }, modifier = Modifier.weight(1f)) { Text(m.label) }
                        IconButton(onClick = { scope.launch { app.db.offline().deleteMark(m) } }) { Icon(Icons.Filled.Delete, "Remove", tint = MaterialTheme.colorScheme.outline) }
                    }
                }
            }
            TextButton(onClick = { nav.navigate("note/0?ref=doc:${d.id}") }) { Text("Add a note about this document") }
            Spacer(Modifier.height(20.dp))
        }
    }
    if (confirmDelete) AlertDialog(
        onDismissRequest = { confirmDelete = false },
        title = { Text("Delete “${d.title}”?") },
        text = { Text("The copy inside the app and its bookmarks are removed. Your original file elsewhere is not touched.") },
        confirmButton = { TextButton(onClick = { scope.launch { app.documents.delete(d); confirmDelete = false; nav.popBackStack() } }) { Text("Delete") } },
        dismissButton = { TextButton(onClick = { confirmDelete = false }) { Text("Cancel") } },
    )
}

// ================================================================= Archive (v1 cloud-AI data, read-only)

@Composable
fun ArchiveScreen(nav: NavHostController) {
    val app = app()
    val threads by app.db.chat().threads().collectAsState(emptyList())
    val lessons by app.db.learn().allLessons().collectAsState(emptyList())
    ScrollPage("Archive", nav) {
        Muted("Kept from the earlier AI version of the app. Read-only — nothing here was deleted during the move to offline.")
        SectionTitle("AI-written lessons")
        val written = lessons.filter { it.markdown.isNotBlank() }
        if (written.isEmpty()) Muted("None.")
        written.forEach { l -> TextButton(onClick = { nav.navigate("oldlesson/${l.id}") }) { Text("L${l.levelNo}.${l.chapterNo}.${l.lessonNo} ${l.title}") } }
        SectionTitle("AI conversations")
        if (threads.isEmpty()) Muted("None.")
        threads.forEach { t -> TextButton(onClick = { nav.navigate("chat/${t.id}") }) { Text("${t.title} · ${shortDate(t.updatedAt)}") } }
    }
}

@Composable
fun ArchivedChatScreen(nav: NavHostController, id: Long) {
    val app = app()
    val thread by app.db.chat().thread(id).collectAsState(null)
    val messages by app.db.chat().messages(id).collectAsState(emptyList())
    ScrollPage(thread?.title ?: "Conversation", nav) {
        Muted("Archived AI conversation (read-only).")
        messages.filter { it.role == "user" || it.role == "assistant" }.forEach { m ->
            Spacer(Modifier.height(8.dp))
            if (m.role == "user") Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = androidx.compose.foundation.shape.RoundedCornerShape(14.dp)) {
                Text(m.content, Modifier.padding(10.dp), style = MaterialTheme.typography.bodyMedium)
            } else {
                SelectionContainer { MarkdownView(m.content.replace(Regex("```(roadmap|score|result)[\\s\\S]*?```"), "").trim(), body = MaterialTheme.typography.bodyMedium) }
                if (m.model.isNotBlank()) Text("${m.provider} · ${m.model}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.outline)
            }
        }
    }
}

@Composable
fun ArchivedLessonScreen(nav: NavHostController, id: Long) {
    val app = app()
    val lesson by app.db.learn().lesson(id).collectAsState(null)
    ScrollPage(lesson?.title ?: "Lesson", nav) {
        val l = lesson ?: return@ScrollPage
        Muted("Archived AI-written lesson (${l.model}). References in it were AI-suggested and unverified.")
        SelectionContainer { MarkdownView(l.markdown) }
    }
}

