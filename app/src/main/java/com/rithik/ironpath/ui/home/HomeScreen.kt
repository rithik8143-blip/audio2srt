package com.rithik.ironpath.ui.home

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rithik.ironpath.AppContainer
import com.rithik.ironpath.data.db.SessionStatus
import com.rithik.ironpath.data.db.WorkoutSessionEntity
import com.rithik.ironpath.data.db.RecoveryEntryEntity
import com.rithik.ironpath.data.repo.DayPlan
import com.rithik.ironpath.domain.analytics.Analytics
import com.rithik.ironpath.domain.analytics.SessionSummary
import com.rithik.ironpath.domain.catalog.ExerciseCatalog
import com.rithik.ironpath.domain.model.UserProfile
import com.rithik.ironpath.ui.components.*
import com.rithik.ironpath.ui.navigation.ipViewModel
import com.rithik.ironpath.ui.recovery.QuickCheckInDialog
import com.rithik.ironpath.ui.theme.Ip
import com.rithik.ironpath.work.RestTimerScheduler
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.TextStyle
import java.util.Locale

data class HomeState(
    val loading: Boolean = true,
    val profile: UserProfile? = null,
    val today: DayPlan? = null,
    val next: DayPlan? = null,
    val open: WorkoutSessionEntity? = null,
    val week: List<Pair<LocalDate, String>> = emptyList(),
    val completedThisWeek: Int = 0,
    val totalCompleted: Int = 0,
    val streak: Int = 0,
    val prsThisMonth: Int = 0,
    val checkIn: RecoveryEntryEntity? = null,
    val programName: String = "",
    val phaseLabel: String = ""
)

class HomeViewModel(private val c: AppContainer) : ViewModel() {
    private val refresh = MutableStateFlow(0)

    val state: StateFlow<HomeState> = combine(
        c.profiles.profile, c.programs.activeProgramEntity, c.workouts.openSession, c.workouts.history,
        combine(c.recovery.today(), c.workouts.records, c.settings.settings, refresh) { a, b, s, _ -> Triple(a, b, s) }
    ) { profile, program, open, history, (checkIn, records, _) ->
        val today = c.time.today()
        val plan = c.coordinator.dayPlan(today)
        val next = if (plan?.isTrainingDay != true) c.coordinator.nextTrainingDay(today) else null
        val ws = Analytics.weekStart(today)
        val weekDays = (0..6).map { ws.plusDays(it.toLong()) }
        val byDay = history.groupBy { it.epochDay }
        // Days before the program existed are not "missed" – the user simply hadn't started yet.
        val programCreated = program?.let { java.time.Instant.ofEpochMilli(it.createdAtMs).atZone(java.time.ZoneId.systemDefault()).toLocalDate() }
        val week = weekDays.map { d ->
            val sessions = byDay[d.toEpochDay()].orEmpty()
            val training = profile?.trainingDays?.contains(d.dayOfWeek) == true
            d to when {
                sessions.any { it.status == SessionStatus.COMPLETED.name } -> "done"
                sessions.any { it.status == SessionStatus.INCOMPLETE.name } -> "partial"
                !training -> "rest"
                programCreated != null && d.isBefore(programCreated) -> "before"
                d.isBefore(today) -> "missed"
                else -> "planned"
            }
        }
        val summaries = history.map { SessionSummary(LocalDate.ofEpochDay(it.epochDay), it.status == SessionStatus.COMPLETED.name, 0.0, 0) }
        val pos = plan?.let { p -> c.programs.active()?.let { com.rithik.ironpath.domain.program.SessionPlanner.weekPosition(it.program, p.absoluteWeek, p.deload) } }
        HomeState(
            loading = false, profile = profile, today = plan, next = next, open = open, week = week,
            completedThisWeek = week.count { it.second == "done" },
            totalCompleted = history.count { it.status == SessionStatus.COMPLETED.name },
            streak = Analytics.consistencyStreakWeeks(summaries, today),
            prsThisMonth = records.count { it.epochDay >= today.withDayOfMonth(1).toEpochDay() },
            checkIn = checkIn, programName = program?.name.orEmpty(),
            phaseLabel = pos?.let { "${it.block.name} · week ${it.weekInBlock + 1} of ${it.block.weeks.size} · ${it.plan.phase.label}" }.orEmpty()
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), HomeState())

    fun start(slot: Int, onStarted: (Long) -> Unit) = viewModelScope.launch { onStarted(c.coordinator.start(slot)) }

    fun saveCheckIn(checkIn: com.rithik.ironpath.domain.recovery.RecoveryCheckIn) = viewModelScope.launch {
        c.recovery.save(checkIn); refresh.value++
    }
}

@Composable
fun HomeScreen(openWorkout: (Long) -> Unit, openProfile: () -> Unit, openDay: (Int, Int) -> Unit, openRecovery: () -> Unit) {
    val vm = ipViewModel { HomeViewModel(it) }
    val s by vm.state.collectAsState()
    val c = Ip.colors
    val context = LocalContext.current
    var pendingSlot by remember { mutableStateOf<Int?>(null) }
    var showCheckIn by remember { mutableStateOf(false) }
    val permission = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { _ ->
        pendingSlot?.let { slot -> vm.start(slot, openWorkout) }
    }
    fun launch(slot: Int) {
        if (Build.VERSION.SDK_INT >= 33 && !RestTimerScheduler.canNotify(context)) {
            pendingSlot = slot; permission.launch(Manifest.permission.POST_NOTIFICATIONS)
        } else vm.start(slot, openWorkout)
    }
    if (showCheckIn) {
        QuickCheckInDialog(
            onDismiss = { showCheckIn = false; pendingSlot?.let { launch(it) } },
            onSave = { ci -> vm.saveCheckIn(ci); showCheckIn = false; pendingSlot?.let { launch(it) } }
        )
    }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).statusBarsPadding().padding(horizontal = 18.dp)) {
        Row(Modifier.fillMaxWidth().padding(top = 14.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(greeting(), style = MaterialTheme.typography.labelLarge, color = c.accent)
                if (!s.profile?.name.isNullOrBlank()) Text(s.profile!!.name, style = MaterialTheme.typography.headlineSmall)
            }
            RoundIconButton(Icons.Filled.Person, "Profile and settings", openProfile)
        }
        Spacer(Modifier.height(16.dp))

        val open = s.open
        if (open != null) {
            IpCard(highlighted = true, modifier = Modifier.fillMaxWidth()) {
                Text("WORKOUT IN PROGRESS", style = MaterialTheme.typography.labelMedium, color = c.accent)
                Text(open.dayName.uppercase(), style = MaterialTheme.typography.headlineLarge)
                Text(if (open.status == SessionStatus.PAUSED.name) "Paused – your sets are saved." else "Your sets are saved as you go.", color = c.textMuted, style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.height(12.dp))
                BigButton("Resume workout", { openWorkout(open.id) }, Modifier.fillMaxWidth().testTag("resume_workout"), icon = Icons.Filled.PlayArrow)
            }
        } else {
            TodayCard(s, onStart = { slot ->
                pendingSlot = slot
                if (s.checkIn == null) showCheckIn = true else launch(slot)
            }, openDay = openDay)
        }

        Spacer(Modifier.height(18.dp))
        SectionLabel("This week", trailing = { Text("${s.completedThisWeek} / 5 done", style = MaterialTheme.typography.labelMedium, color = c.text) })
        WeekStrip(s.week)
        Spacer(Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            StatTile("Workouts", s.totalCompleted.toString(), Modifier.weight(1f), sub = "completed")
            StatTile("Streak", "${s.streak} wk", Modifier.weight(1f), sub = "4+ sessions/week")
            StatTile("PRs", s.prsThisMonth.toString(), Modifier.weight(1f), sub = "this month", accent = s.prsThisMonth > 0)
        }
        Spacer(Modifier.height(16.dp))
        val ci = s.checkIn
        IpCard(onClick = openRecovery, modifier = Modifier.fillMaxWidth()) {
            if (ci == null) {
                Text("Recovery check-in", style = MaterialTheme.typography.titleMedium)
                Text("30 seconds: sleep, soreness and energy adjust today's recommendations.", style = MaterialTheme.typography.bodySmall, color = c.textMuted)
            } else {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("Readiness today", style = MaterialTheme.typography.titleMedium)
                        Text(com.rithik.ironpath.data.db.enumOr(ci.level, com.rithik.ironpath.domain.recovery.ReadinessLevel.GOOD).label, style = MaterialTheme.typography.bodySmall, color = c.textMuted)
                    }
                    Text(ci.score.toString(), style = MaterialTheme.typography.headlineLarge, color = if (ci.score >= 70) c.accent else if (ci.score >= 50) c.warning else c.danger)
                }
                if (ci.sharpPain) InfoBanner("You reported sharp pain. Skip exercises that hurt and get it assessed by a professional.", Modifier.padding(top = 8.dp), warning = true)
            }
        }
        if (s.phaseLabel.isNotBlank()) {
            Spacer(Modifier.height(12.dp))
            Text("${s.programName} program · ${s.phaseLabel}", style = MaterialTheme.typography.bodySmall, color = c.textMuted)
        }
        Spacer(Modifier.height(24.dp))
    }
}

private fun greeting(): String {
    val h = LocalTime.now().hour
    return when { h < 12 -> "GOOD MORNING"; h < 17 -> "GOOD AFTERNOON"; else -> "GOOD EVENING" }
}

@Composable
private fun TodayCard(s: HomeState, onStart: (Int) -> Unit, openDay: (Int, Int) -> Unit) {
    val c = Ip.colors
    val today = s.today
    IpCard(Modifier.fillMaxWidth(), highlighted = today?.isTrainingDay == true, padding = 20.dp) {
        if (today == null) {
            Text("Loading your program…", color = c.textMuted)
            return@IpCard
        }
        Text("TODAY'S TRAINING", style = MaterialTheme.typography.labelMedium, color = c.textMuted)
        val plan = today.plan
        if (plan != null && today.slot != null) {
            Text(plan.dayName.uppercase(), style = MaterialTheme.typography.displayMedium, modifier = Modifier.testTag("today_name"))
            Text(plan.focus, style = MaterialTheme.typography.bodyMedium, color = c.textMuted)
            Spacer(Modifier.height(14.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(20.dp)) {
                Column {
                    Text("ESTIMATED", style = MaterialTheme.typography.labelSmall, color = c.textMuted)
                    Text("${today.programDay?.duration?.totalMinutes ?: 60} MIN", style = MaterialTheme.typography.headlineSmall)
                }
                Column {
                    Text("EXERCISES", style = MaterialTheme.typography.labelSmall, color = c.textMuted)
                    Text("${plan.exercises.size}", style = MaterialTheme.typography.headlineSmall)
                }
                Column {
                    Text("EFFORT", style = MaterialTheme.typography.labelSmall, color = c.textMuted)
                    Text("${plan.week.plan.targetRir} RIR", style = MaterialTheme.typography.headlineSmall)
                }
            }
            if (today.deload) InfoBanner("Deload week: lighter and shorter so you recover and come back stronger.", Modifier.padding(top = 12.dp))
            Spacer(Modifier.height(12.dp))
            plan.exercises.take(7).forEach { e ->
                Text("• ${ExerciseCatalog[e.exerciseId].name}  ${e.sets}×${if (ExerciseCatalog[e.exerciseId].timed) "${e.reps.first}–${e.reps.last}s" else "${e.reps.first}–${e.reps.last}"}",
                    style = MaterialTheme.typography.bodyMedium, color = c.text, modifier = Modifier.padding(vertical = 1.dp))
            }
            Spacer(Modifier.height(16.dp))
            BigButton("Start workout", { onStart(today.slot) }, Modifier.fillMaxWidth().testTag("start_workout"), icon = Icons.Filled.PlayArrow, height = 64.dp)
            TextButton(onClick = { openDay(plan.week.blockIndex, today.slot) }, modifier = Modifier.align(Alignment.CenterHorizontally)) { Text("View full workout") }
        } else {
            Text("RECOVERY DAY", style = MaterialTheme.typography.displayMedium)
            Text("Rest, walk, sleep and eat well – this is when you adapt.", style = MaterialTheme.typography.bodyMedium, color = c.textMuted)
            val next = s.next
            val nextPlan = next?.plan
            if (next != null && nextPlan != null) {
                Spacer(Modifier.height(12.dp))
                Text("Next: ${nextPlan.dayName} on ${next.date.dayOfWeek.getDisplayName(TextStyle.FULL, Locale.getDefault())}", style = MaterialTheme.typography.titleMedium)
                TextButton(onClick = { openDay(nextPlan.week.blockIndex, next.slot ?: 0) }) { Text("Preview or train it today") }
            }
        }
    }
}

@Composable
private fun WeekStrip(week: List<Pair<LocalDate, String>>) {
    val c = Ip.colors
    val today = LocalDate.now()
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        week.forEach { (d, st) ->
            val bg = when (st) { "done" -> c.accent; "partial" -> c.warning.copy(alpha = 0.6f); "missed" -> c.danger.copy(alpha = 0.25f); else -> c.surfaceRaised }
            val fg = if (st == "done") c.onAccent else c.text
            Column(
                Modifier.weight(1f).clip(RoundedCornerShape(12.dp)).background(bg).padding(vertical = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(d.dayOfWeek.getDisplayName(TextStyle.NARROW, Locale.getDefault()), style = MaterialTheme.typography.labelMedium, color = fg)
                Text(when (st) { "done" -> "✓"; "partial" -> "½"; "rest", "before" -> "–"; "missed" -> "×"; else -> "•" },
                    style = MaterialTheme.typography.titleMedium, color = if (d == today && st == "planned") c.accent else fg, textAlign = TextAlign.Center)
            }
        }
    }
}

@Suppress("unused")
private fun DayOfWeek.short() = getDisplayName(TextStyle.SHORT, Locale.getDefault())
