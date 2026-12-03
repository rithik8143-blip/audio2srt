package com.rithik.cutwise.ui

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.rithik.cutwise.data.ProjectStatus
import com.rithik.cutwise.engine.Edl
import com.rithik.cutwise.media.ExportOptions
import com.rithik.cutwise.media.ExportPlanner
import com.rithik.cutwise.media.ExportQuality
import com.rithik.cutwise.media.ExportResolution
import com.rithik.cutwise.media.MediaInfo
import com.rithik.cutwise.repo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
fun ExportScreen(nav: NavHostController, id: String) {
    val ctx = LocalContext.current
    val repo = ctx.repo
    val projectFlow = remember(id) { repo.project(id) }
    val p by projectFlow.collectAsStateWithLifecycle(initialValue = null)
    val settings = repo.settings.current
    var opts by remember { mutableStateOf(ExportOptions(normalizeLoudness = settings.normalizeLoudness, fadeMs = settings.fadeMs)) }
    var editedMs by remember { mutableStateOf(0L) }
    var clipCount by remember { mutableStateOf(0) }
    LaunchedEffect(id) {
        withContext(Dispatchers.IO) { repo.store(id).loadEdl() }?.let { editedMs = Edl.editedDuration(it); clipCount = Edl.keptClips(it).size }
    }
    val project = p ?: return
    val info = MediaInfo(project.name, project.sizeBytes, project.durationMs, project.width, project.height, project.rotation, project.frameRate, true, project.hasAudio, project.videoMime, project.audioMime, 0, 0)
    val plan = ExportPlanner.plan(info, opts)
    val shortSide = minOf(info.displayWidth, info.displayHeight)

    val saver = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("video/mp4")) { uri: Uri? ->
        if (uri != null) {
            try { ctx.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION) } catch (e: Exception) { }
            repo.startExport(id, opts.toJson(), uri)
        }
    }
    val exporting = project.status == ProjectStatus.EXPORTING

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
        Row(Modifier.padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { nav.popBackStack() }) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") }
            Text("Export", style = MaterialTheme.typography.titleLarge)
        }
        Panel {
            InfoRow("Original", "${fmtTime(project.durationMs)} · ${info.displayWidth}×${info.displayHeight}")
            InfoRow("Edited", "${fmtTime(editedMs)} · $clipCount clips")
            InfoRow("Output", "${plan.width}×${plan.height} · ${String.format("%.2f", plan.fps)} fps · H.264 + AAC")
            InfoRow("Estimated size", "≈ ${fmtBytes(plan.estimatedBytes(editedMs))}")
        }
        SectionTitle("Resolution")
        ExportResolution.values().forEach { r ->
            val upscale = r.shortSide > 0 && r.shortSide > shortSide
            OptionRow(
                label = r.label + if (r == ExportResolution.ORIGINAL) " (${shortSide}p)" else "",
                sub = if (upscale) "Not available — the source is ${shortSide}p and CUTWISE never upscales" else null,
                selected = opts.resolution == r, enabled = !upscale && !exporting,
            ) { opts = opts.copy(resolution = r) }
        }
        SectionTitle("Quality")
        ExportQuality.values().forEach { q ->
            OptionRow(q.label, null, opts.quality == q, !exporting) { opts = opts.copy(quality = q) }
        }
        SectionTitle("Audio")
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("Normalise loudness", style = MaterialTheme.typography.bodyLarge)
                Text("Gentle static gain with a peak limiter. ${opts.fadeMs} ms fades at every cut stop clicks.", color = CW.muted, style = MaterialTheme.typography.bodySmall)
            }
            Switch(opts.normalizeLoudness, { opts = opts.copy(normalizeLoudness = it) }, enabled = !exporting)
        }
        Spacer(Modifier.height(20.dp))

        if (exporting) {
            Text("Rendering… ${(project.exportProgress * 100).toInt()}%", style = MaterialTheme.typography.titleSmall)
            Spacer(Modifier.height(8.dp))
            LinearProgressIndicator(progress = { project.exportProgress }, modifier = Modifier.fillMaxWidth().height(6.dp), color = CW.accent, trackColor = CW.surface2)
            Spacer(Modifier.height(12.dp))
            OutlinedButton(onClick = { repo.cancelExport(id) }, modifier = Modifier.fillMaxWidth()) { Text("Cancel export") }
        } else {
            project.errorMessage?.let { if (project.status == ProjectStatus.READY && it.isNotBlank()) { ErrorCard(it); Spacer(Modifier.height(12.dp)) } }
            if (project.status == ProjectStatus.EXPORTED && project.exportUri != null) {
                val out = Uri.parse(project.exportUri)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.CheckCircle, null, tint = CW.keep); Spacer(Modifier.padding(4.dp))
                    Text("Exported and verified.", style = MaterialTheme.typography.titleSmall)
                }
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(onClick = {
                        try { ctx.startActivity(Intent(Intent.ACTION_VIEW).setDataAndType(out, "video/mp4").addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)) } catch (e: Exception) { }
                    }) { Icon(Icons.Default.PlayArrow, null); Text("Open") }
                    OutlinedButton(onClick = {
                        val send = Intent(Intent.ACTION_SEND).setType("video/mp4").putExtra(Intent.EXTRA_STREAM, out).addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                        try { ctx.startActivity(Intent.createChooser(send, "Share video")) } catch (e: Exception) { }
                    }) { Icon(Icons.Default.Share, null); Text("Share") }
                }
                Spacer(Modifier.height(16.dp))
            }
            Button(
                onClick = { saver.launch(project.name.replace(Regex("[\\\\/:*?\"<>|]"), "_") + "_cutwise.mp4") },
                enabled = clipCount > 0, modifier = Modifier.fillMaxWidth().height(52.dp), shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = CW.accent),
            ) { Text(if (project.status == ProjectStatus.EXPORTED) "Export again" else "Choose where to save & export") }
            Spacer(Modifier.height(8.dp))
            Text("Rendering runs on this phone with Media3. Speed depends on the hardware encoder; the app may be left while it works.", color = CW.muted, style = MaterialTheme.typography.bodySmall)
        }
        Spacer(Modifier.height(24.dp))
    }
}

@Composable
fun OptionRow(label: String, sub: String?, selected: Boolean, enabled: Boolean, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().clickable(enabled = enabled, onClick = onClick).padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
        RadioButton(selected = selected, onClick = onClick, enabled = enabled)
        Column {
            Text(label, color = if (enabled) CW.text else CW.muted, style = MaterialTheme.typography.bodyLarge)
            if (sub != null) Text(sub, color = CW.muted, style = MaterialTheme.typography.bodySmall)
        }
    }
}
