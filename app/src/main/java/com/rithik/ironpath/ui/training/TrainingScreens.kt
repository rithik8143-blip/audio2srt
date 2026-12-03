package com.rithik.ironpath.ui.training

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rithik.ironpath.AppContainer
import com.rithik.ironpath.data.db.SessionStatus
import com.rithik.ironpath.data.repo.ActiveProgram
import com.rithik.ironpath.domain.analytics.Analytics
import com.rithik.ironpath.domain.assessment.LevelAssessment
import com.rithik.ironpath.domain.assessment.LevelRecommendation
import com.rithik.ironpath.domain.assessment.ReassessmentData
import com.rithik.ironpath.domain.catalog.ExerciseCatalog
import com.rithik.ironpath.domain.model.BaselineLift
import com.rithik.ironpath.domain.model.Muscle
import com.rithik.ironpath.domain.model.TrainingLevel
import com.rithik.ironpath.domain.model.UserProfile
import com.rithik.ironpath.domain.program.SessionPlanner
import com.rithik.ironpath.domain.program.WeekPosition
import com.rithik.ironpath.domain.progression.OneRepMax
import com.rithik.ironpath.domain.workout.VolumeCalculator
import com.rithik.ironpath.ui.components.*
import com.rithik.ironpath.ui.navigation.ipViewModel
import com.rithik.ironpath.ui.progress.HorizontalBars
import com.rithik.ironpath.ui.theme.Ip
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.DayOfWeek
import java.time.format.TextStyle
import java.util.Locale

data class TrainingState(
    val program: ActiveProgram? = null,
    val profile: UserProfile? = null,
    val week: WeekPosition? = null,
    val absoluteWeek: Int = 0,
    val deloadOverride: Boolean = false
)

class TrainingViewModel(private val c: AppContainer) : ViewModel() {
    val state: StateFlow<TrainingState> = combine(c.programs.activeProgram, c.profiles.profile, c.settings.settings) { p, prof, s ->
        if (p == null) TrainingState(profile = prof) else {
            val w = p.absoluteWeek(c.time.today())
            TrainingState(p, prof, SessionPlanner.weekPosition(p.program, w, s.deloadOverrideWeek == w), w, s.deloadOverrideWeek == w)
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), TrainingState())
}

@Composable
fun TrainingScreen(openDay: (Int, Int) -> Unit, openReassess: () -> Unit) {
    val vm = ipViewModel { TrainingViewModel(it) }
    val s by vm.state.collectAsState()
    val c = Ip.colors
    val p = s.program
    val profile = s.profile
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).statusBarsPadding().padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("TRAINING", style = MaterialTheme.typography.headlineLarge)
        if (p == null || profile == null || s.week == null) { EmptyState("No program yet", "Finish onboarding to generate your program."); return@Column }
        val t = p.program.template
        val week = s.week!!
        IpCard(Modifier.fillMaxWidth(), highlighted = true) {
            Text("${t.level.label.uppercase()} · ${p.program.objective.label.uppercase()}", style = MaterialTheme.typography.labelMedium, color = c.accent)
            Text("${t.name} program", style = MaterialTheme.typography.headlineMedium)
            Text(t.summary, style = MaterialTheme.typography.bodyMedium, color = c.textMuted)
            Spacer(Modifier.height(8.dp))
            KeyValue("Current block", week.block.name)
            KeyValue("Week", "${week.weekInBlock + 1} of ${week.block.weeks.size} · ${week.plan.phase.label}")
            KeyValue("Effort target", "${week.plan.targetRir} reps in reserve")
            KeyValue("Program length", t.suggestedDuration)
            if (week.plan.isDeload) InfoBanner("This is a deload week" + if (s.deloadOverride) " (you chose it in Recovery)." else " (planned).", Modifier.padding(top = 8.dp))
        }
        SectionLabel("Weekly calendar")
        val days = profile.trainingDays
        DayOfWeek.entries.forEach { dow ->
            val slot = days.indexOf(dow)
            val day = if (slot >= 0) week.block.days.firstOrNull { it.slot == slot } else null
            IpCard(Modifier.fillMaxWidth(), onClick = day?.let { d -> { openDay(week.blockIndex, d.slot) } }, padding = 14.dp) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(dow.getDisplayName(TextStyle.SHORT, Locale.getDefault()).uppercase(), style = MaterialTheme.typography.labelLarge, color = c.textMuted, modifier = Modifier.width(52.dp))
                    Column(Modifier.weight(1f)) {
                        Text(day?.name ?: "Recovery", style = MaterialTheme.typography.titleMedium)
                        Text(day?.let { "${it.exercises.size} exercises · ~${it.duration.totalMinutes} min · ${it.focus}" } ?: "Rest, walk, mobility", style = MaterialTheme.typography.bodySmall, color = c.textMuted)
                    }
                }
            }
        }
        SectionLabel("Weekly sets per muscle")
        val vol = VolumeCalculator.weeklySets(week.block.days.flatMap { d -> d.exercises.map { ExerciseCatalog[it.exerciseId] to it.prescription.sets } })
        HorizontalBars(Muscle.entries.map { it.label.substringBefore(" (") to vol.getValue(it) }.filter { it.second > 0 }, Modifier.fillMaxWidth(), " sets")
        Text("Counted as 1 set for the primary muscle and ½ for each secondary muscle. Deload weeks use about half.", style = MaterialTheme.typography.bodySmall, color = c.textMuted)
        SectionLabel("Why this split")
        Text(t.splitRationale, style = MaterialTheme.typography.bodyMedium)
        if (p.program.adjustments.isNotEmpty()) {
            SectionLabel("Personalised for you")
            BulletList(p.program.adjustments)
        }
        BigButton("Request level reassessment", openReassess, Modifier.fillMaxWidth(), secondary = true)
        Spacer(Modifier.height(12.dp))
    }
}

/* ------------------------------------------------------------------ day detail */

class DayViewModel(private val c: AppContainer) : ViewModel() {
    val program = c.programs.activeProgram.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)
    val open = c.workouts.openSession.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)
    fun start(slot: Int, onStarted: (Long) -> Unit) = viewModelScope.launch { onStarted(c.coordinator.start(slot)) }
}

@Composable
fun DayDetailScreen(block: Int, slot: Int, back: () -> Unit, openExercise: (String) -> Unit, openWorkout: (Long) -> Unit) {
    val vm = ipViewModel { DayViewModel(it) }
    val p by vm.program.collectAsState()
    val open by vm.open.collectAsState()
    val c = Ip.colors
    val day = p?.program?.blocks?.getOrNull(block)?.days?.firstOrNull { it.slot == slot }
    Column(Modifier.fillMaxSize().statusBarsPadding()) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(4.dp)) {
            IconButton(onClick = back) { Icon(Icons.Filled.ArrowBack, "Back") }
            Text(day?.name ?: "Workout", style = MaterialTheme.typography.titleLarge)
        }
        if (day == null) { EmptyState("Not found", "This workout is not part of your current program."); return@Column }
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(day.focus, style = MaterialTheme.typography.bodyMedium, color = c.textMuted)
            val d = day.duration
            IpCard(Modifier.fillMaxWidth()) {
                Text("ESTIMATED ${d.totalMinutes} MIN", style = MaterialTheme.typography.labelLarge, color = c.accent)
                KeyValue("Warm-up", "${d.warmupMinutes} min")
                KeyValue("Main exercises (incl. warm-up sets & rest)", "${d.mainWorkMinutes} min")
                KeyValue("Accessory work", "${d.accessoryMinutes} min")
                KeyValue("Cool-down", "${d.cooldownMinutes} min")
                KeyValue("Logging", "${d.loggingMinutes} min")
                Text("Calculated from sets, reps, tempo, rest, transitions and warm-up sets. Pause or extend any time – technique comes first.", style = MaterialTheme.typography.bodySmall, color = c.textMuted)
            }
            SectionLabel("General warm-up (about 8 min)")
            BulletList(listOf("3–5 min easy cardio (bike, rower, brisk walk)", "Dynamic mobility for today's joints: leg swings, hip circles, arm circles, band pull-aparts", "Ramp-up sets for the first main lift are listed in the workout"))
            day.exercises.forEachIndexed { i, pe ->
                val ex = ExerciseCatalog[pe.exerciseId]
                val pr = pe.prescription
                IpCard(Modifier.fillMaxWidth(), onClick = { openExercise(ex.id) }) {
                    Text("${i + 1}. ${pr.role.label.uppercase()}", style = MaterialTheme.typography.labelSmall, color = c.accent)
                    Text(ex.name, style = MaterialTheme.typography.titleMedium)
                    Text("${pr.sets} × ${pr.reps.first}–${pr.reps.last}${if (ex.timed) " s" else ""}${if (ex.unilateral) " per side" else ""} · rest ${pr.restSeconds}s · tempo ${pr.tempo.label}" +
                        if (pr.technique.name != "STRAIGHT") " · ${pr.technique.label}" else "", style = MaterialTheme.typography.bodySmall, color = c.textMuted)
                    pe.note?.let { Text(it, style = MaterialTheme.typography.bodySmall, color = c.steel) }
                }
            }
            SectionLabel("Cool-down (about 5 min)")
            BulletList(listOf("2–3 min easy walking or cycling to bring your heart rate down", "Gentle stretches for the muscles you trained, 20–30 s each, without pain"))
            Spacer(Modifier.height(12.dp))
        }
        Box(Modifier.padding(16.dp)) {
            if (open != null) BigButton("Resume current workout", { openWorkout(open!!.id) }, Modifier.fillMaxWidth())
            else BigButton("Start this workout now", { vm.start(slot, openWorkout) }, Modifier.fillMaxWidth().testTag("start_day"), icon = Icons.Filled.PlayArrow)
        }
    }
}

/* ------------------------------------------------------------------ reassessment */

class ReassessViewModel(private val c: AppContainer) : ViewModel() {
    val result = MutableStateFlow<LevelRecommendation?>(null)
    val profile = c.profiles.profile.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)
    val message = MutableStateFlow<String?>(null)

    init {
        viewModelScope.launch {
            val p = c.profiles.get() ?: return@launch
            val today = c.time.today()
            val history = c.workouts.sessionHistory()
            val from8 = today.minusWeeks(8).toEpochDay()
            val recent = history.filter { it.epochDay >= from8 }
            val weeks = c.profiles.weeksOnCurrentLevel()
            val plannedSessions = (minOf(8, maxOf(1, weeks)) * 5).toDouble()
            val adherence = (recent.count { it.status == SessionStatus.COMPLETED.name } / plannedSessions).coerceAtMost(1.0)
            val from4 = today.minusWeeks(4).toEpochDay()
            var planned = 0; var done = 0; var controlled = 0; var total = 0
            for (sess in history.filter { it.epochDay >= from4 }) {
                val (_, exs, sets) = c.workouts.sessionDetail(sess.id)
                val working = sets.filter { !it.isWarmup }
                planned += exs.sumOf { it.targetSets }; done += working.count { it.completed }
                exs.forEach { e -> val n = working.count { it.sessionExerciseId == e.id && it.completed }; total += n; if (e.controlled && !e.painReported) controlled += n }
            }
            val readiness = c.recovery.since(28).map { it.score }.takeIf { it.isNotEmpty() }?.average()
            val best = mutableMapOf<BaselineLift, Double>()
            var change = 0.0; var changes = 0
            for (lift in BaselineLift.entries) {
                val perf = c.workouts.performanceHistory(lift.anchorExerciseId, 20).filter { it.epochDay >= from8 }
                val e1 = perf.mapNotNull { pp -> pp.completedSets.mapNotNull { OneRepMax.epley(it.weightKg, it.reps) }.maxOrNull()?.let { pp.epochDay to it } }.sortedBy { it.first }
                if (e1.isNotEmpty()) best[lift] = e1.maxOf { it.second }
                if (e1.size >= 2 && e1.first().second > 0) { change += (e1.last().second - e1.first().second) / e1.first().second * 100; changes++ }
            }
            // Main lifts of the program are used when the classic barbell lifts are not trained.
            if (changes == 0) {
                val program = c.programs.active()
                val mains = program?.program?.blocks?.flatMap { b -> b.days.flatMap { d -> d.exercises.filter { it.prescription.role.name == "MAIN" }.map { it.exerciseId } } }?.distinct().orEmpty()
                for (id in mains) {
                    val e1 = c.workouts.performanceHistory(id, 20).filter { it.epochDay >= from8 }.mapNotNull { pp -> pp.completedSets.mapNotNull { OneRepMax.epley(it.weightKg, it.reps) }.maxOrNull()?.let { pp.epochDay to it } }.sortedBy { it.first }
                    if (e1.size >= 2 && e1.first().second > 0) { change += (e1.last().second - e1.first().second) / e1.first().second * 100; changes++ }
                }
            }
            result.value = LevelAssessment.reassess(
                ReassessmentData(p.level, weeks, adherence, if (planned == 0) 0.0 else done.toDouble() / planned, if (total == 0) 0.0 else controlled.toDouble() / total,
                    readiness, if (changes == 0) 0.0 else change / changes, p.sex, p.weightKg, best)
            )
        }
    }

    fun switchTo(level: TrainingLevel) = viewModelScope.launch {
        val p = c.profiles.get() ?: return@launch
        c.profiles.update(p.copy(level = level), levelReason = "Reassessment")
        message.value = "Switched to ${level.label}. A new program starts this week – your history is kept."
    }
}

@Composable
fun ReassessScreen(back: () -> Unit) {
    val vm = ipViewModel { ReassessViewModel(it) }
    val r by vm.result.collectAsState()
    val p by vm.profile.collectAsState()
    val msg by vm.message.collectAsState()
    val c = Ip.colors
    Column(Modifier.fillMaxSize().statusBarsPadding()) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(4.dp)) {
            IconButton(onClick = back) { Icon(Icons.Filled.ArrowBack, "Back") }
            Text("Level reassessment", style = MaterialTheme.typography.titleLarge)
        }
        Column(Modifier.verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("IRONPATH never promotes you just because time has passed. It looks at consistency, completed volume, technique (your own rating), recovery and strength progress.", style = MaterialTheme.typography.bodyMedium, color = c.textMuted)
            val rec = r
            if (rec == null) { CircularProgressIndicator(color = c.accent); return@Column }
            IpCard(Modifier.fillMaxWidth(), highlighted = true) {
                Text("CURRENT: ${p?.level?.label?.uppercase() ?: ""}", style = MaterialTheme.typography.labelMedium, color = c.textMuted)
                Text("Recommended: ${rec.level.label}", style = MaterialTheme.typography.headlineSmall)
                Text(rec.summary, style = MaterialTheme.typography.bodyMedium)
            }
            rec.criteria.forEach { cr ->
                Row {
                    Text(if (cr.met) "✓" else "✗", color = if (cr.met) c.success else c.danger, modifier = Modifier.width(24.dp))
                    Column { Text(cr.name, style = MaterialTheme.typography.titleSmall); Text(cr.detail, style = MaterialTheme.typography.bodySmall, color = c.textMuted) }
                }
            }
            msg?.let { InfoBanner(it) }
            SectionLabel("Choose level")
            TrainingLevel.entries.forEach { l ->
                OutlinedButton(onClick = { vm.switchTo(l) }, enabled = p?.level != l, modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp)) {
                    Text(if (p?.level == l) "${l.label} (current)" else "Switch to ${l.label}" + if (l == rec.level) " – recommended" else "")
                }
            }
        }
    }
}
