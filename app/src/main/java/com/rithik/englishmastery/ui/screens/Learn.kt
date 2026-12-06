package com.rithik.englishmastery.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.rounded.List
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rithik.englishmastery.core.engine.DrillGenerator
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
    Module.VOCABULARY -> "VOCABULARY"
    Module.READING -> "READING"
    Module.LISTENING -> "LISTENING"
    Module.REAL_LIFE -> "SENTENCE"
}

@Composable
fun LearnScreen(nav: (String) -> Unit) {
    val repo = appContainer().repository
    val levels by repo.skillLevels.collectAsState(initial = emptyMap())
    val progress by repo.lessonProgress.collectAsState(initial = emptyMap())
    Screen("Learn") {
        Muted("Six connected skills. Lessons unlock as you demonstrate mastery, not by time spent.")
        SectionTitle("Primary skills")
        Module.entries.filter { it.skill.primary }.forEach { m -> ModuleCard(m, levels[m.skill], progress.keys, nav) }
        SectionTitle("Supporting skills")
        Module.entries.filter { !it.skill.primary }.forEach { m -> ModuleCard(m, levels[m.skill], progress.keys, nav) }
        SectionTitle("Practice libraries")
        LibraryCard(Icons.Rounded.Search, Palette.Amber, "Word bank", "Every word with meaning, usage, collocations and examples.") { nav("vocabulary") }
        LibraryCard(Icons.Rounded.Build, Palette.Violet, "Grammar drills", "Unlimited, always-new A1 grammar practice. Every set is generated fresh.") { nav("drills") }
        LibraryCard(Icons.AutoMirrored.Rounded.List, Palette.Sky, "Topic library", "Eight categories, each with beginner, intermediate and advanced questions.") { nav("topics") }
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
            IconBadge(moduleColor(m), size = 46.dp) { Text("${m.letter}", style = MaterialTheme.typography.titleLarge, color = moduleColor(m)) }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(m.title, style = MaterialTheme.typography.titleMedium)
                Muted(m.description)
            }
            if (level != null && m != Module.LISTENING) LevelPill(level)
        }
        if (m == Module.LISTENING) {
            Meter(if (lessons.isEmpty()) 0f else done.toFloat() / lessons.size, color = moduleColor(m))
            Muted("$done of ${lessons.size} built-in lessons (phone voice, offline) · or import your own audio")
        } else {
            Meter(if (lessons.isEmpty()) 0f else done.toFloat() / lessons.size, color = moduleColor(m))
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
        if (m == Module.VOCABULARY) SecondaryButton("Open the word bank") { nav("vocabulary") }
        if (m == Module.GRAMMAR_IN_PRACTICE) SecondaryButton("Unlimited grammar drills") { nav("drills") }
        for (lvl in CefrLevel.entries) {
            val lessons = repo.data.lessons(m, lvl)
            if (lessons.isEmpty()) continue
            val unlocked = lvl.ordinal <= myLevel.ordinal
            SectionTitle("${lvl.display} · ${lvl.learningLevel.title}")
            lessons.forEach { l ->
                val p = progress[l.id]
                Panel(onClick = if (unlocked) ({ nav("lesson/${l.id}") }) else null, padding = 16.dp) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        val doneLesson = unlocked && p?.completedAt != null
                        Box(
                            Modifier.size(34.dp).clip(CircleShape).background(
                                when { doneLesson -> Palette.Green.copy(alpha = 0.16f); unlocked -> Palette.SurfaceHighest; else -> Palette.SurfaceHigh }
                            ),
                            contentAlignment = Alignment.Center,
                        ) { Text("${lessons.indexOf(l) + 1}", style = MaterialTheme.typography.labelLarge, color = if (doneLesson) Palette.Green else if (unlocked) Palette.Text else Palette.TextFaint) }
                        Spacer(Modifier.width(14.dp))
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
        val sets = lessonSets(lesson.exercises.size)
        if (sets.size <= 1) PrimaryButton("Start exercises (${lesson.exercises.size})") { nav("practice/lesson/${lesson.id}") }
        else {
            val attempts by repo.attemptCount.collectAsState(initial = 0)
            val answered by produceState(emptySet<String>(), lessonId, attempts) { value = repo.answeredInLesson(lessonId) }
            val done = sets.map { r -> lesson.exercises.slice(r).all { it.id in answered } }
            val next = done.indexOfFirst { !it }
            Muted("This lesson has ${lesson.exercises.size} exercises in ${sets.size} sets. Do one set per sitting. The lesson is completed when every set is done (${done.count { it }} of ${sets.size} done).")
            sets.forEachIndexed { i, r ->
                val range = "${r.first + 1}–${r.last + 1} of ${lesson.exercises.size}"
                if (i == next) PrimaryButton("Start exercises: set ${i + 1} ($range)") { nav("practice/lesson/${lesson.id}/$i") }
                else SecondaryButton("${if (done[i]) "✓ " else ""}Exercise set ${i + 1} ($range)") { nav("practice/lesson/${lesson.id}/$i") }
            }
        }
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
fun LessonPractice(lessonId: String, nav: (String) -> Unit, onBack: () -> Unit, set: Int? = null) {
    val c = appContainer()
    val repo = c.repository
    val lesson: Lesson = remember(lessonId) { repo.data.lesson(lessonId) } ?: return
    var completed by remember { mutableStateOf(false) }
    TrackStudyTime(blockFor(lesson.module), lessonId, completed)
    ExerciseRunner(
        key = "lesson-$lessonId-${set ?: "all"}", title = if (set == null) lesson.title else "${lesson.title} · set ${set + 1}",
        config = RunConfig(RunMode.PRACTICE, record = true, source = EvidenceSource.EXERCISE, lessonId = lessonId),
        onBack = onBack, onPractice = { nav("practice/rule/$it") },
        loader = {
            val range = set?.let { lessonSets(lesson.exercises.size).getOrNull(it) }
            (if (range == null) lesson.exercises else lesson.exercises.slice(range)).map { RevisionTask(it, null) }
        },
    ) { vm ->
        var lessonDone by remember { mutableStateOf(set == null) }
        LaunchedEffect(Unit) {
            if (!completed) {
                if (set == null) repo.completeLesson(lesson, vm.averageScore)
                else lessonDone = repo.finishLessonSet(lesson, vm.results.map { it.exercise.id }.toSet())
                completed = true
            }
        }
        RunSummary(vm, onDone = onBack) {
            if (!lessonDone) Note("Set done. Finish the other sets of this lesson to complete it; the daily plan will bring you back to the next set.")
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
            val fixed = repo.data.exercisesForRule(ruleId).filter { !it.openEnded }
                .sortedBy { kotlin.math.abs(it.level.ordinal - level.ordinal) }.take(8).shuffled().map { RevisionTask(it, "rule:$ruleId") }
            val drills = if (DrillGenerator.supports(ruleId)) DrillGenerator.generate(ruleId, 4, System.nanoTime()).map { RevisionTask(it, "rule:$ruleId") } else emptyList()
            (fixed + drills).shuffled()
        },
    ) { vm -> RunSummary(vm, onDone = onBack) }
}

@Composable
fun TopicsScreen(onBack: () -> Unit) {
    val repo = appContainer().repository
    Screen("Topic library", onBack) {
        Muted("Every topic has a beginner, intermediate and advanced version. Use them for writing and organizing practice.")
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

@Composable
fun DrillsScreen(nav: (String) -> Unit, onBack: () -> Unit) {
    Screen("Grammar drills", onBack) {
        Muted("Each set has 10 new questions built from patterns and word lists, so you can practise as much as you like. Mistakes go to your Mistake Library and the rule comes back in revision.")
        listOf(com.rithik.englishmastery.core.model.CefrLevel.A1, com.rithik.englishmastery.core.model.CefrLevel.A2).forEach { lvl ->
            val list = DrillGenerator.topics.filter { it.level == lvl }
            if (list.isNotEmpty()) {
                SectionTitle("${lvl.code} drills")
                PrimaryButton("Mixed ${lvl.code} drill: all topics") { nav("practice/drill/ALL-${lvl.name}") }
                list.forEach { t ->
                    Panel(onClick = { nav("practice/drill/${t.ruleId}") }, padding = 12.dp) {
                        Text(t.title, style = MaterialTheme.typography.titleSmall)
                    }
                }
            }
        }
    }
}

@Composable
fun DrillPractice(ruleId: String, nav: (String) -> Unit, onBack: () -> Unit) {
    val seed = remember(ruleId) { System.nanoTime() }
    val topic = DrillGenerator.byRule[ruleId]
    val mixedLevel = if (ruleId.startsWith("ALL")) com.rithik.englishmastery.core.model.CefrLevel.entries.firstOrNull { ruleId.endsWith(it.name) } ?: com.rithik.englishmastery.core.model.CefrLevel.A1 else null
    TrackStudyTime("GRAMMAR", "drill-$ruleId-$seed", completed = false)
    ExerciseRunner(
        key = "drill-$ruleId-$seed", title = if (topic == null) "Mixed ${mixedLevel?.code ?: ""} drill" else "Drill: ${topic.title}",
        config = RunConfig(RunMode.PRACTICE, record = true, source = EvidenceSource.EXERCISE),
        onBack = onBack, onPractice = { nav("practice/rule/$it") },
        loader = {
            DrillGenerator.generate(ruleId.takeIf { !it.startsWith("ALL") }, 10, seed, mixedLevel ?: com.rithik.englishmastery.core.model.CefrLevel.A1).map { RevisionTask(it, null) }
        },
    ) { vm -> RunSummary(vm, onDone = onBack) }
}

/** Long lessons are practised in sets of about 20 exercises. */
fun lessonSets(total: Int, size: Int = 20): List<IntRange> = com.rithik.englishmastery.core.engine.LessonSets.ranges(total, size)


/** A restrained accent per module: one hue each, used only for its badge and progress bar. */
fun moduleColor(m: Module): Color = when (m) {
    Module.SENTENCE_CONSTRUCTION -> Palette.Green
    Module.ORGANIZING_THOUGHTS -> Palette.Sky
    Module.GRAMMAR_IN_PRACTICE -> Palette.Violet
    Module.VOCABULARY -> Palette.Amber
    Module.READING -> Color(0xFF7FD1E0)
    Module.LISTENING -> Color(0xFFE7A6C9)
    Module.REAL_LIFE -> Palette.Green
}

@Composable
private fun LibraryCard(icon: androidx.compose.ui.graphics.vector.ImageVector, tint: Color, title: String, body: String, onClick: () -> Unit) {
    Panel(onClick = onClick, padding = 16.dp) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconBadge(tint, size = 42.dp) { Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(20.dp)) }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium)
                Muted(body)
            }
            Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = null, tint = Palette.TextFaint)
        }
    }
}
