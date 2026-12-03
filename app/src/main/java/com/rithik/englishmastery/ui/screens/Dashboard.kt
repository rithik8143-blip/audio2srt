package com.rithik.englishmastery.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rithik.englishmastery.core.engine.BlockKind
import com.rithik.englishmastery.core.engine.DailyPlan
import com.rithik.englishmastery.core.engine.MasteryEngine
import com.rithik.englishmastery.core.engine.PlanBlock
import com.rithik.englishmastery.core.engine.RevisionScheduler
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Skill
import com.rithik.englishmastery.data.AppSettings
import com.rithik.englishmastery.data.StudySessionEntity
import com.rithik.englishmastery.ui.appContainer
import com.rithik.englishmastery.ui.components.*
import com.rithik.englishmastery.ui.theme.Palette
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

fun blockRoute(b: PlanBlock): String = when {
    b.kind == BlockKind.MISTAKE_REVISION -> "practice/revision"
    b.speakingPromptId != null -> "speaking/${b.speakingPromptId}"
    b.readingId != null -> "lesson/lesson-${b.readingId}"
    b.lessonId != null -> "lesson/${b.lessonId}"
    else -> "learn"
}

fun blockRef(b: PlanBlock): String? = when {
    b.kind == BlockKind.MISTAKE_REVISION -> "revision"
    b.speakingPromptId != null -> b.speakingPromptId
    b.readingId != null -> "lesson-${b.readingId}"
    else -> b.lessonId
}

@Composable
fun DashboardScreen(nav: (String) -> Unit) {
    val c = appContainer()
    val repo = c.repository
    val settings by repo.settings.settings.collectAsState(initial = AppSettings())
    val levels by repo.skillLevels.collectAsState(initial = emptyMap())
    val evidence by repo.evidence.collectAsState(initial = emptyList())
    val revisions by repo.revisionStates.collectAsState(initial = emptyList())
    val mistakes by repo.mistakes.collectAsState(initial = emptyList())
    val progress by repo.lessonProgress.collectAsState(initial = emptyMap())
    val today = remember { repo.today() }
    val sessions by repo.sessionsSince(today - 6).collectAsState(initial = emptyList())
    val assessments by repo.assessments.collectAsState(initial = emptyList())
    val audios by repo.audios.collectAsState(initial = emptyList())

    val planKey = progress.values.count { it.completedAt != null } * 1000 + revisions.size + mistakes.size
    val plan by produceState<DailyPlan?>(initialValue = null, planKey, levels) { value = repo.dailyPlan() }

    val now = repo.now()
    val overall = if (levels.isEmpty()) CefrLevel.A1 else repo.overall(levels)
    val todaySessions = sessions.filter { it.epochDay == today }
    val minutesToday = todaySessions.sumOf { it.minutes }
    val due = revisions.count { RevisionScheduler.isDue(it, now) }

    Screen("English Mastery", actions = {
        IconButton(onClick = { nav("settings") }) { Icon(Icons.Filled.Settings, contentDescription = "Settings") }
    }) {
        // 1. Today's 60-minute training
        Panel(highlight = true) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("Today's training", style = MaterialTheme.typography.titleLarge)
                    Muted("${minutesToday.toInt()} of ${settings.dailyGoalMinutes} minutes")
                }
                Pill("Stage ${overall.code}")
            }
            Meter((minutesToday / settings.dailyGoalMinutes).toFloat())
            val p = plan
            if (p == null) Muted("Planning today's session…")
            else p.blocks.forEach { b -> PlanRow(b, done = todaySessions.any { it.completed && it.refId == blockRef(b) }) { nav(blockRoute(b)) } }
            val next = p?.blocks?.firstOrNull { b -> todaySessions.none { it.completed && it.refId == blockRef(b) } }
            PrimaryButton(if (next == null) "Today's plan is done — keep exploring" else "Continue learning: ${next.kind.title}") {
                nav(if (next == null) "learn" else blockRoute(next))
            }
        }

        // 2-3. Current stage and the four primary skills
        SectionTitle("Primary skills · current CEFR stage ${overall.display}")
        Panel(onClick = { nav("progress") }) {
            Skill.primarySkills.forEach { s ->
                val lvl = levels[s] ?: CefrLevel.A1
                val m = MasteryEngine.mastery(evidence, s, lvl, now, settings.policy)
                SkillRow(s.title, lvl, m.mastery.toFloat(), settings.policy.thresholdFor(s).toFloat(), m.confidence.title)
            }
        }

        // 4. Supporting modules
        SectionTitle("Supporting skills")
        Panel(onClick = { nav("progress") }) {
            val vocabKnown = revisions.count { it.type.name == "VOCAB" }
            val vocabMastered = revisions.count { it.type.name == "VOCAB" && it.mastered }
            KeyValue("Vocabulary (${(levels[Skill.VOCABULARY] ?: CefrLevel.A1).code})", "$vocabKnown words studied · $vocabMastered long-term")
            val readingDone = progress.values.count { it.completedAt != null && it.lessonId.startsWith("lesson-rd-") }
            KeyValue("Reading (${(levels[Skill.READING] ?: CefrLevel.A1).code})", "$readingDone of ${repo.data.readings.size} passages")
            KeyValue("Listening", if (audios.isEmpty()) "No audio imported" else "${audios.size} audio file(s)")
        }

        // 5. Outstanding revision & 6. recent mistakes
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Panel(Modifier.weight(1f), onClick = { nav("revision") }) {
                SectionTitle("Revision due"); Text("$due", style = MaterialTheme.typography.headlineSmall)
                Muted(if (due == 0) "All caught up" else "items ready")
            }
            Panel(Modifier.weight(1f), onClick = { nav("mistakes") }) {
                SectionTitle("Mistakes"); Text("${mistakes.count { it.status != "RESOLVED" }}", style = MaterialTheme.typography.headlineSmall)
                Muted("open in library")
            }
        }
        if (mistakes.isNotEmpty()) {
            SectionTitle("Recent mistakes")
            mistakes.take(3).forEach { m ->
                Panel(onClick = { nav("mistake/${m.id}") }, padding = 12.dp) {
                    Text(runCatching { MistakeCategory.valueOf(m.category).title }.getOrDefault(m.category), style = MaterialTheme.typography.labelLarge, color = Palette.Rose)
                    Row { Text(m.wrongPart, color = Palette.Rose); Text("  →  ", color = Palette.TextMuted); Text(m.rightPart, color = Palette.GreenSoft) }
                }
            }
        }

        // 7. Weekly consistency
        SectionTitle("This week")
        WeekStrip(sessions, today, settings)

        // 8. Next assessment
        SectionTitle("Next assessment")
        val lastWeekly = assessments.firstOrNull { it.type == "WEEKLY" }?.createdAt
        val lastMonthly = assessments.firstOrNull { it.type == "MONTHLY" }?.createdAt
        val firstDayMs = if (settings.firstUseDay > 0) LocalDate.ofEpochDay(settings.firstUseDay).toEpochDay() * RevisionScheduler.DAY_MS else now
        val weeklyDue = (lastWeekly ?: firstDayMs) + 7 * RevisionScheduler.DAY_MS
        val monthlyDue = (lastMonthly ?: firstDayMs) + 30 * RevisionScheduler.DAY_MS
        Panel(onClick = { nav("assessments") }) {
            KeyValue("Weekly skill assessment", dueText(weeklyDue, now))
            KeyValue("Monthly examination", dueText(monthlyDue, now))
            KeyValue("Stage ${overall.code} examination", "when ready — see Progress")
        }
    }
}

fun dueText(dueAt: Long, now: Long): String {
    val days = ((dueAt - now) / RevisionScheduler.DAY_MS.toDouble())
    return when {
        days <= 0 -> "Available now"
        days < 1 -> "Tomorrow"
        else -> "In ${kotlin.math.ceil(days).toInt()} days"
    }
}

@Composable
private fun PlanRow(b: PlanBlock, done: Boolean, onClick: () -> Unit) {
    Surface(onClick = onClick, color = Palette.Surface.copy(alpha = 0.6f), shape = MaterialTheme.shapes.medium) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
            if (done) Icon(Icons.Filled.CheckCircle, contentDescription = "Done", tint = Palette.Green, modifier = Modifier.size(20.dp))
            else Text("${b.minutes}′", style = MaterialTheme.typography.labelLarge, color = Palette.TextMuted, modifier = Modifier.width(28.dp))
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(b.kind.title, style = MaterialTheme.typography.labelLarge, color = Palette.Green)
                Text(b.title, style = MaterialTheme.typography.bodyMedium)
                Text(b.detail, style = MaterialTheme.typography.bodySmall, color = Palette.TextMuted, maxLines = 2)
            }
        }
    }
}

@Composable
fun SkillRow(title: String, level: CefrLevel, mastery: Float, threshold: Float, confidence: String) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(title, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
            Text("${(mastery * 100).toInt()}%", style = MaterialTheme.typography.labelLarge, color = Palette.TextMuted)
            Spacer(Modifier.width(8.dp))
            LevelPill(level)
        }
        Meter(mastery, threshold = threshold)
        Text("Mastery at ${level.code} · $confidence", style = MaterialTheme.typography.bodySmall, color = Palette.TextFaint)
    }
}

@Composable
fun WeekStrip(sessions: List<StudySessionEntity>, today: Long, settings: AppSettings) {
    val byDay = sessions.groupBy { it.epochDay }.mapValues { e -> e.value.sumOf { it.minutes } }
    val daysStudied = (today - 6..today).count { (byDay[it] ?: 0.0) >= 5.0 }
    Panel {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            for (d in today - 6..today) {
                val minutes = byDay[d] ?: 0.0
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(Modifier.height(48.dp).width(18.dp), contentAlignment = Alignment.BottomCenter) {
                        Meter(1f, Modifier.width(18.dp).height((48 * (minutes / settings.dailyGoalMinutes).coerceIn(0.06, 1.0)).dp),
                            color = if (minutes >= 5) Palette.Green else Palette.SurfaceHighest, height = (48 * (minutes / settings.dailyGoalMinutes).coerceIn(0.06, 1.0)).dp)
                    }
                    Text(LocalDate.ofEpochDay(d).dayOfWeek.getDisplayName(TextStyle.NARROW, Locale.getDefault()), style = MaterialTheme.typography.labelSmall, color = Palette.TextMuted)
                }
            }
        }
        Muted("$daysStudied of ${settings.weeklyTargetDays} target days this week · ${byDay.values.sum().toInt()} minutes")
        Note("Missed days never reset your progress. Pick up wherever you left off.")
    }
}
