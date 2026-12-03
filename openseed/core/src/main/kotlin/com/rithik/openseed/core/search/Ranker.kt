package com.rithik.openseed.core.search

import com.rithik.openseed.core.model.Availability
import com.rithik.openseed.core.model.Category
import com.rithik.openseed.core.model.Facets
import com.rithik.openseed.core.model.SearchFilters
import com.rithik.openseed.core.model.SortOrder
import com.rithik.openseed.core.model.TorrentResult
import kotlin.math.log10
import kotlin.math.min

/** Relevance scoring, de-duplication, edition grouping, filtering, facets and sorting. */
object Ranker {
    data class Scored(val result: TorrentResult, val textScore: Double)

    fun textScore(q: ParsedQuery, r: TorrentResult): Double {
        val creatorText = listOfNotNull(r.creator, r.narrator).joinToString(" ")
        val titleSim = when {
            q.text.isBlank() -> 0.0
            else -> maxOf(
                TextMatch.titleSimilarity(q.text, r.title),
                TextMatch.titleSimilarity(q.raw, r.title) * 0.95,
                // words split between title and author ("austen pride and prejudice")
                TextMatch.coverage(TextMatch.contentTokens(q.text), TextMatch.tokens(r.title + " " + creatorText)) * 0.85,
            )
        }
        val creatorSim = q.creator?.let { TextMatch.coverage(TextMatch.contentTokens(it), TextMatch.tokens(creatorText)) }
        return when {
            creatorSim != null && q.text.isBlank() -> creatorSim
            creatorSim != null -> 0.65 * titleSim + 0.35 * creatorSim
            else -> titleSim
        }
    }

    fun score(q: ParsedQuery, r: TorrentResult): Scored {
        val text = textScore(q, r)
        var s = text * 0.8
        if (q.category != null && r.category == q.category) s += 0.08
        if (q.language != null && r.language.equals(q.language, true)) s += 0.05
        if (q.year != null && r.year == q.year) s += 0.05
        if (q.resolution != null && r.resolution == q.resolution) s += 0.03
        // Title focus: "Ubuntu 24.04 Desktop" beats a long album title that merely mentions Ubuntu.
        val qTokens = TextMatch.contentTokens(q.text)
        val tTokens = TextMatch.tokens(r.title)
        if (qTokens.isNotEmpty() && tTokens.isNotEmpty() && text >= 0.55) {
            s += 0.08 * qTokens.size.toDouble() / maxOf(qTokens.size, tTokens.size)
            if (tTokens.first() == qTokens.first()) s += 0.05
        }
        r.popularity?.let { s += 0.07 * min(1.0, log10(it + 1.0) / 6.0) }
        r.seeders?.let { s += 0.05 * min(1.0, log10(it + 1.0) / 3.0) }
        if (r.availability == Availability.WEB_SEED) s += 0.03
        val completeness = listOf(r.year, r.language, r.sizeBytes, r.creator).count { it != null } / 4.0
        s += 0.02 * completeness
        return Scored(r.copy(relevance = s.coerceIn(0.0, 1.0)), text)
    }

    /** Merge the same torrent/item coming from several sources. Returns merged list and number of duplicates removed. */
    fun dedupe(results: List<TorrentResult>): Pair<List<TorrentResult>, Int> {
        val byKey = LinkedHashMap<String, TorrentResult>()
        var merged = 0
        for (r in results) {
            val key = r.infoHash?.let { "btih:$it" } ?: r.canonicalKey ?: r.id
            val alt = r.canonicalKey
            val existingKey = when {
                byKey.containsKey(key) -> key
                alt != null && byKey.containsKey(alt) -> alt
                else -> byKey.entries.firstOrNull { (_, v) -> alt != null && v.canonicalKey == alt }?.key
            }
            if (existingKey == null) {
                byKey[key] = r
            } else {
                merged++
                byKey[existingKey] = mergeTwo(byKey.getValue(existingKey), r)
            }
        }
        return byKey.values.toList() to merged
    }

    fun mergeTwo(a: TorrentResult, b: TorrentResult): TorrentResult {
        val (p, s) = if (a.relevance >= b.relevance) a to b else b to a
        return p.copy(
            creator = p.creator ?: s.creator,
            narrator = p.narrator ?: s.narrator,
            year = p.year ?: s.year,
            language = p.language ?: s.language,
            formats = (p.formats + s.formats).distinct(),
            sizeBytes = p.sizeBytes ?: s.sizeBytes,
            seeders = listOfNotNull(p.seeders, s.seeders).maxOrNull(),
            leechers = listOfNotNull(p.leechers, s.leechers).maxOrNull(),
            infoHash = p.infoHash ?: s.infoHash,
            magnet = p.magnet ?: s.magnet,
            torrentUrl = p.torrentUrl ?: s.torrentUrl,
            description = listOfNotNull(p.description, s.description).maxByOrNull { it.length },
            popularity = listOfNotNull(p.popularity, s.popularity).maxOrNull(),
            subjects = (p.subjects + s.subjects).distinct(),
            audioQuality = p.audioQuality ?: s.audioQuality,
            resolution = p.resolution ?: s.resolution,
            trackers = (p.trackers + s.trackers).distinct(),
            availability = if (p.availability == Availability.WEB_SEED || s.availability == Availability.WEB_SEED) Availability.WEB_SEED else p.availability,
            alsoFoundIn = (p.alsoFoundIn + s.alsoFoundIn + s.sourceName).distinct().filter { it != p.sourceName },
            relevance = maxOf(p.relevance, s.relevance),
        )
    }

    /** Group different editions/recordings/languages of the same work under the best one. */
    fun groupEditions(results: List<TorrentResult>): List<TorrentResult> {
        val groups = LinkedHashMap<String, MutableList<TorrentResult>>()
        for (r in results) {
            val core = TextMatch.titleCore(r.title)
            val creatorKey = r.creator?.let { TextMatch.tokens(it).lastOrNull() } ?: ""
            val key = if (core.length < 3) r.id else "${r.category}|$core|$creatorKey"
            groups.getOrPut(key) { mutableListOf() } += r
        }
        return groups.values.map { g ->
            val sorted = g.sortedByDescending { it.relevance }
            if (sorted.size == 1) sorted[0] else sorted[0].copy(editions = sorted.drop(1).take(20))
        }
    }

    fun facets(results: List<TorrentResult>): Facets {
        fun <T> freq(sel: (TorrentResult) -> List<T>): List<T> =
            results.flatMap(sel).groupingBy { it }.eachCount().entries.sortedByDescending { it.value }.map { it.key }
        val years = results.mapNotNull { it.year }
        return Facets(
            categories = freq { listOf(it.category) },
            languages = freq { listOfNotNull(it.language) },
            formats = freq { it.formats },
            resolutions = freq { listOfNotNull(it.resolution) },
            audioQualities = freq { listOfNotNull(it.audioQuality) },
            sources = results.map { it.sourceId to it.sourceName }.distinct(),
            minYear = years.minOrNull(),
            maxYear = years.maxOrNull(),
        )
    }

    fun matches(r: TorrentResult, f: SearchFilters): Boolean {
        if (f.categories.isNotEmpty() && r.category !in f.categories) return false
        if (f.languages.isNotEmpty() && r.language !in f.languages) return false
        if (f.formats.isNotEmpty() && r.formats.none { it in f.formats }) return false
        if (f.resolutions.isNotEmpty() && r.resolution !in f.resolutions) return false
        if (f.audioQualities.isNotEmpty() && r.audioQuality !in f.audioQualities) return false
        if (f.sources.isNotEmpty() && r.sourceId !in f.sources) return false
        if (f.minSizeBytes != null && (r.sizeBytes == null || r.sizeBytes < f.minSizeBytes)) return false
        if (f.maxSizeBytes != null && (r.sizeBytes == null || r.sizeBytes > f.maxSizeBytes)) return false
        if (f.yearFrom != null && (r.year == null || r.year < f.yearFrom)) return false
        if (f.yearTo != null && (r.year == null || r.year > f.yearTo)) return false
        if (f.minSeeders != null) {
            val ok = (r.seeders != null && r.seeders >= f.minSeeders) ||
                (f.webSeedCountsAsSeeded && r.availability == Availability.WEB_SEED)
            if (!ok) return false
        }
        if (f.maxLeechers != null && r.leechers != null && r.leechers > f.maxLeechers) return false
        return true
    }

    fun sort(results: List<TorrentResult>, order: SortOrder): List<TorrentResult> = when (order) {
        SortOrder.RELEVANCE -> results.sortedByDescending { it.relevance }
        SortOrder.SEEDERS -> results.sortedWith(
            compareByDescending<TorrentResult> { it.seeders ?: -1 }
                .thenByDescending { if (it.availability == Availability.WEB_SEED) 1 else 0 }
                .thenByDescending { it.relevance },
        )
        SortOrder.NEWEST -> results.sortedWith(
            compareByDescending<TorrentResult> { it.year ?: yearOf(it.publishedEpochSec) ?: Int.MIN_VALUE }.thenByDescending { it.relevance },
        )
        SortOrder.SMALLEST -> results.sortedWith(compareBy<TorrentResult> { it.sizeBytes ?: Long.MAX_VALUE }.thenByDescending { it.relevance })
        SortOrder.LARGEST -> results.sortedWith(compareByDescending<TorrentResult> { it.sizeBytes ?: Long.MIN_VALUE }.thenByDescending { it.relevance })
    }

    private fun yearOf(epoch: Long?): Int? = epoch?.let { java.time.Instant.ofEpochSecond(it).atZone(java.time.ZoneOffset.UTC).year }

    fun categoryLabel(c: Category) = c.label
}
