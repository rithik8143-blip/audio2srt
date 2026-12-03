package com.rithik.openseed.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

import com.rithik.openseed.core.model.Category
import com.rithik.openseed.core.model.RecommendationSection
import com.rithik.openseed.core.model.SearchFilters
import com.rithik.openseed.core.model.SearchResponse
import com.rithik.openseed.core.model.SortOrder
import com.rithik.openseed.core.model.Suggestion
import com.rithik.openseed.core.model.TorrentResult
import com.rithik.openseed.core.search.SearchEngine
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import java.util.concurrent.ConcurrentHashMap

/** Search, suggestions, history and an in-memory cache of results so screens can share them by id. */
class SearchRepository(
    private val engine: SearchEngine,
    private val history: HistoryDao,
    private val settings: SettingsRepository,
) {
    private val cache = ConcurrentHashMap<String, TorrentResult>()
    private var trendingCache: Pair<Long, List<TorrentResult>>? = null
    private val browseCache = ConcurrentHashMap<Category, Pair<Long, List<TorrentResult>>>()

    val recentSearches: Flow<List<String>> = history.recent(12).map { l -> l.map { it.query } }
    val topSearches: Flow<List<String>> = history.top(8).map { l -> l.filter { it.count > 1 }.map { it.query } }

    fun remember(results: Collection<TorrentResult>) {
        results.forEach { r -> cache[r.id] = r; r.editions.forEach { cache[it.id] = it } }
    }

    fun get(id: String): TorrentResult? = cache[id]

    private suspend fun options(): SearchEngine.Options {
        val disabled = settings.current().disabledSources
        return SearchEngine.Options(enabledSources = engine.sources.all.map { it.info.id }.filter { it !in disabled }.toSet())
    }

    suspend fun search(query: String, filters: SearchFilters, sort: SortOrder): SearchResponse {
        val opts = options()
        val r = withContext(Dispatchers.Default) { engine.search(query, filters, sort, opts) }
        remember(r.results)
        recordHistory(query)
        return r
    }

    suspend fun browse(category: Category): List<TorrentResult> {
        browseCache[category]?.let { (t, l) -> if (System.currentTimeMillis() - t < 30 * 60_000) return l }
        val l = withContext(Dispatchers.Default) { engine.browse(category, 30) }
        remember(l)
        browseCache[category] = System.currentTimeMillis() to l
        return l
    }

    suspend fun trending(): List<TorrentResult> {
        trendingCache?.let { (t, l) -> if (System.currentTimeMillis() - t < 30 * 60_000) return l }
        val l = withContext(Dispatchers.Default) { engine.trending(20) }
        remember(l)
        trendingCache = System.currentTimeMillis() to l
        return l
    }

    suspend fun details(r: TorrentResult): TorrentResult = withContext(Dispatchers.Default) { engine.details(r) }.also { cache[it.id] = it }

    suspend fun recommendations(r: TorrentResult): List<RecommendationSection> =
        withContext(Dispatchers.Default) { engine.recommendations(r) }.also { secs -> secs.forEach { remember(it.items) } }

    suspend fun suggest(prefix: String): List<Suggestion> {
        val hist = recentSearches.first()
        return withContext(Dispatchers.Default) { engine.suggest(prefix, hist) }
    }

    private suspend fun recordHistory(q: String) {
        val query = q.trim()
        if (query.length < 2) return
        val existing = history.get(query)
        history.put(SearchHistoryEntity(query, (existing?.count ?: 0) + 1, System.currentTimeMillis()))
    }

    suspend fun deleteHistory(q: String) = history.delete(q)
    suspend fun clearHistory() = history.clear()

    fun sources() = engine.sources.all.map { it.info }
}
