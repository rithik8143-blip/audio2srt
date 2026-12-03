package com.rithik.openseed.ui.home

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.automirrored.rounded.TrendingUp
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import com.rithik.openseed.AppContainer
import com.rithik.openseed.core.model.Category
import com.rithik.openseed.core.model.TorrentResult
import com.rithik.openseed.ui.components.MiniCard
import com.rithik.openseed.ui.components.SectionTitle
import com.rithik.openseed.ui.components.appViewModel
import com.rithik.openseed.ui.components.categoryIcon
import com.rithik.openseed.ui.theme.categoryColors
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class HomeRow(val title: String, val category: Category?, val items: List<TorrentResult>?)

class HomeViewModel(private val c: AppContainer) : ViewModel() {
    private val featured = listOf(Category.AUDIOBOOKS, Category.MOVIES, Category.BOOKS, Category.DOCUMENTARIES, Category.MUSIC, Category.SOFTWARE)
    private val _rows = MutableStateFlow(
        listOf(HomeRow("Popular right now", null, null)) + featured.map { HomeRow(it.label, it, null) },
    )
    val rows = _rows.asStateFlow()
    val recent = c.search.recentSearches.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())
    val popular = c.search.topSearches.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    init { load() }

    private fun load() {
        viewModelScope.launch {
            val trending = async { runCatching { c.search.trending() }.getOrDefault(emptyList()) }
            val cats = featured.map { cat -> cat to async { runCatching { c.search.browse(cat) }.getOrDefault(emptyList()) } }
            setRow(null, trending.await())
            cats.forEach { (cat, d) -> setRow(cat, d.await()) }
        }
    }

    private fun setRow(cat: Category?, items: List<TorrentResult>) {
        _rows.update { rows -> rows.map { if (it.category == cat) it.copy(items = items) else it } }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HomeScreen(onSearch: (String?, String?) -> Unit, onOpen: (String) -> Unit) {
    val vm: HomeViewModel = appViewModel { HomeViewModel(it) }
    val rows by vm.rows.collectAsStateWithLifecycle()
    val recent by vm.recent.collectAsStateWithLifecycle()
    val popular by vm.popular.collectAsStateWithLifecycle()

    LazyColumn(contentPadding = PaddingValues(bottom = 24.dp), modifier = Modifier.statusBarsPadding()) {
        item {
            Column(Modifier.padding(horizontal = 20.dp)) {
                Spacer(Modifier.height(20.dp))
                Text("OpenSeed", style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold)
                Text(
                    "Free & legal books, audiobooks, films, music and software",
                    style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(Modifier.height(18.dp))
                Surface(
                    onClick = { onSearch(null, null) },
                    shape = RoundedCornerShape(28.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    modifier = Modifier.fillMaxWidth().height(60.dp),
                ) {
                    Row(Modifier.padding(horizontal = 20.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Search, null, tint = MaterialTheme.colorScheme.primary)
                        Spacer(Modifier.width(14.dp))
                        Text("Search titles, authors, narrators…", color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodyLarge)
                    }
                }
                if (recent.isNotEmpty() || popular.isNotEmpty()) {
                    Spacer(Modifier.height(12.dp))
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        recent.take(5).forEach { q ->
                            AssistChip(onClick = { onSearch(q, null) }, label = { Text(q) }, leadingIcon = { Icon(Icons.Rounded.History, null, Modifier.size(16.dp)) })
                        }
                        popular.filter { it !in recent.take(5) }.take(4).forEach { q ->
                            AssistChip(onClick = { onSearch(q, null) }, label = { Text(q) }, leadingIcon = { Icon(Icons.AutoMirrored.Rounded.TrendingUp, null, Modifier.size(16.dp)) })
                        }
                    }
                }
                SectionTitle("Browse")
                CategoryGrid { onSearch(null, it.name) }
            }
        }
        items(rows, key = { it.title }) { row ->
            val list = row.items
            if (list != null && list.isEmpty()) return@items
            Column {
                SectionTitle(row.title, Modifier.padding(horizontal = 20.dp))
                if (list == null) {
                    LinearProgressIndicator(Modifier.padding(horizontal = 20.dp).fillMaxWidth())
                } else {
                    AnimatedVisibility(true, enter = fadeIn()) {
                        LazyRow(contentPadding = PaddingValues(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(list, key = { it.id }) { r -> MiniCard(r) { onOpen(r.id) } }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CategoryGrid(onClick: (Category) -> Unit) {
    val cats = Category.entries.filter { it != Category.OTHER }
    Column(verticalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
        cats.chunked(2).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                row.forEach { cat -> CategoryTile(cat, Modifier.weight(1f)) { onClick(cat) } }
                if (row.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun CategoryTile(cat: Category, modifier: Modifier, onClick: () -> Unit) {
    val (c1, c2) = categoryColors(cat)
    Surface(onClick = onClick, shape = RoundedCornerShape(20.dp), color = Color.Transparent, modifier = modifier.height(72.dp)) {
        Box(Modifier.fillMaxSize().background(Brush.linearGradient(listOf(c1, c2)))) {
            Row(Modifier.fillMaxSize().padding(horizontal = 14.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(categoryIcon(cat), null, tint = Color.White, modifier = Modifier.size(22.dp))
                Spacer(Modifier.width(8.dp))
                Text(cat.label, color = Color.White, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold, maxLines = 2, lineHeight = 15.sp)
            }
        }
    }
}
