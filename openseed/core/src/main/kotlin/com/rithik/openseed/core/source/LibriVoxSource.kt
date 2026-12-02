package com.rithik.openseed.core.source

import com.rithik.openseed.core.model.Availability
import com.rithik.openseed.core.model.Category
import com.rithik.openseed.core.model.SourceInfo
import com.rithik.openseed.core.model.TorrentResult
import com.rithik.openseed.core.search.ParsedQuery
import com.rithik.openseed.core.search.TextMatch
import com.rithik.openseed.core.util.Http
import com.rithik.openseed.core.util.HttpException
import com.rithik.openseed.core.util.arr
import com.rithik.openseed.core.util.long
import com.rithik.openseed.core.util.str
import com.rithik.openseed.core.util.stripHtml
import com.rithik.openseed.core.util.urlEncode
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.serialization.json.JsonObject

/**
 * LibriVox official API (public-domain audiobooks read by volunteers). Adds author and narrator
 * search plus reader names; the torrents themselves are hosted and web-seeded by archive.org.
 */
class LibriVoxSource(private val http: Http, private val archive: InternetArchiveSource) : TorrentSource {
    override val info = SourceInfo(
        id = ID,
        name = "LibriVox",
        homepage = "https://librivox.org",
        categories = setOf(Category.AUDIOBOOKS),
        legalBasis = "Public-domain books read by volunteers and dedicated to the public domain; files hosted by archive.org.",
    )

    override suspend fun search(query: ParsedQuery, fuzzy: Boolean, categories: Set<Category>, limit: Int): List<TorrentResult> = coroutineScope {
        if (!handles(categories)) return@coroutineScope emptyList()
        val requests = mutableListOf<String>()
        val title = TextMatch.normalize(query.text)
        if (title.length >= 2) requests += "title=${title.urlEncode()}"
        val author = query.creator
        if (author != null) requests += "author=${lastName(author).urlEncode()}"
        // A bare name query ("austen") is often an author search.
        if (query.creator == null && TextMatch.tokens(query.text).size == 1 && title.length >= 4) requests += "author=${title.urlEncode()}"
        requests.distinct().map { p ->
            async {
                runCatching { fetch("$API?format=json&extended=1&limit=${limit.coerceAtMost(50)}&$p") }.getOrElse { e ->
                    if (e is HttpException && e.code == 404) emptyList() else throw e
                }
            }
        }.awaitAll().flatten().distinctBy { it.id }
    }

    override suspend fun browse(category: Category, limit: Int): List<TorrentResult> =
        if (category != Category.AUDIOBOOKS) emptyList() else fetch("$API?format=json&extended=1&limit=$limit&since=0")

    override suspend fun enrich(result: TorrentResult): TorrentResult = archive.enrich(result)

    private suspend fun fetch(url: String): List<TorrentResult> {
        val root = http.getJson(url) as? JsonObject ?: return emptyList()
        val books = root.arr("books") ?: return emptyList()
        return books.mapNotNull { (it as? JsonObject)?.let(::toResult) }
    }

    private fun toResult(b: JsonObject): TorrentResult? {
        val iaUrl = b.str("url_iarchive") ?: return null
        val iaId = iaUrl.trimEnd('/').substringAfterLast('/').takeIf { it.isNotBlank() } ?: return null
        val title = b.str("title")?.trim() ?: return null
        val authors = b.arr("authors").orEmpty().mapNotNull { a ->
            (a as? JsonObject)?.let { "${it.str("first_name").orEmpty()} ${it.str("last_name").orEmpty()}".trim() }
        }.filter { it.isNotBlank() }
        val readers = b.arr("sections").orEmpty().flatMap { s ->
            (s as? JsonObject)?.arr("readers").orEmpty().mapNotNull { (it as? JsonObject)?.str("display_name") }
        }.distinct()
        val narrator = when {
            readers.isEmpty() -> null
            readers.size <= 3 -> readers.joinToString(", ")
            else -> readers.take(3).joinToString(", ") + " +${readers.size - 3} more"
        }
        val length = b.str("totaltime")
        val desc = b.str("description")?.stripHtml()
        return TorrentResult(
            id = "lv:${b.str("id") ?: iaId}",
            sourceId = ID,
            sourceName = info.name,
            title = title,
            creator = authors.joinToString(", ").ifBlank { null },
            narrator = narrator,
            category = Category.AUDIOBOOKS,
            year = b.long("copyright_year")?.toInt()?.takeIf { it in 1000..2100 },
            language = b.str("language"),
            formats = listOf("MP3"),
            torrentUrl = "https://archive.org/download/$iaId/${iaId}_archive.torrent",
            detailsUrl = b.str("url_librivox") ?: "https://librivox.org",
            thumbnailUrl = "https://archive.org/services/img/$iaId",
            description = listOfNotNull(desc, length?.let { "Total length: $it" }).joinToString("\n\n").ifBlank { null },
            license = "Public domain (LibriVox)",
            availability = Availability.WEB_SEED,
            audioQuality = "MP3 64 kbps",
            trackers = InternetArchiveSource.TRACKERS,
            canonicalKey = "ia:$iaId",
        )
    }

    private fun lastName(name: String): String = TextMatch.tokens(name).lastOrNull() ?: name

    companion object {
        const val ID = "librivox"
        private const val API = "https://librivox.org/api/feed/audiobooks/"
    }
}
