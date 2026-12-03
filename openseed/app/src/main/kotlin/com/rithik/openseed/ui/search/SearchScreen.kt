package com.rithik.openseed.ui.search

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Sort
import androidx.compose.material.icons.rounded.AutoFixHigh
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.rithik.openseed.core.model.Category
import com.rithik.openseed.core.model.Facets
import com.rithik.openseed.core.model.SearchFilters
import com.rithik.openseed.core.model.SearchResponse
import com.rithik.openseed.core.model.SortOrder
import com.rithik.openseed.core.model.Suggestion
import com.rithik.openseed.core.search.Ranker
import com.rithik.openseed.ui.components.EmptyState
import com.rithik.openseed.ui.components.ResultCard
import com.rithik.openseed.ui.components.appViewModel
import com.rithik.openseed.ui.components.categoryIcon

@Composable
fun SearchScreen(initialQuery: String, initialCategory: String, onOpen: (String) -> Unit) {
    val vm: SearchViewModel = appViewModel(key = "search:$initialQuery:$initialCategory") { SearchViewModel(it, initialQuery, initialCategory) }
    val query by vm.query.collectAsStateWithLifecycle()
    val category by vm.category.collectAsStateWithLifecycle()
    val ui by vm.ui.collectAsStateWithLifecycle()
    val visible by vm.visible.collectAsStateWithLifecycle()
    val suggestions by vm.suggestions.collectAsStateWithLifecycle()
    val filters by vm.filters.collectAsStateWithLifecycle()
    val sort by vm.sort.collectAsStateWithLifecycle()
    val recent by vm.recent.collectAsStateWithLifecycle()
    val popular by vm.popular.collectAsStateWithLifecycle()

    var focused by remember { mutableStateOf(false) }
    var showFilters by remember { mutableStateOf(false) }
    val focus = LocalFocusManager.current
    val focusRequester = remember { FocusRequester() }
    LaunchedEffect(Unit) { if (initialQuery.isBlank() && initialCategory.isBlank()) focusRequester.requestFocus() }

    val keyboard = LocalSoftwareKeyboardController.current
    fun go(q: String) { vm.submit(q); focus.clearFocus(); keyboard?.hide() }

    Column(Modifier.fillMaxSize().statusBarsPadding()) {
        // ---- search field
        TextField(
            value = query,
            onValueChange = { vm.query.value = it },
            placeholder = { Text(category?.let { "Search ${it.label.lowercase()}…" } ?: "Title, author, director, narrator…") },
            leadingIcon = { Icon(Icons.Rounded.Search, null) },
            trailingIcon = {
                if (query.isNotEmpty()) IconButton(onClick = { vm.clear(); focusRequester.requestFocus() }) { Icon(Icons.Rounded.Close, "Clear") }
            },
            singleLine = true,
            shape = RoundedCornerShape(28.dp),
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color.Transparent, unfocusedIndicatorColor = Color.Transparent,
                focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            ),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(onSearch = { go(query) }),
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 10.dp)
                .fillMaxWidth()
                .testTag("search-field")
                .focusRequester(focusRequester)
                .onFocusChanged { focused = it.isFocused },
        )

        // ---- category chips
        LazyRow(contentPadding = PaddingValues(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item { FilterChip(selected = category == null, onClick = { vm.setCategory(null) }, label = { Text("All") }) }
            items(Category.entries.filter { it != Category.OTHER }) { c ->
                FilterChip(
                    selected = category == c, onClick = { vm.setCategory(if (category == c) null else c) },
                    label = { Text(c.label) }, leadingIcon = { Icon(categoryIcon(c), null, Modifier.size(16.dp)) },
                )
            }
        }

        if (ui.loading) LinearProgressIndicator(Modifier.fillMaxWidth().padding(top = 8.dp)) else Spacer(Modifier.height(12.dp))

        val typing = focused && query.isNotBlank() && query.trim() != ui.searchedQuery
        AnimatedContent(targetState = typing, label = "suggest") { showSuggestions ->
            when {
                showSuggestions -> SuggestionList(suggestions, onPick = { go(it) })
                ui.response == null && ui.browse == null && !ui.loading && ui.error == null ->
                    StartPanel(recent, popular, onPick = { go(it) }, onDelete = { vm.deleteHistory(it) }, onClear = { vm.clearHistory() })
                else -> ResultsPanel(
                    ui = ui, visible = visible, filters = filters, sort = sort, category = category,
                    onSort = { vm.sort.value = it }, onFilters = { showFilters = true },
                    onResetFilters = { vm.filters.value = SearchFilters() },
                    onOpen = onOpen, onSuggestion = { go(it) }, suggestions = suggestions,
                )
            }
        }
    }

    if (showFilters) {
        val facets = ui.response?.facets ?: Ranker.facets(ui.browse.orEmpty())
        FilterSheet(facets, filters, onChange = { vm.filters.value = it }, onDismiss = { showFilters = false })
    }
}

@Composable
private fun SuggestionList(list: List<Suggestion>, onPick: (String) -> Unit) {
    LazyColumn(Modifier.fillMaxSize()) {
        items(list) { s ->
            ListItem(
                headlineContent = { Text(s.text) },
                supportingContent = s.detail?.let { d -> { Text(if (s.kind == Suggestion.Kind.WIKIPEDIA) "Did you mean · $d" else d) } },
                leadingContent = {
                    Icon(
                        when (s.kind) {
                            Suggestion.Kind.HISTORY -> Icons.Rounded.History
                            Suggestion.Kind.TITLE -> Icons.Rounded.Verified
                            Suggestion.Kind.WIKIPEDIA -> Icons.Rounded.Public
                        }, null,
                    )
                },
                colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                modifier = Modifier.fillMaxWidth().clickable { onPick(s.text) },
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun StartPanel(recent: List<String>, popular: List<String>, onPick: (String) -> Unit, onDelete: (String) -> Unit, onClear: () -> Unit) {
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp)) {
        if (popular.isNotEmpty()) {
            item { Text("Your popular searches", style = MaterialTheme.typography.titleSmall, modifier = Modifier.padding(bottom = 8.dp)) }
            item {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    popular.forEach { q -> FilterChip(selected = false, onClick = { onPick(q) }, label = { Text(q) }) }
                }
                Spacer(Modifier.height(16.dp))
            }
        }
        if (recent.isNotEmpty()) {
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Recent", style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
                    TextButton(onClick = onClear) { Text("Clear") }
                }
            }
            items(recent) { q ->
                ListItem(
                    headlineContent = { Text(q) },
                    leadingContent = { Icon(Icons.Rounded.History, null) },
                    trailingContent = { IconButton(onClick = { onDelete(q) }) { Icon(Icons.Rounded.Close, "Remove") } },
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                    modifier = Modifier.clickable { onPick(q) },
                )
            }
        }
        if (recent.isEmpty() && popular.isEmpty()) {
            item {
                EmptyState(
                    Icons.Rounded.Search, "Search everything at once",
                    "Internet Archive, LibriVox, Academic Torrents, FOSS Torrents and Linux distributions. " +
                        "Try “Pride and Prejudice audiobook”, “night of the living dead”, “ubuntu” or an author's name.",
                )
            }
        }
    }
}

@Composable
private fun ResultsPanel(
    ui: SearchUi,
    visible: List<com.rithik.openseed.core.model.TorrentResult>,
    filters: SearchFilters,
    sort: SortOrder,
    category: Category?,
    onSort: (SortOrder) -> Unit,
    onFilters: () -> Unit,
    onResetFilters: () -> Unit,
    onOpen: (String) -> Unit,
    onSuggestion: (String) -> Unit,
    suggestions: List<Suggestion>,
) {
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    summary(ui, visible.size, category),
                    style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.weight(1f),
                )
                var sortOpen by remember { mutableStateOf(false) }
                Box {
                    TextButton(onClick = { sortOpen = true }) {
                        Icon(Icons.AutoMirrored.Rounded.Sort, null, Modifier.size(18.dp)); Spacer(Modifier.width(4.dp)); Text(sort.label)
                    }
                    DropdownMenu(sortOpen, { sortOpen = false }) {
                        SortOrder.entries.forEach { o -> DropdownMenuItem(text = { Text(o.label) }, onClick = { onSort(o); sortOpen = false }) }
                    }
                }
                BadgedBox(badge = { if (filters.activeCount > 0) Badge { Text("${filters.activeCount}") } }) {
                    IconButton(onClick = onFilters) { Icon(Icons.Rounded.Tune, "Filters") }
                }
            }
        }
        val resp = ui.response
        if (resp?.usedFuzzy == true) item {
            Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = RoundedCornerShape(14.dp)) {
                Row(Modifier.padding(12.dp).fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.AutoFixHigh, null); Spacer(Modifier.width(10.dp))
                    Text("No exact match for “${resp.query}”. Showing close matches (typo-tolerant).", style = MaterialTheme.typography.bodySmall)
                }
            }
        }
        // Which providers answered (and which didn't).
        if (resp != null) item { ProviderRow(resp) }
        ui.error?.let { err -> item { EmptyState(Icons.Rounded.SearchOff, "Search failed", err) } }

        val catalog = resp?.catalog.orEmpty()
        val noTorrents = !ui.loading && ui.error == null && visible.isEmpty()
        if (noTorrents && hidden(resp, ui)) {
            item {
                EmptyState(Icons.Rounded.SearchOff, "All results are filtered out", "Relax or reset your filters.") {
                    TextButton(onClick = onResetFilters) { Text("Reset filters") }
                }
            }
        }

        // Torrents first when there are good ones; catalog first when there are none.
        if (catalog.isNotEmpty() && visible.size < 3) catalogSection(catalog, ui.searchedQuery, visible.isEmpty(), onSuggestion)
        items(visible, key = { it.id }) { r -> ResultCard(r, onClick = { onOpen(r.id) }) }
        if (catalog.isNotEmpty() && visible.size >= 3) catalogSection(catalog, ui.searchedQuery, false, onSuggestion)

        if (noTorrents && !hidden(resp, ui) && resp != null) {
            item {
                val searched = resp.outcomes.size + (if (resp.catalogOutcome != null) 1 else 0)
                EmptyState(
                    Icons.Rounded.SearchOff,
                    if (catalog.isEmpty()) "Nothing found in $searched sources" else "No free torrent for this",
                    if (catalog.isEmpty()) "Every source was searched. Try another spelling, or one of the related searches below."
                    else "These titles aren't free to distribute, so no source offers a legal torrent. Use the links above to read, borrow or buy them.",
                )
            }
        }
        if (noTorrents && !hidden(resp, ui) && resp != null && ui.searchedQuery.isNotBlank()) {
            item { LegalFinders(ui.searchedQuery) }
        }
        val related = buildList {
            catalog.flatMap { it.authors }.distinct().filter { !it.equals(ui.searchedQuery, true) }.take(3).forEach { add(it) }
            suggestions.filter { it.kind != Suggestion.Kind.HISTORY && !it.text.equals(ui.searchedQuery, true) }.take(4).forEach { add(it.text) }
        }.distinctBy { it.lowercase() }
        if (resp != null && !ui.loading && related.isNotEmpty() && (visible.size < 5 || noTorrents)) {
            item {
                Text(if (noTorrents) "Did you mean / related" else "Related searches", style = MaterialTheme.typography.titleSmall, modifier = Modifier.padding(top = 6.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 6.dp)) {
                    items(related) { t -> FilterChip(selected = false, onClick = { onSuggestion(t) }, label = { Text(t) }) }
                }
            }
        }
    }
}

private fun hidden(resp: SearchResponse?, ui: SearchUi) = (resp?.results?.size ?: ui.browse?.size ?: 0) > 0

private fun summary(ui: SearchUi, shown: Int, category: Category?): String {
    val resp = ui.response
    return when {
        ui.loading -> "Searching all sources…"
        resp != null -> buildString {
            append("$shown result${if (shown == 1) "" else "s"}")
            val ok = resp.outcomes.count { it.error == null }
            append(" · $ok source${if (ok == 1) "" else "s"}")
            if (resp.duplicatesMerged > 0) append(" · ${resp.duplicatesMerged} duplicates merged")
        }
        ui.browse != null -> "Popular in ${category?.label ?: "all"}"
        else -> ""
    }
}

// ------------------------------------------------------------------------ filters

private const val MB = 1024L * 1024L
private const val GB = 1024L * MB
private val sizeBuckets: List<Pair<String, Pair<Long?, Long?>>> = listOf(
    Pair("< 100 MB", Pair(null, 100 * MB)),
    Pair("100 MB – 1 GB", Pair(100 * MB, GB)),
    Pair("1 – 4 GB", Pair(GB, 4 * GB)),
    Pair("> 4 GB", Pair(4 * GB, null)),
)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
private fun FilterSheet(facets: Facets, f: SearchFilters, onChange: (SearchFilters) -> Unit, onDismiss: () -> Unit) {
    ModalBottomSheet(onDismissRequest = onDismiss, sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)) {
        LazyColumn(contentPadding = PaddingValues(start = 20.dp, end = 20.dp, bottom = 40.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Filters", style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
                    TextButton(onClick = { onChange(SearchFilters()) }) { Text("Reset") }
                }
            }
            fun <T> toggle(set: Set<T>, v: T) = if (v in set) set - v else set + v
            if (facets.languages.isNotEmpty()) item { ChipGroup("Language", facets.languages, f.languages) { onChange(f.copy(languages = toggle(f.languages, it))) } }
            if (facets.formats.isNotEmpty()) item { ChipGroup("File format", facets.formats, f.formats) { onChange(f.copy(formats = toggle(f.formats, it))) } }
            if (facets.resolutions.isNotEmpty()) item { ChipGroup("Resolution / video quality", facets.resolutions, f.resolutions) { onChange(f.copy(resolutions = toggle(f.resolutions, it))) } }
            if (facets.audioQualities.isNotEmpty()) item { ChipGroup("Audio quality", facets.audioQualities, f.audioQualities) { onChange(f.copy(audioQualities = toggle(f.audioQualities, it))) } }
            item {
                Text("File size", style = MaterialTheme.typography.titleSmall, modifier = Modifier.padding(top = 10.dp, bottom = 4.dp))
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    sizeBuckets.forEach { (label, range) ->
                        val sel = f.minSizeBytes == range.first && f.maxSizeBytes == range.second
                        FilterChip(sel, onClick = {
                            onChange(if (sel) f.copy(minSizeBytes = null, maxSizeBytes = null) else f.copy(minSizeBytes = range.first, maxSizeBytes = range.second))
                        }, label = { Text(label) })
                    }
                }
            }
            item {
                Text("Seeders", style = MaterialTheme.typography.titleSmall, modifier = Modifier.padding(top = 10.dp, bottom = 4.dp))
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(null to "Any", 1 to "1+", 5 to "5+", 20 to "20+").forEach { (v, label) ->
                        FilterChip(f.minSeeders == v, onClick = { onChange(f.copy(minSeeders = v)) }, label = { Text(label) })
                    }
                }
                Text("Web-seeded items (always available) count as seeded.", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            item {
                Text("Leechers", style = MaterialTheme.typography.titleSmall, modifier = Modifier.padding(top = 10.dp, bottom = 4.dp))
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(null to "Any", 10 to "≤ 10", 50 to "≤ 50").forEach { (v, label) ->
                        FilterChip(f.maxLeechers == v, onClick = { onChange(f.copy(maxLeechers = v)) }, label = { Text(label) })
                    }
                }
            }
            item {
                Text(
                    "Publication year" + (if (facets.minYear != null) " (${facets.minYear}–${facets.maxYear})" else ""),
                    style = MaterialTheme.typography.titleSmall, modifier = Modifier.padding(top = 10.dp, bottom = 4.dp),
                )
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    YearField("From", f.yearFrom, Modifier.weight(1f)) { onChange(f.copy(yearFrom = it)) }
                    YearField("To", f.yearTo, Modifier.weight(1f)) { onChange(f.copy(yearTo = it)) }
                }
            }
            if (facets.sources.size > 1) item {
                val ids = facets.sources.map { it.first }
                val names = facets.sources.toMap()
                ChipGroup("Source", ids, f.sources, label = { names[it] ?: it }) { onChange(f.copy(sources = toggle(f.sources, it))) }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ChipGroup(title: String, values: List<String>, selected: Set<String>, label: (String) -> String = { it }, onToggle: (String) -> Unit) {
    Text(title, style = MaterialTheme.typography.titleSmall, modifier = Modifier.padding(top = 10.dp, bottom = 4.dp))
    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        values.take(16).forEach { v -> FilterChip(v in selected, onClick = { onToggle(v) }, label = { Text(label(v)) }) }
    }
}

@Composable
private fun YearField(label: String, value: Int?, modifier: Modifier, onChange: (Int?) -> Unit) {
    var text by remember(value) { mutableStateOf(value?.toString().orEmpty()) }
    OutlinedTextField(
        value = text,
        onValueChange = { t ->
            text = t.filter(Char::isDigit).take(4)
            onChange(text.toIntOrNull()?.takeIf { text.length == 4 })
        },
        label = { Text(label) }, singleLine = true, modifier = modifier,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
    )
}
