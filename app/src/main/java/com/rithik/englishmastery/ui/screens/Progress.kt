package com.rithik.englishmastery.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rithik.englishmastery.core.engine.AssessmentBuilder
import com.rithik.englishmastery.core.engine.AssessmentPlan
import com.rithik.englishmastery.core.engine.AssessmentType
import com.rithik.englishmastery.core.engine.MasteryEngine
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.ExerciseType
import com.rithik.englishmastery.core.model.Module
import com.rithik.englishmastery.core.model.Skill
import com.rithik.englishmastery.data.AppSettings
import com.rithik.englishmastery.data.AssessmentOutcome
import com.rithik.englishmastery.data.RevisionTask
import com.rithik.englishmastery.ui.TrackStudyTime
import com.rithik.englishmastery.ui.appContainer
import com.rithik.englishmastery.ui.components.*
import com.rithik.englishmastery.ui.theme.Palette
import java.text.DateFormat
import java.util.Date

@Composable
fun ProgressScreen(nav: (String) -> Unit) {
    val repo = appContainer().repository
    val settings by repo.settings.settings.collectAsState(initial = AppSettings())
    val levels by repo.skillLevels.collectAsState(initial = emptyMap())
    val evidence by repo.evidence.collectAsState(initial = emptyList())
    val progress by repo.lessonProgress.collectAsState(initial = emptyMap())
    val assessments by repo.assessments.collectAsState(initial = emptyList())
    val attempts by repo.attemptCount.collectAsState(initial = 0)
    val totalMinutes by repo.totalMinutes.collectAsState(initial = 0.0)
    val today = remember { repo.today() }
    val sessions by repo.sessionsSince(today - 55).collectAsState(initial = emptyList())
    val profile by repo.latestProfile.collectAsState(initial = null)
    val now = repo.now()
    val overall = if (levels.isEmpty()) CefrLevel.A1 else repo.overall(levels)
    val policy = settings.policy

    Screen("Progress") {
        Panel(highlight = true, padding = 20.dp) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                ProgressRing((overall.ordinal + 1f) / CefrLevel.entries.size, size = 72.dp, stroke = 7.dp) {
                    Text(overall.code, style = MaterialTheme.typography.titleLarge)
                }
                Spacer(Modifier.width(16.dp))
                Column(Modifier.weight(1f)) {
                    Text("${totalMinutes.toInt()} minutes studied", style = MaterialTheme.typography.labelMedium, color = Palette.Green)
                    Text("$attempts answers checked", style = MaterialTheme.typography.bodySmall, color = Palette.TextMuted)
                }
            }
            Text("Estimated stage: ${overall.display}", style = MaterialTheme.typography.titleLarge)
            Muted("${overall.learningLevel.title}. Your stage is set by your weakest primary skill, so strong grammar cannot hide weak organizing.")
            Note("CEFR levels here are educational estimates from the app's own assessments, not official CEFR certification.")
        }

        SectionTitle("Skill-by-skill CEFR profile")
        Panel {
            Skill.entries.forEach { s ->
                val lvl = levels[s] ?: CefrLevel.A1
                val m = MasteryEngine.mastery(evidence, s, lvl, now, policy)
                SkillRow(s.title, lvl, m.mastery.toFloat(), policy.thresholdFor(s).toFloat(), "${m.confidence.title} (${m.items} results)")
            }
            Note("The marker on each bar is the mastery threshold (${(policy.threshold * 100).toInt()}% for objective skills, ${(policy.openTaskThreshold * 100).toInt()}% for organizing, whose writing tasks are partly self-rated).")
        }

        // Stage readiness
        val bySkill = Skill.assessedSkills.associateWith { s ->
            val ls = repo.data.lessons(Module.forSkill(s), overall)
            ls.count { progress[it.id]?.completedAt != null } to ls.size
        }
        val readiness = MasteryEngine.stageReadiness(evidence, overall, now, policy, bySkill)
        SectionTitle("Stage ${overall.code} examination")
        Panel {
            readiness.forEach { r ->
                Row(verticalAlignment = Alignment.Top) {
                    Text(if (r.ready) "✓" else "•", color = if (r.ready) Palette.Green else Palette.Amber)
                    Spacer(Modifier.width(10.dp))
                    Column { Text(r.skill.title, style = MaterialTheme.typography.bodyMedium); Muted(r.reason) }
                }
            }
            val ready = readiness.all { it.ready }
            if (overall == CefrLevel.C2) Muted("You are at the final stage. Keep practising; the C2 examination checks that you can sustain this level.")
            PrimaryButton(if (ready) "Take the ${overall.code} stage examination" else "Take the examination anyway") { nav("assessment/STAGE") }
            if (!ready) Note("You can sit the exam at any time, but passing requires every section to reach its threshold.")
        }

        SectionTitle("Curriculum")
        Panel {
            Module.entries.filter { it != Module.LISTENING }.forEach { m ->
                val ls = repo.data.lessons(m)
                KeyValue(m.title, "${ls.count { progress[it.id]?.completedAt != null }} / ${ls.size} lessons")
            }
            Note("Completed lessons are counted separately from mastery. Progress bars never represent time spent.")
        }

        SectionTitle("Practice and consistency")
        Panel {
            KeyValue("Exercises answered", "$attempts")
            KeyValue("Total practice time", "${totalMinutes.toInt()} min")
            val byWeek = (0 until 8).map { w ->
                val from = today - 7 * (w + 1) + 1
                sessions.filter { it.epochDay in from..(from + 6) }.sumOf { it.minutes }
            }.reversed()
            SectionTitle("Minutes per week (last 8 weeks)")
            val max = (byWeek.maxOrNull() ?: 0.0).coerceAtLeast(60.0)
            Row(Modifier.fillMaxWidth().height(70.dp), horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.Bottom) {
                byWeek.forEach { m -> Meter(1f, Modifier.weight(1f), color = if (m > 0) Palette.Green else Palette.SurfaceHighest, height = (70 * (m / max).coerceIn(0.05, 1.0)).dp) }
            }
            val daysThisWeek = sessions.filter { it.epochDay > today - 7 && it.minutes >= 5 }.map { it.epochDay }.toSet().size
            Muted("$daysThisWeek of ${settings.weeklyTargetDays} target days in the last 7 days. Missed days never reset progress.")
        }

        SectionTitle("Assessments")
        SecondaryButton("Open assessments") { nav("assessments") }
        assessments.take(5).forEach { a ->
            Panel(padding = 12.dp) {
                Row { Text(runCatching { AssessmentType.valueOf(a.type).title }.getOrDefault(a.type), Modifier.weight(1f), style = MaterialTheme.typography.titleSmall); Text("${(a.overall * 100).toInt()}%") }
                Muted("${a.level} · ${DateFormat.getDateInstance().format(Date(a.createdAt))}" + (a.passed?.let { if (it) " · passed" else " · not yet passed" } ?: ""))
            }
        }

        val p = profile
        if (p != null) {
            SectionTitle("Placement profile")
            Panel {
                KeyValue("Strongest", p.strongest.mapNotNull { runCatching { Skill.valueOf(it).short }.getOrNull() }.joinToString())
                KeyValue("Weakest", p.weakest.mapNotNull { runCatching { Skill.valueOf(it).short }.getOrNull() }.joinToString())
                if (p.recurringMistakes.isNotEmpty()) KeyValue("Recurring mistakes", p.recurringMistakes.joinToString { categoryTitle(it.category) })
                SmallTextButton("View full profile and roadmap →") { nav("placement/result") }
            }
        }
        SecondaryButton("Retake the placement assessment") { nav("placement") }
    }
}

@Composable
fun AssessmentsScreen(nav: (String) -> Unit, onBack: () -> Unit) {
    val repo = appContainer().repository
    val assessments by repo.assessments.collectAsState(initial = emptyList())
    Screen("Assessments", onBack) {
        listOf(AssessmentType.WEEKLY, AssessmentType.MONTHLY, AssessmentType.STAGE).forEach { t ->
            val last = assessments.firstOrNull { it.type == t.name }
            Panel(onClick = { nav("assessment/${t.name}") }) {
                Text(t.title, style = MaterialTheme.typography.titleMedium)
                Muted(t.description)
                last?.let { Muted("Last: ${(it.overall * 100).toInt()}% on ${DateFormat.getDateInstance().format(Date(it.createdAt))}") }
            }
        }
        listOf(AssessmentType.VOCAB_TEST, AssessmentType.GRAMMAR_TEST).forEach { t ->
            val last = assessments.firstOrNull { it.type == t.name }
            Panel(onClick = { nav("assessment/${t.name}") }) {
                Text(t.title, style = MaterialTheme.typography.titleMedium)
                Muted(t.description)
                last?.let { Muted("Last: ${(it.overall * 100).toInt()}% on ${DateFormat.getDateInstance().format(Date(it.createdAt))}") }
            }
        }
        Note("Assessments prefer items you haven't seen for a few days, so they measure what you have retained, not what you just practised.")
        CefrLevel.entries.filter { AssessmentBuilder.hasMocks(repo.data, it) }.forEach { lvl ->
            SectionTitle("${lvl.code} mock examinations")
            Muted("Ten full practice exams in the stage-exam format: grammar, sentences, organizing, vocabulary, listening and reading. They never change your level.")
            for (i in 1..AssessmentBuilder.mockCount(lvl)) {
                Panel(onClick = { nav("assessment/MOCK-${lvl.name}-$i") }, padding = 12.dp) {
                    Text("Mock examination $i", style = MaterialTheme.typography.titleSmall)
                }
            }
        }
        SectionTitle("History")
        if (assessments.isEmpty()) Muted("No assessments yet.")
        assessments.forEach { a ->
            val sections = repo.parseSections(a.sections)
            Panel(padding = 12.dp) {
                Row { Text(runCatching { AssessmentType.valueOf(a.type).title }.getOrDefault(a.type), Modifier.weight(1f), style = MaterialTheme.typography.titleSmall); Text("${(a.overall * 100).toInt()}%") }
                Muted(DateFormat.getDateInstance().format(Date(a.createdAt)) + " · ${a.level}")
                sections.forEach { (s, v) -> KeyValue(s.short, "${(v * 100).toInt()}%") }
            }
        }
    }
}

/** Weekly, monthly or stage assessment: test mode, then a skill-wise result. */
@Composable
fun AssessmentRun(typeName: String, nav: (String) -> Unit, onBack: () -> Unit) {
    val c = appContainer()
    val repo = c.repository
    // typeName: WEEKLY, MONTHLY, STAGE, VOCAB_TEST, GRAMMAR_TEST or MOCK-<level>-<number> (e.g. MOCK-A2-3)
    val parts = typeName.split("-")
    val type = AssessmentType.valueOf(parts[0])
    val mockLevel = parts.getOrNull(1)?.let { runCatching { CefrLevel.valueOf(it) }.getOrNull() }
    val mockNumber = parts.getOrNull(2)?.toIntOrNull() ?: 1
    val title = if (type == AssessmentType.MOCK && mockLevel != null) "${mockLevel.code} mock examination $mockNumber" else type.title
    var plan by remember { mutableStateOf<AssessmentPlan?>(null) }
    var outcome by remember { mutableStateOf<AssessmentOutcome?>(null) }
    TrackStudyTime("ASSESSMENT", typeName, outcome != null)

    ExerciseRunner(
        key = "assessment-$typeName", title = title,
        config = RunConfig(RunMode.TEST, record = true, source = type.source, examScoring = true),
        onBack = onBack, onPractice = { nav("practice/rule/$it") },
        loader = {
            val levels = repo.skillLevelsNow()
            val seen = repo.lastSeenMap()
            val seed = System.currentTimeMillis() / 86_400_000L
            val p = when (type) {
                AssessmentType.WEEKLY -> AssessmentBuilder.weekly(repo.data, levels, seen, repo.now(), seed)
                AssessmentType.MONTHLY -> AssessmentBuilder.monthly(repo.data, levels, seen, repo.now(), seed)
                AssessmentType.MOCK -> AssessmentBuilder.mock(repo.data, mockLevel ?: repo.overall(levels), mockNumber)
                AssessmentType.VOCAB_TEST -> AssessmentBuilder.vocabularyTest(repo.data, levels[Skill.VOCABULARY] ?: CefrLevel.A1, seen, repo.now(), System.currentTimeMillis())
                AssessmentType.GRAMMAR_TEST -> AssessmentBuilder.grammarTest(repo.data, levels[Skill.GRAMMAR] ?: CefrLevel.A1, seen, repo.now(), System.currentTimeMillis())
                else -> AssessmentBuilder.stage(repo.data, repo.overall(levels), seen, repo.now(), seed)
            }
            plan = p
            p.items.map { RevisionTask(it, null) }
        },
    ) { vm ->
        val p = plan
        LaunchedEffect(Unit) {
            if (outcome == null && p != null) outcome = repo.saveAssessment(type, p.level, vm.results.map { it.exercise to it.score })
        }
        val o = outcome
        if (o == null) { Muted("Scoring…"); return@ExerciseRunner }
        AssessmentResult(o, onDone = onBack, nav = nav, review = if (type == AssessmentType.STAGE) emptyList() else vm.results)
    }
}

@Composable
fun AssessmentResult(o: AssessmentOutcome, onDone: () -> Unit, nav: (String) -> Unit, review: List<ItemResult> = emptyList()) {
    val repo = appContainer().repository
    val settings by repo.settings.settings.collectAsState(initial = AppSettings())
    Panel(highlight = o.passed != false) {
        Text(o.type.title, style = MaterialTheme.typography.titleLarge)
        Text("Overall ${(o.overall * 100).toInt()}% · ${o.level.code}")
        when (o.passed) {
            true -> Text(when {
                o.type == AssessmentType.MOCK -> "Passed. With this result you would pass the ${o.level.code} stage examination."
                o.promotedTo != null -> "Passed. You have moved to stage ${o.promotedTo.display}."
                else -> "Passed."
            }, color = Palette.Green)
            false -> Text(if (o.type == AssessmentType.MOCK) "Not yet at pass level. Every section must reach its threshold; practise the weak sections below."
                else "Not yet passed. Every section must reach its threshold.", color = Palette.Amber)
            null -> {}
        }
    }
    SectionTitle("Skill-wise results")
    Panel {
        o.sections.forEach { (s, v) ->
            val t = settings.policy.thresholdFor(s)
            SkillRow(s.title, o.level, v.toFloat(), t.toFloat(), if (v >= t) "Above threshold" else "Below threshold")
        }
    }
    if (o.weaknesses.isNotEmpty()) {
        SectionTitle("Weaknesses identified")
        Panel {
            BulletList(o.weaknesses.map { "${it.title}: practise the ${it.short.lowercase()} lessons and revision items for ${o.level.code}." })
            SmallTextButton("Open the Revision Centre →") { nav("revision") }
        }
    }
    if (review.isNotEmpty()) AnswerReview(review)
    PrimaryButton("Done", onClick = onDone)
}

/** Question-by-question review after a practice examination (not shown after the stage examination). */
@Composable
private fun AnswerReview(review: List<ItemResult>) {
    var showAll by remember { mutableStateOf(false) }
    val wrong = review.filter { it.score < 0.8 }
    SectionTitle("Review your answers")
    Muted("${review.size - wrong.size} of ${review.size} answers were fully correct. " +
        if (showAll) "Showing every question." else "Showing the ${wrong.size} to look at again.")
    SmallTextButton(if (showAll) "Show only the ones to look at again" else "Show every question") { showAll = !showAll }
    (if (showAll) review else wrong).forEachIndexed { i, r ->
        val ex = r.exercise
        Panel(padding = 12.dp) {
            Row {
                Text(if (r.score >= 0.8) "✓" else "✗", color = if (r.score >= 0.8) Palette.Green else Palette.Rose)
                Spacer(Modifier.width(8.dp))
                Text("${ex.skill.title} · ${(r.score * 100).toInt()}%", style = MaterialTheme.typography.labelMedium, color = Palette.TextMuted)
            }
            if (!ex.audio.isNullOrBlank()) Muted("Audio: ${ex.audio}")
            Text(listOf(ex.instruction, ex.prompt).filter { it.isNotBlank() }.joinToString("\n"), style = MaterialTheme.typography.bodyMedium)
            Muted("Your answer: ${r.answer.ifBlank { "—" }.replace("\n", " → ")}")
            val right = if (ex.openEnded) ex.reference else when (ex.type) {
                ExerciseType.ORDER_IDEAS -> ex.answers.joinToString(" → ")
                else -> ex.answers.firstOrNull()
            }
            right?.let { Text((if (ex.openEnded) "Model answer: " else "Correct answer: ") + it, style = MaterialTheme.typography.bodyMedium, color = Palette.GreenSoft) }
            ex.explanation?.takeIf { it.isNotBlank() && !ex.openEnded }?.let { Muted(it) }
        }
    }
}
