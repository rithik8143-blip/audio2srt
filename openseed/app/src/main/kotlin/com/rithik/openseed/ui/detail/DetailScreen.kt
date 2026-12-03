package com.rithik.openseed.ui.detail

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.InsertDriveFile
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Gavel
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.text.HtmlCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import com.rithik.openseed.AppContainer
import com.rithik.openseed.core.model.RecommendationSection
import com.rithik.openseed.core.model.TorrentResult
import com.rithik.openseed.core.torrent.FileSafety
import com.rithik.openseed.core.torrent.MagnetLink
import com.rithik.openseed.ui.add.Notice
import com.rithik.openseed.ui.components.AvailabilityPill
import com.rithik.openseed.ui.components.EmptyState
import com.rithik.openseed.ui.components.MiniCard
import com.rithik.openseed.ui.components.Pill
import com.rithik.openseed.ui.components.SectionTitle
import com.rithik.openseed.ui.components.Thumb
import com.rithik.openseed.ui.components.appViewModel
import com.rithik.openseed.ui.components.categoryIcon
import com.rithik.openseed.ui.components.formatBytes
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetailViewModel(private val c: AppContainer, id: String) : ViewModel() {
    private val _item = MutableStateFlow(c.search.get(id))
    val item = _item.asStateFlow()
    private val _loadingDetails = MutableStateFlow(true)
    val loadingDetails = _loadingDetails.asStateFlow()
    private val _recs = MutableStateFlow<List<RecommendationSection>?>(null)
    val recs = _recs.asStateFlow()

    init {
        val start = _item.value
        if (start == null) _loadingDetails.value = false else {
            viewModelScope.launch {
                runCatching { c.search.details(start) }.onSuccess { _item.value = it }
                _loadingDetails.value = false
            }
            viewModelScope.launch {
                _recs.value = runCatching { c.search.recommendations(start) }.getOrDefault(emptyList())
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun DetailScreen(id: String, onBack: () -> Unit, onOpen: (String) -> Unit, onSearch: (String) -> Unit, onDownload: (TorrentResult) -> Unit) {
    val vm: DetailViewModel = appViewModel(key = "detail:$id") { DetailViewModel(it, id) }
    val current by vm.item.collectAsStateWithLifecycle()
    val loading by vm.loadingDetails.collectAsStateWithLifecycle()
    val recs by vm.recs.collectAsStateWithLifecycle()
    val ctx = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(current?.sourceName.orEmpty(), style = MaterialTheme.typography.titleSmall) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Rounded.ArrowBack, "Back") } },
                actions = {
                    current?.let { r ->
                        r.detailsUrl?.let { url -> IconButton(onClick = { openUrl(ctx, url) }) { Icon(Icons.AutoMirrored.Rounded.OpenInNew, "Open source page") } }
                        shareLink(r)?.let { link ->
                            IconButton(onClick = {
                                ctx.startActivity(Intent.createChooser(Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, "${r.title}\n$link"), "Share"))
                            }) { Icon(Icons.Rounded.Share, "Share") }
                        }
                    }
                },
            )
        },
        bottomBar = {
            current?.let { r ->
                Surface(tonalElevation = 3.dp) {
                    Row(Modifier.fillMaxWidth().navigationBarsPadding().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(formatBytes(r.sizeBytes), style = MaterialTheme.typography.titleMedium)
                            Text(r.formats.take(3).joinToString(" · ").ifBlank { r.category.label }, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Button(
                            onClick = { onDownload(r) },
                            enabled = r.torrentUrl != null || r.magnet != null,
                            modifier = Modifier.height(52.dp).testTag("detail-download"),
                        ) {
                            Icon(Icons.Rounded.Download, null); Spacer(Modifier.width(8.dp)); Text("Download")
                        }
                    }
                }
            }
        },
    ) { pad ->
        val r = current
        if (r == null) {
            EmptyState(Icons.AutoMirrored.Rounded.InsertDriveFile, "Result expired", "Search again to open this item.", Modifier.padding(pad)) {
                TextButton(onClick = onBack) { Text("Go back") }
            }
            return@Scaffold
        }
        LazyColumn(Modifier.fillMaxSize().padding(pad), contentPadding = PaddingValues(bottom = 24.dp)) {
            item {
                Row(Modifier.padding(horizontal = 20.dp)) {
                    Thumb(r, 120.dp)
                    Spacer(Modifier.width(16.dp))
                    Column(Modifier.weight(1f)) {
                        Text(r.title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.SemiBold, maxLines = 4, overflow = TextOverflow.Ellipsis)
                        r.creator?.let { Text(it, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.primary) }
                        r.narrator?.let { Text("Read by $it", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant) }
                        Spacer(Modifier.height(8.dp))
                        AvailabilityPill(r)
                    }
                }
                if (loading) LinearProgressIndicator(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 12.dp))
                else Spacer(Modifier.height(12.dp))
                FlowRow(Modifier.padding(horizontal = 20.dp), horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Pill(r.category.label, icon = categoryIcon(r.category))
                    r.year?.let { Pill(it.toString()) }
                    r.language?.let { Pill(it) }
                    r.resolution?.let { Pill(it) }
                    r.audioQuality?.let { Pill(it) }
                    r.formats.forEach { Pill(it) }
                    if (r.files.isNotEmpty()) Pill("${r.files.size} files")
                }
            }

            // Safety review of the file list (before anything is downloaded)
            if (r.files.isNotEmpty()) {
                val report = FileSafety.check(r.files, r.category)
                if (report.issues.isNotEmpty()) item {
                    Column(Modifier.padding(horizontal = 20.dp, vertical = 8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        report.issues.distinctBy { it.message }.take(3).forEach { Notice(it.level, it.message) }
                    }
                }
            }

            item {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerLow, shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp).fillMaxWidth(),
                ) {
                    Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.Gavel, null, Modifier.size(18.dp)); Spacer(Modifier.width(8.dp))
                            Text("Source & license", style = MaterialTheme.typography.titleSmall)
                        }
                        Text("From ${(listOf(r.sourceName) + r.alsoFoundIn).joinToString(", ")}", style = MaterialTheme.typography.bodyMedium)
                        r.license?.let { Text("License: $it", style = MaterialTheme.typography.bodySmall) }
                        Text(r.availability.label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        r.infoHash?.let { Text("Info-hash: $it", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant) }
                    }
                }
            }

            r.description?.takeIf { it.isNotBlank() }?.let { desc ->
                item {
                    var expanded by remember { mutableStateOf(false) }
                    val text = remember(desc) { HtmlCompat.fromHtml(desc, HtmlCompat.FROM_HTML_MODE_COMPACT).toString().trim() }
                    Column(Modifier.padding(horizontal = 20.dp)) {
                        Text("About", style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(4.dp))
                        Text(text, style = MaterialTheme.typography.bodyMedium, maxLines = if (expanded) Int.MAX_VALUE else 6, overflow = TextOverflow.Ellipsis)
                        if (text.length > 300) TextButton(onClick = { expanded = !expanded }) { Text(if (expanded) "Show less" else "Read more") }
                    }
                }
            }

            item {
                FlowRow(Modifier.padding(horizontal = 20.dp, vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    r.creator?.split(',')?.firstOrNull()?.trim()?.takeIf { it.isNotBlank() }?.let { who ->
                        AssistChip(onClick = { onSearch("creator:\"$who\"") }, label = { Text("More by $who", maxLines = 1) }, leadingIcon = { Icon(Icons.Rounded.Person, null, Modifier.size(16.dp)) })
                    }
                    r.subjects.take(6).forEach { s -> AssistChip(onClick = { onSearch(s) }, label = { Text(s, maxLines = 1) }) }
                    (r.magnet ?: r.infoHash?.let { MagnetLink.build(it, r.title, r.trackers) })?.let { m ->
                        AssistChip(onClick = { copy(ctx, m) }, label = { Text("Copy magnet") }, leadingIcon = { Icon(Icons.Rounded.ContentCopy, null, Modifier.size(16.dp)) })
                    }
                }
            }

            if (r.files.isNotEmpty()) {
                item { SectionTitle("Files (${r.files.size})", Modifier.padding(horizontal = 20.dp)) }
                items(r.files.take(40)) { f ->
                    Row(Modifier.padding(horizontal = 20.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.AutoMirrored.Rounded.InsertDriveFile, null, Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(Modifier.width(10.dp))
                        Text(f.path, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f), maxLines = 2, overflow = TextOverflow.Ellipsis)
                        Text(formatBytes(f.size), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                if (r.files.size > 40) item { Text("…and ${r.files.size - 40} more", Modifier.padding(horizontal = 20.dp), style = MaterialTheme.typography.labelSmall) }
            }

            if (r.editions.isNotEmpty()) {
                item {
                    SectionTitle("Other editions (${r.editions.size})", Modifier.padding(horizontal = 20.dp))
                    LazyRow(contentPadding = PaddingValues(horizontal = 16.dp)) { items(r.editions, key = { it.id }) { e -> MiniCard(e) { onOpen(e.id) } } }
                }
            }
            val sections = recs
            if (sections == null) {
                item {
                    SectionTitle("Finding related titles…", Modifier.padding(horizontal = 20.dp))
                    LinearProgressIndicator(Modifier.padding(horizontal = 20.dp).fillMaxWidth())
                }
            } else {
                sections.forEach { sec ->
                    item(key = sec.title) {
                        SectionTitle(sec.title, Modifier.padding(horizontal = 20.dp))
                        LazyRow(contentPadding = PaddingValues(horizontal = 16.dp)) { items(sec.items, key = { it.id }) { e -> MiniCard(e) { onOpen(e.id) } } }
                    }
                }
            }
            item {
                OutlinedButton(onClick = { onSearch(r.title) }, modifier = Modifier.padding(20.dp).fillMaxWidth()) { Text("Search all sources for “${r.title.take(40)}”") }
            }
        }
    }
}

private fun shareLink(r: TorrentResult): String? = r.detailsUrl ?: r.magnet ?: r.torrentUrl

private fun openUrl(ctx: Context, url: String) {
    runCatching { ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))) }
}

private fun copy(ctx: Context, text: String) {
    (ctx.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager).setPrimaryClip(ClipData.newPlainText("magnet", text))
    Toast.makeText(ctx, "Magnet link copied", Toast.LENGTH_SHORT).show()
}
