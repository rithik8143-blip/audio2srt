package com.rithik.cutwise.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.rithik.cutwise.data.ProjectStatus
import com.rithik.cutwise.data.Stage
import com.rithik.cutwise.repo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun AnalysisScreen(nav: NavHostController, id: String) {
    val repo = LocalContext.current.repo
    val scope = rememberCoroutineScope()
    val projectFlow = remember(id) { repo.project(id) }
    val historyFlow = remember(id) { repo.history(id) }
    val p by projectFlow.collectAsStateWithLifecycle(initialValue = null)
    val history by historyFlow.collectAsStateWithLifecycle(initialValue = emptyList())
    var now by remember { mutableLongStateOf(System.currentTimeMillis()) }
    LaunchedEffect(Unit) { while (true) { delay(1000); now = System.currentTimeMillis() } }

    val project = p
    Column(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        Row(Modifier.padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { nav.popBackStack() }) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") }
            Column {
                Text("Analysis", style = MaterialTheme.typography.titleLarge)
                if (project != null) Text(project.name, color = CW.muted, style = MaterialTheme.typography.bodySmall)
            }
        }
        if (project == null) { Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }; return }

        LazyColumn(Modifier.weight(1f)) {
            item {
                Spacer(Modifier.height(12.dp))
                Panel {
                    val running = project.status == ProjectStatus.ANALYSING
                    val current = project.stage
                    Stage.values().filter { it != Stage.DONE }.forEach { s ->
                        val state = when {
                            project.status == ProjectStatus.READY || project.status == ProjectStatus.EXPORTED || project.status == ProjectStatus.EXPORTING -> 2
                            current == null -> 0
                            s.ordinal < current.ordinal -> 2
                            s == current -> if (running) 1 else 3
                            else -> 0
                        }
                        StageRow(s.label, state, if (s == current && running) project.stageProgress else null)
                    }
                    if (project.status == ProjectStatus.ANALYSING) {
                        val started = history.lastOrNull { it.message == Stage.EXTRACTING_AUDIO.label || it.message == Stage.DETECTING_SPEECH.label || it.message == Stage.PREPARING_ASR.label }?.time
                        if (started != null) {
                            Spacer(Modifier.height(8.dp))
                            Text("Running for ${fmtTime(now - started)} · you can leave this screen, it keeps going in the background.", color = CW.muted, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
                Spacer(Modifier.height(16.dp))
                project.errorMessage?.let {
                    if (project.status == ProjectStatus.FAILED) ErrorCard(it) else if (project.status == ProjectStatus.CANCELLED) WarnCard(it)
                    Spacer(Modifier.height(16.dp))
                }
                when (project.status) {
                    ProjectStatus.ANALYSING -> OutlinedButton(onClick = { repo.cancelAnalysis(id) }, modifier = Modifier.fillMaxWidth()) { Text("Cancel (progress is kept)") }
                    ProjectStatus.CANCELLED, ProjectStatus.FAILED, ProjectStatus.IMPORTED -> Button(
                        onClick = { scope.launch(Dispatchers.IO) { repo.startAnalysis(id) } }, modifier = Modifier.fillMaxWidth().height(50.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = CW.accent),
                    ) { Text(if (project.status == ProjectStatus.IMPORTED) "Start analysis" else "Resume") }
                    else -> Button(onClick = { nav.navigate(Routes.review(id)) { popUpTo("home") } }, modifier = Modifier.fillMaxWidth().height(50.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = CW.accent)) {
                        Text("Review ${project.retakeGroups} retake groups · ${fmtTime(project.durationMs)} → ${fmtTime(project.editedDurationMs)}")
                    }
                }
                SectionTitle("Processing log")
            }
            items(history, key = { it.id }) { h ->
                Row(Modifier.padding(vertical = 3.dp)) {
                    Text(SimpleDateFormat("HH:mm:ss", Locale.US).format(Date(h.time)), style = Mono, color = CW.muted)
                    Spacer(Modifier.width(10.dp))
                    Text(h.message, style = MaterialTheme.typography.bodySmall, color = when (h.level) { "error" -> CW.cut; "warn" -> CW.review; else -> CW.text })
                }
            }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}

/** state: 0 pending, 1 running, 2 done, 3 stopped */
@Composable
private fun StageRow(label: String, state: Int, progress: Float?) {
    Column(Modifier.padding(vertical = 6.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(22.dp).background(when (state) { 2 -> CW.keep; 1 -> CW.accent; 3 -> CW.review; else -> CW.surface2 }.copy(alpha = if (state == 0) 1f else 0.2f), CircleShape),
                contentAlignment = Alignment.Center) {
                when (state) {
                    2 -> Icon(Icons.Default.Check, null, tint = CW.keep, modifier = Modifier.size(14.dp))
                    1 -> CircularProgressIndicator(Modifier.size(12.dp), strokeWidth = 2.dp, color = CW.accent)
                    3 -> Box(Modifier.size(8.dp).background(CW.review, CircleShape))
                }
            }
            Spacer(Modifier.width(12.dp))
            Text(label, color = if (state == 0) CW.muted else CW.text, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
            if (progress != null) Text("${(progress * 100).toInt()}%", style = Mono, color = CW.accent)
        }
        if (progress != null) {
            Spacer(Modifier.height(6.dp))
            LinearProgressIndicator(progress = { progress }, modifier = Modifier.fillMaxWidth().padding(start = 34.dp).height(4.dp), color = CW.accent, trackColor = CW.surface2,
                strokeCap = androidx.compose.ui.graphics.StrokeCap.Round)
        }
    }
}

