package com.rithik.openseed.ui.downloads

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.ArrowDownward
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.FileOpen
import androidx.compose.material.icons.rounded.Link
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material.icons.rounded.WifiOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.rithik.openseed.Incoming
import com.rithik.openseed.OpenSeedApp
import com.rithik.openseed.download.DownloadItem
import com.rithik.openseed.engine.DownloadState
import com.rithik.openseed.ui.components.EmptyState
import com.rithik.openseed.ui.components.formatBytes
import com.rithik.openseed.ui.components.formatEta
import com.rithik.openseed.ui.components.formatSpeed

@Composable
fun DownloadsScreen(onAdd: (Incoming) -> Unit) {
    val ctx = LocalContext.current
    val controller = (ctx.applicationContext as OpenSeedApp).container.downloads
    val all by controller.items.collectAsStateWithLifecycle()
    val rates by controller.totalRates.collectAsStateWithLifecycle()
    val blocked by controller.networkBlocked.collectAsStateWithLifecycle()
    val items = all.filter { !it.entity.removed }
    val active = items.filter { !it.isComplete }.sortedBy { it.live?.queuePosition?.takeIf { q -> q >= 0 } ?: Int.MAX_VALUE }
    val done = items.filter { it.isComplete }

    var addMenu by remember { mutableStateOf(false) }
    var magnetDialog by remember { mutableStateOf(false) }
    var toRemove by remember { mutableStateOf<DownloadItem?>(null) }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            val bytes = runCatching { ctx.contentResolver.openInputStream(uri)?.use { it.readBytes() } }.getOrNull()
            if (bytes != null) onAdd(Incoming.TorrentBytes(bytes, uri.lastPathSegment))
        }
    }

    Scaffold(
        floatingActionButton = {
            Column(horizontalAlignment = Alignment.End) {
                DropdownMenu(addMenu, { addMenu = false }) {
                    DropdownMenuItem(text = { Text("Paste magnet link") }, leadingIcon = { Icon(Icons.Rounded.Link, null) }, onClick = { addMenu = false; magnetDialog = true })
                    DropdownMenuItem(text = { Text("Open .torrent file") }, leadingIcon = { Icon(Icons.Rounded.FileOpen, null) }, onClick = {
                        addMenu = false
                        picker.launch(arrayOf("application/x-bittorrent", "application/octet-stream", "*/*"))
                    })
                }
                ExtendedFloatingActionButton(onClick = { addMenu = true }, icon = { Icon(Icons.Rounded.Add, null) }, text = { Text("Add") })
            }
        },
    ) { pad ->
        LazyColumn(
            Modifier.fillMaxSize().padding(pad).statusBarsPadding(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            item {
                Text("Downloads", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                Text("↓ ${formatSpeed(rates.first)}   ↑ ${formatSpeed(rates.second)}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            if (blocked) item {
                Surface(color = MaterialTheme.colorScheme.tertiaryContainer, shape = RoundedCornerShape(14.dp)) {
                    Row(Modifier.padding(12.dp).fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.WifiOff, null); Spacer(Modifier.width(10.dp))
                        Text("Paused: waiting for Wi-Fi (change in Settings)", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
            if (items.isEmpty()) item {
                EmptyState(Icons.Rounded.Download, "No downloads yet", "Find something in Search, or add a magnet link / .torrent file with the Add button.")
            }
            if (active.isNotEmpty()) item { Text("Active & queued (${active.size})", style = MaterialTheme.typography.titleSmall) }
            items(active, key = { it.hash }) { d ->
                DownloadCard(
                    d,
                    onPause = { controller.pause(d.hash) }, onResume = { controller.resume(d.hash) },
                    onUp = { controller.moveUp(d.hash) }, onDown = { controller.moveDown(d.hash) },
                    onRecheck = { controller.recheck(d.hash) }, onRemove = { toRemove = d },
                    files = { controller.files(d) },
                )
            }
            if (done.isNotEmpty()) item { Text("Completed (${done.size}) — open them in Library", style = MaterialTheme.typography.titleSmall, modifier = Modifier.padding(top = 8.dp)) }
            items(done, key = { it.hash }) { d ->
                DownloadCard(
                    d, onPause = {}, onResume = { controller.resume(d.hash) }, onUp = {}, onDown = {},
                    onRecheck = { controller.recheck(d.hash) }, onRemove = { toRemove = d }, files = { controller.files(d) },
                )
            }
        }
    }

    if (magnetDialog) {
        var text by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { magnetDialog = false },
            title = { Text("Add magnet link") },
            text = { OutlinedTextField(text, { text = it }, placeholder = { Text("magnet:?xt=urn:btih:…") }, minLines = 3, modifier = Modifier.fillMaxWidth()) },
            confirmButton = { TextButton(enabled = text.isNotBlank(), onClick = { magnetDialog = false; onAdd(Incoming.Magnet(text.trim())) }) { Text("Continue") } },
            dismissButton = { TextButton(onClick = { magnetDialog = false }) { Text("Cancel") } },
        )
    }

    toRemove?.let { d ->
        var deleteFiles by remember(d) { mutableStateOf(false) }
        AlertDialog(
            onDismissRequest = { toRemove = null },
            title = { Text("Remove download?") },
            text = {
                Column {
                    Text(d.name, maxLines = 3, overflow = TextOverflow.Ellipsis)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(deleteFiles, { deleteFiles = it })
                        Text("Also delete downloaded files")
                    }
                }
            },
            confirmButton = { TextButton(onClick = { controller.remove(d, deleteFiles); toRemove = null }) { Text("Remove") } },
            dismissButton = { TextButton(onClick = { toRemove = null }) { Text("Cancel") } },
        )
    }
}

private fun stateLabel(s: DownloadState) = when (s) {
    DownloadState.QUEUED -> "Queued"
    DownloadState.CHECKING -> "Checking files"
    DownloadState.METADATA -> "Getting file list"
    DownloadState.DOWNLOADING -> "Downloading"
    DownloadState.SEEDING -> "Seeding"
    DownloadState.FINISHED -> "Completed"
    DownloadState.PAUSED -> "Paused"
    DownloadState.ERROR -> "Error"
}

@Composable
private fun DownloadCard(
    d: DownloadItem,
    onPause: () -> Unit,
    onResume: () -> Unit,
    onUp: () -> Unit,
    onDown: () -> Unit,
    onRecheck: () -> Unit,
    onRemove: () -> Unit,
    files: () -> List<com.rithik.openseed.engine.FileSnapshot>,
) {
    val live = d.live
    var expanded by remember { mutableStateOf(false) }
    var menu by remember { mutableStateOf(false) }
    val cs = MaterialTheme.colorScheme
    Surface(
        onClick = { expanded = !expanded }, shape = RoundedCornerShape(20.dp), color = cs.surfaceContainerLow,
        modifier = Modifier.fillMaxWidth().animateContentSize(),
    ) {
        Column(Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(d.name, style = MaterialTheme.typography.titleSmall, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    val sub = buildList {
                        add(stateLabel(d.state))
                        if (live != null) {
                            if (live.totalWanted > 0) add("${formatBytes(live.totalWantedDone)} / ${formatBytes(live.totalWanted)}")
                            if (d.state == DownloadState.DOWNLOADING) add("${live.peers} peers")
                        } else if (d.entity.totalBytes > 0) {
                            add(formatBytes(d.entity.totalBytes))
                        }
                        d.entity.sourceName?.let { add(it) }
                    }.joinToString(" · ")
                    Text(sub, style = MaterialTheme.typography.labelMedium, color = if (d.state == DownloadState.ERROR) cs.error else cs.onSurfaceVariant)
                }
                val running = d.state in setOf(DownloadState.DOWNLOADING, DownloadState.METADATA, DownloadState.CHECKING, DownloadState.QUEUED, DownloadState.SEEDING)
                if (!d.isComplete || d.state == DownloadState.SEEDING) {
                    FilledTonalIconButton(onClick = if (running) onPause else onResume) {
                        Icon(if (running) Icons.Rounded.Pause else Icons.Rounded.PlayArrow, if (running) "Pause" else "Resume")
                    }
                }
                IconButton(onClick = { menu = true }) { Icon(Icons.Rounded.MoreVert, "More") }
                DropdownMenu(menu, { menu = false }) {
                    if (!d.isComplete) {
                        DropdownMenuItem(text = { Text("Move up in queue") }, leadingIcon = { Icon(Icons.Rounded.ArrowUpward, null) }, onClick = { menu = false; onUp() })
                        DropdownMenuItem(text = { Text("Move down in queue") }, leadingIcon = { Icon(Icons.Rounded.ArrowDownward, null) }, onClick = { menu = false; onDown() })
                    }
                    DropdownMenuItem(text = { Text("Verify files") }, leadingIcon = { Icon(Icons.Rounded.Refresh, null) }, onClick = { menu = false; onRecheck() })
                    DropdownMenuItem(text = { Text("Remove") }, leadingIcon = { Icon(Icons.Rounded.Delete, null) }, onClick = { menu = false; onRemove() })
                }
            }
            if (!d.isComplete) {
                Spacer(Modifier.height(8.dp))
                val p = live?.progress ?: 0f
                LinearProgressIndicator(progress = { p }, modifier = Modifier.fillMaxWidth().height(6.dp))
                Spacer(Modifier.height(6.dp))
                Row {
                    Text("${(p * 100).toInt()}%", style = MaterialTheme.typography.labelMedium, modifier = Modifier.weight(1f))
                    if (live != null && d.state == DownloadState.DOWNLOADING) {
                        Text("↓ ${formatSpeed(live.downloadRate.toLong())}  ↑ ${formatSpeed(live.uploadRate.toLong())}  ·  ${formatEta(live.etaSeconds)} left", style = MaterialTheme.typography.labelMedium)
                    }
                }
            }
            live?.error?.let { Text(it, style = MaterialTheme.typography.labelSmall, color = cs.error) }
            d.entity.safetyNote?.let { note ->
                Row(Modifier.padding(top = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.Warning, null, Modifier.size(16.dp), tint = if (d.entity.safetyLevel == "DANGER") cs.error else cs.tertiary)
                    Spacer(Modifier.width(6.dp))
                    Text(note, style = MaterialTheme.typography.labelSmall)
                }
            }
            if (expanded) {
                val list = remember(d.hash, live?.totalWantedDone) { files() }
                Spacer(Modifier.height(8.dp))
                Text("Saved to ${d.entity.savePath}", style = MaterialTheme.typography.labelSmall, color = cs.onSurfaceVariant)
                list.take(30).forEach { f ->
                    Row(Modifier.padding(top = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(f.path, style = MaterialTheme.typography.bodySmall, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f),
                            color = if (f.selected) cs.onSurface else cs.onSurfaceVariant.copy(alpha = 0.5f))
                        Text(
                            if (f.size > 0) "${(f.downloaded * 100 / f.size)}%" else "",
                            style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(start = 8.dp),
                        )
                    }
                }
                if (list.size > 30) Text("…${list.size - 30} more files", style = MaterialTheme.typography.labelSmall)
            }
        }
    }
}
