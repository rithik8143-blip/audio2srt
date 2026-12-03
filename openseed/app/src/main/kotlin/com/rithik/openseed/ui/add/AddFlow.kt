package com.rithik.openseed.ui.add

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Dangerous
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.testTagsAsResourceId
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import com.rithik.openseed.AppContainer
import com.rithik.openseed.Incoming
import com.rithik.openseed.core.model.TorrentResult
import com.rithik.openseed.core.torrent.SafetyIssue
import com.rithik.openseed.core.torrent.SmartSelect
import com.rithik.openseed.download.PreparedAdd
import com.rithik.openseed.ui.components.formatBytes
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

sealed interface AddState {
    data object Idle : AddState
    data class Loading(val what: String) : AddState
    data class Ready(val prepared: PreparedAdd) : AddState
    data class Failed(val message: String) : AddState
}

/** Shared "download this" flow: fetch .torrent / validate magnet -> review files & safety -> start. */
class AddViewModel(private val c: AppContainer) : ViewModel() {
    private val _state = MutableStateFlow<AddState>(AddState.Idle)
    val state = _state.asStateFlow()
    val events = MutableSharedFlow<String>(extraBufferCapacity = 4)
    val started = MutableSharedFlow<String>(extraBufferCapacity = 4)

    fun prepareResult(r: TorrentResult) {
        _state.value = AddState.Loading("Fetching torrent for “${r.title}”…")
        viewModelScope.launch {
            _state.value = runCatching { AddState.Ready(c.downloads.prepare(r)) }
                .getOrElse { AddState.Failed(it.message ?: "Could not fetch the torrent") }
        }
    }

    fun prepareIncoming(i: Incoming) {
        _state.value = AddState.Loading("Reading torrent…")
        viewModelScope.launch {
            _state.value = runCatching {
                withContext(Dispatchers.Default) {
                    when (i) {
                        is Incoming.Magnet -> c.downloads.prepareMagnet(i.uri)
                        is Incoming.TorrentBytes -> c.downloads.prepareBytes(i.bytes, null)
                    }
                }
            }.fold({ AddState.Ready(it) }, { AddState.Failed(it.message ?: "Not a valid torrent or magnet link") })
        }
    }

    fun confirm(p: PreparedAdd, selected: Set<Int>?) {
        _state.value = AddState.Loading("Starting download…")
        viewModelScope.launch {
            runCatching { c.downloads.start(p, selected) }
                .onSuccess { _state.value = AddState.Idle; events.tryEmit("Downloading “${p.name}”"); started.tryEmit(it) }
                .onFailure { _state.value = AddState.Failed(it.message ?: "Could not start the download") }
        }
    }

    fun dismiss() { _state.value = AddState.Idle }
}

@Composable
fun AddFlowHost(vm: AddViewModel, snackbar: SnackbarHostState, onStarted: () -> Unit) {
    val state by vm.state.collectAsStateWithLifecycle()
    LaunchedEffect(vm) { vm.events.collect { snackbar.showSnackbar(it) } }
    LaunchedEffect(vm) { vm.started.collect { onStarted() } }

    when (val s = state) {
        AddState.Idle -> Unit
        is AddState.Loading -> AlertDialog(
            onDismissRequest = vm::dismiss,
            confirmButton = { TextButton(onClick = vm::dismiss) { Text("Cancel") } },
            text = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    CircularProgressIndicator(Modifier.size(28.dp))
                    Spacer(Modifier.width(16.dp))
                    Text(s.what)
                }
            },
        )
        is AddState.Failed -> AlertDialog(
            onDismissRequest = vm::dismiss,
            confirmButton = { TextButton(onClick = vm::dismiss) { Text("OK") } },
            title = { Text("Can't add this torrent") },
            text = { Text(s.message) },
        )
        is AddState.Ready -> ReviewDialog(s.prepared, onCancel = vm::dismiss, onStart = { sel -> vm.confirm(s.prepared, sel) })
    }
}

@OptIn(androidx.compose.ui.ExperimentalComposeUiApi::class)
@Composable
private fun ReviewDialog(p: PreparedAdd, onCancel: () -> Unit, onStart: (Set<Int>?) -> Unit) {
    // Files flagged DANGER start unchecked; everything else is selected.
    val dangerPaths = remember(p) { p.safety.issues.filter { it.level == SafetyIssue.Level.DANGER }.mapNotNull { it.path }.toSet() }
    // Default: one sensible format (e.g. the MP3s of an audiobook, not every derivative + archive.org metadata).
    val smart = remember(p) { SmartSelect.defaultSelection(p.files, p.category) ?: p.files.indices.toSet() }
    var selected by remember(p) { mutableStateOf(smart.filter { p.files[it].path !in dangerPaths }.toSet()) }
    var acknowledged by remember(p) { mutableStateOf(!p.safety.isDangerous) }
    val selectedSize = p.files.filterIndexed { i, _ -> i in selected }.sumOf { it.size }

    AlertDialog(
        onDismissRequest = onCancel,
        title = { Text(p.name, maxLines = 3, overflow = TextOverflow.Ellipsis) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    if (p.files.isEmpty()) "Size: ${formatBytes(p.totalSize)}"
                    else "${selected.size} of ${p.files.size} files · ${formatBytes(selectedSize)}",
                    style = MaterialTheme.typography.labelLarge,
                )
                if (p.alreadyAdded) Notice(SafetyIssue.Level.INFO, "This torrent is already in your downloads.")
                p.warnings.forEach { Notice(SafetyIssue.Level.WARNING, it) }
                p.safety.issues.distinctBy { it.message }.take(4).forEach { Notice(it.level, it.message + (it.path?.let { path -> "\n$path" } ?: "")) }
                if (p.safety.isDangerous) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(acknowledged, { acknowledged = it })
                        Text("I understand the risk", style = MaterialTheme.typography.bodyMedium)
                    }
                }
                if (p.files.size > 1) {
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        if (smart.size < p.files.size) TextButton(onClick = { selected = smart.filter { p.files[it].path !in dangerPaths }.toSet() }) { Text("Recommended") }
                        TextButton(onClick = { selected = p.files.indices.toSet() }) { Text("All") }
                        TextButton(onClick = { selected = emptySet() }) { Text("None") }
                    }
                    LazyColumn(Modifier.heightIn(max = 260.dp)) {
                        itemsIndexed(p.files) { i, f ->
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Checkbox(i in selected, { on -> selected = if (on) selected + i else selected - i })
                                Column(Modifier.weight(1f)) {
                                    Text(f.path, style = MaterialTheme.typography.bodySmall, maxLines = 2, overflow = TextOverflow.Ellipsis,
                                        color = if (f.path in dangerPaths) MaterialTheme.colorScheme.error else Color.Unspecified)
                                    Text(formatBytes(f.size), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                enabled = acknowledged && (p.files.isEmpty() || selected.isNotEmpty()),
                modifier = Modifier.semantics { testTagsAsResourceId = true }.testTag("confirm-download"),
                onClick = { onStart(if (p.files.isEmpty() || selected.size == p.files.size) null else selected) },
            ) { Text("Download") }
        },
        dismissButton = { TextButton(onClick = onCancel) { Text("Cancel") } },
    )
}

@Composable
fun Notice(level: SafetyIssue.Level, text: String) {
    val cs = MaterialTheme.colorScheme
    val (bg, fg, icon) = when (level) {
        SafetyIssue.Level.DANGER -> Triple(cs.errorContainer, cs.onErrorContainer, Icons.Rounded.Dangerous)
        SafetyIssue.Level.WARNING -> Triple(cs.tertiaryContainer, cs.onTertiaryContainer, Icons.Rounded.Warning)
        SafetyIssue.Level.INFO -> Triple(cs.surfaceContainerHigh, cs.onSurfaceVariant, Icons.Rounded.Info)
    }
    Surface(color = bg, contentColor = fg, shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(10.dp), verticalAlignment = Alignment.Top) {
            Icon(icon, null, Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
            Text(text, style = MaterialTheme.typography.bodySmall)
        }
    }
}
