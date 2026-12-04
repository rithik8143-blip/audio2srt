package com.rithik.academy.ui

import android.content.Intent
import androidx.compose.foundation.horizontalScroll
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
import com.rithik.academy.data.MemoryItem
import com.rithik.academy.data.MemoryKind
import com.rithik.academy.data.Note
import com.rithik.academy.data.NoteCategory
import com.rithik.academy.engine.Competency
import com.rithik.academy.engine.SearchDoc
import com.rithik.academy.engine.SearchIndex
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

// ================================================================= Analytics

@Composable
fun AnalyticsScreen(nav: NavHostController) {
    val app = app()
    val s by app.prefs.flow.collectAsState()
    val states by app.db.offline().lessonStates().collectAsState(emptyList())
    val chapters by app.db.learn().chapterProgress().collectAsState(emptyList())
    val sessions by app.db.learn().sessions().collectAsState(emptyList())
    val attempts by app.db.offline().attempts().collectAsState(emptyList())
    val answers by app.db.offline().answers().collectAsState(emptyList())
    val sims by app.db.offline().simRuns().collectAsState(emptyList())
    val reflections by app.db.offline().reflections().collectAsState(emptyList())
    val revision by app.db.offline().openRevision().collectAsState(emptyList())
    val tasks by app.db.workspace().allTasks().collectAsState(emptyList())
    val milestones by app.db.workspace().milestones().collectAsState(emptyList())
    val docs by app.db.workspace().docs().collectAsState(emptyList())

    // Evidence: auto-marked answers + finished simulation decision quality (counts toward decision-making).
    val evidence = answers.filter { it.correct >= 0 }.map { Competency.Evidence(it.competency, it.score, it.maxScore) } +
        sims.filter { it.finished && it.maxQuality > 0 }.map { Competency.Evidence("DECISION_MAKING", it.quality.toDouble(), it.maxQuality.toDouble()) }
    val profile = Competency.profile(evidence)

    ScrollPage("Analytics", nav, back = false) {
        SectionTitle("Learning progress")
        InfoCard {
            Stat("Unlocked level", "${s.unlockedLevel} of 12")
            Stat("Chapters completed", "${chapters.count { it.completed }} of 120")
            Stat("Lessons completed", "${states.count { it.completed }}")
            Stat("Study time recorded", "${sessions.sumOf { it.minutes }} min over ${sessions.map { it.day }.distinct().size} days")
            Stat("Quizzes and tests", "${attempts.size} (${attempts.count { it.passed }} passed)")
            Stat("Level exams", attempts.filter { it.kind == "LEVEL" }.let { e -> "${e.size} taken, ${e.count { it.passed }} passed" })
            Stat("Written reflections & assignments", "${reflections.size}")
            Stat("Simulations finished", "${sims.count { it.finished }}")
        }

        SectionTitle("Entrepreneurial competency profile")
        Muted("Scores are the share of auto-marked answers you got right in each skill (plus simulation decisions for decision-making). A score appears only after ${Competency.MIN_EVIDENCE}+ pieces of evidence. Self-assessed written work is not scored.")
        profile.forEach { c ->
            Row(Modifier.fillMaxWidth().padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(c.label, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
                Text(c.percent?.let { "$it%" } ?: "—", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.secondary)
            }
            if (c.percent != null) Progress(c.percent / 100f)
            Muted(if (c.evidence == 0) "No evidence yet" else "${c.evidence} pieces of evidence · ${"%.1f".format(c.points)}/${"%.1f".format(c.maxPoints)} points")
        }

        SectionTitle("Revision needed")
        if (revision.isEmpty()) Muted("Nothing to revise right now.")
        else {
            revision.groupBy { it.reason }.keys.take(10).forEach { Text("• $it", style = MaterialTheme.typography.bodyMedium) }
            TextButton(onClick = { nav.navigate("revision") }) { Text("Open revision plan") }
        }

        SectionTitle("Business execution")
        InfoCard {
            Stat("Tasks done", "${tasks.count { it.done }} of ${tasks.size}")
            Stat("Approved milestones", "${milestones.count { it.done }} done of ${milestones.size}")
            Stat("Workspace documents with content", "${docs.count { it.markdown.length > 200 }}")
        }
        Muted("These measure learning and execution — not revenue or business success. Track real-world results (audience, sales, profit) from your platforms and bank, and compare them here only as your own notes.",
            Modifier.padding(top = 6.dp))
    }
}

@Composable
fun Stat(label: String, value: String) = Row(Modifier.fillMaxWidth().padding(vertical = 3.dp)) {
    Text(label, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f), color = MaterialTheme.colorScheme.onSurfaceVariant)
    Text(value, style = MaterialTheme.typography.bodyMedium)
}

// ================================================================= Library (offline search)

@Composable
fun LibraryScreen(nav: NavHostController) {
    val app = app()
    val notes by app.db.notes().all().collectAsState(emptyList())
    val docs by app.db.workspace().docs().collectAsState(emptyList())
    val imported by app.db.offline().documents().collectAsState(emptyList())
    val bookmarks by app.db.learn().bookmarks().collectAsState(emptyList())
    val reflections by app.db.offline().reflections().collectAsState(emptyList())
    var q by rememberSaveable { mutableStateOf("") }
    var cat by rememberSaveable { mutableStateOf("All") }
    val cats = listOf("All", "Lessons", "Concepts", "Cases", "Notes", "Business", "Documents", "Reflections")

    // Index rebuilds when your data changes; bundled content is always included.
    var index by remember { mutableStateOf<SearchIndex?>(null) }
    LaunchedEffect(notes, docs, imported, reflections) {
        index = withContext(Dispatchers.Default) {
            val c = app.content
            val out = ArrayList<SearchDoc>()
            app.curriculum.levels.forEach { lv -> (1..10).forEach { ch ->
                c.chapter(lv.no, ch)?.let { cc ->
                    cc.lessons.forEach { l -> out += SearchDoc("Lessons", "${l.key} ${l.title}", "lesson/${l.key}", l.sections.joinToString("\n") { it.title + "\n" + it.body }, 2) }
                    cc.cases.forEachIndexed { i, k -> out += SearchDoc("Cases", k.title, "case/${lv.no}/$ch?i=$i", k.body) }
                }
            } }
            c.glossary.forEach { k -> out += SearchDoc("Concepts", k.term, "concept/${k.id}", "${k.def}\n${k.explain}\n${k.example}", 5) }
            c.templates.forEach { t -> out += SearchDoc("Business", "Template: ${t.title}", "templates", t.body) }
            notes.forEach { n -> out += SearchDoc("Notes", n.title, "note/${n.id}", n.body + " " + n.category) }
            docs.forEach { d -> out += SearchDoc("Business", d.title, "doc/${d.id}", d.markdown + " " + d.section) }
            reflections.forEach { r -> out += SearchDoc("Reflections", r.prompt.take(80), "", r.text) }
            imported.forEach { d -> out += SearchDoc("Documents", d.title, "reader/${d.id}", (app.documents.text(d) ?: "").take(300_000)) }
            SearchIndex(out)
        }
    }
    val hits = remember(q, index, cat) { index?.search(q, 80)?.filter { cat == "All" || it.doc.kind == cat } ?: emptyList() }

    Page("Knowledge Library", nav, back = false, actions = {
        IconButton(onClick = { nav.navigate("note/0") }) { Icon(Icons.Filled.Add, "New note") }
    }) { pad ->
        Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 18.dp)) {
            OutlinedTextField(q, { q = it }, Modifier.fillMaxWidth(), placeholder = { Text("Search lessons, concepts, notes, documents…") }, singleLine = true)
            Row(Modifier.padding(vertical = 6.dp).horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                cats.forEach { c -> FilterChip(selected = cat == c, onClick = { cat = c }, label = { Text(c) }) }
            }
            if (q.isNotBlank()) {
                if (index == null) Busy("Building the offline index…")
                else if (hits.isEmpty()) Muted("No results for “$q”.")
                hits.forEach { h ->
                    InfoCard(Modifier.padding(bottom = 6.dp), onClick = { if (h.doc.route.isNotBlank()) nav.navigate(h.doc.route) }) {
                        Text(h.doc.kind, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                        Text(h.doc.title, style = MaterialTheme.typography.titleSmall)
                        Muted(h.snippet)
                    }
                }
            } else {
                Muted("Try: revenue, profit, cash flow, CAC, LTV, market demand, product-market fit, branding, positioning, marketing, consumer psychology, strategy.")
                SectionTitle("Browse")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = { nav.navigate("glossary") }) { Text("Concepts") }
                    OutlinedButton(onClick = { nav.navigate(Tab.RESOURCES.route) }) { Text("Documents") }
                    OutlinedButton(onClick = { nav.navigate("memory") }) { Text("Memory") }
                }
                SectionTitle("Notes")
                if (notes.isEmpty()) Muted("No notes yet. Tap + to write one.")
                notes.take(30).forEach { n ->
                    InfoCard(Modifier.padding(bottom = 6.dp), onClick = { nav.navigate("note/${n.id}") }) {
                        Text(n.title, style = MaterialTheme.typography.titleSmall)
                        Text(n.category + (n.ref?.let { " · $it" } ?: ""), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                        Muted(n.body.take(140))
                    }
                }
                val lessonMarks = bookmarks.filter { it.lessonId == -1L }
                if (lessonMarks.isNotEmpty()) {
                    SectionTitle("Bookmarks")
                    lessonMarks.forEach { b ->
                        val key = b.sectionTitle.substringBefore(" › ")
                        InfoCard(Modifier.padding(bottom = 6.dp), onClick = { nav.navigate("lesson/$key") }) {
                            Text(b.sectionTitle, style = MaterialTheme.typography.titleSmall)
                            Muted(b.excerpt.take(140))
                        }
                    }
                }
                SectionTitle("Archive")
                TextButton(onClick = { nav.navigate("archive") }) { Text("Earlier AI conversations and lessons (read-only)") }
            }
            Spacer(Modifier.height(30.dp))
        }
    }
}

@Composable
fun NoteScreen(nav: NavHostController, noteId: Long, ref: String?, projectId: Long?) {
    val app = app()
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    var loaded by remember { mutableStateOf(noteId == 0L) }
    var note by remember { mutableStateOf(Note(title = "", body = "", projectId = projectId, ref = ref)) }
    var title by rememberSaveable { mutableStateOf("") }
    var body by rememberSaveable { mutableStateOf("") }
    var category by rememberSaveable { mutableStateOf(NoteCategory.NOTE) }
    var menu by remember { mutableStateOf(false) }
    var confirmDelete by remember { mutableStateOf(false) }
    LaunchedEffect(noteId) {
        if (noteId > 0) app.db.notes().get(noteId)?.let { note = it; title = it.title; body = it.body; category = it.category }
        else if (ref != null && ref.startsWith("lesson:") && title.isBlank()) app.content.lesson(ref.removePrefix("lesson:"))?.let { title = "Lesson: ${it.title}" }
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
        Muted("What the app remembers about your learning and business: concepts you missed in assessments are added automatically, and you can add your own. Stored only on this phone. Edit or delete anything.")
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
        if (memory.isEmpty()) EmptyState("Nothing remembered yet", "Missed questions add revision notes here; you can also add entries with +.")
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
            Muted("Earlier AI suggestions never change your roadmap on their own.")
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
        if (milestones.isEmpty()) Muted("No milestones yet. Add your own with +. Lessons and the audit report suggest good first milestones.")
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
