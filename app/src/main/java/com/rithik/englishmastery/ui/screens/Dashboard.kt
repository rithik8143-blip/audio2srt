package com.rithik.englishmastery.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DateRange
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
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
    b.readingId != null -> "lesson/lesson-${b.readingId}"
    b.lessonId != null -> "lesson/${b.lessonId}"
    else -> "learn"
}

fun blockRef(b: PlanBlock): String? = when {
    b.kind == BlockKind.MISTAKE_REVISION -> "revision"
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
    val openMistakes = mistakes.count { it.status != "RESOLVED" }
    val byDay = sessions.groupBy { it.epochDay }.mapValues { e -> e.value.sumOf { it.minutes } }
    val daysStudied = (today - 6..today).count { (byDay[it] ?: 0.0) >= 5.0 }

    Screen("English Mastery", actions = {
        IconButton(onClick = { nav("settings") }) {
            Box(Modifier.size(40.dp).clip(CircleShape).background(Palette.SurfaceHigh), contentAlignment = Alignment.Center) {
                Icon(Icons.Rounded.Settings, contentDescription = "Settings", tint = Palette.TextMuted, modifier = Modifier.size(20.dp))
            }
        }
    }) {
        Text(greeting(), style = MaterialTheme.typography.bodyMedium, color = Palette.TextMuted)

        // 1. Today's 60-minute training — the hero card
        Panel(highlight = true, padding = 20.dp) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Pill("Stage ${overall.code}")
                    Text("Today's training", style = MaterialTheme.typography.headlineSmall)
                    Muted("${minutesToday.toInt()} of ${settings.dailyGoalMinutes} minutes")
                }
                ProgressRing((minutesToday / settings.dailyGoalMinutes).toFloat(), size = 78.dp, stroke = 7.dp) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("${((minutesToday / settings.dailyGoalMinutes) * 100).toInt().coerceAtMost(100)}%", style = MaterialTheme.typography.titleMedium)
                        Text("goal", style = MaterialTheme.typography.bodySmall, color = Palette.TextMuted)
                    }
                }
            }
            val p = plan
            if (p == null) Muted("Planning today's session…")
            else Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                p.blocks.forEachIndexed { i, b -> PlanRow(i + 1, b, done = todaySessions.any { it.completed && it.refId == blockRef(b) }) { nav(blockRoute(b)) } }
            }
            val next = p?.blocks?.firstOrNull { b -> todaySessions.none { it.completed && it.refId == blockRef(b) } }
            Spacer(Modifier.height(2.dp))
            PrimaryButton(if (next == null) "Today's plan is done — keep exploring" else "Continue learning: ${next.kind.title}") {
                nav(if (next == null) "learn" else blockRoute(next))
            }
        }

        // At a glance: revision, mistakes, consistency
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            StatTile("$due", "Revision due", if (due == 0) "All caught up" else "items ready", Modifier.weight(1f), Palette.Green) { nav("revision") }
            StatTile("$openMistakes", "Mistakes", "open in library", Modifier.weight(1f), Palette.Rose) { nav("mistakes") }
            StatTile("$daysStudied/${settings.weeklyTargetDays}", "This week", "days studied", Modifier.weight(1f), Palette.Amber) { nav("progress") }
        }

        // 2-3. Current stage and the four primary skills
        SectionTitle("Primary skills · current CEFR stage ${overall.display}")
        Panel(onClick = { nav("progress") }) {
            Skill.primarySkills.forEachIndexed { i, s ->
                val lvl = levels[s] ?: CefrLevel.A1
                val m = MasteryEngine.mastery(evidence, s, lvl, now, settings.policy)
                if (i > 0) HorizontalDivider(color = Palette.Border, thickness = 1.dp)
                SkillRow(s.title, lvl, m.mastery.toFloat(), settings.policy.thresholdFor(s).toFloat(), m.confidence.title)
            }
        }

        // 4. Supporting modules
        SectionTitle("Supporting skills")
        Panel(onClick = { nav("progress") }, spacing = 0.dp, padding = 16.dp) {
            val vocabKnown = revisions.count { it.type.name == "VOCAB" }
            val vocabMastered = revisions.count { it.type.name == "VOCAB" && it.mastered }
            val readingDone = progress.values.count { it.completedAt != null && it.lessonId.startsWith("lesson-rd-") }
            ListRow("Vocabulary (${(levels[Skill.VOCABULARY] ?: CefrLevel.A1).code})", "$vocabKnown words studied · $vocabMastered long-term",
                leading = { IconBadge(moduleColor(com.rithik.englishmastery.core.model.Module.VOCABULARY), size = 36.dp) { Text("D", style = MaterialTheme.typography.labelLarge, color = moduleColor(com.rithik.englishmastery.core.model.Module.VOCABULARY)) } })
            ListRow("Reading (${(levels[Skill.READING] ?: CefrLevel.A1).code})", "$readingDone of ${repo.data.readings.size} passages", divider = true,
                leading = { IconBadge(moduleColor(com.rithik.englishmastery.core.model.Module.READING), size = 36.dp) { Text("E", style = MaterialTheme.typography.labelLarge, color = moduleColor(com.rithik.englishmastery.core.model.Module.READING)) } })
            ListRow("Listening", if (audios.isEmpty()) "No audio imported" else "${audios.size} audio file(s)", divider = true,
                leading = { IconBadge(moduleColor(com.rithik.englishmastery.core.model.Module.LISTENING), size = 36.dp) { Text("F", style = MaterialTheme.typography.labelLarge, color = moduleColor(com.rithik.englishmastery.core.model.Module.LISTENING)) } })
        }

        // 6. Recent mistakes
        if (mistakes.isNotEmpty()) {
            SectionTitle("Recent mistakes")
            Panel(spacing = 0.dp, padding = 16.dp) {
                mistakes.take(3).forEachIndexed { i, m ->
                    if (i > 0) HorizontalDivider(color = Palette.Border, modifier = Modifier.padding(vertical = 10.dp))
                    Column(
                        Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).clickable { nav("mistake/${m.id}") },
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(runCatching { MistakeCategory.valueOf(m.category).title }.getOrDefault(m.category), style = MaterialTheme.typography.labelMedium, color = Palette.Rose)
                        DiffLine(m.wrongPart, m.rightPart)
                    }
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
        Panel(onClick = { nav("assessments") }, spacing = 0.dp, padding = 16.dp) {
            ListRow("Weekly skill assessment", leading = { IconBadge(Palette.Sky, size = 36.dp) { Icon(Icons.Rounded.DateRange, null, tint = Palette.Sky, modifier = Modifier.size(18.dp)) } },
                trailing = { DuePill(dueText(weeklyDue, now)) })
            ListRow("Monthly examination", divider = true, leading = { IconBadge(Palette.Violet, size = 36.dp) { Icon(Icons.Rounded.Star, null, tint = Palette.Violet, modifier = Modifier.size(18.dp)) } },
                trailing = { DuePill(dueText(monthlyDue, now)) })
            ListRow("Stage ${overall.code} examination", "when ready — see Progress", divider = true,
                leading = { IconBadge(Palette.Amber, size = 36.dp) { Icon(Icons.Rounded.CheckCircle, null, tint = Palette.Amber, modifier = Modifier.size(18.dp)) } })
        }
    }
}

private fun greeting(): String {
    val h = java.time.LocalTime.now().hour
    return when {
        h < 5 -> "Studying late? Every minute counts."
        h < 12 -> "Good morning — ready for today's session?"
        h < 17 -> "Good afternoon — let's keep the momentum."
        else -> "Good evening — a focused session awaits."
    }
}

@Composable
private fun DuePill(text: String) = Pill(text, if (text == "Available now") Palette.Green else Palette.TextMuted)

fun dueText(dueAt: Long, now: Long): String {
    val days = ((dueAt - now) / RevisionScheduler.DAY_MS.toDouble())
    return when {
        days <= 0 -> "Available now"
        days < 1 -> "Tomorrow"
        else -> "In ${kotlin.math.ceil(days).toInt()} days"
    }
}

@Composable
private fun PlanRow(number: Int, b: PlanBlock, done: Boolean, onClick: () -> Unit) {
    Surface(onClick = onClick, color = Palette.Charcoal.copy(alpha = 0.35f), shape = RoundedCornerShape(16.dp), border = BorderStroke(1.dp, Palette.Border.copy(alpha = 0.7f))) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier.size(32.dp).clip(CircleShape).background(if (done) Palette.Green else Palette.SurfaceHighest),
                contentAlignment = Alignment.Center,
            ) {
                if (done) Icon(Icons.Rounded.Check, contentDescription = "Done", tint = Palette.Charcoal, modifier = Modifier.size(18.dp))
                else Text("$number", style = MaterialTheme.typography.labelLarge, color = Palette.Text)
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(b.kind.title, style = MaterialTheme.typography.labelMedium, color = Palette.Green)
                Text(b.title, style = MaterialTheme.typography.titleSmall, color = if (done) Palette.TextMuted else Palette.Text)
                Text(b.detail, style = MaterialTheme.typography.bodySmall, color = Palette.TextMuted, maxLines = 2)
            }
            Spacer(Modifier.width(8.dp))
            Text("${b.minutes}′", style = MaterialTheme.typography.labelMedium, color = Palette.TextMuted)
        }
    }
}

@Composable
fun SkillRow(title: String, level: CefrLevel, mastery: Float, threshold: Float, confidence: String) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(title, style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
            Text("${(mastery * 100).toInt()}%", style = MaterialTheme.typography.labelLarge, color = Palette.Text)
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
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Bottom) {
            for (d in today - 6..today) {
                val minutes = byDay[d] ?: 0.0
                val frac = (minutes / settings.dailyGoalMinutes).coerceIn(0.08, 1.0).toFloat()
                val h by animateFloatAsState(frac, tween(700), label = "bar")
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Box(Modifier.height(64.dp).width(22.dp).clip(RoundedCornerShape(8.dp)).background(Palette.SurfaceHighest.copy(alpha = 0.5f)), contentAlignment = Alignment.BottomCenter) {
                        Box(
                            Modifier.fillMaxWidth().fillMaxHeight(h).clip(RoundedCornerShape(8.dp))
                                .background(if (minutes >= 5) Brush.verticalGradient(listOf(Palette.GreenBright, Palette.Green)) else Brush.verticalGradient(listOf(Palette.SurfaceHighest, Palette.SurfaceHighest))),
                        )
                    }
                    Text(
                        LocalDate.ofEpochDay(d).dayOfWeek.getDisplayName(TextStyle.NARROW, Locale.getDefault()),
                        style = MaterialTheme.typography.labelSmall,
                        color = if (d == today) Palette.Green else Palette.TextMuted,
                    )
                }
            }
        }
        Muted("$daysStudied of ${settings.weeklyTargetDays} target days this week · ${byDay.values.sum().toInt()} minutes")
        Note("Missed days never reset your progress. Pick up wherever you left off.")
    }
}
