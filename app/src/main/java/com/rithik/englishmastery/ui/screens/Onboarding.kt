package com.rithik.englishmastery.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DateRange
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Star
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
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
        // Brand hero
        Box(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(28.dp)).background(Palette.HeroGradient)
                .border(1.dp, Palette.Green.copy(alpha = 0.25f), RoundedCornerShape(28.dp)).padding(24.dp),
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                ProgressRing(0.75f, size = 64.dp, stroke = 6.dp) {
                    Text("E", style = MaterialTheme.typography.headlineSmall, color = Palette.Text)
                }
                Text("English Mastery", style = MaterialTheme.typography.headlineLarge)
                Muted("A structured, long-term programme from beginner to advanced English — built around six connected skills: sentence construction, organizing thoughts and grammar in practice, supported by vocabulary, reading and listening.")
            }
        }
        Panel {
            SectionTitle("How it works")
            FeatureRow(Icons.Rounded.DateRange, Palette.Green, "A 60-minute daily programme chosen for you from your level, mistakes and revision schedule.")
            FeatureRow(Icons.Rounded.Edit, Palette.Sky, "Detailed corrections that explain why, with the rule, examples and targeted practice.")
            FeatureRow(Icons.Rounded.Refresh, Palette.Violet, "A personal Mistake Library and a revision engine that brings weak points back.")
            FeatureRow(Icons.Rounded.Star, Palette.Amber, "Promotion only when you demonstrate mastery — not for time spent.")
        }
        Panel {
            SectionTitle("Private by design")
            FeatureRow(Icons.Rounded.Lock, Palette.Green, "Works fully offline. The app has no internet permission at all.")
            FeatureRow(Icons.Rounded.Person, Palette.Sky, "No account, no ads, no tracking, no paid AI service.")
            FeatureRow(Icons.Rounded.Favorite, Palette.Rose, "Your progress stays on this phone. Back it up yourself from Settings.")
        }
        Note("CEFR levels in this app are educational estimates from its own assessments, not official certification. Completing the app does not automatically make anyone C2 proficient.")
        PrimaryButton("Take the placement assessment (about 25 minutes)") { nav("placement") }
        SecondaryButton("Start from the beginning (A1)") { onStartBeginner() }
        Muted("You can take or retake the placement assessment at any time from Progress.")
    }
}

@Composable
private fun FeatureRow(icon: ImageVector, tint: Color, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        IconBadge(tint, size = 36.dp) { Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(18.dp)) }
        Spacer(Modifier.width(12.dp))
        Text(text, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
    }
}

/** The placement assessment: objective sections and two writing tasks. */
@Composable
fun PlacementScreen(nav: (String) -> Unit, onBack: () -> Unit, onDone: () -> Unit) {
    val c = appContainer()
    val repo = c.repository
    val scope = rememberCoroutineScope()
    var step by remember { mutableIntStateOf(0) } // 0 intro, 1 test, 3 computing
    val items = remember { repo.data.placement }
    val bySection = remember { items.associateBy { it.exercise.id } }
    var answers by remember { mutableStateOf<List<PlacementAnswer>>(emptyList()) }
    var writing by remember { mutableStateOf<List<String>>(emptyList()) }

    fun finish() {
        step = 3
        scope.launch {
            val profile = PlacementEngine.buildProfile(answers, writing, null, repo.data, repo.now())
            repo.applyPlacement(profile)
            onMain { onDone() }
        }
    }

    when (step) {
        0 -> Screen("Placement assessment", onBack) {
            HeroHeader(eyebrow = "About 25 minutes", title = "Find your level", subtitle = "This assessment estimates your level in each skill separately, so you start in the right place. It does not assume you are a beginner.")
            Panel {
                SectionTitle("Sections")
                PlacementSection.entries.forEach { s ->
                    val n = items.count { it.section == s }
                    KeyValue(s.title, "$n task(s)")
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
                Muted("Your answers are scored. Tap below to see your skill-by-skill profile.")
            }
            PrimaryButton("See my profile") { finish() }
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
        Celebrate(enabled = true) {
            HeroHeader(
                eyebrow = "Your starting profile",
                title = "Starting stage: ${overall.display}",
                subtitle = "Set by your weakest primary skill. Stronger skills keep their own higher level, so their lessons stay unlocked.",
                trailing = { ProgressRing((overall.ordinal + 1f) / CefrLevel.entries.size, size = 68.dp, stroke = 6.dp) { Text(overall.code, style = MaterialTheme.typography.titleMedium) } },
            )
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
            KeyValue("Strongest", p.strongest.mapNotNull { runCatching { Skill.valueOf(it).title }.getOrNull() }.joinToString())
            KeyValue("Weakest", p.weakest.mapNotNull { runCatching { Skill.valueOf(it).title }.getOrNull() }.joinToString())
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
        Column {
            p.roadmap.forEachIndexed { i, step ->
                TimelineStep(if (i == 0) StepState.CURRENT else StepState.OPEN, CefrLevel.parse(step.level)?.code ?: "${i + 1}", isFirst = i == 0, isLast = i == p.roadmap.lastIndex) {
                    Panel(padding = 14.dp, spacing = 8.dp) {
                        Row { Text(CefrLevel.parse(step.level)?.display ?: step.level, Modifier.weight(1f), style = MaterialTheme.typography.titleSmall); Muted("~${step.months} months") }
                        BulletList(step.focus)
                    }
                }
            }
        }
        Note("Month estimates are planning guides, not promises. You move on when you demonstrate mastery.")
        p.notes.filterNot { it.contains("peaking") }.forEach { Note(it) }
        Note("These are educational estimates, not official CEFR certification.")
        PrimaryButton("Go to today's training") { nav("home") }
    }
}
