package com.rithik.ironpath.ui.progress

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rithik.ironpath.AppContainer
import com.rithik.ironpath.data.db.*
import com.rithik.ironpath.domain.analytics.Analytics
import com.rithik.ironpath.domain.analytics.TimeRange
import com.rithik.ironpath.domain.catalog.ExerciseCatalog
import com.rithik.ironpath.domain.model.Muscle
import com.rithik.ironpath.domain.nutrition.Macros
import com.rithik.ironpath.domain.nutrition.NutritionCalculator
import com.rithik.ironpath.domain.progression.PrType
import com.rithik.ironpath.domain.workout.VolumeCalculator
import com.rithik.ironpath.ui.components.*
import com.rithik.ironpath.ui.navigation.ipViewModel
import com.rithik.ironpath.ui.theme.Ip
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

data class ProgressData(
    val sessions: List<WorkoutSessionEntity> = emptyList(),
    val sets: List<CompletedSetRow> = emptyList(),
    val records: List<PersonalRecordEntity> = emptyList(),
    val body: List<BodyMeasurementEntity> = emptyList(),
    val nutrition: List<NutritionEntryEntity> = emptyList(),
    val recovery: List<RecoveryEntryEntity> = emptyList(),
    val profile: UserProfileEntity? = null
)

class ProgressViewModel(private val c: AppContainer) : ViewModel() {
    val range = MutableStateFlow(TimeRange.MONTH)
    val selected = MutableStateFlow<String?>(null)

    val data: StateFlow<ProgressData> = combine(
        combine(c.workouts.history, c.workouts.completedSets, c.workouts.records) { a, b, r -> Triple(a, b, r) },
        c.body.all, c.nutrition.allEntries, c.recovery.all, c.profiles.profileEntity
    ) { (h, s, r), body, n, rec, p -> ProgressData(h, s, r, body, n, rec, p) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), ProgressData())

    fun today(): LocalDate = c.time.today()

    fun saveMeasurement(weight: Double?, waist: Double?, chest: Double?, arm: Double?, thigh: Double?, hips: Double?) =
        viewModelScope.launch { c.body.save(weight, waist, chest, arm, thigh, hips) }
}

private val dFmt = DateTimeFormatter.ofPattern("d MMM yyyy")

@Composable
fun ProgressScreen(openExercise: (String) -> Unit, openSession: (Long) -> Unit) {
    val vm = ipViewModel { ProgressViewModel(it) }
    val d by vm.data.collectAsState()
    val range by vm.range.collectAsState()
    val selected by vm.selected.collectAsState()
    val c = Ip.colors
    val today = vm.today()
    val from = today.minusDays(range.days.toLong() - 1).toEpochDay()
    var showMeasure by remember { mutableStateOf(false) }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).statusBarsPadding().padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("PROGRESS", style = MaterialTheme.typography.headlineLarge)
        ChoiceChips(TimeRange.entries, range, { it.label }, { vm.range.value = it })

        val inRange = d.sessions.filter { it.epochDay >= from }
        val setsInRange = d.sets.filter { it.epochDay >= from }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            StatTile("Completed", "${d.sessions.count { it.status == SessionStatus.COMPLETED.name }}", Modifier.weight(1f), sub = "all time")
            StatTile("This ${range.label.lowercase()}", "${inRange.count { it.status == SessionStatus.COMPLETED.name }}", Modifier.weight(1f), sub = "${inRange.count { it.status == SessionStatus.INCOMPLETE.name }} incomplete")
            StatTile("Volume", "${fmtKg(setsInRange.sumOf { it.weightKg * it.reps } / 1000.0)} t", Modifier.weight(1f), sub = "kg × reps")
        }

        SectionLabel("Weekly workout completion")
        val weeks = if (range == TimeRange.YEAR) 26 else 8
        val summaries = d.sessions.map { com.rithik.ironpath.domain.analytics.SessionSummary(LocalDate.ofEpochDay(it.epochDay), it.status == SessionStatus.COMPLETED.name, 0.0, 0) }
        val wk = Analytics.weeklyCompletion(summaries, today, weeks)
        if (d.sessions.isEmpty()) EmptyState("No workouts logged yet", "Complete your first workout to see training frequency.")
        else {
            BarChart(wk.map { it.weekStart.format(DateTimeFormatter.ofPattern(if (weeks > 8) "M/d" else "d MMM")).takeIf { _ -> weeks <= 8 }.orEmpty() to it.completed.toDouble() }, Modifier.fillMaxWidth().height(150.dp), target = 5.0)
            Text("Dashed line: 5 planned sessions per week. Streak: ${Analytics.consistencyStreakWeeks(summaries, today)} week(s) with 4+ sessions.", style = MaterialTheme.typography.bodySmall, color = c.textMuted)
        }

        SectionLabel("Strength progression (estimated 1RM)")
        val withData = d.sets.groupBy { it.exerciseId }.filter { (_, v) -> v.any { it.reps in 1..12 } }.keys.toList()
            .sortedByDescending { id -> d.sets.count { it.exerciseId == id } }
        if (withData.isEmpty()) EmptyState("No loaded sets yet", "Charts appear after you log weighted sets.")
        else {
            val ex = selected?.takeIf { it in withData } ?: withData.first()
            ChoiceChips(withData.take(12), ex, { ExerciseCatalog.find(it)?.name ?: it }, { vm.selected.value = it })
            val pts = Analytics.filter(Analytics.e1rmSeries(d.sets.filter { it.exerciseId == ex }.map { Triple(LocalDate.ofEpochDay(it.epochDay), it.weightKg, it.reps) }), range, today)
            if (Analytics.hasEnoughData(pts)) {
                LineChart(pts.map { it.date to it.value }, Modifier.fillMaxWidth().height(180.dp))
                Analytics.percentChange(pts)?.let { Text("Change in this range: ${"%+.1f".format(it)}%", style = MaterialTheme.typography.bodyMedium) }
            } else Text("Not enough sessions in this range for a trend (need 2).", style = MaterialTheme.typography.bodyMedium, color = c.textMuted)
            TextButton(onClick = { openExercise(ex) }) { Text("Open ${ExerciseCatalog.find(ex)?.name}") }
        }

        SectionLabel("Training volume by muscle (sets, this ${range.label.lowercase()})")
        val perMuscle = VolumeCalculator.weeklySets(setsInRange.mapNotNull { s -> ExerciseCatalog.find(s.exerciseId)?.let { it to 1 } })
        val rows = Muscle.entries.map { it.label.substringBefore(" (") to perMuscle.getValue(it) }.filter { it.second > 0 }.sortedByDescending { it.second }
        if (rows.isEmpty()) Text("No completed sets in this range.", color = c.textMuted, style = MaterialTheme.typography.bodyMedium)
        else HorizontalBars(rows, Modifier.fillMaxWidth())

        SectionLabel("Personal records")
        if (d.records.isEmpty()) Text("Records appear when you beat your previous best.", color = c.textMuted, style = MaterialTheme.typography.bodyMedium)
        d.records.take(10).forEach { r ->
            val t = enumOr(r.type, PrType.HEAVIEST_WEIGHT)
            KeyValue("${ExerciseCatalog.find(r.exerciseId)?.name ?: r.exerciseId} · ${t.label}",
                if (t == PrType.MOST_REPS) "${r.reps} reps" else "${fmtKg(r.weightKg)}×${r.reps}" + if (t == PrType.BEST_E1RM) " (≈${fmtKg(r.value)})" else "")
        }

        SectionLabel("Body weight", trailing = { TextButton(onClick = { showMeasure = true }, modifier = Modifier.testTag("add_measurement")) { Text("Log") } })
        val bw = d.body.filter { it.weightKg != null }.map { com.rithik.ironpath.domain.analytics.Point(LocalDate.ofEpochDay(it.epochDay), it.weightKg!!) }
        val bwRange = Analytics.filter(bw, range, today)
        if (Analytics.hasEnoughData(bwRange)) {
            LineChart(bwRange.map { it.date to it.value }, Modifier.fillMaxWidth().height(170.dp))
            val avg = Analytics.weeklyAverage(bwRange)
            if (avg.size >= 2) Text("Weekly average: ${fmtKg(avg.first().value)} → ${fmtKg(avg.last().value)} kg", style = MaterialTheme.typography.bodyMedium)
        } else Text(if (bw.isEmpty()) "Log your weight a few times a week (same time of day) to see a trend." else "Need at least 2 weigh-ins in this range.", color = c.textMuted, style = MaterialTheme.typography.bodyMedium)
        d.body.lastOrNull { it.waistCm != null || it.chestCm != null || it.armCm != null || it.thighCm != null || it.hipsCm != null }?.let { m ->
            Text("Latest measurements (${LocalDate.ofEpochDay(m.epochDay).format(dFmt)})", style = MaterialTheme.typography.titleSmall)
            listOf("Waist" to m.waistCm, "Chest" to m.chestCm, "Arm" to m.armCm, "Thigh" to m.thighCm, "Hips" to m.hipsCm).filter { it.second != null }
                .forEach { (k, v) -> KeyValue(k, "${fmtKg(v)} cm") }
        }

        SectionLabel("Nutrition consistency")
        val profile = d.profile
        val daysLogged = d.nutrition.filter { it.epochDay >= from }.groupBy { it.epochDay }
        if (profile == null || daysLogged.isEmpty()) Text("No meals logged in this range.", color = c.textMuted, style = MaterialTheme.typography.bodyMedium)
        else {
            val targets = NutritionCalculator.targets(profile.toDomain())
            val scores = daysLogged.values.map { e -> NutritionCalculator.dayScore(Macros(e.sumOf { it.kcal }, e.sumOf { it.proteinG }, e.sumOf { it.carbsG }, e.sumOf { it.fatG }), targets) }
            KeyValue("Days logged", "${daysLogged.size} of ${minOf(range.days, (today.toEpochDay() - (daysLogged.keys.minOrNull() ?: today.toEpochDay()) + 1).toInt())}")
            KeyValue("Average target score", "${scores.average().toInt()} / 100")
            KeyValue("Average protein", "${daysLogged.values.map { e -> e.sumOf { it.proteinG } }.average().toInt()} g of ${targets.proteinG} g")
        }

        SectionLabel("Recovery trend")
        val rec = d.recovery.filter { it.epochDay >= from }
        if (rec.size >= 2) {
            LineChart(rec.map { LocalDate.ofEpochDay(it.epochDay) to it.score.toDouble() }, Modifier.fillMaxWidth().height(150.dp), unit = "", minY = 0.0, maxY = 100.0)
            Text("Average readiness ${rec.map { it.score }.average().toInt()} · sleep ${"%.1f".format(rec.map { it.sleepHours }.average())} h", style = MaterialTheme.typography.bodyMedium)
        } else Text("Log recovery check-ins to see a trend.", color = c.textMuted, style = MaterialTheme.typography.bodyMedium)

        SectionLabel("Workout history")
        if (d.sessions.isEmpty()) Text("Nothing yet.", color = c.textMuted)
        d.sessions.take(30).forEach { s ->
            IpCard(Modifier.fillMaxWidth(), onClick = { openSession(s.id) }, padding = 12.dp) {
                Text("${s.dayName} · ${LocalDate.ofEpochDay(s.epochDay).format(dFmt)}", style = MaterialTheme.typography.titleSmall)
                Text(if (s.status == SessionStatus.COMPLETED.name) "Completed" else "Incomplete", style = MaterialTheme.typography.bodySmall,
                    color = if (s.status == SessionStatus.COMPLETED.name) c.success else c.warning)
            }
        }
        Spacer(Modifier.height(16.dp))
    }
    if (showMeasure) MeasurementDialog(onDismiss = { showMeasure = false }) { w, waist, chest, arm, thigh, hips ->
        vm.saveMeasurement(w, waist, chest, arm, thigh, hips); showMeasure = false
    }
}

@Composable
private fun MeasurementDialog(onDismiss: () -> Unit, onSave: (Double?, Double?, Double?, Double?, Double?, Double?) -> Unit) {
    val fields = remember { mutableStateListOf("", "", "", "", "", "") }
    val labels = listOf("Body weight (kg)", "Waist (cm)", "Chest (cm)", "Arm (cm)", "Thigh (cm)", "Hips (cm)")
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Log today") },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                labels.forEachIndexed { i, l ->
                    OutlinedTextField(fields[i], { v -> fields[i] = v.filter { ch -> ch.isDigit() || ch == '.' }.take(6) }, label = { Text(l) }, singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.testTag("measure_$i"))
                }
                Text("Leave a field empty to skip it.", style = MaterialTheme.typography.bodySmall, color = Ip.colors.textMuted)
            }
        },
        confirmButton = {
            TextButton(onClick = {
                val v = fields.map { it.toDoubleOrNull()?.takeIf { d -> d > 0 } }
                onSave(v[0]?.takeIf { it in 30.0..250.0 }, v[1], v[2], v[3], v[4], v[5])
            }, modifier = Modifier.testTag("save_measurement")) { Text("Save") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}
