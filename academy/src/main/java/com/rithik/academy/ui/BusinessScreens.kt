package com.rithik.academy.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.rithik.academy.data.DocSection
import com.rithik.academy.data.WorkspaceDoc
import com.rithik.academy.mentor.MentorMode
import kotlinx.coroutines.launch

@Composable
fun BusinessHome(nav: NavHostController) {
    val app = app()
    val projects by app.db.workspace().projects().collectAsState(emptyList())
    val docs by app.db.workspace().docs().collectAsState(emptyList())
    val scope = rememberCoroutineScope()

    ScrollPage("My Business", nav, back = false) {
        Muted("Your real company, built step by step alongside your studies. Everything here stays on this phone.")
        SectionTitle("Workspace")
        DocSection.workspace.forEach { section ->
            val inSection = docs.filter { it.section == section && it.projectId == null }
            InfoCard(Modifier.padding(bottom = 8.dp), onClick = {
                scope.launch {
                    val id = inSection.firstOrNull()?.id ?: app.db.workspace().upsertDoc(WorkspaceDoc(section = section, title = section))
                    nav.navigate("doc/$id")
                }
            }) {
                Text(section, style = MaterialTheme.typography.titleMedium)
                val first = inSection.firstOrNull()
                Muted(when {
                    section == DocSection.REPORT && inSection.isEmpty() -> "Your Business Assessment Report appears here after the audit."
                    first == null -> "Empty"
                    else -> "${inSection.size} document${if (inSection.size > 1) "s" else ""} · updated ${shortDate(inSection.maxOf { it.updatedAt })}"
                })
            }
        }
        SectionTitle("Projects")
        projects.forEach { p ->
            InfoCard(Modifier.padding(bottom = 8.dp), onClick = { nav.navigate("project/${p.id}") }) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(p.name, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                    Text("${p.progress}%", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
                }
                if (p.objectives.isNotBlank()) Muted(p.objectives.lines().first().take(120))
                Spacer(Modifier.height(6.dp))
                Progress(p.progress / 100f)
            }
        }
        Muted("Progress is the share of a project's tasks you have finished — it measures execution, not business success.",
            Modifier.padding(top = 4.dp))
    }
}

@Composable
fun ProjectScreen(nav: NavHostController, projectId: Long) {
    val app = app()
    val project by app.db.workspace().project(projectId).collectAsState(null)
    val tasks by app.db.workspace().tasks(projectId).collectAsState(emptyList())
    val docs by app.db.workspace().docs().collectAsState(emptyList())
    val milestones by app.db.workspace().milestones().collectAsState(emptyList())
    val threads by app.db.chat().threads().collectAsState(emptyList())
    val notes by app.db.notes().all().collectAsState(emptyList())
    val scope = rememberCoroutineScope()
    var newTask by rememberSaveable { mutableStateOf("") }
    var editing by remember { mutableStateOf<String?>(null) } // "objectives" | "strategy"
    val p = project ?: return Page("Project", nav) {}

    ScrollPage(p.name, nav) {
        Progress(p.progress / 100f)
        Muted("${tasks.count { it.done }} of ${tasks.size} tasks done", Modifier.padding(top = 4.dp))

        listOf("Objectives" to p.objectives, "Strategy" to p.strategy).forEach { (label, value) ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                SectionTitle(label, Modifier.weight(1f))
                IconButton(onClick = { editing = label }) { Icon(Icons.Filled.Edit, "Edit $label") }
            }
            if (value.isBlank()) Muted("Not written yet. Tip: work it out with the Project Mentor, then write it in your own words.")
            else MarkdownView(value, body = MaterialTheme.typography.bodyMedium)
        }

        SectionTitle("Tasks")
        tasks.forEach { t ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = t.done, onCheckedChange = { scope.launch { app.roadmap.toggleTask(t) } })
                Text(t.title, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f),
                    color = if (t.done) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.onSurface)
                IconButton(onClick = { scope.launch { app.roadmap.deleteTask(t) } }) { Icon(Icons.Filled.Delete, "Delete task", tint = MaterialTheme.colorScheme.outline) }
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(newTask, { newTask = it }, Modifier.weight(1f), placeholder = { Text("Add a task") }, singleLine = true)
            IconButton(onClick = { scope.launch { app.roadmap.addTask(projectId, newTask); newTask = "" } }) { Icon(Icons.Filled.Add, "Add task") }
        }

        val ms = milestones.filter { it.projectId == projectId }
        if (ms.isNotEmpty()) {
            SectionTitle("Approved milestones")
            ms.forEach { Text("${if (it.done) "✓" else "•"} ${it.title}", style = MaterialTheme.typography.bodyMedium) }
        }

        SectionTitle("Documents")
        val pDocs = docs.filter { it.projectId == projectId }
        pDocs.forEach { d ->
            InfoCard(Modifier.padding(bottom = 6.dp), onClick = { nav.navigate("doc/${d.id}") }) {
                Text(d.title, style = MaterialTheme.typography.titleSmall)
                Muted("Updated ${shortDate(d.updatedAt)}")
            }
        }
        TextButton(onClick = {
            scope.launch {
                val id = app.db.workspace().upsertDoc(WorkspaceDoc(section = DocSection.PROJECT, projectId = projectId, title = "New document"))
                nav.navigate("doc/$id")
            }
        }) { Icon(Icons.Filled.Add, null); Text(" New document") }

        val pNotes = notes.filter { it.projectId == projectId }
        if (pNotes.isNotEmpty()) {
            SectionTitle("Notes & research")
            pNotes.forEach { n -> TextButton(onClick = { nav.navigate("note/${n.id}") }) { Text(n.title) } }
        }
        TextButton(onClick = { nav.navigate("note/0?project=$projectId") }) { Icon(Icons.Filled.Add, null); Text(" Add note") }

        SectionTitle("AI discussions")
        threads.filter { it.contextRef == "project:$projectId" }.forEach { t ->
            TextButton(onClick = { nav.navigate("chat/${t.id}") }) { Text("${t.title} · ${dateTime(t.updatedAt)}") }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = {
                scope.launch { nav.navigate("chat/" + app.mentor.createThread(MentorMode.PROJECT, "Project mentor: ${p.name}", "project:$projectId")) }
            }) { Text("Project Mentor") }
            OutlinedButton(onClick = {
                scope.launch { nav.navigate("chat/" + app.mentor.createThread(MentorMode.RESEARCH, "Research: ${p.name}", "project:$projectId")) }
            }) { Text("Research") }
        }
    }

    editing?.let { field ->
        var text by remember(field) { mutableStateOf(if (field == "Objectives") p.objectives else p.strategy) }
        AlertDialog(
            onDismissRequest = { editing = null },
            title = { Text(field) },
            text = { OutlinedTextField(text, { text = it }, Modifier.fillMaxWidth().height(260.dp)) },
            confirmButton = {
                TextButton(onClick = {
                    scope.launch {
                        app.db.workspace().updateProject(if (field == "Objectives") p.copy(objectives = text, updatedAt = System.currentTimeMillis())
                        else p.copy(strategy = text, updatedAt = System.currentTimeMillis()))
                        editing = null
                    }
                }) { Text("Save") }
            },
            dismissButton = { TextButton(onClick = { editing = null }) { Text("Cancel") } },
        )
    }
}

@Composable
fun DocScreen(nav: NavHostController, docId: Long) {
    val app = app()
    val doc by app.db.workspace().doc(docId).collectAsState(null)
    val scope = rememberCoroutineScope()
    var edit by rememberSaveable { mutableStateOf(false) }
    var title by rememberSaveable { mutableStateOf("") }
    var body by rememberSaveable { mutableStateOf("") }
    var confirmDelete by remember { mutableStateOf(false) }
    val d = doc ?: return Page("Document", nav) {}
    LaunchedEffect(d.id) { if (!edit) { title = d.title; body = d.markdown } }

    Page(d.title, nav, actions = {
        if (edit) IconButton(onClick = {
            scope.launch {
                app.db.workspace().upsertDoc(d.copy(title = title.ifBlank { d.title }, markdown = body, updatedAt = System.currentTimeMillis()))
                edit = false
            }
        }) { Icon(Icons.Filled.Check, "Save") }
        else IconButton(onClick = { title = d.title; body = d.markdown; edit = true }) { Icon(Icons.Filled.Edit, "Edit") }
        if (d.section != DocSection.VISION) IconButton(onClick = { confirmDelete = true }) { Icon(Icons.Filled.Delete, "Delete") }
    }) { pad ->
        Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 18.dp)) {
            Text(d.section, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
            Muted("Updated ${dateTime(d.updatedAt)}")
            Spacer(Modifier.height(10.dp))
            if (edit) {
                OutlinedTextField(title, { title = it }, Modifier.fillMaxWidth(), label = { Text("Title") }, singleLine = true)
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(body, { body = it }, Modifier.fillMaxWidth().height(480.dp), label = { Text("Markdown") },
                    textStyle = MaterialTheme.typography.bodyMedium.copy(fontFamily = FontFamily.Monospace))
            } else {
                if (d.markdown.isBlank()) Muted("Empty. Tap the pencil to write, or build it with the Business Analyst.")
                else androidx.compose.foundation.text.selection.SelectionContainer { MarkdownView(d.markdown) }
                Spacer(Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = {
                        scope.launch { nav.navigate("chat/" + app.mentor.createThread(MentorMode.ANALYST, "Analyst: ${d.title}", "doc:${d.id}")) }
                    }) { Text("Discuss with Analyst") }
                }
                Spacer(Modifier.height(30.dp))
            }
        }
    }
    if (confirmDelete) AlertDialog(
        onDismissRequest = { confirmDelete = false },
        title = { Text("Delete this document?") },
        text = { Text("“${d.title}” will be removed from this phone. This can't be undone unless you have a backup.") },
        confirmButton = { TextButton(onClick = { scope.launch { app.db.workspace().deleteDoc(d); confirmDelete = false; nav.popBackStack() } }) { Text("Delete") } },
        dismissButton = { TextButton(onClick = { confirmDelete = false }) { Text("Cancel") } },
    )
}
