package com.rithik.academy.ui

import com.rithik.academy.content.ContentAudit

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Star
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
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.rithik.academy.data.Bookmark
import com.rithik.academy.engine.Exams
import com.rithik.academy.mentor.Csv
import com.rithik.academy.mentor.LearnService
import com.rithik.academy.mentor.SessionStep
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.launch

// ================================================================= Dashboard + curriculum

@Composable
fun LearnHome(nav: NavHostController) {
    val app = app()
    val s by app.prefs.flow.collectAsState()
    val chapters by app.db.learn().chapterProgress().collectAsState(emptyList())
    val states by app.db.offline().lessonStates().collectAsState(emptyList())
    val sessions by app.db.learn().sessions().collectAsState(emptyList())
    val milestones by app.db.workspace().milestones().collectAsState(emptyList())
    val attempts by app.db.offline().attempts().collectAsState(emptyList())
    val revision by app.db.offline().openRevision().collectAsState(emptyList())

    val level = app.curriculum.level(s.currentLevel)
    val chapter = app.curriculum.chapter(s.currentLevel, s.currentChapter)
    val chContent = remember(s.currentLevel, s.currentChapter) { app.content.chapter(s.currentLevel, s.currentChapter) }
    val done = states.filter { it.completed }.map { it.lessonKey }.toSet()
    val next = chContent?.lessons?.firstOrNull { it.key !in done }
    val today = LearnService.today()
    val todayMinutes = sessions.filter { it.day == today }.sumOf { it.minutes }
    val open = sessions.firstOrNull { it.finishedAt == 0L }

    ScrollPage("Business Academy", nav, back = false) {
        Text("Learn deeply. Think independently.\nBuild practically. Improve continuously.",
            style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 6.dp))
        Chip("Works fully offline")

        if (!s.auditDone) {
            Spacer(Modifier.height(10.dp))
            InfoCard(onClick = { nav.navigate("audit") }) {
                Chip("Step 1")
                Spacer(Modifier.height(6.dp))
                Text("Initial business audit", style = MaterialTheme.typography.titleMedium)
                Muted("An 18-question interview, one question at a time. It ends with a Business Assessment Report saved in your workspace. Then Level 1 begins.")
            }
        }

        SectionTitle("Today")
        InfoCard(onClick = { if (chContent != null) nav.navigate("session") else nav.navigate("chapter/${s.currentLevel}/${s.currentChapter}") }) {
            Text("Level ${level.no} · Chapter ${chapter.no}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
            Text(chapter.title, style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(4.dp))
            Muted(when {
                chContent == null -> "This chapter's lessons aren't in the app yet (Level ${level.no} content pack). Its outline is available."
                next != null -> "Next lesson: ${next.title}"
                else -> "All lessons in this chapter are complete — take the chapter test."
            })
            Spacer(Modifier.height(10.dp))
            Progress(todayMinutes / 60f)
            Spacer(Modifier.height(4.dp))
            Muted("$todayMinutes of 60 minutes today")
            Spacer(Modifier.height(10.dp))
            Button(onClick = { nav.navigate("session") }, enabled = chContent != null) {
                Text(if (open != null) "Resume session" else "Start today's session")
            }
        }

        if (revision.isNotEmpty()) {
            SectionTitle("Revision")
            InfoCard(onClick = { nav.navigate("revision") }) {
                Text("${revision.size} item${if (revision.size > 1) "s" else ""} to revise", style = MaterialTheme.typography.titleMedium)
                Muted("From questions you missed. Re-read the lessons, then take a short revision quiz.")
            }
        }

        SectionTitle("Progress")
        val chaptersDone = chapters.count { it.levelNo == s.currentLevel && it.completed }
        InfoCard {
            Text("Level ${level.no}: ${level.title}", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            Progress(chaptersDone / 10f)
            Spacer(Modifier.height(4.dp))
            Muted("$chaptersDone of 10 chapters · ${states.count { it.completed && it.lessonKey.startsWith("${s.currentLevel}.") }} lessons completed")
            attempts.firstOrNull()?.let { a ->
                Muted("Last assessment: ${a.kind.lowercase()} ${Math.round(a.score)}/${Math.round(a.maxScore)} (${if (a.passed) "passed" else "not yet"})", Modifier.padding(top = 4.dp))
            }
        }

        val upcoming = milestones.filter { !it.done }.take(3)
        if (upcoming.isNotEmpty()) {
            SectionTitle("Upcoming milestones")
            InfoCard(onClick = { nav.navigate(Tab.GOALS.route) }) { upcoming.forEach { Text("• ${it.title}", style = MaterialTheme.typography.bodyMedium) } }
        }

        SectionTitle("Practice & tools")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { nav.navigate("simulations") }) { Text("Simulations") }
            OutlinedButton(onClick = { nav.navigate("calculators") }) { Text("Calculators") }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { nav.navigate("glossary") }) { Text("Concepts") }
            OutlinedButton(onClick = { nav.navigate("templates") }) { Text("Templates") }
        }

        SectionTitle("Curriculum")
        app.curriculum.levels.forEach { lv ->
            val doneCh = chapters.count { it.levelNo == lv.no && it.completed }
            val locked = lv.no > s.unlockedLevel
            val written = remember(lv.no) { ContentAudit.levelComplete(app.content, lv.no) }
            InfoCard(Modifier.padding(bottom = 8.dp), onClick = { nav.navigate("level/${lv.no}") }) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("Level ${lv.no}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.secondary)
                        Text(lv.title, style = MaterialTheme.typography.titleMedium)
                        Muted(if (written == 10) "Complete: all 10 chapters" else if (written > 0) "$written of 10 chapters complete" else "Not written yet: outline only")
                    }
                    if (locked) Icon(Icons.Filled.Lock, "Locked", tint = MaterialTheme.colorScheme.outline)
                    else if (doneCh == 10) Icon(Icons.Filled.CheckCircle, "Complete", tint = MaterialTheme.colorScheme.secondary)
                }
                if (!locked && doneCh > 0) { Spacer(Modifier.height(6.dp)); Progress(doneCh / 10f) }
            }
        }
    }
}

@Composable
fun LevelScreen(nav: NavHostController, levelNo: Int) {
    val app = app()
    val s by app.prefs.flow.collectAsState()
    val chapters by app.db.learn().chapterProgress().collectAsState(emptyList())
    val attempts by app.db.offline().attempts().collectAsState(emptyList())
    val lv = app.curriculum.level(levelNo)
    val locked = levelNo > s.unlockedLevel
    val written = remember(levelNo) { ContentAudit.levelComplete(app.content, levelNo) }
    val allDone = lv.chapters.all { c -> chapters.any { it.levelNo == levelNo && it.chapterNo == c.no && it.completed } }

    ScrollPage("Level $levelNo", nav) {
        Text(lv.title, style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(6.dp))
        Rich(lv.summary)
        if (locked) {
            Spacer(Modifier.height(12.dp))
            InfoCard {
                Text("Locked", style = MaterialTheme.typography.titleMedium)
                Muted("Opens after you pass the Level ${levelNo - 1} examination. Time spent alone never unlocks a level. You can still read what's here.")
            }
        }
        if (written < 10) {
            Spacer(Modifier.height(12.dp))
            InfoCard {
                Text("Content status: $written of 10 chapters complete", style = MaterialTheme.typography.titleSmall)
                Muted("Levels are written one at a time and released as each one is finished and checked. A chapter counts as complete only when every part (lessons, Socratic questions, two cases, two assignments, practice, assessment) is written. The level exam opens only for complete levels.")
            }
        }
        SectionTitle("Prerequisites")
        Rich(lv.prerequisites, MaterialTheme.typography.bodyMedium)
        SectionTitle("Learning objectives")
        lv.objectives.forEach { Rich("• $it", MaterialTheme.typography.bodyMedium) }
        SectionTitle("Graduation requirements")
        lv.assessment.forEach { Rich("• $it", MaterialTheme.typography.bodyMedium) }
        Rich("• Complete all 10 chapters and pass the level examination (70%).", MaterialTheme.typography.bodyMedium)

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

        if (!locked && written > 0) {
            SectionTitle("Level examination")
            val results = attempts.filter { it.kind == "LEVEL" && it.levelNo == levelNo }
            InfoCard {
                Muted("Three questions from every chapter, marked instantly on this phone. Pass mark 70%. If you don't pass, wrong answers become a revision plan — try again any time, no penalty.")
                results.forEach { r ->
                    Text("${shortDate(r.createdAt)}: ${Math.round(r.score)}/${Math.round(r.maxScore)} — ${if (r.passed) "passed" else "not yet"}",
                        style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 6.dp))
                }
                Spacer(Modifier.height(10.dp))
                Button(enabled = allDone && written == 10, onClick = { nav.navigate("quiz/LEVEL/$levelNo/0") }) {
                    Text(if (results.isEmpty()) "Start examination" else "Take it again")
                }
                if (!allDone) Muted("Available when all 10 chapters are complete.", Modifier.padding(top = 6.dp))
            }
        }
    }
}

@Composable
fun ChapterScreen(nav: NavHostController, levelNo: Int, chapterNo: Int) {
    val app = app()
    val s by app.prefs.flow.collectAsState()
    val states by app.db.offline().lessonStates().collectAsState(emptyList())
    val attempts by app.db.offline().attempts().collectAsState(emptyList())
    val lv = app.curriculum.level(levelNo)
    val c = app.curriculum.chapter(levelNo, chapterNo)
    val content = remember(levelNo, chapterNo) { app.content.chapter(levelNo, chapterNo) }
    val locked = levelNo > s.unlockedLevel
    val done = states.filter { it.completed }.map { it.lessonKey }.toSet()

    ScrollPage("Chapter $chapterNo", nav) {
        Text("Level $levelNo · ${lv.title}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
        Text(c.title, style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(6.dp))
        Rich(c.summary)
        Spacer(Modifier.height(10.dp))
        if (!locked && !(s.currentLevel == levelNo && s.currentChapter == chapterNo)) {
            OutlinedButton(onClick = { app.learn.setCurrent(levelNo, chapterNo) }) { Text("Study this chapter next") }
        }
        if (content == null) {
            SectionTitle("Lessons")
            InfoCard {
                Text("Not written yet", style = MaterialTheme.typography.titleSmall)
                Muted("Only this outline exists for now. The full chapter arrives with its level's update. Nothing here is generated or downloaded.")
            }
            return@ScrollPage
        }
        val missing = remember(levelNo, chapterNo) { ContentAudit.missing(content) }
        if (missing.isNotEmpty()) InfoCard(Modifier.padding(top = 8.dp)) {
            Text("Content check: incomplete", style = MaterialTheme.typography.titleSmall)
            Muted("Still missing: " + missing.joinToString("; "))
        }
        if (content.intro.isNotBlank()) {
            SectionTitle("About this chapter")
            Rich(content.intro, MaterialTheme.typography.bodyMedium)
        }
        if (content.objectives.isNotEmpty()) {
            SectionTitle("By the end you will be able to")
            content.objectives.forEach { Rich("• $it", MaterialTheme.typography.bodyMedium) }
        }
        if (locked) Muted("This level is locked — you can read ahead, but its exam opens after the previous level.", Modifier.padding(top = 6.dp))

        SectionTitle("Lessons")
        content.lessons.forEach { l ->
            InfoCard(Modifier.padding(bottom = 8.dp), onClick = { nav.navigate("lesson/${l.key}") }) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("${l.no}. ${l.title}", style = MaterialTheme.typography.titleMedium)
                        Muted("${l.sections.size} sections · about ${l.minutes} min reading")
                    }
                    if (l.key in done) Icon(Icons.Filled.CheckCircle, "Done", tint = MaterialTheme.colorScheme.secondary)
                }
            }
        }
        SectionTitle("Practice")
        InfoCard(Modifier.padding(bottom = 8.dp), onClick = { nav.navigate("socratic/$levelNo/$chapterNo") }) {
            Text("Socratic discussion", style = MaterialTheme.typography.titleMedium); Muted(content.socratic.title)
        }
        if (content.inquiry.isNotEmpty() || content.practice.isNotEmpty()) {
            InfoCard(Modifier.padding(bottom = 8.dp), onClick = { nav.navigate("inquiry/$levelNo/$chapterNo") }) {
                Text("Socratic questions & critical thinking", style = MaterialTheme.typography.titleMedium)
                Muted("${content.inquiry.size} questions · ${content.practice.size} thinking exercises")
            }
        }
        content.cases.forEachIndexed { i, k ->
            InfoCard(Modifier.padding(bottom = 8.dp), onClick = { nav.navigate("case/$levelNo/$chapterNo?i=$i") }) {
                Text("Case study ${i + 1}", style = MaterialTheme.typography.titleMedium); Muted(k.title)
            }
        }
        content.assignments.forEachIndexed { i, a ->
            InfoCard(Modifier.padding(bottom = 8.dp), onClick = { nav.navigate("assignment/$levelNo/$chapterNo?i=$i") }) {
                Text("Practical assignment ${i + 1}", style = MaterialTheme.typography.titleMedium); Muted(a.title)
            }
        }
        app.content.simulation(content.simulationId)?.let { sim ->
            InfoCard(Modifier.padding(bottom = 8.dp), onClick = { nav.navigate("sim/${sim.id}") }) {
                Text("Simulation", style = MaterialTheme.typography.titleMedium); Muted(sim.title)
            }
        }
        val tests = attempts.filter { it.kind == "CHAPTER" && it.levelNo == levelNo && it.chapterNo == chapterNo }
        InfoCard(Modifier.padding(bottom = 8.dp), onClick = { nav.navigate("quiz/CHAPTER/$levelNo/$chapterNo") }) {
            Text("Chapter test", style = MaterialTheme.typography.titleMedium)
            Muted("${content.questions.size} questions · " + if (tests.isEmpty()) "not taken yet" else "best ${tests.maxOf { Exams.percent(it.score, it.maxScore) }}%")
        }
        SectionTitle("Key concepts")
        content.conceptIds.mapNotNull { app.content.glossaryById[it] }.forEach { k ->
            TextButton(onClick = { nav.navigate("concept/${k.id}") }) { Text(k.term) }
        }
    }
}

// ================================================================= Reader

@Composable
fun ReaderScreen(nav: NavHostController, key: String) {
    val app = app()
    val lesson = remember(key) { app.content.lesson(key) }
    val state by app.db.offline().lessonState(key).collectAsState(null)
    val bookmarks by app.db.learn().bookmarks().collectAsState(emptyList())
    val notes by app.db.notes().all().collectAsState(emptyList())
    val scope = rememberCoroutineScope()
    LaunchedEffect(key) { app.learn.opened(key) }
    val l = lesson ?: return Page("Lesson", nav) { Muted("Lesson not found.") }
    val done = Csv.read(state?.sectionsDone ?: "")
    val completed = state?.completed == true
    // Bookmarks on bundled lessons use lessonId = -1 and the section title "key › title".
    val marks = bookmarks.filter { it.lessonId == -1L && it.sectionTitle.startsWith("$key › ") }
    val myNotes = notes.filter { it.ref == "lesson:$key" }
    val ch = remember(key) { app.content.chapter(l.level, l.chapter) }

    Page("Lesson ${l.level}.${l.chapter}.${l.no}", nav) { pad ->
        LazyColumn(Modifier.fillMaxSize().padding(pad).padding(horizontal = 18.dp)) {
            item {
                Text("Level ${l.level} · Chapter ${l.chapter} · ${app.curriculum.chapter(l.level, l.chapter).title}",
                    style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
                Text(l.title, style = MaterialTheme.typography.headlineSmall)
                Muted("About ${l.minutes} minutes · split across days if you like", Modifier.padding(top = 4.dp, bottom = 8.dp))
                Progress(l.sections.count { it.title in done } / l.sections.size.coerceAtLeast(1).toFloat())
                Muted("${l.sections.count { it.title in done }} of ${l.sections.size} sections read", Modifier.padding(top = 4.dp))
            }
            items(l.sections) { sec ->
                val isDone = sec.title in done
                val markTitle = "$key › ${sec.title}"
                val marked = marks.any { it.sectionTitle == markTitle }
                Column(Modifier.padding(top = 18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(sec.title, style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
                        IconButton(onClick = {
                            scope.launch {
                                marks.firstOrNull { it.sectionTitle == markTitle }?.let { app.db.learn().deleteBookmark(it) }
                                    ?: app.db.learn().addBookmark(Bookmark(lessonId = -1, sectionTitle = markTitle, excerpt = sec.body.take(240)))
                            }
                        }) { Icon(if (marked) Icons.Filled.Star else Icons.Outlined.Star, "Bookmark", tint = MaterialTheme.colorScheme.secondary) }
                    }
                    SelectionContainer { MarkdownView(sec.body) }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = isDone, onCheckedChange = { scope.launch { app.learn.toggleSection(key, sec.title) } })
                        Text(if (isDone) "Read" else "Mark as read", style = MaterialTheme.typography.labelLarge)
                        Spacer(Modifier.weight(1f))
                        TextButton(onClick = { nav.navigate("note/0?ref=lesson:$key") }) { Icon(Icons.Filled.Edit, null); Spacer(Modifier.width(4.dp)); Text("Note") }
                    }
                    HorizontalDivider()
                }
            }
            item {
                Spacer(Modifier.height(16.dp))
                if (ch != null) {
                    SectionTitle("Explain it differently")
                    Muted("Simpler explanations of this chapter's key ideas:")
                    ch.conceptIds.mapNotNull { app.content.glossaryById[it] }.take(4).forEach { k ->
                        InfoCard(Modifier.padding(top = 6.dp), onClick = { nav.navigate("concept/${k.id}") }) {
                            Text(k.term, style = MaterialTheme.typography.titleSmall)
                            Muted(k.simple)
                        }
                    }
                }
                Spacer(Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = { scope.launch { app.learn.setLessonCompleted(key, !completed); if (!completed) app.learn.completeStepIfOpen(SessionStep.CONCEPT) } }) {
                        Text(if (completed) "Completed ✓" else "Mark lesson complete")
                    }
                    OutlinedButton(onClick = { nav.navigate("quiz/SESSION/${l.level}/${l.chapter}?lesson=${l.no}") }) { Text("Check myself") }
                }
                if (myNotes.isNotEmpty()) {
                    SectionTitle("Your notes")
                    myNotes.forEach { n ->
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
}

// ================================================================= Daily session

@Composable
fun SessionScreen(nav: NavHostController) {
    val app = app()
    val scope = rememberCoroutineScope()
    var sessionId by remember { mutableLongStateOf(0L) }
    LaunchedEffect(Unit) { sessionId = app.learn.startOrResume() }
    val session by remember(sessionId) { if (sessionId > 0) app.db.learn().session(sessionId) else flowOf(null) }.collectAsState(null)

    ScrollPage("Today's session", nav) {
        val ss = session ?: run { Busy("Opening your session…"); return@ScrollPage }
        val doneSteps = Csv.read(ss.stepsDone)
        val ch = app.curriculum.chapter(ss.levelNo, ss.chapterNo)
        val lesson = ss.lessonKey?.let { app.content.lesson(it) }
        Text("Level ${ss.levelNo} · ${ch.title}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
        Text(lesson?.title ?: "No lesson available", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(6.dp))
        Muted("One hour, six parts. Do them in any order and stop whenever you need to — the session waits for you, even if you come back another day.")
        Spacer(Modifier.height(10.dp))
        Progress(ss.minutes / 60f)
        Muted("${ss.minutes} of 60 minutes", Modifier.padding(top = 4.dp))
        if (lesson == null) {
            Spacer(Modifier.height(12.dp))
            Muted("This chapter has no written lessons yet. Choose a chapter with content from the curriculum.")
            OutlinedButton(onClick = { scope.launch { app.learn.finish(ss); nav.popBackStack() } }) { Text("Close session") }
            return@ScrollPage
        }
        SectionTitle("Steps")
        SessionStep.values().forEach { step ->
            val isDone = step.name in doneSteps
            InfoCard(Modifier.padding(bottom = 8.dp), onClick = {
                val l = lesson.level
                val c = lesson.chapter
                nav.navigate(when (step) {
                    SessionStep.CONCEPT -> "lesson/${lesson.key}"
                    SessionStep.SOCRATIC -> "socratic/$l/$c"
                    SessionStep.CASE -> "case/$l/$c?i=${lesson.no - 1}"
                    SessionStep.ASSIGNMENT -> "assignment/$l/$c?i=${lesson.no - 1}"
                    SessionStep.SIMULATION -> app.content.chapter(l, c)?.simulationId?.let { "sim/$it" } ?: "simulations"
                    SessionStep.EVALUATION -> "quiz/SESSION/$l/$c?lesson=${lesson.no}"
                })
            }) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = isDone, onCheckedChange = { scope.launch { app.learn.markStep(ss, step, it) } })
                    Column(Modifier.weight(1f)) {
                        Text(step.label, style = MaterialTheme.typography.titleMedium)
                        Muted("${step.minutes} min · ${step.blurb}")
                    }
                }
            }
        }
        Muted("Steps tick themselves when you finish an activity; you can also tick them by hand.", Modifier.padding(bottom = 8.dp))
        Button(onClick = { scope.launch { app.learn.finish(ss); nav.popBackStack() } }) { Text("Finish for today") }
    }
}
