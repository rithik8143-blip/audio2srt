package com.rithik.cutwise.ui

import android.net.Uri
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import androidx.navigation.NavHostController
import com.rithik.cutwise.engine.Clip
import com.rithik.cutwise.engine.EditDecision
import com.rithik.cutwise.engine.Edl
import com.rithik.cutwise.engine.Reason
import com.rithik.cutwise.engine.RetakeGroup
import com.rithik.cutwise.engine.Utterance
import kotlinx.coroutines.delay

private enum class PreviewMode { ORIGINAL, EDITED }

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ReviewScreen(nav: NavHostController, vm: ReviewViewModel = viewModel()) {
    val s by vm.state.collectAsStateWithLifecycle()
    val project = s.project
    if (s.loading) { Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = CW.accent) }; return }
    if (project == null || s.analysis == null) {
        Column(Modifier.fillMaxSize().padding(20.dp)) {
            IconButton(onClick = { nav.popBackStack() }) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") }
            ErrorCard(s.error ?: "Nothing to review yet.")
        }
        return
    }
    val analysis = s.analysis!!
    val ctx = LocalContext.current
    val sourceUri = remember(project.sourceUri) { Uri.parse(project.sourceUri) }

    // ---------------- player ----------------
    val player = remember { ExoPlayer.Builder(ctx).build() }
    DisposableEffect(Unit) { onDispose { player.release() } }
    var mode by remember { mutableStateOf(PreviewMode.EDITED) }
    var playhead by remember { mutableLongStateOf(0L) }
    var isPlaying by remember { mutableStateOf(false) }
    var stopAt by remember { mutableStateOf<Long?>(null) }
    val clips = remember(s.edl) { Edl.keptClips(s.edl) }
    // Callbacks captured by long-lived effects/gestures must always see the latest clip list.
    val currentClips by rememberUpdatedState(clips)
    DisposableEffect(player) {
        val l = object : Player.Listener { override fun onIsPlayingChanged(p: Boolean) { isPlaying = p } }
        player.addListener(l); onDispose { player.removeListener(l) }
    }
    fun sourcePos(): Long = if (mode == PreviewMode.ORIGINAL) player.currentPosition
        else currentClips.getOrNull(player.currentMediaItemIndex)?.let { it.startMs + player.currentPosition } ?: playhead
    fun seek(ms: Long) {
        if (mode == PreviewMode.ORIGINAL) player.seekTo(ms) else {
            val cl = currentClips
            val i = cl.indexOfFirst { ms < it.endMs }.let { if (it < 0) cl.size - 1 else it }
            if (i >= 0) player.seekTo(i, (ms - cl[i].startMs).coerceAtLeast(0))
        }
        playhead = ms
    }
    LaunchedEffect(mode, clips) {
        val at = playhead; val play = player.playWhenReady
        if (mode == PreviewMode.ORIGINAL) player.setMediaItem(MediaItem.fromUri(sourceUri), at)
        else if (clips.isNotEmpty()) {
            val items = clips.map { c -> clippedItem(sourceUri, c) }
            val i = clips.indexOfFirst { at < it.endMs }.let { if (it < 0) 0 else it }
            player.setMediaItems(items, i, (at - clips[i].startMs).coerceAtLeast(0))
        } else player.clearMediaItems()
        player.prepare(); player.playWhenReady = play
    }
    LaunchedEffect(player) {
        while (true) {
            delay(60)
            if (player.mediaItemCount > 0) playhead = sourcePos()
            val stop = stopAt
            if (stop != null && playhead >= stop) { player.pause(); stopAt = null }
        }
    }
    fun playRange(a: Long, b: Long) { mode = PreviewMode.ORIGINAL; stopAt = b; player.playWhenReady = true; seek(a) }

    var tab by remember { mutableIntStateOf(0) }
    var menu by remember { mutableStateOf(false) }
    var editing by remember { mutableStateOf<Utterance?>(null) }
    var confirmReanalyse by remember { mutableStateOf(false) }
    val keptAt = remember(s.edl) { { ms: Long -> s.edl.firstOrNull { ms >= it.startMs && ms < it.endMs }?.keep ?: true } }

    Column(Modifier.fillMaxSize()) {
        // ---- top bar ----
        Row(Modifier.fillMaxWidth().padding(top = 4.dp, end = 4.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { nav.popBackStack() }) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") }
            Column(Modifier.weight(1f)) {
                Text(project.name, maxLines = 1, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.titleMedium)
                Text("${fmtTime(project.durationMs)} → ${fmtTime(s.editedMs)}  (−${fmtTime(project.durationMs - s.editedMs)})", color = CW.muted, style = MaterialTheme.typography.bodySmall)
            }
            IconButton(onClick = vm::undo, enabled = s.canUndo) { Icon(CwIcons.Undo, "Undo", tint = if (s.canUndo) CW.text else CW.line) }
            IconButton(onClick = vm::redo, enabled = s.canRedo) { Icon(CwIcons.Redo, "Redo", tint = if (s.canRedo) CW.text else CW.line) }
            Box {
                IconButton(onClick = { menu = true }) { Icon(Icons.Default.MoreVert, "More") }
                DropdownMenu(menu, onDismissRequest = { menu = false }) {
                    DropdownMenuItem(text = { Text("Reset to AI decisions") }, onClick = { menu = false; vm.resetToAuto() })
                    DropdownMenuItem(text = { Text("Re-run analysis on corrected transcript") }, onClick = { menu = false; confirmReanalyse = true })
                    DropdownMenuItem(text = { Text("Processing log") }, onClick = { menu = false; nav.navigate(Routes.analysis(vm.id)) })
                }
            }
            Button(onClick = { player.pause(); nav.navigate(Routes.export(vm.id)) }, colors = ButtonDefaults.buttonColors(containerColor = CW.accent), shape = RoundedCornerShape(10.dp)) { Text("Export") }
        }
        // ---- player ----
        val ratio = if (project.width > 0 && project.height > 0) {
            val dw = if (project.rotation % 180 != 0) project.height else project.width
            val dh = if (project.rotation % 180 != 0) project.width else project.height
            dw.toFloat() / dh
        } else 16f / 9
        // PlayerView letterboxes portrait and landscape video alike inside a fixed-height stage.
        Box(Modifier.fillMaxWidth().height(if (ratio >= 1f) 220.dp else 260.dp).background(Color.Black)) {
            AndroidView(factory = { PlayerView(it).apply { this.player = player; useController = false } }, modifier = Modifier.fillMaxSize())
        }
        Row(Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { if (isPlaying) player.pause() else { stopAt = null; player.play() } }) {
                Icon(if (isPlaying) CwIcons.Pause else Icons.Default.PlayArrow, if (isPlaying) "Pause" else "Play", tint = CW.text)
            }
            val editedPos = Edl.toEdited(s.edl, playhead)
            Text(if (mode == PreviewMode.EDITED) "${fmtTime(editedPos)} / ${fmtTime(s.editedMs)}" else "${fmtTime(playhead)} / ${fmtTime(project.durationMs)}", style = Mono)
            Spacer(Modifier.weight(1f))
            SingleChoiceSegmentedButtonRow {
                SegmentedButton(selected = mode == PreviewMode.ORIGINAL, onClick = { mode = PreviewMode.ORIGINAL }, shape = SegmentedButtonDefaults.itemShape(0, 2)) { Text("Original", fontSize = 12.sp) }
                SegmentedButton(selected = mode == PreviewMode.EDITED, onClick = { mode = PreviewMode.EDITED; stopAt = null }, shape = SegmentedButtonDefaults.itemShape(1, 2)) { Text("Edited", fontSize = 12.sp) }
            }
        }

        LazyColumn(Modifier.weight(1f).padding(horizontal = 12.dp)) {
            item {
                Timeline(project.durationMs, s.edl, s.envelope, analysis.utterances, analysis.groups, analysis.notes, playhead, s.selected, isPlaying,
                    onTap = { ms -> seek(ms); vm.selectAt(ms) })
                Legend()
                s.selectedDecision?.let { d -> DecisionPanel(d, analysis.groups, analysis.utterances, keptAt, vm, ::playRange) }
                Spacer(Modifier.height(8.dp))
                TabRow(selectedTabIndex = tab, containerColor = CW.bg, contentColor = CW.accent) {
                    listOf("Retakes ${analysis.groups.size}", "Transcript", "Review ${analysis.notes.size + s.edl.count { it.needsReview }}", "Cuts ${s.edl.count { !it.keep }}")
                        .forEachIndexed { i, t -> Tab(selected = tab == i, onClick = { tab = i }, text = { Text(t, fontSize = 12.sp, maxLines = 1) }) }
                }
                Spacer(Modifier.height(8.dp))
            }
            when (tab) {
                0 -> {
                    if (analysis.groups.isEmpty()) item { Text("No repeated takes were found.", color = CW.muted, modifier = Modifier.padding(16.dp)) }
                    items(analysis.groups, key = { "g${it.id}" }) { g -> GroupCard(g, analysis.utterances, keptAt, ::playRange, onUse = { vm.chooseTake(g.id, it) }) }
                }
                1 -> items(analysis.utterances, key = { "u${it.id}" }) { u ->
                    val kept = keptAt((u.startMs + u.endMs) / 2)
                    val lowConf = (u.wordStart until u.wordEnd).map { s.words[it].prob }.average() < 0.5
                    Row(
                        Modifier.fillMaxWidth().combinedClickable(onClick = { seek(u.startMs); vm.selectAt(u.startMs) }, onLongClick = { editing = u }).padding(vertical = 6.dp),
                        verticalAlignment = Alignment.Top,
                    ) {
                        Text(fmtTime(u.startMs), style = Mono, color = if (u.startMs <= playhead && playhead < u.endMs) CW.accent else CW.muted, modifier = Modifier.width(56.dp))
                        Text(u.text, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium,
                            color = when { !kept -> CW.cut.copy(alpha = 0.8f); lowConf -> CW.review; else -> CW.text },
                            textDecoration = if (kept) null else TextDecoration.LineThrough)
                        IconButton(onClick = { editing = u }, modifier = Modifier.size(32.dp)) { Icon(Icons.Default.Edit, "Correct transcript", tint = CW.muted, modifier = Modifier.size(16.dp)) }
                    }
                }
                2 -> {
                    val review = s.edl.filter { it.needsReview }
                    if (review.isEmpty() && analysis.notes.isEmpty()) item { Text("Nothing needs your attention.", color = CW.muted, modifier = Modifier.padding(16.dp)) }
                    items(review, key = { "r${it.id}" }) { d -> ReviewRow(d.reason.label + " — " + d.detail, d.startMs, true) { seek(d.startMs); vm.select(d.id) } }
                    itemsIndexed(analysis.notes, key = { i, _ -> "n$i" }) { _, n -> ReviewRow(n.message, n.startMs, false) { seek(n.startMs); vm.selectAt(n.startMs) } }
                }
                3 -> items(s.edl.filter { !it.keep }, key = { "c${it.id}" }) { d ->
                    Row(Modifier.fillMaxWidth().clickable { seek(d.startMs); vm.select(d.id) }.padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(fmtTime(d.startMs), style = Mono, color = CW.muted, modifier = Modifier.width(56.dp))
                        Column(Modifier.weight(1f)) {
                            Text(d.reason.label + " · " + fmtTime(d.durationMs, true), style = MaterialTheme.typography.bodyMedium, color = reasonColor(d))
                            Text(d.detail, style = MaterialTheme.typography.bodySmall, color = CW.muted, maxLines = 2, overflow = TextOverflow.Ellipsis)
                        }
                        TextButton(onClick = { vm.toggle(d.id) }) { Text("Restore") }
                    }
                }
            }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }

    editing?.let { u ->
        var text by remember(u.id) { mutableStateOf(u.text) }
        AlertDialog(
            onDismissRequest = { editing = null },
            title = { Text("Correct transcript") },
            text = {
                Column {
                    Text("${fmtTime(u.startMs)} – ${fmtTime(u.endMs)}. Timing stays the same; only the words change. Use “Re-run analysis” afterwards to update retake detection.",
                        color = CW.muted, style = MaterialTheme.typography.bodySmall)
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(text, { text = it }, modifier = Modifier.fillMaxWidth())
                }
            },
            confirmButton = { TextButton(onClick = { vm.editUtterance(u.id, text); editing = null }) { Text("Save") } },
            dismissButton = { TextButton(onClick = { editing = null }) { Text("Cancel") } },
        )
    }
    if (confirmReanalyse) AlertDialog(
        onDismissRequest = { confirmReanalyse = false },
        title = { Text("Re-run analysis?") },
        text = { Text("Retake detection and edit decisions are rebuilt from the current transcript. Your manual cut changes will be replaced (the transcript itself is kept).") },
        confirmButton = { TextButton(onClick = { confirmReanalyse = false; vm.reanalyse { nav.navigate(Routes.analysis(vm.id)) { popUpTo("home") } } }) { Text("Re-run") } },
        dismissButton = { TextButton(onClick = { confirmReanalyse = false }) { Text("Cancel") } },
    )
}

private fun clippedItem(uri: Uri, c: Clip) = MediaItem.Builder().setUri(uri)
    .setClippingConfiguration(MediaItem.ClippingConfiguration.Builder().setStartPositionMs(c.startMs).setEndPositionMs(c.endMs).build())
    .build()

private fun reasonColor(d: EditDecision) = when {
    d.keep -> CW.keep
    d.reason == Reason.PAUSE || d.reason == Reason.LEADING_SILENCE || d.reason == Reason.TRAILING_SILENCE -> CW.pause
    else -> CW.cut
}

@Composable
private fun Legend() {
    Row(Modifier.padding(vertical = 6.dp), horizontalArrangement = Arrangement.spacedBy(14.dp), verticalAlignment = Alignment.CenterVertically) {
        listOf("Kept" to CW.keep, "Removed" to CW.cut, "Pause" to CW.pause, "Review" to CW.review).forEach { (l, c) ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(9.dp).background(c, RoundedCornerShape(2.dp))); Spacer(Modifier.width(5.dp)); Text(l, color = CW.muted, fontSize = 11.sp)
            }
        }
    }
}

@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
private fun DecisionPanel(
    d: EditDecision, groups: List<RetakeGroup>, utts: List<Utterance>, keptAt: (Long) -> Boolean,
    vm: ReviewViewModel, playRange: (Long, Long) -> Unit,
) {
    Spacer(Modifier.height(6.dp))
    Panel {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(10.dp).background(reasonColor(d), RoundedCornerShape(3.dp)))
            Spacer(Modifier.width(8.dp))
            Text(if (d.keep) (if (d.reason == Reason.SELECTED_TAKE) "Kept · best take" else "Kept") else "Removed · ${d.reason.label}", style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
            if (d.needsReview) Icon(Icons.Default.Warning, "Needs review", tint = CW.review, modifier = Modifier.size(18.dp))
        }
        Text(d.detail, color = CW.muted, style = MaterialTheme.typography.bodySmall, maxLines = 3, overflow = TextOverflow.Ellipsis)
        Text("${fmtTime(d.startMs, true)} – ${fmtTime(d.endMs, true)} · ${fmtTime(d.durationMs, true)} · confidence ${(d.confidence * 100).toInt()}%${if (d.userModified) " · edited by you" else ""}",
            style = Mono, color = CW.muted, modifier = Modifier.padding(top = 4.dp))
        Spacer(Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilledTonalButton(onClick = { vm.toggle(d.id) }) { Text(if (d.keep) "Remove" else "Restore") }
            OutlinedButton(onClick = { playRange((d.startMs - 1500).coerceAtLeast(0), d.endMs + 1500) }) { Icon(Icons.Default.PlayArrow, null, Modifier.size(18.dp)); Text("Play ±1.5s") }
        }
        Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Start", color = CW.muted, fontSize = 12.sp, modifier = Modifier.width(40.dp))
            IconButton(onClick = { vm.nudge(d.id, true, -40) }) { Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, "Start earlier") }
            IconButton(onClick = { vm.nudge(d.id, true, 40) }) { Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, "Start later") }
            Spacer(Modifier.width(12.dp))
            Text("End", color = CW.muted, fontSize = 12.sp, modifier = Modifier.width(32.dp))
            IconButton(onClick = { vm.nudge(d.id, false, -40) }) { Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, "End earlier") }
            IconButton(onClick = { vm.nudge(d.id, false, 40) }) { Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, "End later") }
        }
        val g = groups.firstOrNull { it.id == d.groupId }
        if (g != null) {
            Text("Alternative takes", color = CW.muted, style = MaterialTheme.typography.labelMedium, modifier = Modifier.padding(top = 6.dp, bottom = 4.dp))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                g.takes.forEachIndexed { i, t ->
                    val u = utts[t]
                    val kept = keptAt((u.startMs + u.endMs) / 2)
                    OutlinedButton(onClick = { vm.chooseTake(g.id, t) }, colors = ButtonDefaults.outlinedButtonColors(contentColor = if (kept) CW.accent else CW.text)) {
                        Text("Take ${i + 1}${if (kept) " ✓" else ""}", fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

@Composable
private fun GroupCard(g: RetakeGroup, utts: List<Utterance>, keptAt: (Long) -> Boolean, playRange: (Long, Long) -> Unit, onUse: (Int) -> Unit) {
    Column(Modifier.fillMaxWidth().padding(vertical = 5.dp).background(CW.surface, RoundedCornerShape(12.dp)).padding(12.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("${fmtTime(utts[g.takes.first()].startMs)} · ${g.takes.size} takes", style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
            if (g.needsReview) StatusPill("Review", CW.review) else StatusPill("${(g.confidence * 100).toInt()}% sure", CW.keep)
        }
        Text(g.note, color = CW.muted, style = MaterialTheme.typography.bodySmall)
        g.takes.forEachIndexed { i, t ->
            val u = utts[t]
            val sc = g.scores[t]
            val kept = keptAt((u.startMs + u.endMs) / 2)
            Spacer(Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.Top) {
                Icon(Icons.Default.Star, null, tint = if (kept) CW.accent else CW.line, modifier = Modifier.size(18.dp).padding(top = 2.dp))
                Spacer(Modifier.width(6.dp))
                Column(Modifier.weight(1f)) {
                    Text("Take ${i + 1}${if (t == g.selected) " · AI pick" else ""}${if (sc != null) " · score ${(sc.total * 100).toInt()}" else ""}${if (sc?.complete == false) " · incomplete" else ""}",
                        style = MaterialTheme.typography.labelMedium, color = if (kept) CW.accent else CW.muted)
                    Text(u.text, style = MaterialTheme.typography.bodyMedium, color = if (kept) CW.text else CW.muted, textDecoration = if (kept) null else TextDecoration.LineThrough)
                    if (sc != null) Text("complete ${pct(sc.completeness)} · clarity ${pct(sc.clarity)} · fluency ${pct(sc.fluency)} · pronunciation ${pct(sc.pronunciation)} · audio ${pct(sc.audioQuality)} · delivery ${pct(sc.naturalDelivery)}",
                        style = MaterialTheme.typography.bodySmall, color = CW.muted, fontSize = 11.sp)
                }
                IconButton(onClick = { playRange(u.startMs, u.endMs) }, modifier = Modifier.size(36.dp)) { Icon(Icons.Default.PlayArrow, "Play take ${i + 1}") }
                if (!kept) TextButton(onClick = { onUse(t) }) { Text("Use") }
            }
        }
    }
}

private fun pct(f: Float) = "${(f * 100).toInt()}"

@Composable
private fun ReviewRow(text: String, at: Long, isDecision: Boolean, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().clickable(onClick = onClick).padding(vertical = 7.dp), verticalAlignment = Alignment.Top) {
        Text(fmtTime(at), style = Mono, color = CW.muted, modifier = Modifier.width(56.dp))
        Icon(Icons.Default.Warning, null, tint = if (isDecision) CW.review else CW.muted, modifier = Modifier.size(16.dp))
        Spacer(Modifier.width(6.dp))
        Text(text, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
    }
}
