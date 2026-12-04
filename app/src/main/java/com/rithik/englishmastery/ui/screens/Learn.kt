package com.rithik.englishmastery.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rithik.englishmastery.core.engine.EvidenceSource
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.Lesson
import com.rithik.englishmastery.core.model.Module
import com.rithik.englishmastery.core.model.Skill
import com.rithik.englishmastery.data.RevisionTask
import com.rithik.englishmastery.ui.TrackStudyTime
import com.rithik.englishmastery.ui.appContainer
import com.rithik.englishmastery.ui.components.*
import com.rithik.englishmastery.ui.theme.Palette

fun blockFor(module: Module) = when (module) {
    Module.SENTENCE_CONSTRUCTION -> "SENTENCE"
    Module.ORGANIZING_THOUGHTS -> "ORGANIZING"
    Module.GRAMMAR_IN_PRACTICE -> "GRAMMAR"
    Module.SPEAKING_FLUENCY -> "SPEAKING"
    Module.VOCABULARY -> "VOCABULARY"
    Module.READING -> "READING"
    Module.LISTENING -> "LISTENING"
}

@Composable
fun LearnScreen(nav: (String) -> Unit) {
    val repo = appContainer().repository
    val levels by repo.skillLevels.collectAsState(initial = emptyMap())
    val progress by repo.lessonProgress.collectAsState(initial = emptyMap())
    Screen("Learn") {
        Muted("Seven connected skills. Lessons unlock as you demonstrate mastery, not by time spent.")
        SectionTitle("Primary skills")
        Module.entries.filter { it.skill.primary }.forEach { m -> ModuleCard(m, levels[m.skill], progress.keys, nav) }
        SectionTitle("Supporting skills")
        Module.entries.filter { !it.skill.primary }.forEach { m -> ModuleCard(m, levels[m.skill], progress.keys, nav) }
        SectionTitle("Practice libraries")
        Panel(onClick = { nav("speaking") }) { Text("Speaking prompts", style = MaterialTheme.typography.titleMedium); Muted("All prompts by topic and level, with preparation, model answers and self-assessment.") }
        Panel(onClick = { nav("vocabulary") }) { Text("Word bank", style = MaterialTheme.typography.titleMedium); Muted("Every word with meaning, usage, collocations and examples.") }
        Panel(onClick = { nav("topics") }) { Text("Topic library", style = MaterialTheme.typography.titleMedium); Muted("Eight categories, each with beginner, intermediate and advanced questions.") }
    }
}

@Composable
private fun ModuleCard(m: Module, level: CefrLevel?, touched: Set<String>, nav: (String) -> Unit) {
    val repo = appContainer().repository
    val progress by repo.lessonProgress.collectAsState(initial = emptyMap())
    val lessons = remember(m) { repo.data.lessons(m) }
    val done = lessons.count { progress[it.id]?.completedAt != null }
    Panel(onClick = { nav(if (m == Module.LISTENING) "listening" else "module/${m.name}") }) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("${m.letter}", style = MaterialTheme.typography.titleLarge, color = Palette.Green)
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(m.title, style = MaterialTheme.typography.titleMedium)
                Muted(m.description)
            }
            if (level != null && m != Module.LISTENING) LevelPill(level)
        }
        if (m == Module.LISTENING) Muted("No built-in audio. Import your own audio files to practise.")
        else {
            Meter(if (lessons.isEmpty()) 0f else done.toFloat() / lessons.size)
            Muted("$done of ${lessons.size} lessons completed")
        }
    }
}

@Composable
fun ModuleScreen(moduleName: String, nav: (String) -> Unit, onBack: () -> Unit) {
    val m = Module.valueOf(moduleName)
    val repo = appContainer().repository
    val levels by repo.skillLevels.collectAsState(initial = emptyMap())
    val progress by repo.lessonProgress.collectAsState(initial = emptyMap())
    val myLevel = levels[m.skill] ?: CefrLevel.A1
    Screen(m.title, onBack) {
        Muted(m.description)
        if (m == Module.SPEAKING_FLUENCY) SecondaryButton("Open speaking prompts") { nav("speaking") }
        if (m == Module.VOCABULARY) SecondaryButton("Open the word bank") { nav("vocabulary") }
        for (lvl in CefrLevel.entries) {
            val lessons = repo.data.lessons(m, lvl)
            if (lessons.isEmpty()) continue
            val unlocked = lvl.ordinal <= myLevel.ordinal
            SectionTitle("${lvl.display} · ${lvl.learningLevel.title}")
            lessons.forEach { l ->
                val p = progress[l.id]
                Panel(onClick = if (unlocked) ({ nav("lesson/${l.id}") }) else null) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(l.title, style = MaterialTheme.typography.titleSmall, color = if (unlocked) Palette.Text else Palette.TextFaint)
                            Muted(l.summary)
                        }
                        when {
                            !unlocked -> Icon(Icons.Filled.Lock, contentDescription = "Locked", tint = Palette.TextFaint)
                            p?.completedAt != null -> Column(horizontalAlignment = Alignment.End) {
                                Icon(Icons.Filled.Check, contentDescription = "Completed", tint = Palette.Green)
                                Text("${(p.bestScore * 100).toInt()}%", style = MaterialTheme.typography.labelSmall, color = Palette.TextMuted)
                            }
                        }
                    }
                }
            }
            if (!unlocked && lvl == myLevel.next()) Note("Unlocks when you pass the ${myLevel.code} stage examination (Progress → Stage examination).")
        }
    }
}

@Composable
fun LessonScreen(lessonId: String, nav: (String) -> Unit, onBack: () -> Unit) {
    val repo = appContainer().repository
    val lesson = remember(lessonId) { repo.data.lesson(lessonId) } ?: run { Screen("Lesson", onBack) { Muted("Lesson not found.") }; return }
    LaunchedEffect(lessonId) { repo.startLesson(lessonId) }
    TrackStudyTime(blockFor(lesson.module), lessonId + ":read", completed = false)
    val progress by repo.lessonProgress.collectAsState(initial = emptyMap())
    Screen(lesson.title, onBack) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            LevelPill(lesson.level); Pill(lesson.module.title, Palette.TextMuted); Pill("~${lesson.estimatedMinutes} min", Palette.TextMuted)
        }
        Muted(lesson.summary)
        lesson.sections.forEach { s -> LessonSectionView(s.heading, s.body, s.examples.map { Triple(it.text, it.correct, it.note) }) }
        progress[lessonId]?.completedAt?.let { Note("Completed before (best ${(progress[lessonId]!!.bestScore * 100).toInt()}%). Practising again adds more evidence of mastery.") }
        PrimaryButton("Start exercises (${lesson.exercises.size})") { nav("practice/lesson/${lesson.id}") }
    }
}

@Composable
fun LessonSectionView(heading: String, body: String, examples: List<Triple<String, Boolean, String?>>) {
    Panel {
        Text(heading, style = MaterialTheme.typography.titleMedium)
        if (body.isNotBlank()) Text(body, style = MaterialTheme.typography.bodyLarge)
        examples.forEach { (text, correct, note) ->
            Row(verticalAlignment = Alignment.Top) {
                Text(if (correct) "✓" else "✗", color = if (correct) Palette.Green else Palette.Rose)
                Spacer(Modifier.width(10.dp))
                Column {
                    Text(text, style = MaterialTheme.typography.bodyLarge, color = if (correct) Palette.Text else Palette.Rose)
                    note?.let { Text(it, style = MaterialTheme.typography.bodySmall, color = Palette.TextMuted) }
                }
            }
        }
    }
}

@Composable
fun LessonPractice(lessonId: String, nav: (String) -> Unit, onBack: () -> Unit) {
    val c = appContainer()
    val repo = c.repository
    val lesson: Lesson = remember(lessonId) { repo.data.lesson(lessonId) } ?: return
    var completed by remember { mutableStateOf(false) }
    TrackStudyTime(blockFor(lesson.module), lessonId, completed)
    ExerciseRunner(
        key = "lesson-$lessonId", title = lesson.title,
        config = RunConfig(RunMode.PRACTICE, record = true, source = EvidenceSource.EXERCISE, lessonId = lessonId),
        onBack = onBack, onPractice = { nav("practice/rule/$it") },
        loader = { lesson.exercises.map { RevisionTask(it, null) } },
    ) { vm ->
        LaunchedEffect(Unit) {
            if (!completed) { repo.completeLesson(lesson, vm.averageScore); completed = true }
        }
        RunSummary(vm, onDone = onBack) {
            Note("Completing a lesson is not the same as mastering it. Mastery is measured over time through revision and assessments.")
        }
    }
}

@Composable
fun RulePractice(ruleId: String, nav: (String) -> Unit, onBack: () -> Unit) {
    val repo = appContainer().repository
    val rule = repo.data.rule(ruleId)
    ExerciseRunner(
        key = "rule-$ruleId-${System.identityHashCode(ruleId)}", title = "Practice: ${rule?.title ?: ruleId}",
        config = RunConfig(RunMode.PRACTICE, record = true, source = EvidenceSource.EXERCISE),
        onBack = onBack, onPractice = { nav("practice/rule/$it") },
        loader = {
            val level = repo.skillLevelsNow()[Skill.GRAMMAR] ?: CefrLevel.A1
            repo.data.exercisesForRule(ruleId).filter { !it.openEnded }
                .sortedBy { kotlin.math.abs(it.level.ordinal - level.ordinal) }.take(8).shuffled().map { RevisionTask(it, "rule:$ruleId") }
        },
    ) { vm -> RunSummary(vm, onDone = onBack) }
}

@Composable
fun TopicsScreen(onBack: () -> Unit) {
    val repo = appContainer().repository
    Screen("Topic library", onBack) {
        Muted("Every topic has a beginner, intermediate and advanced version. Use them for speaking, writing and organizing practice.")
        repo.data.topics.groupBy { it.category }.forEach { (cat, list) ->
            SectionTitle(cat.title)
            list.forEach { t ->
                Panel {
                    KeyValue("Beginner", ""); Text(t.beginner, style = MaterialTheme.typography.bodyMedium)
                    KeyValue("Intermediate", ""); Text(t.intermediate, style = MaterialTheme.typography.bodyMedium)
                    KeyValue("Advanced", ""); Text(t.advanced, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
        SectionTitle("Organization frameworks")
        repo.data.frameworks.forEach { f ->
            Panel { Text(f.name, style = MaterialTheme.typography.titleSmall); Muted(f.whenToUse) }
        }
    }
}
