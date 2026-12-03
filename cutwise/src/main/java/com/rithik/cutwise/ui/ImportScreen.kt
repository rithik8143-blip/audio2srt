package com.rithik.cutwise.ui

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import androidx.navigation.NavHostController
import com.rithik.cutwise.media.MediaInfo
import com.rithik.cutwise.media.MediaProbe
import com.rithik.cutwise.repo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun ImportScreen(nav: NavHostController) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    var uriStr by rememberSaveable { mutableStateOf<String?>(null) }
    var info by remember { mutableStateOf<MediaInfo?>(null) }
    var error by remember { mutableStateOf<String?>(null) }
    var busy by remember { mutableStateOf(false) }
    var launched by rememberSaveable { mutableStateOf(false) }

    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) { uriStr = uri.toString(); info = null; error = null }
        else if (uriStr == null) nav.popBackStack()
    }
    LaunchedEffect(Unit) { if (!launched) { launched = true; picker.launch(arrayOf("video/*")) } }
    LaunchedEffect(uriStr) {
        val u = uriStr ?: return@LaunchedEffect
        busy = true
        try { info = withContext(Dispatchers.IO) { MediaProbe.probe(ctx, Uri.parse(u)) } } catch (e: Exception) { error = e.message ?: "This file can't be read." }
        busy = false
    }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
        Row(Modifier.padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { nav.popBackStack() }) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") }
            Text("Import video", style = MaterialTheme.typography.titleLarge)
        }
        Spacer(Modifier.height(12.dp))
        val u = uriStr
        if (u != null && info?.hasVideo == true) VideoPreview(Uri.parse(u), info!!)
        if (busy) Box(Modifier.fillMaxWidth().padding(40.dp), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = CW.accent) }
        error?.let { ErrorCard(it) }
        info?.let { i ->
            Spacer(Modifier.height(16.dp))
            Panel {
                Text(i.displayName, style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(8.dp))
                InfoRow("Duration", fmtTime(i.durationMs))
                InfoRow("Resolution", if (i.hasVideo) "${i.displayWidth} × ${i.displayHeight}" else "—")
                InfoRow("Frame rate", if (i.frameRate > 0) String.format("%.2f fps", i.frameRate) else "unknown")
                InfoRow("Video codec", i.videoMime?.substringAfter('/') ?: "none")
                InfoRow("Audio", if (i.hasAudio) "${i.audioMime?.substringAfter('/')}, ${i.audioSampleRate} Hz, ${i.audioChannels} ch" else "No audio track")
                InfoRow("File size", fmtBytes(i.sizeBytes))
            }
            val problems = buildList {
                if (!i.hasVideo) add("This file has no video track. CUTWISE edits videos — pick a video file.")
                if (!i.hasAudio) add("This video has no audio track, so there is no speech to analyse. CUTWISE needs spoken audio to find retakes.")
            }
            problems.forEach { Spacer(Modifier.height(12.dp)); ErrorCard(it) }
            if (i.durationMs > 90 * 60_000L) { Spacer(Modifier.height(12.dp)); WarnCard("Long recording (${fmtTime(i.durationMs)}). Analysis can take a long time on a phone; it runs in the background and can be paused and resumed.") }
            Spacer(Modifier.height(20.dp))
            Button(
                onClick = {
                    busy = true
                    scope.launch {
                        val id = withContext(Dispatchers.IO) { ctx.repo.create(Uri.parse(u), i).also { ctx.repo.startAnalysis(it) } }
                        nav.navigate(Routes.analysis(id)) { popUpTo("home") }
                    }
                },
                enabled = problems.isEmpty() && !busy,
                modifier = Modifier.fillMaxWidth().height(52.dp), shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = CW.accent),
            ) { Text("Create project & analyse") }
            Spacer(Modifier.height(8.dp))
            Text("The original file stays where it is and is never modified or copied.", color = CW.muted, style = MaterialTheme.typography.bodySmall)
        }
        Spacer(Modifier.height(12.dp))
        OutlinedButton(onClick = { picker.launch(arrayOf("video/*")) }, modifier = Modifier.fillMaxWidth()) { Text(if (uriStr == null) "Choose video" else "Choose a different video") }
        Spacer(Modifier.height(24.dp))
    }
}

@Composable
fun VideoPreview(uri: Uri, info: MediaInfo) {
    val ctx = LocalContext.current
    val player = remember(uri) { ExoPlayer.Builder(ctx).build().apply { setMediaItem(MediaItem.fromUri(uri)); prepare() } }
    DisposableEffect(player) { onDispose { player.release() } }
    val ratio = if (info.displayHeight > 0) (info.displayWidth.toFloat() / info.displayHeight).coerceIn(0.5f, 2.4f) else 16f / 9
    Box(Modifier.fillMaxWidth().aspectRatio(ratio.coerceAtLeast(9f / 16f)).background(androidx.compose.ui.graphics.Color.Black, RoundedCornerShape(12.dp))) {
        AndroidView(factory = { PlayerView(it).apply { this.player = player } }, modifier = Modifier.fillMaxSize())
    }
}

@Composable
fun ErrorCard(text: String) {
    Row(Modifier.fillMaxWidth().background(CW.cut.copy(alpha = 0.12f), RoundedCornerShape(12.dp)).padding(14.dp), verticalAlignment = Alignment.Top) {
        Icon(Icons.Default.Warning, null, tint = CW.cut); Spacer(Modifier.width(10.dp)); Text(text, color = CW.text, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
fun WarnCard(text: String) {
    Row(Modifier.fillMaxWidth().background(CW.review.copy(alpha = 0.12f), RoundedCornerShape(12.dp)).padding(14.dp), verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.Start) {
        Icon(Icons.Default.Warning, null, tint = CW.review); Spacer(Modifier.width(10.dp)); Text(text, color = CW.text, style = MaterialTheme.typography.bodyMedium)
    }
}
