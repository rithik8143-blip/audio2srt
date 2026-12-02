package com.rithik.openseed.core.source

import com.rithik.openseed.core.model.Availability
import com.rithik.openseed.core.model.Category
import com.rithik.openseed.core.model.SourceInfo
import com.rithik.openseed.core.model.TorrentFile
import com.rithik.openseed.core.model.TorrentResult
import com.rithik.openseed.core.search.ParsedQuery
import com.rithik.openseed.core.search.TextMatch
import com.rithik.openseed.core.torrent.MagnetLink
import com.rithik.openseed.core.util.Http
import com.rithik.openseed.core.util.arr
import com.rithik.openseed.core.util.long
import com.rithik.openseed.core.util.obj
import com.rithik.openseed.core.util.str
import com.rithik.openseed.core.util.strList
import com.rithik.openseed.core.util.stripHtml
import com.rithik.openseed.core.util.urlEncode
import kotlinx.serialization.json.JsonObject
import java.time.Instant

/**
 * Internet Archive (archive.org) via its official Advanced Search and Metadata APIs.
 *
 * Only curated collections whose content is public domain or openly licensed are queried —
 * NOT the open community-upload collections, which contain user uploads of copyrighted works.
 * Every archive.org torrent is web-seeded by archive.org itself, so downloads always complete.
 */
class InternetArchiveSource(private val http: Http) : TorrentSource {

    override val info = SourceInfo(
        id = ID,
        name = "Internet Archive",
        homepage = "https://archive.org",
        categories = COLLECTIONS.keys,
        legalBasis = "Curated public-domain and openly licensed collections (LibriVox, Project Gutenberg, " +
            "Feature Films, Prelinger Archives, Classic TV, Live Music Archive, Netlabels, NASA). " +
            "Torrents are published and web-seeded by archive.org.",
    )

    override suspend fun search(query: ParsedQuery, fuzzy: Boolean, categories: Set<Category>, limit: Int): List<TorrentResult> {
        val textToks = TextMatch.contentTokens(query.text).map(::sanitize).filter { it.isNotEmpty() }
        val rawToks = TextMatch.contentTokens(query.raw).map(::sanitize).filter { it.isNotEmpty() }
        val creatorToks = query.creator?.let { TextMatch.contentTokens(it) }?.map(::sanitize)?.filter { it.isNotEmpty() }.orEmpty()
        if (textToks.isEmpty() && rawToks.isEmpty() && creatorToks.isEmpty()) return emptyList()

        val parts = mutableListOf<String>()
        if (textToks.isNotEmpty() && creatorToks.isNotEmpty()) {
            parts += "(title:(${terms(textToks, fuzzy)}) AND creator:(${terms(creatorToks, fuzzy)}))"
        } else if (creatorToks.isNotEmpty()) {
            parts += "creator:(${terms(creatorToks, fuzzy)})"
        }
        if (textToks.isNotEmpty()) parts += "title:(${terms(textToks, fuzzy)})"
        if (rawToks.isNotEmpty() && rawToks != textToks) parts += "title:(${terms(rawToks, fuzzy)})"
        // Words may be split between title and author ("austen pride prejudice").
        if (creatorToks.isEmpty() && textToks.size >= 2) parts += "creator:(${terms(textToks.takeLast(1), fuzzy)}) AND title:(${terms(textToks.dropLast(1), fuzzy)})"
        val q = "(${parts.joinToString(" OR ") { "($it)" }}) AND ${collectionClause(categories)}"
        return runQuery(q, limit, sort = null)
    }

    override suspend fun browse(category: Category, limit: Int): List<TorrentResult> =
        runQuery(collectionClause(setOf(category)), limit, sort = "downloads desc")

    /** Most downloaded this week across all allowed collections. */
    suspend fun trending(limit: Int, categories: Set<Category> = emptySet()): List<TorrentResult> =
        runQuery(collectionClause(categories), limit, sort = "week desc")

    /** Title suggestions for incomplete queries ("night of the liv" -> "Night of the Living Dead"). */
    suspend fun suggestTitles(prefix: String, limit: Int = 6): List<String> {
        val toks = TextMatch.contentTokens(prefix).map(::sanitize).filter { it.isNotEmpty() }
        if (toks.isEmpty()) return emptyList()
        val clause = toks.mapIndexed { i, t -> if (i == toks.lastIndex) "($t OR $t*)" else t }.joinToString(" AND ")
        val q = "title:($clause) AND ${collectionClause(emptySet())}"
        val url = "$SEARCH?q=${q.urlEncode()}&fl[]=title&fl[]=downloads&rows=30&sort[]=${"downloads desc".urlEncode()}&output=json"
        val docs = http.getJson(url).let { (it as JsonObject).obj("response")?.arr("docs") } ?: return emptyList()
        return docs.mapNotNull { (it as? JsonObject)?.str("title") }
            .distinctBy { TextMatch.titleCore(it) }
            .take(limit)
    }

    /** Raw Lucene query restricted to the allowed collections (used by recommendations). */
    suspend fun query(luceneQuery: String, categories: Set<Category>, limit: Int, sort: String? = "downloads desc"): List<TorrentResult> =
        runQuery("($luceneQuery) AND ${collectionClause(categories)}", limit, sort)

    override suspend fun enrich(result: TorrentResult): TorrentResult {
        val id = result.canonicalKey?.removePrefix("ia:") ?: return result
        val root = http.getJson("https://archive.org/metadata/${id.urlEncode()}") as? JsonObject ?: return result
        val md = root.obj("metadata") ?: return result
        val filesJson = root.arr("files").orEmpty().mapNotNull { it as? JsonObject }
        val files = filesJson.filter { f ->
            val name = f.str("name") ?: return@filter false
            val format = f.str("format") ?: ""
            !name.endsWith("_archive.torrent") && !name.endsWith("_meta.xml") && !name.endsWith("_files.xml") &&
                !name.endsWith("_meta.sqlite") && format !in hiddenFileFormats && !name.startsWith("__ia_thumb")
        }.map { f -> TorrentFile("$id/${f.str("name")}", f.long("size") ?: 0L) }
        val maxHeight = filesJson.mapNotNull { it.long("height") }.maxOrNull()
        val readers = md.strList("reader") + md.strList("narrator")
        return result.copy(
            description = md.str("description")?.stripHtml()?.take(4000) ?: result.description,
            files = files.sortedBy { it.path },
            sizeBytes = root.long("item_size") ?: result.sizeBytes,
            subjects = (result.subjects + md.strList("subject").flatMap { it.split(';') }.map { it.trim() })
                .filter { it.isNotBlank() }.distinct().take(15),
            resolution = maxHeight?.let { heightLabel(it) } ?: result.resolution,
            narrator = result.narrator ?: readers.distinct().take(3).joinToString(", ").ifBlank { null },
            language = result.language ?: md.str("language")?.let(::languageName),
            license = md.str("licenseurl") ?: result.license,
        )
    }

    private suspend fun runQuery(q: String, limit: Int, sort: String?): List<TorrentResult> {
        val sb = StringBuilder(SEARCH).append("?q=").append(q.urlEncode())
        FIELDS.forEach { sb.append("&fl[]=").append(it) }
        sb.append("&rows=").append(limit)
        if (sort != null) sb.append("&sort[]=").append(sort.urlEncode())
        sb.append("&output=json")
        val root = http.getJson(sb.toString()) as? JsonObject ?: return emptyList()
        val docs = root.obj("response")?.arr("docs") ?: return emptyList()
        return docs.mapNotNull { (it as? JsonObject)?.let(::toResult) }
    }

    private fun toResult(d: JsonObject): TorrentResult? {
        val id = d.str("identifier") ?: return null
        val btih = d.str("btih")?.lowercase()?.takeIf { it.length == 40 } ?: return null // no torrent available
        val title = d.str("title") ?: id
        val collections = d.strList("collection")
        val formatsRaw = d.strList("format")
        val subjects = d.strList("subject").flatMap { it.split(';') }.map { it.trim() }.filter { it.isNotEmpty() }
        val category = categoryFor(collections, d.str("mediatype"), subjects)
        val collectionName = collections.firstOrNull { c -> COLLECTIONS.values.any { c in it } }
        val year = d.long("year")?.toInt() ?: d.str("date")?.take(4)?.toIntOrNull()
        val published = d.str("publicdate")?.let { runCatching { Instant.parse(it).epochSecond }.getOrNull() }
        val torrentUrl = "https://archive.org/download/$id/${id}_archive.torrent"
        return TorrentResult(
            id = "ia:$id",
            sourceId = ID,
            sourceName = info.name,
            title = title.trim(),
            creator = d.strList("creator").take(2).joinToString(", ").ifBlank { null },
            category = category,
            year = year?.takeIf { it in 1000..2100 },
            language = d.str("language")?.let(::languageName),
            formats = friendlyFormats(formatsRaw),
            sizeBytes = d.long("item_size"),
            infoHash = btih,
            magnet = MagnetLink.build(btih, title, TRACKERS, listOf("https://archive.org/download/")),
            torrentUrl = torrentUrl,
            detailsUrl = "https://archive.org/details/$id",
            thumbnailUrl = "https://archive.org/services/img/$id",
            license = d.str("licenseurl") ?: "Public domain / open licence (archive.org collection: ${collectionName ?: "curated"})",
            popularity = d.long("downloads"),
            availability = Availability.WEB_SEED,
            publishedEpochSec = published,
            subjects = subjects.distinct().take(10),
            resolution = videoResolution(formatsRaw),
            audioQuality = audioQuality(formatsRaw),
            trackers = TRACKERS,
            canonicalKey = "ia:$id",
        )
    }

    companion object {
        const val ID = "archive"
        private const val SEARCH = "https://archive.org/advancedsearch.php"
        val TRACKERS = listOf("http://bt1.archive.org:6969/announce", "http://bt2.archive.org:6969/announce")
        private val FIELDS = listOf(
            "identifier", "title", "creator", "mediatype", "year", "date", "language", "format", "item_size",
            "downloads", "btih", "collection", "licenseurl", "subject", "publicdate",
        )

        /** Curated collections per category. Community-upload collections are deliberately excluded. */
        val COLLECTIONS: Map<Category, List<String>> = linkedMapOf(
            Category.AUDIOBOOKS to listOf("librivoxaudio"),
            Category.BOOKS to listOf("gutenberg"),
            Category.MOVIES to listOf("feature_films", "silent_films", "film_noir", "SciFi_Horror", "classic_cartoons", "comedy_films"),
            Category.TV to listOf("classic_tv"),
            Category.MUSIC to listOf("etree", "netlabels"),
            Category.DOCUMENTARIES to listOf("prelinger", "nasa"),
        )

        private val allowedCollections = COLLECTIONS.values.flatten().toSet()

        fun collectionClause(categories: Set<Category>): String {
            val cols = if (categories.isEmpty()) COLLECTIONS.values.flatten()
            else COLLECTIONS.filterKeys { it in categories }.values.flatten()
            return "collection:(${cols.ifEmpty { listOf("__none__") }.joinToString(" OR ")})"
        }

        fun categoryFor(collections: List<String>, mediatype: String?, subjects: List<String>): Category {
            val isDoc = subjects.any { it.contains("documentary", true) }
            for ((cat, cols) in COLLECTIONS) {
                if (collections.any { it in cols }) {
                    return if (isDoc && cat == Category.MOVIES) Category.DOCUMENTARIES else cat
                }
            }
            return when (mediatype) {
                "audio", "etree" -> Category.MUSIC
                "texts" -> Category.BOOKS
                "movies" -> if (isDoc) Category.DOCUMENTARIES else Category.MOVIES
                else -> Category.OTHER
            }
        }

        fun isAllowedCollection(c: String) = c in allowedCollections

        /** Lucene-escape and drop operators so user input can never change the query structure. */
        fun sanitize(t: String): String = t.replace(Regex("[^\\p{L}\\p{N}]"), "").take(40)
            .takeUnless { it.equals("and", true) || it.equals("or", true) || it.equals("not", true) || it.equals("to", true) } ?: ""

        private fun terms(toks: List<String>, fuzzy: Boolean): String = toks.mapIndexed { i, t ->
            when {
                fuzzy && t.length >= 4 -> "$t~${if (t.length > 7) 2 else 1}"
                i == toks.lastIndex && t.length >= 2 -> "($t OR $t*)"
                else -> t
            }
        }.joinToString(" AND ")

        private val hiddenFileFormats = setOf(
            "Metadata", "Item Tile", "Spectrogram", "Columbia Peaks", "PNG", "JPEG Thumb", "Thumbnail", "Archive BitTorrent",
            "DjVuTXT", "Djvu XML", "OCR Page Index", "OCR Search Text", "Page Numbers JSON", "Scandata", "hOCR", "chOCR",
            "Single Page Processed JP2 ZIP", "Single Page Processed JP2 Tar", "Image Container PDF", "Animated GIF", "Item CDX Index",
        )

        private val formatMap = linkedMapOf(
            "VBR MP3" to "MP3", "128Kbps MP3" to "MP3", "64Kbps MP3" to "MP3", "MP3" to "MP3", "Ogg Vorbis" to "OGG",
            "Flac" to "FLAC", "24bit Flac" to "FLAC", "Shorten" to "SHN", "Apple Lossless Audio" to "ALAC", "M4B" to "M4B",
            "MPEG4" to "MP4", "512Kb MPEG4" to "MP4", "h.264" to "MP4", "h.264 HD" to "MP4", "h.264 IA" to "MP4",
            "HiRes MPEG4" to "MP4", "Matroska" to "MKV", "Ogg Video" to "OGV", "WebM" to "WEBM", "MPEG2" to "MPEG", "AVI" to "AVI",
            "EPUB" to "EPUB", "Text PDF" to "PDF", "Additional Text PDF" to "PDF", "Kindle" to "MOBI", "Mobi" to "MOBI",
            "DjVu" to "DJVU", "Text" to "TXT", "Plain Text" to "TXT", "HTML" to "HTML", "Comic Book RAR" to "CBR", "Comic Book ZIP" to "CBZ",
        )

        fun friendlyFormats(raw: List<String>): List<String> = raw.mapNotNull { formatMap[it] }.distinct()

        fun audioQuality(raw: List<String>): String? = when {
            raw.any { it.contains("Flac", true) || it.contains("Lossless", true) || it == "Shorten" } -> "Lossless"
            raw.any { it == "VBR MP3" || it == "128Kbps MP3" } -> "MP3 128 kbps / VBR"
            raw.any { it == "64Kbps MP3" } -> "MP3 64 kbps"
            raw.any { it == "Ogg Vorbis" } -> "Ogg Vorbis"
            else -> null
        }

        fun videoResolution(raw: List<String>): String? = when {
            raw.any { it.contains("HD", false) && (it.contains("h.264") || it.contains("MPEG4")) } || raw.contains("HiRes MPEG4") -> "720p+"
            raw.any { it == "MPEG4" || it == "512Kb MPEG4" || it == "h.264" || it == "Ogg Video" || it == "MPEG2" || it == "Matroska" } -> "SD"
            else -> null
        }

        fun heightLabel(h: Long): String = when {
            h >= 2000 -> "2160p"
            h >= 1000 -> "1080p"
            h >= 700 -> "720p"
            h >= 470 -> "480p"
            else -> "SD"
        }

        private val langCodes = mapOf(
            "eng" to "English", "en" to "English", "fre" to "French", "fra" to "French", "fr" to "French", "ger" to "German",
            "deu" to "German", "de" to "German", "spa" to "Spanish", "es" to "Spanish", "ita" to "Italian", "it" to "Italian",
            "por" to "Portuguese", "pt" to "Portuguese", "rus" to "Russian", "ru" to "Russian", "dut" to "Dutch", "nld" to "Dutch",
            "lat" to "Latin", "grc" to "Greek", "gre" to "Greek", "ell" to "Greek", "chi" to "Chinese", "zho" to "Chinese",
            "jpn" to "Japanese", "hin" to "Hindi", "tel" to "Telugu", "tam" to "Tamil", "pol" to "Polish", "swe" to "Swedish",
            "fin" to "Finnish", "dan" to "Danish", "nor" to "Norwegian", "heb" to "Hebrew", "ara" to "Arabic", "ben" to "Bengali",
            "urd" to "Urdu", "kor" to "Korean", "tur" to "Turkish", "cze" to "Czech", "ces" to "Czech", "hun" to "Hungarian",
        )

        fun languageName(raw: String): String {
            val t = raw.trim()
            return langCodes[t.lowercase()] ?: t.replaceFirstChar { it.uppercase() }
        }
    }
}
