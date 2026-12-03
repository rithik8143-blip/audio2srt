package com.rithik.openseed.core.search

import com.rithik.openseed.core.model.Availability
import com.rithik.openseed.core.model.Category
import com.rithik.openseed.core.model.RecommendationSection
import com.rithik.openseed.core.model.SearchFilters
import com.rithik.openseed.core.model.SearchResponse
import com.rithik.openseed.core.model.SortOrder
import com.rithik.openseed.core.model.SourceInfo
import com.rithik.openseed.core.model.SourceOutcome
import com.rithik.openseed.core.model.Suggestion
import com.rithik.openseed.core.model.TorrentResult
import com.rithik.openseed.core.source.InternetArchiveSource
import com.rithik.openseed.core.source.Sources
import com.rithik.openseed.core.source.TorrentSource
import com.rithik.openseed.core.source.WikipediaTitles
import com.rithik.openseed.core.torrent.TrackerScraper
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.withTimeoutOrNull

/**
 * Multi-source search: query understanding -> parallel source queries -> typo-tolerant re-ranking ->
 * de-duplication -> edition grouping -> live enrichment (sizes, seeders) -> filters and sorting.
 */
class SearchEngine(
    val sources: Sources,
    private val scraper: TrackerScraper?,
    private val wikipedia: WikipediaTitles?,
    private val catalog: com.rithik.openseed.core.source.BookCatalog? = null,
) {
    data class Options(
        val enabledSources: Set<String>? = null,
        val perSourceLimit: Int = 40,
        val sourceTimeoutMs: Long = 20_000,
        val enrichTop: Int = 8,
        val scrapeTop: Int = 10,
    )

    private fun active(options: Options): List<TorrentSource> =
        sources.all.filter { options.enabledSources == null || it.info.id in options.enabledSources }

    suspend fun search(
        raw: String,
        filters: SearchFilters = SearchFilters(),
        sort: SortOrder = SortOrder.RELEVANCE,
        options: Options = Options(),
    ): SearchResponse = coroutineScope {
        val parsed = QueryParser.parse(raw)
        val srcs = active(options).filter { it.handles(filters.categories) }
        if (parsed.isEmpty) {
            return@coroutineScope SearchResponse(raw, emptyList(), Ranker.facets(emptyList()), false, emptyList(), 0)
        }

        // Catalog lookup runs alongside the torrent sources.
        val catalogJob = catalog?.let { cat ->
            async {
                val t0 = System.currentTimeMillis()
                var err: String? = null
                val list = withTimeoutOrNull(options.sourceTimeoutMs) {
                    try { cat.search(listOfNotNull(parsed.text.takeIf { it.isNotBlank() }, parsed.creator).joinToString(" ").ifBlank { raw }) } catch (e: Exception) { err = e.message ?: e.javaClass.simpleName; emptyList() }
                } ?: run { err = err ?: "Timed out"; emptyList() }
                list to SourceOutcome(CATALOG_INFO, list.size, err, System.currentTimeMillis() - t0)
            }
        }

        suspend fun pass(fuzzy: Boolean): Pair<List<Ranker.Scored>, List<SourceOutcome>> {
            val outcomes = srcs.map { s ->
                async {
                    val t0 = System.currentTimeMillis()
                    var error: String? = null
                    val items = withTimeoutOrNull(options.sourceTimeoutMs) {
                        try {
                            s.search(parsed, fuzzy, filters.categories, options.perSourceLimit)
                        } catch (e: Exception) {
                            error = e.message ?: e.javaClass.simpleName; emptyList()
                        }
                    } ?: run { error = error ?: "Timed out"; emptyList() }
                    items to SourceOutcome(s.info, items.size, error, System.currentTimeMillis() - t0)
                }
            }.awaitAll()
            val minText = if (fuzzy) 0.42 else 0.55
            val scored = outcomes.flatMap { it.first }.map { Ranker.score(parsed, it) }.filter { it.textScore >= minText }
            return scored to outcomes.map { it.second }
        }

        var (scored, outcomes) = pass(fuzzy = false)
        var usedFuzzy = false
        if (scored.size < 3) {
            val (fz, fzOutcomes) = pass(fuzzy = true)
            if (fz.size > scored.size) {
                scored = fz
                outcomes = fzOutcomes
                usedFuzzy = true
            }
        }

        val (deduped, merged) = Ranker.dedupe(scored.map { it.result }.sortedByDescending { it.relevance })
        var grouped = Ranker.groupEditions(deduped).sortedByDescending { it.relevance }
        grouped = enrichTop(grouped, options)
        val facets = Ranker.facets(grouped)
        val filtered = Ranker.sort(grouped.filter { Ranker.matches(it, filters) }, sort)
        val cat = catalogJob?.await()
        SearchResponse(raw, filtered, facets, usedFuzzy, outcomes, merged, cat?.first.orEmpty(), cat?.second)
    }

    companion object {
        val CATALOG_INFO = SourceInfo(
            id = "openlibrary",
            name = "Open Library catalog",
            homepage = "https://openlibrary.org",
            legalBasis = "Book catalog: shows where titles can be legally read, borrowed or bought",
            categories = setOf(Category.BOOKS, Category.AUDIOBOOKS),
        )
    }

    /** Fetch .torrent metadata for feed results and scrape live seeders for non web-seeded results. */
    private suspend fun enrichTop(results: List<TorrentResult>, options: Options): List<TorrentResult> = coroutineScope {
        val needMeta = results.take(options.enrichTop).filter { it.infoHash == null && it.torrentUrl != null && it.sourceId != InternetArchiveSource.ID && it.availability != Availability.WEB_SEED }
        val enriched = needMeta.map { r ->
            async { withTimeoutOrNull(8000) { runCatching { sources.byId(r.sourceId)?.enrich(r) }.getOrNull() } ?: r }
        }.awaitAll().associateBy { it.id }
        val withMeta = results.map { enriched[it.id] ?: it }
        if (scraper == null) return@coroutineScope withMeta
        val toScrape = withMeta.take(options.scrapeTop).filter { it.availability != Availability.WEB_SEED && it.infoHash != null && it.trackers.isNotEmpty() && it.seeders == null }
        val scraped = toScrape.map { r ->
            async { r.id to runCatching { scraper.scrape(r.infoHash!!, r.trackers) }.getOrNull() }
        }.awaitAll().toMap()
        withMeta.map { r ->
            val s = scraped[r.id] ?: return@map r
            r.copy(seeders = s.seeders, leechers = s.leechers, availability = if (s.seeders > 0) Availability.SEEDED else Availability.NO_SEEDS)
        }
    }

    /** Full details for one result: source enrichment, .torrent metadata and live swarm stats. */
    suspend fun details(r: TorrentResult): TorrentResult {
        var out = r
        val src = sources.byId(r.sourceId)
        if (src != null) out = runCatching { src.enrich(out) }.getOrDefault(out)
        if (scraper != null && out.availability != Availability.WEB_SEED && out.infoHash != null && out.trackers.isNotEmpty()) {
            scraper.scrape(out.infoHash!!, out.trackers)?.let { s ->
                out = out.copy(seeders = s.seeders, leechers = s.leechers, availability = if (s.seeders > 0) Availability.SEEDED else Availability.NO_SEEDS)
            }
        }
        return out
    }

    /** Suggestions while typing: history matches, available titles and Wikipedia title identification. */
    suspend fun suggest(prefix: String, history: List<String>): List<Suggestion> = coroutineScope {
        val p = prefix.trim()
        val hist = history.filter { h ->
            p.isEmpty() || TextMatch.normalize(h).startsWith(TextMatch.normalize(p)) ||
                TextMatch.coverage(TextMatch.tokens(p), TextMatch.tokens(h)) >= 0.8
        }.take(4).map { Suggestion(it, Suggestion.Kind.HISTORY) }
        if (p.length < 3) return@coroutineScope hist
        val titles = async { withTimeoutOrNull(5000) { runCatching { sources.archive.suggestTitles(p) }.getOrNull() }.orEmpty() }
        val wiki = async { withTimeoutOrNull(5000) { runCatching { wikipedia?.lookup(p) }.getOrNull() }.orEmpty() }
        val t = titles.await().map { Suggestion(it, Suggestion.Kind.TITLE, "Available") }
        val w = wiki.await().map { Suggestion(it.title, Suggestion.Kind.WIKIPEDIA, it.kind) }
        (hist + t + w).distinctBy { TextMatch.normalize(it.text) }.take(10)
    }

    /** Home screen rows. */
    suspend fun trending(limit: Int = 20): List<TorrentResult> = sources.archive.trending(limit)

    suspend fun browse(category: Category, limit: Int = 20): List<TorrentResult> = coroutineScope {
        sources.all.filter { category in it.info.categories }.map { s ->
            async { withTimeoutOrNull(15_000) { runCatching { s.browse(category, limit) }.getOrNull() }.orEmpty() }
        }.awaitAll().flatten().let { Ranker.dedupe(it).first }.take(limit)
    }

    // ---------------- Smart discovery ----------------

    suspend fun recommendations(item: TorrentResult): List<RecommendationSection> = coroutineScope {
        val core = TextMatch.titleCore(item.title)
        val coreQuery = QueryParser.parse(core).copy(category = null)
        val itemCore = core
        fun notSame(r: TorrentResult) = r.id != item.id && r.infoHash != item.infoHash && r.canonicalKey != item.canonicalKey
        fun sameWork(r: TorrentResult) = Ranker.textScore(coreQuery, r) >= 0.7
        val archive = sources.archive

        suspend fun searchIn(categories: Set<Category>, text: String = core): List<TorrentResult> {
            val q = QueryParser.parse(text).copy(category = null)
            val srcs = sources.all.filter { it.handles(categories) }
            return srcs.map { s ->
                async { withTimeoutOrNull(12_000) { runCatching { s.search(q, false, categories, 20) }.getOrNull() }.orEmpty() }
            }.awaitAll().flatten()
                .map { Ranker.score(q, it) }.filter { it.textScore >= 0.7 }.map { it.result }
                .let { Ranker.dedupe(it).first }.filter(::notSame).sortedByDescending { it.relevance }
        }

        val jobs = mutableListOf<kotlinx.coroutines.Deferred<RecommendationSection?>>()

        // Other editions & language versions of the same work
        jobs += async {
            val same = (item.editions + searchIn(setOf(item.category))).filter(::notSame).filter(::sameWork)
                .distinctBy { it.id }.take(15)
            section("Other editions & languages", same)
        }
        when (item.category) {
            Category.BOOKS -> jobs += async { section("Audiobook versions", searchIn(setOf(Category.AUDIOBOOKS)).filter(::sameWork).take(10)) }
            Category.AUDIOBOOKS -> jobs += async {
                section(
                    "Read the book", searchIn(setOf(Category.BOOKS)).filter(::sameWork).take(10) +
                        searchIn(setOf(Category.AUDIOBOOKS)).filter { it.language != item.language && sameWork(it) }.take(5),
                )
            }
            Category.MOVIES, Category.TV -> jobs += async {
                section("Based on the book", (searchIn(setOf(Category.BOOKS)) + searchIn(setOf(Category.AUDIOBOOKS))).filter(::sameWork).take(10))
            }
            else -> Unit
        }
        item.creator?.split(',')?.firstOrNull()?.trim()?.takeIf { it.length >= 3 }?.let { creator ->
            jobs += async {
                val toks = TextMatch.contentTokens(creator).map(InternetArchiveSource::sanitize).filter { it.isNotEmpty() }
                if (toks.isEmpty()) return@async null
                val res = withTimeoutOrNull(12_000) {
                    runCatching { archive.query("creator:(${toks.joinToString(" AND ")})", setOf(item.category), 25) }.getOrNull()
                }.orEmpty().filter(::notSame).filter { TextMatch.titleCore(it.title) != itemCore }
                section("More by $creator", res.distinctBy { TextMatch.titleCore(it.title) }.take(12))
            }
        }
        val subjects = item.subjects.map { it.trim() }.filter { it.length in 3..40 }.take(4)
        if (subjects.isNotEmpty() && item.category in InternetArchiveSource.COLLECTIONS.keys) {
            jobs += async {
                val clause = subjects.joinToString(" OR ") { "\"${it.replace("\"", "")}\"" }
                val res = withTimeoutOrNull(12_000) {
                    runCatching { archive.query("subject:($clause)", setOf(item.category), 30) }.getOrNull()
                }.orEmpty().filter(::notSame).filter { TextMatch.titleCore(it.title) != itemCore }
                section("Similar ${item.category.label.lowercase()}", res.distinctBy { TextMatch.titleCore(it.title) }.take(12))
            }
        }
        if (item.category in setOf(Category.MOVIES, Category.TV, Category.DOCUMENTARIES, Category.BOOKS)) {
            jobs += async {
                val keys = (subjects.ifEmpty { TextMatch.contentTokens(core).take(3) })
                    .map { it.replace("\"", "") }.filter { it.isNotBlank() }
                if (keys.isEmpty()) return@async null
                val clause = keys.joinToString(" OR ") { "\"$it\"" }
                val res = withTimeoutOrNull(12_000) {
                    runCatching { archive.query("subject:($clause) OR title:($clause)", setOf(Category.DOCUMENTARIES), 20) }.getOrNull()
                }.orEmpty().filter(::notSame)
                section("Related documentaries", res.take(10))
            }
        }
        jobs.awaitAll().filterNotNull()
    }

    private fun section(title: String, items: List<TorrentResult>): RecommendationSection? =
        items.distinctBy { it.id }.takeIf { it.isNotEmpty() }?.let { RecommendationSection(title, it) }
}
