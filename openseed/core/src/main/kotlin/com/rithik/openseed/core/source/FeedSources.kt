package com.rithik.openseed.core.source

import com.rithik.openseed.core.model.Availability
import com.rithik.openseed.core.model.Category
import com.rithik.openseed.core.model.SourceInfo
import com.rithik.openseed.core.model.TorrentResult
import com.rithik.openseed.core.search.ParsedQuery
import com.rithik.openseed.core.search.TextMatch
import com.rithik.openseed.core.torrent.MagnetLink
import com.rithik.openseed.core.torrent.TorrentMeta
import com.rithik.openseed.core.torrent.TrackerScraper
import com.rithik.openseed.core.util.Http
import com.rithik.openseed.core.util.unescapeXml
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import java.io.File
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

/** One <item> from an RSS feed. */
data class FeedItem(val fields: Map<String, String>) {
    operator fun get(k: String): String? = fields[k]
}

object Rss {
    private val itemRe = Regex("<item\\b[^>]*>(.*?)</item>", RegexOption.DOT_MATCHES_ALL)
    private val fieldRe = Regex("<([a-zA-Z][\\w:.-]*)(?:\\s[^>]*)?>(.*?)</\\1>", RegexOption.DOT_MATCHES_ALL)
    private val cdataRe = Regex("^\\s*<!\\[CDATA\\[(.*)\\]\\]>\\s*$", RegexOption.DOT_MATCHES_ALL)

    fun parse(xml: String): List<FeedItem> = itemRe.findAll(xml).map { m ->
        val map = LinkedHashMap<String, String>()
        fieldRe.findAll(m.groupValues[1]).forEach { f ->
            val key = f.groupValues[1].lowercase()
            var v = f.groupValues[2]
            cdataRe.matchEntire(v)?.let { v = it.groupValues[1] } ?: run { v = unescapeXml(v) }
            if (key !in map) map[key] = v.trim()
        }
        FeedItem(map)
    }.toList()

    fun pubDate(s: String?): Long? = s?.let {
        runCatching { ZonedDateTime.parse(it.trim(), DateTimeFormatter.RFC_1123_DATE_TIME).toEpochSecond() }.getOrNull()
    }
}

/**
 * Base for sources published as an RSS feed of torrents. The feed is cached (memory + disk) and
 * searched locally with the same typo-tolerant matcher used everywhere else.
 */
abstract class FeedSource(
    protected val http: Http,
    private val cacheDir: File?,
    private val ttlMillis: Long,
) : TorrentSource {
    protected abstract val feedUrl: String
    protected abstract fun toResult(item: FeedItem): TorrentResult?

    private val mutex = Mutex()
    @Volatile private var cached: List<TorrentResult>? = null
    @Volatile private var cachedAt = 0L

    suspend fun all(): List<TorrentResult> = mutex.withLock {
        val now = System.currentTimeMillis()
        cached?.let { if (now - cachedAt < ttlMillis) return@withLock it }
        val file = cacheDir?.let { File(it, "feeds/${info.id}.xml") }
        val xml = if (file != null && file.exists() && now - file.lastModified() < ttlMillis) {
            file.readText()
        } else {
            try {
                http.getText(feedUrl).also { text -> file?.let { it.parentFile?.mkdirs(); it.writeText(text) } }
            } catch (e: Exception) {
                // Offline: fall back to a stale copy if we have one.
                if (file != null && file.exists()) file.readText() else throw e
            }
        }
        val parsed = Rss.parse(xml).mapNotNull { runCatching { toResult(it) }.getOrNull() }
        cached = parsed
        cachedAt = now
        parsed
    }

    override suspend fun search(query: ParsedQuery, fuzzy: Boolean, categories: Set<Category>, limit: Int): List<TorrentResult> {
        if (!handles(categories)) return emptyList()
        val q = listOfNotNull(query.text.takeIf { it.isNotBlank() }, query.creator).joinToString(" ")
        if (q.isBlank()) return emptyList()
        val qt = TextMatch.tokens(q)
        val min = if (fuzzy) 0.6 else 0.8
        return all().asSequence()
            .map { r -> r to TextMatch.coverage(qt, TextMatch.tokens(r.title + " " + (r.creator ?: ""))) }
            .filter { it.second >= min }
            .sortedByDescending { it.second }
            .take(limit)
            .map { it.first }
            .toList()
    }

    override suspend fun browse(category: Category, limit: Int): List<TorrentResult> =
        if (category !in info.categories) emptyList()
        else all().sortedByDescending { it.publishedEpochSec ?: 0 }.take(limit)

    /** Download the small .torrent file to learn size, files, info-hash and trackers. */
    override suspend fun enrich(result: TorrentResult): TorrentResult {
        val url = result.torrentUrl ?: return result
        val meta = TorrentMeta.parse(http.get(url, 8L * 1024 * 1024))
        val trackers = (meta.trackers + result.trackers).distinct()
        return result.copy(
            infoHash = meta.infoHash,
            sizeBytes = meta.totalSize,
            files = meta.files,
            trackers = trackers,
            magnet = MagnetLink.build(meta.infoHash, meta.name, trackers, meta.webSeeds),
            availability = if (meta.webSeeds.isNotEmpty()) Availability.WEB_SEED else result.availability,
            formats = result.formats.ifEmpty { meta.files.map { it.path.substringAfterLast('.', "").uppercase() }.filter { it.length in 2..5 }.distinct().take(4) },
        )
    }
}

/** Academic Torrents: datasets, courses and papers shared by researchers for research and education. */
class AcademicTorrentsSource(http: Http, cacheDir: File?) : FeedSource(http, cacheDir, ttlMillis = 24 * 3600_000L) {
    override val info = SourceInfo(
        id = ID,
        name = "Academic Torrents",
        homepage = "https://academictorrents.com",
        categories = setOf(Category.EDUCATION),
        legalBasis = "Datasets, courses and papers uploaded by researchers and institutions for research and education.",
    )
    override val feedUrl = "https://academictorrents.com/database.xml"

    override fun toResult(item: FeedItem): TorrentResult? {
        val hash = item["infohash"]?.lowercase()?.takeIf { it.length == 40 } ?: return null
        val title = item["title"] ?: return null
        val trackers = listOf("https://academictorrents.com/announce.php") + TrackerScraper.PUBLIC_TRACKERS
        val kind = item["category"]
        return TorrentResult(
            id = "at:$hash",
            sourceId = ID,
            sourceName = info.name,
            title = title,
            category = Category.EDUCATION,
            sizeBytes = item["size"]?.toLongOrNull(),
            infoHash = hash,
            magnet = MagnetLink.build(hash, title, trackers),
            torrentUrl = "https://academictorrents.com/download/$hash.torrent",
            detailsUrl = item["link"] ?: "https://academictorrents.com/details/$hash",
            description = item["description"]?.take(3000),
            license = "Shared for research/education — see the dataset page for its licence",
            subjects = listOfNotNull(kind),
            formats = listOfNotNull(kind),
            trackers = trackers,
            availability = Availability.UNKNOWN,
            canonicalKey = "btih:$hash",
        )
    }

    companion object { const val ID = "academictorrents" }
}

/** FOSS Torrents: official torrents of open-source software, games and Linux distributions. */
class FossTorrentsSource(http: Http, cacheDir: File?) : FeedSource(http, cacheDir, ttlMillis = 6 * 3600_000L) {
    override val info = SourceInfo(
        id = ID,
        name = "FOSS Torrents",
        homepage = "https://fosstorrents.com",
        categories = setOf(Category.SOFTWARE),
        legalBasis = "Free and open-source software released under open licences (GPL, MIT, etc.).",
    )
    override val feedUrl = "https://fosstorrents.com/feed/torrents.xml"

    override fun toResult(item: FeedItem): TorrentResult? {
        val link = item["link"]?.takeIf { it.startsWith("https://") && it.endsWith(".torrent") } ?: return null
        val title = item["title"] ?: return null
        val file = link.substringAfterLast('/')
        return TorrentResult(
            id = "foss:$file",
            sourceId = ID,
            sourceName = info.name,
            title = title,
            category = Category.SOFTWARE,
            torrentUrl = link,
            detailsUrl = "https://fosstorrents.com",
            description = item["description"],
            license = "Open-source licence (see project page)",
            publishedEpochSec = Rss.pubDate(item["pubdate"]),
            trackers = TrackerScraper.PUBLIC_TRACKERS,
            canonicalKey = "file:" + TextMatch.normalize(file.removeSuffix(".torrent")),
        )
    }

    companion object { const val ID = "fosstorrents" }
}

/** DistroWatch torrent feed: the latest official Linux/BSD distribution release torrents. */
class DistroWatchSource(http: Http, cacheDir: File?) : FeedSource(http, cacheDir, ttlMillis = 3 * 3600_000L) {
    override val info = SourceInfo(
        id = ID,
        name = "DistroWatch",
        homepage = "https://distrowatch.com",
        categories = setOf(Category.SOFTWARE),
        legalBasis = "Official release images of free operating systems, mirrored by DistroWatch.",
    )
    override val feedUrl = "https://distrowatch.com/news/torrents.xml"

    override fun toResult(item: FeedItem): TorrentResult? {
        val link = item["link"]?.takeIf { it.startsWith("https://") && it.endsWith(".torrent") } ?: return null
        val file = link.substringAfterLast('/').removeSuffix(".torrent")
        return TorrentResult(
            id = "dw:$file",
            sourceId = ID,
            sourceName = info.name,
            title = file,
            category = Category.SOFTWARE,
            torrentUrl = link,
            detailsUrl = "https://distrowatch.com/dwres.php?resource=bittorrent",
            license = "Free / open-source operating system",
            publishedEpochSec = Rss.pubDate(item["pubdate"]),
            trackers = TrackerScraper.PUBLIC_TRACKERS,
            canonicalKey = "file:" + TextMatch.normalize(file),
        )
    }

    companion object { const val ID = "distrowatch" }
}
