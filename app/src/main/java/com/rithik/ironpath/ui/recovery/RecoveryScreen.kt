package com.rithik.ironpath.ui.recovery

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rithik.ironpath.AppContainer
import com.rithik.ironpath.data.db.RecoveryEntryEntity
import com.rithik.ironpath.data.db.SessionStatus
import com.rithik.ironpath.data.db.enumOr
import com.rithik.ironpath.domain.analytics.Analytics
import com.rithik.ironpath.domain.recovery.*
import com.rithik.ironpath.ui.components.*
import com.rithik.ironpath.ui.navigation.ipViewModel
import com.rithik.ironpath.ui.progress.LineChart
import com.rithik.ironpath.ui.theme.Ip
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDate

data class RecoveryState(
    val today: RecoveryEntryEntity? = null,
    val history: List<RecoveryEntryEntity> = emptyList(),
    val restDaysThisWeek: Int = 0,
    val deload: DeloadAdvice? = null,
    val deloadThisWeek: Boolean = false,
    val currentWeek: Int = 0
)

class RecoveryViewModel(private val c: AppContainer) : ViewModel() {
    val state: StateFlow<RecoveryState> = combine(c.recovery.today(), c.recovery.all, c.workouts.history, c.settings.settings) { today, all, history, settings ->
        val now = c.time.today()
        val ws = Analytics.weekStart(now)
        val trainedDays = history.map { it.epochDay }.toSet()
        val passed = (0..6).map { ws.plusDays(it.toLong()) }.filter { !it.isAfter(now) }
        val restDays = passed.count { it.toEpochDay() !in trainedDays }
        val program = c.programs.active()
        val week = program?.absoluteWeek(now) ?: 0
        val lastDeloadWeek = if (settings.deloadOverrideWeek >= 0) settings.deloadOverrideWeek else -1
        val cycle = program?.program?.cycleLengthWeeks ?: 10
        val weeksSince = if (lastDeloadWeek >= 0) week - lastDeloadWeek else week % cycle
        val recent = all.filter { it.epochDay >= now.toEpochDay() - 13 }.map { it.score }
        val advice = DeloadAdvisor.advise(recent, decliningExercises(), weeksSince, cycle)
        RecoveryState(today, all, restDays, advice, settings.deloadOverrideWeek == week, week)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), RecoveryState())

    private suspend fun decliningExercises(): Int {
        val recent = c.workouts.sessionHistory().take(10)
        val ids = recent.flatMap { c.workouts.sessionDetail(it.id).second.map { e -> e.exerciseId } }.distinct().take(12)
        return ids.count { id ->
            val h = c.workouts.performanceHistory(id, 2)
            h.size == 2 && h[0].topWeight <= h[1].topWeight && h[0].completedSets.sumOf { it.reps } < h[1].completedSets.sumOf { it.reps }
        }
    }

    fun save(ci: RecoveryCheckIn, notes: String) = viewModelScope.launch { c.recovery.save(ci, notes) }

    fun setDeloadThisWeek(on: Boolean) = viewModelScope.launch {
        c.settings.setDeloadOverrideWeek(if (on) state.value.currentWeek else -1)
    }
}

@Composable
fun RecoveryScreen() {
    val vm = ipViewModel { RecoveryViewModel(it) }
    val s by vm.state.collectAsState()
    val c = Ip.colors
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).statusBarsPadding().padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("RECOVERY", style = MaterialTheme.typography.headlineLarge)
        val today = s.today
        if (today != null) {
            val result = Readiness.evaluate(today.toCheckIn())
            IpCard(Modifier.fillMaxWidth(), highlighted = true) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("TRAINING READINESS", style = MaterialTheme.typography.labelMedium, color = c.textMuted)
                        Text(result.level.label, style = MaterialTheme.typography.headlineSmall)
                    }
                    Text(result.score.toString(), style = MaterialTheme.typography.displayMedium, color = scoreColor(result.score))
                }
                Spacer(Modifier.height(8.dp))
                result.advice.forEach { a -> InfoBanner(a, Modifier.padding(top = 6.dp), warning = a.contains("pain") || result.level == ReadinessLevel.LOW) }
            }
        }
        SectionLabel(if (today == null) "Today's check-in" else "Update today's check-in")
        CheckInForm(initial = today?.toCheckIn(), onSave = { ci, notes -> vm.save(ci, notes) })

        SectionLabel("Last 14 days")
        val now = LocalDate.now().toEpochDay()
        val pts = s.history.filter { it.epochDay >= now - 13 }
        if (pts.size >= 2) {
            LineChart(pts.map { LocalDate.ofEpochDay(it.epochDay) to it.score.toDouble() }, Modifier.fillMaxWidth().height(160.dp), unit = "", minY = 0.0, maxY = 100.0)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatTile("Avg sleep", "%.1f h".format(pts.map { it.sleepHours }.average()), Modifier.weight(1f))
                StatTile("Avg soreness", "%.1f/5".format(pts.map { it.soreness }.average()), Modifier.weight(1f))
                StatTile("Rest days", "${s.restDaysThisWeek}", Modifier.weight(1f), sub = "this week")
            }
        } else EmptyState("Not enough check-ins yet", "Log at least two days to see your recovery trend.")

        SectionLabel("Deload")
        IpCard(Modifier.fillMaxWidth()) {
            val adv = s.deload
            if (adv != null && adv.suggest) {
                Text("A deload week is suggested", style = MaterialTheme.typography.titleMedium, color = c.warning)
                adv.reasons.forEach { Text("• $it", style = MaterialTheme.typography.bodySmall, color = c.textMuted) }
            } else {
                Text("No unplanned deload needed", style = MaterialTheme.typography.titleMedium)
                Text("Planned deloads are built into your program. Recovery trends and performance are checked here.", style = MaterialTheme.typography.bodySmall, color = c.textMuted)
            }
            Spacer(Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Make this week a deload", style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
                Switch(s.deloadThisWeek, vm::setDeloadThisWeek, modifier = Modifier.testTag("deload_switch"))
            }
        }
        InfoBanner("IRONPATH does not diagnose medical conditions. Sharp pain, numbness, swelling, chest pain or dizziness mean stop training and see a qualified professional.", warning = true)
        Spacer(Modifier.height(12.dp))
    }
}

@Composable
fun scoreColor(score: Int) = when { score >= 70 -> Ip.colors.accent; score >= 50 -> Ip.colors.warning; else -> Ip.colors.danger }

fun RecoveryEntryEntity.toCheckIn() = RecoveryCheckIn(sleepHours, sleepQuality, soreness, energy, perceivedRecovery, sharpPain)

@Composable
fun CheckInForm(initial: RecoveryCheckIn?, onSave: (RecoveryCheckIn, String) -> Unit, compact: Boolean = false) {
    var sleep by remember(initial) { mutableFloatStateOf((initial?.sleepHours ?: 7.0).toFloat()) }
    var quality by remember(initial) { mutableIntStateOf(initial?.sleepQuality ?: 3) }
    var soreness by remember(initial) { mutableIntStateOf(initial?.soreness ?: 2) }
    var energy by remember(initial) { mutableIntStateOf(initial?.energy ?: 3) }
    var recovery by remember(initial) { mutableIntStateOf(initial?.perceivedRecovery ?: 3) }
    var pain by remember(initial) { mutableStateOf(initial?.sharpPainOrInjury ?: false) }
    var notes by remember { mutableStateOf("") }
    val c = Ip.colors
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("How did you sleep? ${"%.1f".format(sleep)} h", style = MaterialTheme.typography.titleSmall)
        Slider(sleep, { sleep = (it * 2).toInt() / 2f }, valueRange = 3f..11f, steps = 15)
        Rating("Sleep quality", quality, { quality = it }, "poor", "great")
        Rating("How sore are your muscles?", soreness, { soreness = it }, "not sore", "very sore")
        Rating("How energetic do you feel?", energy, { energy = it }, "drained", "full of energy")
        Rating("Overall, how recovered do you feel?", recovery, { recovery = it }, "not at all", "fully")
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Sharp pain or a possible injury", style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
            Switch(pain, { pain = it })
        }
        if (pain) InfoBanner("Stop any exercise that causes sharp pain and get it assessed by a doctor or physiotherapist. Train other areas only if they are pain-free.", warning = true)
        if (!compact) OutlinedTextField(notes, { notes = it.take(200) }, label = { Text("Notes (optional)") }, modifier = Modifier.fillMaxWidth())
        BigButton("Save check-in", { onSave(RecoveryCheckIn(sleep.toDouble(), quality, soreness, energy, recovery, pain), notes) }, Modifier.fillMaxWidth().testTag("save_checkin"))
        Text("Your answers adjust sets and effort targets for today. They are kept only on this phone.", style = MaterialTheme.typography.bodySmall, color = c.textMuted)
    }
}

@Composable
private fun Rating(label: String, value: Int, onChange: (Int) -> Unit, low: String, high: String) {
    Column {
        Text(label, style = MaterialTheme.typography.titleSmall)
        Spacer(Modifier.height(4.dp))
        ChoiceChips((1..5).toList(), value, { it.toString() }, onChange)
        Text("1 = $low · 5 = $high", style = MaterialTheme.typography.bodySmall, color = Ip.colors.textMuted)
    }
}

@Composable
fun QuickCheckInDialog(onDismiss: () -> Unit, onSave: (RecoveryCheckIn) -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {},
        dismissButton = { TextButton(onClick = onDismiss, modifier = Modifier.testTag("skip_checkin")) { Text("Skip – start workout") } },
        title = { Text("Quick check-in") },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                CheckInForm(initial = null, onSave = { ci, _ -> onSave(ci) }, compact = true)
            }
        }
    )
}

@Suppress("unused")
private fun level(e: RecoveryEntryEntity) = enumOr(e.level, ReadinessLevel.GOOD)
