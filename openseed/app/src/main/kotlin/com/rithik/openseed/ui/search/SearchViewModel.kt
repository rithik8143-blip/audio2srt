package com.rithik.openseed.ui.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rithik.openseed.AppContainer
import com.rithik.openseed.core.model.Category
import com.rithik.openseed.core.model.SearchFilters
import com.rithik.openseed.core.model.SearchResponse
import com.rithik.openseed.core.model.SortOrder
import com.rithik.openseed.core.model.Suggestion
import com.rithik.openseed.core.model.TorrentResult
import com.rithik.openseed.core.search.Ranker
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class SearchUi(
    val loading: Boolean = false,
    val response: SearchResponse? = null,
    /** Browse mode: popular items of a category when no query is entered. */
    val browse: List<TorrentResult>? = null,
    val error: String? = null,
    val searchedQuery: String = "",
)

@OptIn(FlowPreview::class)
class SearchViewModel(private val c: AppContainer, initialQuery: String, initialCategory: String) : ViewModel() {
    val query = MutableStateFlow(initialQuery)
    val category = MutableStateFlow(runCatching { Category.valueOf(initialCategory) }.getOrNull())
    val filters = MutableStateFlow(SearchFilters())
    val sort = MutableStateFlow(SortOrder.RELEVANCE)
    private val _ui = MutableStateFlow(SearchUi())
    val ui = _ui.asStateFlow()
    private val _suggestions = MutableStateFlow<List<Suggestion>>(emptyList())
    val suggestions = _suggestions.asStateFlow()
    val recent = c.search.recentSearches.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())
    val popular = c.search.topSearches.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())
    private var searchJob: Job? = null

    /** Results after local filters + sort (no network round-trip when filters change). */
    val visible: StateFlow<List<TorrentResult>> = combine(_ui, filters, sort) { ui, f, s ->
        val base = ui.response?.results ?: ui.browse ?: emptyList()
        Ranker.sort(base.filter { Ranker.matches(it, f.copy(categories = emptySet())) }, s)
    }.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    init {
        query.debounce(250).distinctUntilChanged().onEach { q ->
            _suggestions.value = runCatching { c.search.suggest(q) }.getOrDefault(emptyList())
        }.launchIn(viewModelScope)
        if (initialQuery.isNotBlank()) submit(initialQuery) else if (category.value != null) browse()
    }

    fun submit(q: String = query.value) {
        val text = q.trim()
        query.value = text
        if (text.isEmpty()) { browse(); return }
        searchJob?.cancel()
        _ui.value = SearchUi(loading = true, searchedQuery = text)
        searchJob = viewModelScope.launch {
            val cats = category.value?.let { setOf(it) } ?: emptySet()
            _ui.value = runCatching { c.search.search(text, SearchFilters(categories = cats), SortOrder.RELEVANCE) }
                .fold(
                    { SearchUi(response = it, searchedQuery = text) },
                    { SearchUi(error = it.message ?: "Search failed", searchedQuery = text) },
                )
        }
    }

    private fun browse() {
        val cat = category.value ?: run { _ui.value = SearchUi(); return }
        searchJob?.cancel()
        _ui.value = SearchUi(loading = true)
        searchJob = viewModelScope.launch {
            _ui.value = runCatching { c.search.browse(cat) }
                .fold({ SearchUi(browse = it) }, { SearchUi(error = it.message ?: "Could not load ${cat.label}") })
        }
    }

    fun setCategory(cat: Category?) {
        if (category.value == cat) return
        category.value = cat
        filters.value = SearchFilters()
        submit()
    }

    fun clear() {
        searchJob?.cancel()
        query.value = ""
        filters.value = SearchFilters()
        if (category.value != null) browse() else _ui.value = SearchUi()
    }

    fun deleteHistory(q: String) = viewModelScope.launch { c.search.deleteHistory(q) }
    fun clearHistory() = viewModelScope.launch { c.search.clearHistory() }
}
