package com.rithik.cutwise.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.rithik.cutwise.data.ProjectEntity
import com.rithik.cutwise.data.ProjectStatus
import com.rithik.cutwise.repo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun ProjectsScreen(nav: NavHostController) {
    val repo = LocalContext.current.repo
    val scope = rememberCoroutineScope()
    val projectsFlow = remember { repo.projects() }
    val projects by projectsFlow.collectAsStateWithLifecycle(initialValue = emptyList())
    var toDelete by remember { mutableStateOf<ProjectEntity?>(null) }

    if (projects.isEmpty()) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("No projects yet. Start one from Home.", color = CW.muted)
        }
    } else LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        item { Spacer(Modifier.height(20.dp)); Text("Projects", style = MaterialTheme.typography.headlineMedium); Spacer(Modifier.height(12.dp)) }
        items(projects, key = { it.id }) { p ->
            ProjectRow(p, trailing = {
                IconButton(onClick = { toDelete = p }) { Icon(Icons.Default.Delete, "Delete project", tint = CW.muted) }
            }) { nav.openProject(p.id, p.status in setOf(ProjectStatus.READY, ProjectStatus.EXPORTED, ProjectStatus.EXPORTING)) }
        }
        item { Spacer(Modifier.height(24.dp)) }
    }

    toDelete?.let { p ->
        AlertDialog(
            onDismissRequest = { toDelete = null },
            title = { Text("Delete project?") },
            text = { Text("This removes the transcript, analysis and edit decisions for \"${p.name}\". Your original video and any exported videos are not touched.") },
            confirmButton = { TextButton(onClick = { scope.launch(Dispatchers.IO) { repo.delete(p.id) }; toDelete = null }) { Text("Delete", color = CW.cut) } },
            dismissButton = { TextButton(onClick = { toDelete = null }) { Text("Cancel") } },
        )
    }
}
