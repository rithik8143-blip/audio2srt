package com.rithik.academy.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.rithik.academy.data.Bookmark
import com.rithik.academy.mentor.Csv
import com.rithik.academy.mentor.LearnService
import com.rithik.academy.mentor.MentorMode
import com.rithik.academy.mentor.SessionStep
import com.rithik.academy.text.Markdown
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.launch

// ================================================================= Dashboard + curriculum

@Composable
fun LearnHome(nav: NavHostController) {
    val app = app()
    val s by app.prefs.flow.collectAsState()
    val chapters by app.db.learn().chapterProgress().collectAsState(emptyList())
    val lessons by app.db.learn().allLessons().collectAsState(emptyList())
    val sessions by app.db.learn().sessions().collectAsState(emptyList())
    val milestones by app.db.workspace().milestones().collectAsState(emptyList())
    val proposals by app.db.workspace().proposals().collectAsState(emptyList())
    val assessments by app.db.learn().assessments().collectAsState(emptyList())
    val keys by app.secrets.changes.collectAsState()
    val scope = rememberCoroutineScope()
    val configured = remember(keys) { app.ai.configured() }

    val level = app.curriculum.level(s.currentLevel)
    val chapter = app.curriculum.chapter(s.currentLevel, s.currentChapter)
    val chapterLessons = lessons.filter { it.levelNo == s.currentLevel && it.chapterNo == s.currentChapter }
    val nextLesson = chapterLessons.firstOrNull { !it.completed }
    val today = LearnService.today()
    val todayMinutes = sessions.filter { it.day == today }.sumOf { it.minutes }
    val open = sessions.firstOrNull { it.finishedAt == 0L }

    ScrollPage("Business Academy", nav, back = false) {
        Text("Learn deeply. Think independently.\nBuild practically. Improve continuously.",
            style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 6.dp))

        if (configured.isEmpty()) {
            InfoCard(onClick = { nav.navigate("settings") }) {
                Text("Connect an AI provider", style = MaterialTheme.typography.titleMedium)
                Muted("Lessons, mentoring and the audit need an AI. Add your own API key in Settings (Gemini has a free tier). Everything else works offline.")
            }
            Spacer(Modifier.height(10.dp))
        }
        if (!s.auditDone) {
            InfoCard(onClick = {
                scope.launch {
                    val id = if (s.auditThreadId > 0 && app.db.chat().threadNow(s.auditThreadId) != null) s.auditThreadId
                    else app.mentor.createThread(MentorMode.AUDIT, "Initial business audit").also { id -> app.prefs.update { it.copy(auditThreadId = id) } }
                    nav.navigate("chat/$id")
                }
            }) {
                Chip("Step 1")
                Spacer(Modifier.height(6.dp))
                Text("Initial business audit", style = MaterialTheme.typography.titleMedium)
                Muted("A one-question-at-a-time interview about where your business stands. It ends with a Business Assessment Report saved in your workspace. Then Level 1 begins.")
            }
            Spacer(Modifier.height(10.dp))
        }

        SectionTitle("Today")
        InfoCard(onClick = { nav.navigate("session") }) {
            Text("Level ${level.no} · Chapter ${chapter.no}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
            Text(chapter.title, style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(4.dp))
            Muted(when {
                nextLesson != null -> "Next lesson: ${nextLesson.title}"
                chapterLessons.isEmpty() -> "Lessons for this chapter haven't been planned yet."
                else -> "All lessons in this chapter are complete."
            })
            Spacer(Modifier.height(10.dp))
            Progress(todayMinutes / 60f)
            Spacer(Modifier.height(4.dp))
            Muted("$todayMinutes of 60 minutes today")
            Spacer(Modifier.height(10.dp))
            Button(onClick = { nav.navigate("session") }) { Text(if (open != null) "Resume session" else "Start today's session") }
        }

        SectionTitle("Progress")
        val levelLessons = lessons.filter { it.levelNo == s.currentLevel }
        val chaptersDone = chapters.count { it.levelNo == s.currentLevel && it.completed }
        InfoCard {
            Text("Level ${level.no}: ${level.title}", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            Progress(chaptersDone / 10f)
            Spacer(Modifier.height(4.dp))
            Muted("$chaptersDone of 10 chapters · ${levelLessons.count { it.completed }} lessons completed")
        }

        val upcoming = milestones.filter { !it.done }.take(3)
        val pending = proposals.count { it.status == "PENDING" }
        if (upcoming.isNotEmpty() || pending > 0) {
            SectionTitle("Business")
            InfoCard(onClick = { nav.navigate(Tab.GOALS.route) }) {
                if (pending > 0) Text("$pending AI recommendation${if (pending > 1) "s" else ""} waiting for your approval",
                    style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.secondary)
                upcoming.forEach { Text("• ${it.title}", style = MaterialTheme.typography.bodyMedium) }
            }
        }

        SectionTitle("Competency")
        InfoCard(onClick = { nav.navigate(Tab.ANALYTICS.route) }) {
            val quizzes = assessments.filter { it.scope == "QUIZ" }
            if (quizzes.isEmpty()) Muted("No assessments yet. Your first evaluation happens in the last 5 minutes of a daily session.")
            else {
                val pct = quizzes.take(10).let { q -> q.sumOf { it.score } * 100 / q.sumOf { it.maxScore }.coerceAtLeast(1) }
                Text("Recent evaluations: $pct%", style = MaterialTheme.typography.titleMedium)
                Muted("Average of your last ${minOf(10, quizzes.size)} session evaluations. The full 10-skill competency profile comes with the assessment system.")
            }
        }

        SectionTitle("Curriculum")
        app.curriculum.levels.forEach { lv ->
            val done = chapters.count { it.levelNo == lv.no && it.completed }
            val locked = lv.no > s.unlockedLevel
            InfoCard(Modifier.padding(bottom = 8.dp), onClick = { nav.navigate("level/${lv.no}") }) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("Level ${lv.no}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.secondary)
                        Text(lv.title, style = MaterialTheme.typography.titleMedium)
                    }
                    if (locked) Icon(Icons.Filled.Lock, "Locked", tint = MaterialTheme.colorScheme.outline)
                    else if (done == 10) Icon(Icons.Filled.CheckCircle, "Complete", tint = MaterialTheme.colorScheme.secondary)
                }
                if (!locked && done > 0) { Spacer(Modifier.height(6.dp)); Progress(done / 10f) }
            }
        }
    }
}

@Composable
fun LevelScreen(nav: NavHostController, levelNo: Int) {
    val app = app()
    val s by app.prefs.flow.collectAsState()
    val chapters by app.db.learn().chapterProgress().collectAsState(emptyList())
    val assessments by app.db.learn().assessments().collectAsState(emptyList())
    val scope = rememberCoroutineScope()
    val lv = app.curriculum.level(levelNo)
    val locked = levelNo > s.unlockedLevel
    val allDone = lv.chapters.all { c -> chapters.any { it.levelNo == levelNo && it.chapterNo == c.no && it.completed } }

    ScrollPage("Level $levelNo", nav) {
        Text(lv.title, style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(6.dp))
        Rich(lv.summary)
        if (locked) {
            Spacer(Modifier.height(12.dp))
            InfoCard {
                Text("Locked", style = MaterialTheme.typography.titleMedium)
                Muted("Opens after you pass the Level ${levelNo - 1} examination. Time spent alone never unlocks a level. You can still read the outline below.")
            }
        }
        SectionTitle("Prerequisites")
        Rich(lv.prerequisites, MaterialTheme.typography.bodyMedium)
        SectionTitle("Learning objectives")
        lv.objectives.forEach { Rich("• $it", MaterialTheme.typography.bodyMedium) }
        SectionTitle("How you'll be assessed")
        lv.assessment.forEach { Rich("• $it", MaterialTheme.typography.bodyMedium) }

        SectionTitle("Chapters")
        lv.chapters.forEach { c ->
            val cp = chapters.firstOrNull { it.levelNo == levelNo && it.chapterNo == c.no }
            val current = s.currentLevel == levelNo && s.currentChapter == c.no
            InfoCard(Modifier.padding(bottom = 8.dp), onClick = { nav.navigate("chapter/$levelNo/${c.no}") }) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("${c.no}. ${c.title}", style = MaterialTheme.typography.titleMedium)
                        Muted(c.summary)
                    }
                    when {
                        cp?.completed == true -> Icon(Icons.Filled.CheckCircle, "Done", tint = MaterialTheme.colorScheme.secondary)
                        current -> Chip("Current")
                    }
                }
            }
        }

        if (!locked) {
            SectionTitle("Level examination")
            val results = assessments.filter { it.scope == "LEVEL" && it.levelNo == levelNo }
            InfoCard {
                Muted("10 questions (concepts, your business, scenarios), scored with clear criteria. Pass mark 70%. If you don't pass you get a revision plan and can try again — no penalty.")
                results.forEach { r ->
                    Text("${shortDate(r.createdAt)}: ${r.score}/${r.maxScore} — ${if (r.passed) "passed" else "not yet"}",
                        style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 6.dp))
                }
                Spacer(Modifier.height(10.dp))
                Button(enabled = allDone, onClick = {
                    scope.launch {
                        val id = app.mentor.createThread(MentorMode.LEVEL_EXAM, "Level $levelNo examination", "level:$levelNo")
                        nav.navigate("chat/$id")
                    }
                }) { Text(if (results.isEmpty()) "Start examination" else "Take it again") }
                if (!allDone) Muted("Available when all 10 chapters are complete.", Modifier.padding(top = 6.dp))
            }
        }
    }
}

@Composable
fun ChapterScreen(nav: NavHostController, levelNo: Int, chapterNo: Int) {
    val app = app()
    val s by app.prefs.flow.collectAsState()
    val lessons by app.db.learn().lessons(levelNo, chapterNo).collectAsState(emptyList())
    val busy by app.mentor.busy.collectAsState()
    val errors by app.mentor.errors.collectAsState()
    val lv = app.curriculum.level(levelNo)
    val c = app.curriculum.chapter(levelNo, chapterNo)
    val key = "outline:$levelNo:$chapterNo"
    val locked = levelNo > s.unlockedLevel

    ScrollPage("Chapter $chapterNo", nav) {
        Text("Level $levelNo · ${lv.title}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
        Text(c.title, style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(6.dp))
        Rich(c.summary)
        Spacer(Modifier.height(10.dp))
        if (!locked && !(s.currentLevel == levelNo && s.currentChapter == chapterNo)) {
            OutlinedButton(onClick = { app.learn.setCurrent(levelNo, chapterNo) }) { Text("Study this chapter next") }
        }

        SectionTitle("Lessons")
        when {
            locked -> Muted("This level is locked.")
            lessons.isEmpty() -> {
                Muted("The AI plans 3–5 lessons for this chapter, then writes each one in full when you open it. Saved lessons work offline.")
                Spacer(Modifier.height(8.dp))
                if (key in busy) Busy("Planning lessons…") else Button(onClick = { app.mentor.generateOutline(levelNo, chapterNo) }) { Text("Plan lessons") }
            }
            else -> lessons.forEach { l ->
                InfoCard(Modifier.padding(bottom = 8.dp), onClick = { nav.navigate("lesson/${l.id}") }) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("${l.lessonNo}. ${l.title}", style = MaterialTheme.typography.titleMedium)
                            Muted(l.focus)
                            if (l.markdown.isBlank()) Text("Not written yet", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.outline)
                        }
                        if (l.completed) Icon(Icons.Filled.CheckCircle, "Done", tint = MaterialTheme.colorScheme.secondary)
                    }
                }
            }
        }
        errors[key]?.let { ErrorBox(it, onRetry = { app.mentor.generateOutline(levelNo, chapterNo) }, onDismiss = { app.mentor.clearError(key) }) }
    }
}

// ================================================================= Reader

@Composable
fun ReaderScreen(nav: NavHostController, lessonId: Long) {
    val app = app()
    val lessonOrNull by app.db.learn().lesson(lessonId).collectAsState(null)
    val busy by app.mentor.busy.collectAsState()
    val errors by app.mentor.errors.collectAsState()
    val bookmarks by app.db.learn().bookmarksFor(lessonId).collectAsState(emptyList())
    val notes by app.db.notes().forLesson(lessonId).collectAsState(emptyList())
    val threads by app.db.chat().threads().collectAsState(emptyList())
    val scope = rememberCoroutineScope()
    var confirmRegen by remember { mutableStateOf(false) }
    val l = lessonOrNull ?: return Page("Lesson", nav) {}
    val key = "lesson:$lessonId"
    LaunchedEffect(lessonId) { app.db.learn().touchLesson(lessonId, System.currentTimeMillis()) }

    val sections = remember(l.markdown) { Markdown.sections(l.markdown) }
    val done = remember(l.sectionsDone) { Csv.read(l.sectionsDone) }

    Page("Lesson ${l.lessonNo}", nav, actions = {
        if (l.markdown.isNotBlank()) IconButton(onClick = { confirmRegen = true }) { Icon(Icons.Filled.Refresh, "Rewrite lesson") }
    }) { pad ->
        LazyColumn(Modifier.fillMaxSize().padding(pad).padding(horizontal = 18.dp)) {
            item {
                Text("Level ${l.levelNo} · Chapter ${l.chapterNo} · ${app.curriculum.chapter(l.levelNo, l.chapterNo).title}",
                    style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
                Text(l.title, style = MaterialTheme.typography.headlineSmall)
                Muted(l.focus, Modifier.padding(top = 4.dp, bottom = 8.dp))
                if (l.markdown.isNotBlank()) {
                    Text("AI-written by ${l.model}. References marked “AI-suggested” must be verified.",
                        style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.outline)
                    Spacer(Modifier.height(6.dp))
                    Progress(if (sections.isEmpty()) 0f else sections.count { it.title in done } / sections.size.toFloat())
                    Muted("${sections.count { it.title in done }} of ${sections.size} sections read", Modifier.padding(top = 4.dp))
                }
            }
            if (l.markdown.isBlank() || key in busy) item {
                Spacer(Modifier.height(16.dp))
                if (key in busy) Busy("Writing your lesson… this can take a minute.")
                else {
                    Muted("This lesson hasn't been written yet. The AI writes a full textbook-style lesson (about 20–30 minutes of reading, split into sections you can finish across days) and saves it for offline reading.")
                    Spacer(Modifier.height(10.dp))
                    Button(onClick = { app.mentor.generateLesson(lessonId) }) { Text("Write this lesson") }
                }
                errors[key]?.let { Spacer(Modifier.height(8.dp)); ErrorBox(it, { app.mentor.generateLesson(lessonId) }, { app.mentor.clearError(key) }) }
            }
            if (key !in busy) items(sections) { sec ->
                val isDone = sec.title in done
                val marked = bookmarks.any { it.sectionTitle == sec.title }
                Column(Modifier.padding(top = 18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(sec.title, style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
                        IconButton(onClick = {
                            scope.launch {
                                bookmarks.firstOrNull { it.sectionTitle == sec.title }?.let { app.db.learn().deleteBookmark(it) }
                                    ?: app.db.learn().addBookmark(Bookmark(lessonId = lessonId, sectionTitle = sec.title, excerpt = sec.body.take(240)))
                            }
                        }) { Icon(if (marked) Icons.Filled.Star else Icons.Outlined.Star, "Bookmark", tint = MaterialTheme.colorScheme.secondary) }
                    }
                    SelectionContainer { MarkdownView(sec.body) }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = isDone, onCheckedChange = { scope.launch { app.learn.toggleSection(l, sec.title) } })
                        Text(if (isDone) "Read" else "Mark as read", style = MaterialTheme.typography.labelLarge)
                        Spacer(Modifier.weight(1f))
                        TextButton(onClick = { nav.navigate("note/0?lesson=$lessonId") }) { Icon(Icons.Filled.Edit, null); Spacer(Modifier.width(4.dp)); Text("Note") }
                    }
                    HorizontalDivider()
                }
            }
            item {
                if (l.markdown.isNotBlank()) {
                    Spacer(Modifier.height(16.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(onClick = {
                            scope.launch {
                                val id = app.mentor.threadFor(MentorMode.TUTOR, "Questions: ${l.title}", "lesson:$lessonId")
                                nav.navigate("chat/$id")
                            }
                        }) { Text("Ask the tutor") }
                        OutlinedButton(onClick = { scope.launch { app.learn.setLessonCompleted(l, !l.completed) } }) {
                            if (l.completed) Icon(Icons.Filled.Check, null)
                            Text(if (l.completed) " Completed" else "Mark lesson complete")
                        }
                    }
                }
                val discussions = threads.filter { it.contextRef == "lesson:$lessonId" }
                if (discussions.isNotEmpty()) {
                    SectionTitle("Discussions on this lesson")
                    discussions.forEach { t ->
                        TextButton(onClick = { nav.navigate("chat/${t.id}") }) { Text("${MentorMode.of(t.mode).label} · ${dateTime(t.updatedAt)}") }
                    }
                }
                if (notes.isNotEmpty()) {
                    SectionTitle("Your notes")
                    notes.forEach { n ->
                        InfoCard(Modifier.padding(bottom = 6.dp), onClick = { nav.navigate("note/${n.id}") }) {
                            Text(n.title, style = MaterialTheme.typography.titleSmall)
                            Muted(n.body.take(160))
                        }
                    }
                }
                Spacer(Modifier.height(40.dp))
            }
        }
    }
    if (confirmRegen) AlertDialog(
        onDismissRequest = { confirmRegen = false },
        title = { Text("Rewrite this lesson?") },
        text = { Text("The AI writes a fresh version (this costs another request). Your notes and bookmarks stay; section ticks reset.") },
        confirmButton = { TextButton(onClick = { confirmRegen = false; app.mentor.generateLesson(lessonId) }) { Text("Rewrite") } },
        dismissButton = { TextButton(onClick = { confirmRegen = false }) { Text("Cancel") } },
    )
}

// ================================================================= Daily session

@Composable
fun SessionScreen(nav: NavHostController) {
    val app = app()
    val scope = rememberCoroutineScope()
    var sessionId by remember { mutableLongStateOf(0L) }
    LaunchedEffect(Unit) { sessionId = app.learn.startOrResume() }
    val session by remember(sessionId) { if (sessionId > 0) app.db.learn().session(sessionId) else flowOf(null) }.collectAsState(null)
    val lessonFlow = remember(session?.lessonId) { session?.lessonId?.let { app.db.learn().lesson(it) } ?: flowOf(null) }
    val lesson by lessonFlow.collectAsState(null)

    ScrollPage("Today's session", nav) {
        val ss = session ?: run { Busy("Opening your session…"); return@ScrollPage }
        val doneSteps = Csv.read(ss.stepsDone)
        val ch = app.curriculum.chapter(ss.levelNo, ss.chapterNo)
        Text("Level ${ss.levelNo} · ${ch.title}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
        Text(lesson?.title ?: "No lesson planned yet", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(6.dp))
        Muted("One hour, six parts. Do them in any order and stop whenever you need to — the session waits for you, even if you come back another day.")
        Spacer(Modifier.height(10.dp))
        Progress(ss.minutes / 60f)
        Muted("${ss.minutes} of 60 minutes", Modifier.padding(top = 4.dp))

        if (lesson == null) {
            Spacer(Modifier.height(12.dp))
            InfoCard(onClick = { nav.navigate("chapter/${ss.levelNo}/${ss.chapterNo}") }) {
                Text("Plan this chapter first", style = MaterialTheme.typography.titleMedium)
                Muted("Open the chapter and tap “Plan lessons”. Then come back here.")
            }
            Spacer(Modifier.height(8.dp))
            OutlinedButton(onClick = { scope.launch { sessionId = 0; app.learn.finish(ss); sessionId = app.learn.startOrResume() } }) {
                Text("Refresh session")
            }
            return@ScrollPage
        }
        val l = lesson!!

        SectionTitle("Steps")
        SessionStep.values().forEach { step ->
            val isDone = step.name in doneSteps
            InfoCard(Modifier.padding(bottom = 8.dp), onClick = {
                scope.launch {
                    if (step.mode == null) nav.navigate("lesson/${l.id}")
                    else nav.navigate("chat/" + app.mentor.threadFor(step.mode, "${step.label}: ${l.title}", "lesson:${l.id}"))
                }
            }) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = isDone, onCheckedChange = { scope.launch { app.learn.toggleStep(ss, step) } })
                    Column(Modifier.weight(1f)) {
                        Text(step.label, style = MaterialTheme.typography.titleMedium)
                        Muted("${step.minutes} min · " + when (step) {
                            SessionStep.CONCEPT -> "read the next sections of the lesson"
                            SessionStep.SOCRATIC -> "reason it out through questions"
                            SessionStep.CASE -> "a real company through today's idea"
                            SessionStep.ASSIGNMENT -> "apply it to your business"
                            SessionStep.SIMULATION -> "decide under realistic pressure"
                            SessionStep.EVALUATION -> "a quick, fair check"
                        })
                    }
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = {
                scope.launch { app.learn.finish(ss); nav.popBackStack() }
            }) { Text("Finish for today") }
            OutlinedButton(onClick = { scope.launch { app.learn.setLessonCompleted(l, !l.completed) } }) {
                Text(if (l.completed) "Lesson completed ✓" else "Lesson complete")
            }
        }
        Muted("Finishing saves your minutes. Tip: in each discussion, use “Save to memory” so future lessons build on what you learned.",
            Modifier.padding(top = 8.dp))
    }
}
