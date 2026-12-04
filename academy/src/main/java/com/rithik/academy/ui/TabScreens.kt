package com.rithik.academy.ui

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.rithik.academy.ai.AiOrchestrator
import com.rithik.academy.data.MemoryItem
import com.rithik.academy.data.MemoryKind
import com.rithik.academy.data.Note
import com.rithik.academy.data.NoteCategory
import com.rithik.academy.mentor.MentorMode
import kotlinx.coroutines.launch

// ================================================================= Mentors

@Composable
fun MentorsScreen(nav: NavHostController) {
    val app = app()
    val threads by app.db.chat().threads().collectAsState(emptyList())
    val scope = rememberCoroutineScope()
    ScrollPage("AI Mentors", nav, back = false) {
        Muted("Six capabilities, one mentor that remembers what you've learned. Each answer shows which cloud model wrote it.")
        SectionTitle("Start a conversation")
        MentorMode.capabilities.forEach { mode ->
            InfoCard(Modifier.padding(bottom = 8.dp), onClick = {
                scope.launch { nav.navigate("chat/" + app.mentor.createThread(mode, mode.label + " · " + dateTime(System.currentTimeMillis()))) }
            }) {
                Text(mode.label, style = MaterialTheme.typography.titleMedium)
                Muted(mode.blurb)
            }
        }
        InfoCard(Modifier.padding(bottom = 8.dp), onClick = { nav.navigate(Tab.LIBRARY.route) }) {
            Text("Knowledge Library", style = MaterialTheme.typography.titleMedium)
            Muted("Your notes, saved discussions, memory and research — searchable.")
        }
        SectionTitle("Recent conversations")
        if (threads.isEmpty()) Muted("None yet.")
        threads.take(25).forEach { t ->
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = { nav.navigate("chat/${t.id}") }, modifier = Modifier.weight(1f)) {
                    Column(Modifier.fillMaxWidth()) {
                        Text(t.title, style = MaterialTheme.typography.bodyMedium, maxLines = 1)
                        Text("${MentorMode.of(t.mode).label} · ${dateTime(t.updatedAt)}${if (t.keep) " · kept" else ""}",
                            style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.outline)
                    }
                }
            }
        }
        Muted("Conversations you don't keep (♥) or save to memory are removed after 60 days without activity.", Modifier.padding(top = 8.dp))
    }
}

// ================================================================= Analytics

@Composable
fun AnalyticsScreen(nav: NavHostController) {
    val app = app()
    val s by app.prefs.flow.collectAsState()
    val lessons by app.db.learn().allLessons().collectAsState(emptyList())
    val chapters by app.db.learn().chapterProgress().collectAsState(emptyList())
    val sessions by app.db.learn().sessions().collectAsState(emptyList())
    val assessments by app.db.learn().assessments().collectAsState(emptyList())
    val memory by app.db.memory().all().collectAsState(emptyList())
    val tasks by app.db.workspace().allTasks().collectAsState(emptyList())
    val milestones by app.db.workspace().milestones().collectAsState(emptyList())
    val docs by app.db.workspace().docs().collectAsState(emptyList())
    val spent by remember { app.db.usage().spentSinceFlow(AiOrchestrator.monthStart()) }.collectAsState(0.0)

    ScrollPage("Analytics", nav, back = false) {
        SectionTitle("Learning")
        InfoCard {
            Stat("Unlocked level", "${s.unlockedLevel} of 12")
            Stat("Chapters completed", "${chapters.count { it.completed }} of 120")
            Stat("Lessons completed", "${lessons.count { it.completed }} (${lessons.count { it.markdown.isNotBlank() }} written)")
            Stat("Study time recorded", "${sessions.sumOf { it.minutes }} min over ${sessions.map { it.day }.distinct().size} days")
            Stat("Session evaluations", "${assessments.count { it.scope == "QUIZ" }}")
            Stat("Level exams", assessments.filter { it.scope == "LEVEL" }.let { e -> "${e.size} taken, ${e.count { it.passed }} passed" })
        }
        val weak = memory.filter { it.kind == MemoryKind.STRUGGLED }
        SectionTitle("Revision needed")
        if (weak.isEmpty()) Muted("No known gaps yet. Gaps appear from evaluations and from conversations you save to memory.")
        weak.take(12).forEach { Text("• ${it.topic.ifBlank { it.text }}", style = MaterialTheme.typography.bodyMedium) }

        SectionTitle("Recent assessments")
        if (assessments.isEmpty()) Muted("None yet.")
        assessments.take(10).forEach { a ->
            Text("${shortDate(a.createdAt)} · ${if (a.scope == "LEVEL") "Level ${a.levelNo} exam" else "L${a.levelNo} C${a.chapterNo} evaluation"} · ${a.score}/${a.maxScore}",
                style = MaterialTheme.typography.bodyMedium)
            if (a.feedback.isNotBlank()) Muted("Revise: ${a.feedback}")
        }

        SectionTitle("Competency profile")
        InfoCard {
            Muted("The 10-skill profile (strategy, finance, marketing, sales, communication, leadership, problem-solving, decision-making, creativity, risk) will be scored with evidence once chapter exams and practical reviews arrive. Until then nothing is shown here, rather than made-up scores.")
        }

        SectionTitle("Business execution")
        InfoCard {
            Stat("Tasks done", "${tasks.count { it.done }} of ${tasks.size}")
            Stat("Approved milestones", "${milestones.count { it.done }} done of ${milestones.size}")
            Stat("Workspace documents", "${docs.count { it.markdown.length > 200 }} with real content")
        }
        Muted("These measure what you've built and done — not revenue or business success. Real-world results (audience, sales, profit) should be tracked from your platforms.",
            Modifier.padding(top = 6.dp))

        SectionTitle("AI spending this month")
        InfoCard(onClick = { nav.navigate("usage") }) {
            Stat("Estimated spend", "${inr(spent)} of ${inr(s.monthlyBudgetInr.toDouble())}")
            Progress((spent / s.monthlyBudgetInr.coerceAtLeast(1)).toFloat())
            Muted("Estimates from token counts. Tap for details.", Modifier.padding(top = 4.dp))
        }
    }
}

@Composable
fun Stat(label: String, value: String) = Row(Modifier.fillMaxWidth().padding(vertical = 3.dp)) {
    Text(label, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f), color = MaterialTheme.colorScheme.onSurfaceVariant)
    Text(value, style = MaterialTheme.typography.bodyMedium)
}

// ================================================================= Library

@Composable
fun LibraryScreen(nav: NavHostController) {
    val app = app()
    val notes by app.db.notes().all().collectAsState(emptyList())
    val threads by app.db.chat().threads().collectAsState(emptyList())
    val memory by app.db.memory().all().collectAsState(emptyList())
    val bookmarks by app.db.learn().bookmarks().collectAsState(emptyList())
    val docs by app.db.workspace().docs().collectAsState(emptyList())
    val lessons by app.db.learn().allLessons().collectAsState(emptyList())
    var q by rememberSaveable { mutableStateOf("") }
    var cat by rememberSaveable { mutableStateOf("All") }
    val cats = listOf("All", "Notes", "Discussions", "Lessons", "Bookmarks", "Documents", "Memory")
    fun hit(vararg s: String) = q.isBlank() || s.any { it.contains(q, ignoreCase = true) }

    Page("Knowledge Library", nav, back = false, actions = {
        IconButton(onClick = { nav.navigate("note/0") }) { Icon(Icons.Filled.Add, "New note") }
    }) { pad ->
        Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 18.dp)) {
            OutlinedTextField(q, { q = it }, Modifier.fillMaxWidth(), placeholder = { Text("Search everything") }, singleLine = true)
            Row(Modifier.padding(vertical = 6.dp).horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                cats.forEach { c -> FilterChip(selected = cat == c, onClick = { cat = c }, label = { Text(c) }) }
            }
            fun show(c: String) = cat == "All" || cat == c

            if (show("Notes")) {
                val list = notes.filter { hit(it.title, it.body, it.category) }
                if (list.isNotEmpty() || cat == "Notes") SectionTitle("Notes")
                list.forEach { n ->
                    InfoCard(Modifier.padding(bottom = 6.dp), onClick = { nav.navigate("note/${n.id}") }) {
                        Text(n.title, style = MaterialTheme.typography.titleSmall)
                        Text(n.category, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                        Muted(n.body.take(140))
                    }
                }
                if (list.isEmpty() && cat == "Notes") Muted("No notes yet. Tap + to write one.")
            }
            if (show("Discussions")) {
                val list = threads.filter { (it.keep || cat == "Discussions") && hit(it.title, it.mode) }
                if (list.isNotEmpty()) SectionTitle(if (cat == "Discussions") "All discussions" else "Kept discussions")
                list.forEach { t ->
                    TextButton(onClick = { nav.navigate("chat/${t.id}") }) { Text("${t.title} · ${shortDate(t.updatedAt)}") }
                }
            }
            if (show("Lessons")) {
                val list = lessons.filter { it.markdown.isNotBlank() && hit(it.title, it.focus, if (q.length > 2) it.markdown else "") }
                if (list.isNotEmpty()) SectionTitle("Saved lessons (offline)")
                list.forEach { l -> TextButton(onClick = { nav.navigate("lesson/${l.id}") }) { Text("L${l.levelNo}.${l.chapterNo}.${l.lessonNo} ${l.title}") } }
            }
            if (show("Bookmarks")) {
                val list = bookmarks.filter { hit(it.sectionTitle, it.excerpt) }
                if (list.isNotEmpty()) SectionTitle("Bookmarks")
                list.forEach { b ->
                    InfoCard(Modifier.padding(bottom = 6.dp), onClick = { nav.navigate("lesson/${b.lessonId}") }) {
                        Text(b.sectionTitle, style = MaterialTheme.typography.titleSmall)
                        Muted(b.excerpt.take(140))
                    }
                }
            }
            if (show("Documents")) {
                val list = docs.filter { hit(it.title, it.section, if (q.length > 2) it.markdown else "") }
                if (list.isNotEmpty()) SectionTitle("Business documents")
                list.forEach { d -> TextButton(onClick = { nav.navigate("doc/${d.id}") }) { Text("${d.title} (${d.section})") } }
            }
            if (show("Memory")) {
                val list = memory.filter { hit(it.text, it.topic, MemoryKind.label(it.kind)) }
                if (list.isNotEmpty() || cat == "Memory") {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        SectionTitle("Learning memory", Modifier.weight(1f))
                        TextButton(onClick = { nav.navigate("memory") }) { Text("Manage") }
                    }
                }
                list.take(if (cat == "Memory") 200 else 8).forEach { m ->
                    Text("${MemoryKind.label(m.kind)}: ${if (m.topic.isNotBlank()) m.topic + " — " else ""}${m.text}", style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(vertical = 2.dp))
                }
            }
            Spacer(Modifier.height(30.dp))
        }
    }
}

@Composable
fun NoteScreen(nav: NavHostController, noteId: Long, lessonId: Long?, projectId: Long?) {
    val app = app()
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    var loaded by remember { mutableStateOf(noteId == 0L) }
    var note by remember { mutableStateOf(Note(title = "", body = "", lessonId = lessonId, projectId = projectId)) }
    var title by rememberSaveable { mutableStateOf("") }
    var body by rememberSaveable { mutableStateOf("") }
    var category by rememberSaveable { mutableStateOf(NoteCategory.NOTE) }
    var menu by remember { mutableStateOf(false) }
    var confirmDelete by remember { mutableStateOf(false) }
    LaunchedEffect(noteId) {
        if (noteId > 0) app.db.notes().get(noteId)?.let { note = it; title = it.title; body = it.body; category = it.category }
        else if (lessonId != null) app.db.learn().lessonNow(lessonId)?.let { if (title.isBlank()) title = "Lesson: ${it.title}" }
        loaded = true
    }
    fun save(then: () -> Unit = {}) = scope.launch {
        if (title.isBlank() && body.isBlank()) { then(); return@launch }
        val id = app.db.notes().upsert(note.copy(title = title.ifBlank { body.lineSequence().first().take(60) }, body = body,
            category = category, updatedAt = System.currentTimeMillis()))
        if (note.id == 0L && id > 0) note = note.copy(id = id)
        then()
    }

    Page(if (noteId == 0L) "New note" else "Note", nav, actions = {
        IconButton(onClick = {
            context.startActivity(Intent.createChooser(Intent(Intent.ACTION_SEND).setType("text/plain")
                .putExtra(Intent.EXTRA_SUBJECT, title).putExtra(Intent.EXTRA_TEXT, "$title\n\n$body"), "Export note"))
        }) { Icon(Icons.Filled.Share, "Export") }
        if (note.id > 0) IconButton(onClick = { confirmDelete = true }) { Icon(Icons.Filled.Delete, "Delete") }
        IconButton(onClick = { save { nav.popBackStack() } }) { Icon(Icons.Filled.Check, "Save") }
    }) { pad ->
        if (!loaded) return@Page
        Column(Modifier.fillMaxSize().padding(pad).padding(horizontal = 18.dp)) {
            OutlinedTextField(title, { title = it }, Modifier.fillMaxWidth(), label = { Text("Title") }, singleLine = true)
            Spacer(Modifier.height(8.dp))
            ExposedDropdownMenuBox(expanded = menu, onExpandedChange = { menu = it }) {
                OutlinedTextField(category, {}, readOnly = true, label = { Text("Category") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(menu) }, modifier = Modifier.menuAnchor().fillMaxWidth())
                androidx.compose.material3.DropdownMenu(expanded = menu, onDismissRequest = { menu = false }) {
                    NoteCategory.all.forEach { c -> DropdownMenuItem(text = { Text(c) }, onClick = { category = c; menu = false }) }
                }
            }
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(body, { body = it }, Modifier.fillMaxWidth().weight(1f), label = { Text("Note") })
            Spacer(Modifier.height(12.dp))
        }
    }
    if (confirmDelete) AlertDialog(
        onDismissRequest = { confirmDelete = false },
        title = { Text("Delete note?") },
        confirmButton = { TextButton(onClick = { scope.launch { app.db.notes().delete(note); confirmDelete = false; nav.popBackStack() } }) { Text("Delete") } },
        dismissButton = { TextButton(onClick = { confirmDelete = false }) { Text("Cancel") } },
    )
}

@Composable
fun MemoryScreen(nav: NavHostController) {
    val app = app()
    val memory by app.db.memory().all().collectAsState(emptyList())
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    var editing by remember { mutableStateOf<MemoryItem?>(null) }
    var confirmClear by remember { mutableStateOf(false) }
    ScrollPage("Learning memory", nav, actions = {
        IconButton(onClick = {
            val text = memory.joinToString("\n") { "[${MemoryKind.label(it.kind)}] ${if (it.topic.isNotBlank()) it.topic + " — " else ""}${it.text}" }
            context.startActivity(Intent.createChooser(Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, text), "Export memory"))
        }) { Icon(Icons.Filled.Share, "Export") }
        IconButton(onClick = { editing = MemoryItem(kind = MemoryKind.INSIGHT, text = "") }) { Icon(Icons.Filled.Add, "Add") }
    }) {
        Muted("What the mentor remembers about your learning and business. It's stored only on this phone and sent (in short form) with AI requests so teaching can build on it. Edit or delete anything.")
        MemoryKind.all.forEach { k ->
            val list = memory.filter { it.kind == k }
            if (list.isNotEmpty()) {
                SectionTitle(MemoryKind.label(k))
                list.forEach { m ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        TextButton(onClick = { editing = m }, modifier = Modifier.weight(1f)) {
                            Text((if (m.topic.isNotBlank()) m.topic + " — " else "") + m.text, style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.fillMaxWidth())
                        }
                        IconButton(onClick = { scope.launch { app.db.memory().delete(m) } }) { Icon(Icons.Filled.Delete, "Delete", tint = MaterialTheme.colorScheme.outline) }
                    }
                }
            }
        }
        if (memory.isEmpty()) EmptyState("Nothing remembered yet", "Use “Save to memory” at the end of a discussion.")
        else {
            Spacer(Modifier.height(16.dp))
            OutlinedButton(onClick = { confirmClear = true }) { Text("Delete all memory") }
        }
    }
    editing?.let { item ->
        var text by remember(item) { mutableStateOf(item.text) }
        var topic by remember(item) { mutableStateOf(item.topic) }
        var kind by remember(item) { mutableStateOf(item.kind) }
        AlertDialog(
            onDismissRequest = { editing = null },
            title = { Text(if (item.id == 0L) "Add memory" else "Edit memory") },
            text = {
                Column {
                    Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        MemoryKind.all.forEach { k -> FilterChip(kind == k, { kind = k }, { Text(MemoryKind.label(k)) }) }
                    }
                    OutlinedTextField(topic, { topic = it }, label = { Text("Topic") }, singleLine = true)
                    OutlinedTextField(text, { text = it }, label = { Text("What to remember") })
                }
            },
            confirmButton = {
                TextButton(enabled = text.isNotBlank(), onClick = {
                    scope.launch { app.db.memory().upsert(item.copy(kind = kind, topic = topic, text = text, updatedAt = System.currentTimeMillis())); editing = null }
                }) { Text("Save") }
            },
            dismissButton = { TextButton(onClick = { editing = null }) { Text("Cancel") } },
        )
    }
    if (confirmClear) AlertDialog(
        onDismissRequest = { confirmClear = false },
        title = { Text("Delete all learning memory?") },
        text = { Text("The mentor will forget what you understood and struggled with. Lessons, notes and projects are not affected.") },
        confirmButton = { TextButton(onClick = { scope.launch { app.db.memory().clear(); confirmClear = false } }) { Text("Delete all") } },
        dismissButton = { TextButton(onClick = { confirmClear = false }) { Text("Cancel") } },
    )
}

// ================================================================= Goals

@Composable
fun GoalsScreen(nav: NavHostController) {
    val app = app()
    val milestones by app.db.workspace().milestones().collectAsState(emptyList())
    val proposals by app.db.workspace().proposals().collectAsState(emptyList())
    val projects by app.db.workspace().projects().collectAsState(emptyList())
    val tasks by app.db.workspace().allTasks().collectAsState(emptyList())
    val scope = rememberCoroutineScope()
    var adding by remember { mutableStateOf(false) }

    ScrollPage("Goals & Projects", nav, back = false, actions = {
        IconButton(onClick = { adding = true }) { Icon(Icons.Filled.Add, "Add milestone") }
    }) {
        val pending = proposals.filter { it.status == "PENDING" }
        if (pending.isNotEmpty()) {
            SectionTitle("Waiting for your approval")
            Muted("AI suggestions never change your roadmap on their own.")
            pending.forEach { p ->
                InfoCard(Modifier.padding(top = 8.dp)) {
                    Text(p.title, style = MaterialTheme.typography.titleMedium)
                    projects.firstOrNull { it.id == p.projectId }?.let { Chip(it.name) }
                    if (p.detail.isNotBlank()) Rich(p.detail, MaterialTheme.typography.bodyMedium)
                    if (p.rationale.isNotBlank()) Muted("Why: ${p.rationale}")
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 6.dp)) {
                        Button(onClick = { scope.launch { app.roadmap.approve(p) } }) { Text("Approve") }
                        OutlinedButton(onClick = { scope.launch { app.roadmap.reject(p) } }) { Text("Reject") }
                    }
                }
            }
        }
        SectionTitle("Official roadmap")
        if (milestones.isEmpty()) Muted("No milestones yet. Add your own with +, or approve suggestions from the Business Analyst or Project Mentor.")
        milestones.forEach { m ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(m.done, { scope.launch { app.db.workspace().upsertMilestone(m.copy(done = it, doneAt = if (it) System.currentTimeMillis() else 0)) } })
                Column(Modifier.weight(1f)) {
                    Text(m.title, style = MaterialTheme.typography.bodyLarge)
                    val proj = projects.firstOrNull { it.id == m.projectId }?.name
                    Muted(listOfNotNull(proj, "approved ${shortDate(m.approvedAt)}").joinToString(" · "))
                }
                IconButton(onClick = { scope.launch { app.db.workspace().deleteMilestone(m) } }) { Icon(Icons.Filled.Delete, "Delete", tint = MaterialTheme.colorScheme.outline) }
            }
        }
        SectionTitle("Open tasks")
        val open = tasks.filter { !it.done }
        if (open.isEmpty()) Muted("No open tasks. Add tasks inside a project.")
        open.take(20).forEach { t ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(false, { scope.launch { app.roadmap.toggleTask(t) } })
                TextButton(onClick = { nav.navigate("project/${t.projectId}") }, modifier = Modifier.weight(1f)) {
                    Text("${t.title}  ·  ${projects.firstOrNull { it.id == t.projectId }?.name ?: ""}", modifier = Modifier.fillMaxWidth(),
                        style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
        SectionTitle("Projects")
        projects.forEach { p ->
            TextButton(onClick = { nav.navigate("project/${p.id}") }) { Text("${p.name} — ${p.progress}%") }
        }
    }
    if (adding) {
        var title by remember { mutableStateOf("") }
        var detail by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { adding = false },
            title = { Text("New milestone") },
            text = {
                Column {
                    OutlinedTextField(title, { title = it }, label = { Text("Milestone") }, singleLine = true)
                    OutlinedTextField(detail, { detail = it }, label = { Text("Details (optional)") })
                }
            },
            confirmButton = {
                TextButton(enabled = title.isNotBlank(), onClick = {
                    scope.launch { app.db.workspace().upsertMilestone(com.rithik.academy.data.Milestone(title = title.trim(), detail = detail.trim())); adding = false }
                }) { Text("Add") }
            },
            dismissButton = { TextButton(onClick = { adding = false }) { Text("Cancel") } },
        )
    }
}
