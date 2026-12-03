package com.rithik.cutwise.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.rithik.cutwise.data.ProjectEntity
import com.rithik.cutwise.data.ProjectStatus
import com.rithik.cutwise.repo

@Composable
fun HomeScreen(nav: NavHostController) {
    val repo = LocalContext.current.repo
    val projectsFlow = remember { repo.projects() }
    val projects by projectsFlow.collectAsStateWithLifecycle(initialValue = emptyList())
    LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        item {
            Spacer(Modifier.height(28.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(40.dp).background(Brush.linearGradient(listOf(CW.accent, CW.pause)), RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
                    Icon(CwIcons.Scissors, null, tint = CW.bg, modifier = Modifier.size(22.dp))
                }
                Spacer(Modifier.width(12.dp))
                Column {
                    Text("CUTWISE AI", style = MaterialTheme.typography.titleLarge, letterSpacing = 2.sp, fontWeight = FontWeight.Bold)
                    Text("Your intelligent automatic video editor.", color = CW.muted, style = MaterialTheme.typography.bodySmall)
                }
            }
            Spacer(Modifier.height(28.dp))
            Panel {
                Text("Drop the retakes, keep the best.", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(6.dp))
                Text("Import a raw recording. CUTWISE transcribes it on this phone, finds repeated and failed takes, keeps the best delivery and trims long pauses. Nothing leaves your device.",
                    color = CW.muted, style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.height(16.dp))
                Button(onClick = { nav.navigate(Routes.IMPORT) }, modifier = Modifier.fillMaxWidth().height(52.dp), shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = CW.accent)) {
                    Icon(Icons.Default.Add, null); Spacer(Modifier.width(8.dp)); Text("New Project")
                }
            }
            if (projects.isNotEmpty()) SectionTitle("Recent projects")
        }
        items(projects.take(5), key = { it.id }) { p -> ProjectRow(p) { nav.openProject(p.id, p.status in setOf(ProjectStatus.READY, ProjectStatus.EXPORTED, ProjectStatus.EXPORTING)) } }
        val exported = projects.filter { it.exportUri != null }.take(3)
        if (exported.isNotEmpty()) {
            item { SectionTitle("Last edited videos") }
            items(exported, key = { "x" + it.id }) { p -> ProjectRow(p) { nav.navigate(Routes.export(p.id)) } }
        }
        item { Spacer(Modifier.height(24.dp)) }
    }
}

@Composable
fun ProjectRow(p: ProjectEntity, trailing: (@Composable () -> Unit)? = null, onClick: () -> Unit) {
    val (label, color) = statusLabel(p)
    Row(
        Modifier.fillMaxWidth().padding(vertical = 4.dp).background(CW.surface, RoundedCornerShape(12.dp)).clickable(onClick = onClick).padding(14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(Modifier.size(44.dp).background(CW.surface2, RoundedCornerShape(10.dp)), contentAlignment = Alignment.Center) {
            Icon(CwIcons.Movie, null, tint = CW.muted, modifier = Modifier.size(22.dp))
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(p.name, maxLines = 1, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.titleSmall)
            Spacer(Modifier.height(2.dp))
            val dur = if (p.editedDurationMs > 0) "${fmtTime(p.durationMs)} → ${fmtTime(p.editedDurationMs)}" else fmtTime(p.durationMs)
            Text("$dur · ${p.width}×${p.height}", color = CW.muted, style = MaterialTheme.typography.bodySmall)
            Spacer(Modifier.height(6.dp))
            StatusPill(label, color)
        }
        trailing?.invoke()
    }
}
