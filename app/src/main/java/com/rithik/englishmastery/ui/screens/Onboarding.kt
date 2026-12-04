package com.rithik.englishmastery.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rithik.englishmastery.core.content.Curriculum
import com.rithik.englishmastery.core.content.PlacementSection
import com.rithik.englishmastery.core.engine.EvidenceSource
import com.rithik.englishmastery.core.engine.PlacementAnswer
import com.rithik.englishmastery.core.engine.PlacementEngine
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.Skill
import com.rithik.englishmastery.data.RevisionTask
import com.rithik.englishmastery.ui.appContainer
import com.rithik.englishmastery.ui.onMain
import com.rithik.englishmastery.ui.components.*
import com.rithik.englishmastery.ui.theme.Palette
import kotlinx.coroutines.launch

@Composable
fun OnboardingScreen(nav: (String) -> Unit, onStartBeginner: () -> Unit) {
    Screen("Welcome") {
        Text("English Mastery", style = MaterialTheme.typography.headlineSmall)
        Muted("A structured, long-term programme from beginner to advanced English — built around seven connected skills: sentence construction, organizing thoughts, grammar in practice and speaking fluency, supported by vocabulary, reading and listening.")
        Panel {
            SectionTitle("How it works")
            BulletList(listOf(
                "A 60-minute daily programme chosen for you from your level, mistakes and revision schedule.",
                "Detailed corrections that explain why, with the rule, examples and targeted practice.",
                "A personal Mistake Library and a revision engine that brings weak points back.",
                "Promotion only when you demonstrate mastery — not for time spent.",
            ))
        }
        Panel {
            SectionTitle("Private by design")
            BulletList(listOf(
                "Works fully offline. The app has no internet permission at all.",
                "No account, no ads, no tracking, no paid AI service.",
                "Your progress stays on this phone. Back it up yourself from Settings.",
            ))
        }
        Note("CEFR levels in this app are educational estimates from its own assessments, not official certification. Completing the app does not automatically make anyone C2 proficient.")
        PrimaryButton("Take the placement assessment (about 25 minutes)") { nav("placement") }
        SecondaryButton("Start from the beginning (A1)") { onStartBeginner() }
        Muted("You can take or retake the placement assessment at any time from Progress.")
    }
}

/** The placement assessment: objective sections, two writing tasks and an optional speaking task. */
@Composable
fun PlacementScreen(nav: (String) -> Unit, onBack: () -> Unit, onDone: () -> Unit) {
    val c = appContainer()
    val repo = c.repository
    val scope = rememberCoroutineScope()
    var step by remember { mutableIntStateOf(0) } // 0 intro, 1 test, 2 speaking, 3 computing
    var speakingLevel by remember { mutableStateOf<CefrLevel?>(null) }
    val items = remember { repo.data.placement }
    val bySection = remember { items.associateBy { it.exercise.id } }
    var answers by remember { mutableStateOf<List<PlacementAnswer>>(emptyList()) }
    var writing by remember { mutableStateOf<List<String>>(emptyList()) }

    fun finish() {
        step = 3
        scope.launch {
            val profile = PlacementEngine.buildProfile(answers, writing, null, speakingLevel, repo.data, repo.now())
            repo.applyPlacement(profile)
            onMain { onDone() }
        }
    }

    BackHandler(enabled = step == 2) { finish() }

    when (step) {
        0 -> Screen("Placement assessment", onBack) {
            Muted("This assessment estimates your level in each skill separately, so you start in the right place. It does not assume you are a beginner.")
            Panel {
                SectionTitle("Sections")
                PlacementSection.entries.forEach { s ->
                    val n = items.count { it.section == s }
                    KeyValue(s.title, if (s == PlacementSection.SPEAKING) "optional, self-assessed" else "$n task(s)")
                }
            }
            Note("Questions get harder as you go. It's fine not to know the advanced ones — answer what you can. You will not see corrections until the end.")
            PrimaryButton("Begin") { step = 1 }
        }
        1 -> ExerciseRunner(
            key = "placement", title = "Placement",
            config = RunConfig(RunMode.TEST, record = false, source = EvidenceSource.PLACEMENT),
            onBack = onBack, onPractice = {},
            loader = { items.map { RevisionTask(it.exercise, null) } },
        ) { vm ->
            LaunchedEffect(Unit) {
                answers = vm.results.mapNotNull { r ->
                    val item = bySection[r.exercise.id] ?: return@mapNotNull null
                    if (item.section == PlacementSection.WRITING) null
                    else PlacementAnswer(r.exercise.id, item.section, r.exercise.level, r.score, r.correction.errors.map { it.category })
                } + vm.results.filter { bySection[it.exercise.id]?.section == PlacementSection.WRITING }.map { r ->
                    // Writing tasks still contribute their mistakes to the recurring-mistake list.
                    PlacementAnswer(r.exercise.id, PlacementSection.WRITING, r.exercise.level, r.score, r.correction.errors.map { it.category })
                }
                writing = vm.results.filter { bySection[it.exercise.id]?.section == PlacementSection.WRITING }.map { it.answer }
            }
            Panel(highlight = true) {
                Text("Written sections complete", style = MaterialTheme.typography.titleMedium)
                Muted("The final, optional part is speaking: answer one prompt aloud for about a minute and rate it with a short checklist. Without it, your speaking level is estimated from your writing.")
            }
            PrimaryButton("Do the speaking task") { step = 2 }
            SecondaryButton("Skip speaking and see my profile") { finish() }
        }
        2 -> {
            SpeakingScreen(Curriculum.PLACEMENT_PROMPT_ID, onBack = { finish() }, overrideTitle = "Placement: speaking",
                onRubricSaved = { score -> speakingLevel = PlacementEngine.levelFromRubric(score * 5) }, recordEvidence = false)
        }
        else -> Screen("Placement") { Muted("Building your profile…") }
    }
}

@Composable
fun PlacementResultScreen(nav: (String) -> Unit, onBack: () -> Unit) {
    val repo = appContainer().repository
    val profile by repo.latestProfile.collectAsState(initial = null)
    val p = profile
    Screen("Your starting profile", onBack) {
        if (p == null) { Muted("No placement profile yet."); return@Screen }
        val overall = CefrLevel.parse(p.overall) ?: CefrLevel.A1
        Panel(highlight = true) {
            Text("Starting stage: ${overall.display}", style = MaterialTheme.typography.titleLarge)
            Muted("Set by your weakest primary skill. Stronger skills keep their own higher level, so their lessons stay unlocked.")
        }
        SectionTitle("Estimated CEFR level by skill")
        Panel {
            Skill.entries.forEach { s ->
                val lvl = p.skillLevels[s.name]?.let { CefrLevel.parse(it) } ?: CefrLevel.A1
                KeyValue(s.title, lvl.display)
            }
            KeyValue("Writing", CefrLevel.parse(p.writingLevel)?.display ?: p.writingLevel)
        }
        Panel {
            KeyValue("Strongest", p.strongest.joinToString { runCatching { Skill.valueOf(it).title }.getOrDefault(it) })
            KeyValue("Weakest", p.weakest.joinToString { runCatching { Skill.valueOf(it).title }.getOrDefault(it) })
        }
        if (p.recurringMistakes.isNotEmpty()) {
            SectionTitle("Recurring mistakes")
            Panel { p.recurringMistakes.forEach { KeyValue(categoryTitle(it.category), "×${it.count}") } }
        }
        SectionTitle("Recommended starting lessons")
        p.recommendedLessonIds.mapNotNull { repo.data.lesson(it) }.forEach { l ->
            Panel(onClick = { nav("lesson/${l.id}") }, padding = 12.dp) {
                Text(l.title, style = MaterialTheme.typography.titleSmall); Muted("${l.module.title} · ${l.level.code}")
            }
        }
        SectionTitle("Personal roadmap")
        p.roadmap.forEach { step ->
            Panel(padding = 12.dp) {
                Row { Text(CefrLevel.parse(step.level)?.display ?: step.level, Modifier.weight(1f), style = MaterialTheme.typography.titleSmall); Muted("~${step.months} months") }
                BulletList(step.focus)
            }
        }
        Note("Month estimates are planning guides, not promises. You move on when you demonstrate mastery.")
        p.notes.forEach { Note(it) }
        Note("These are educational estimates, not official CEFR certification.")
        PrimaryButton("Go to today's training") { nav("home") }
    }
}
