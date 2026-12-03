package com.rithik.ironpath.ui.workout

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rithik.ironpath.AppContainer
import com.rithik.ironpath.data.db.*
import com.rithik.ironpath.domain.catalog.ExerciseCatalog
import com.rithik.ironpath.domain.program.SessionPlanner
import com.rithik.ironpath.domain.progression.PrType
import com.rithik.ironpath.domain.progression.ProgressionEngine
import com.rithik.ironpath.domain.progression.Recommendation
import com.rithik.ironpath.ui.components.*
import com.rithik.ironpath.ui.navigation.ipViewModel
import com.rithik.ironpath.ui.theme.Ip
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

data class SummaryState(
    val session: WorkoutSessionEntity? = null,
    val exercises: List<SessionExerciseEntity> = emptyList(),
    val sets: List<WorkoutSetEntity> = emptyList(),
    val records: List<PersonalRecordEntity> = emptyList(),
    val next: Map<String, Recommendation> = emptyMap(),
    val minutes: Int = 0
)

class SummaryViewModel(private val c: AppContainer, private val id: Long) : ViewModel() {
    private val _s = MutableStateFlow(SummaryState())
    val state: StateFlow<SummaryState> = _s

    init {
        viewModelScope.launch {
            val (session, exercises, sets) = c.workouts.sessionDetail(id)
            if (session == null) return@launch
            val records = c.db.workoutDao().recordsForSession(id)
            val next = mutableMapOf<String, Recommendation>()
            val program = c.programs.active()
            if (program != null) {
                val week = SessionPlanner.weekPosition(program.program, session.absoluteWeek + 1).plan
                for (se in exercises.filter { it.status == ExerciseStatus.DONE.name }) {
                    val ex = ExerciseCatalog.find(se.exerciseId) ?: continue
                    val history = c.workouts.performanceHistory(se.exerciseId)
                    val rule = c.db.exerciseDao().rule(se.exerciseId)
                    next[se.exerciseId] = ProgressionEngine.recommend(
                        ProgressionEngine.Input(ex, se.repsMin..se.repsMax, se.targetSets, se.targetRir, week, history, incrementOverrideKg = rule?.incrementKg)
                    )
                }
            }
            _s.value = SummaryState(session, exercises, sets, records, next, (c.workouts.activeMillis(session) / 60000).toInt())
        }
    }
}

@Composable
fun SessionSummaryScreen(sessionId: Long, done: () -> Unit) {
    val vm = ipViewModel(key = "summary_$sessionId") { SummaryViewModel(it, sessionId) }
    val s by vm.state.collectAsState()
    val c = Ip.colors
    val session = s.session
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).statusBarsPadding().padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        if (session == null) { Text("Loading…", color = c.textMuted); return@Column }
        val completed = session.status == SessionStatus.COMPLETED.name
        Text(if (completed) "WORKOUT COMPLETE" else "SAVED AS INCOMPLETE", style = MaterialTheme.typography.labelLarge, color = if (completed) c.accent else c.warning, modifier = Modifier.testTag("summary_status"))
        Text(session.dayName.uppercase(), style = MaterialTheme.typography.headlineLarge)
        Text(LocalDate.ofEpochDay(session.epochDay).format(DateTimeFormatter.ofPattern("EEEE d MMMM yyyy")), color = c.textMuted, style = MaterialTheme.typography.bodyMedium)
        val working = s.sets.filter { !it.isWarmup }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            StatTile("Time", "${s.minutes} min", Modifier.weight(1f), sub = "est. ${session.estimatedMinutes}")
            StatTile("Sets", "${working.count { it.completed }}/${working.size}", Modifier.weight(1f))
            StatTile("Volume", "${fmtKg(working.filter { it.completed }.sumOf { (it.weightKg ?: 0.0) * (it.reps ?: 0) })} kg", Modifier.weight(1f))
        }
        if (!completed) InfoBanner("Not every prescribed set was completed, so this session does not count as a completed workout. Your logged sets still count towards progress.")
        if (s.records.isNotEmpty()) {
            SectionLabel("New personal records")
            IpCard(Modifier.fillMaxWidth(), highlighted = true) {
                s.records.forEach { r ->
                    val ex = ExerciseCatalog.find(r.exerciseId)?.name ?: r.exerciseId
                    val type = enumOr(r.type, PrType.HEAVIEST_WEIGHT)
                    val value = when (type) {
                        PrType.MOST_REPS -> "${r.reps} reps"
                        PrType.BEST_E1RM -> "${fmtKg(r.value)} kg est. 1RM (${fmtKg(r.weightKg)}×${r.reps})"
                        PrType.BEST_SET_VOLUME -> "${fmtKg(r.value)} kg (${fmtKg(r.weightKg)}×${r.reps})"
                        PrType.HEAVIEST_WEIGHT -> "${fmtKg(r.weightKg)} kg × ${r.reps}"
                    }
                    Text("🏆 $ex – ${type.label}: $value", style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(vertical = 2.dp))
                }
            }
        }
        SectionLabel("Exercises and next session")
        s.exercises.forEach { se ->
            val ex = ExerciseCatalog.find(se.exerciseId) ?: return@forEach
            IpCard(Modifier.fillMaxWidth()) {
                Text(ex.name, style = MaterialTheme.typography.titleMedium)
                val done = s.sets.filter { it.sessionExerciseId == se.id && !it.isWarmup && it.completed }
                Text(
                    when {
                        se.status == ExerciseStatus.SKIPPED.name -> "Skipped"
                        done.isEmpty() -> "No sets completed"
                        else -> done.joinToString("   ") { (if ((it.weightKg ?: 0.0) > 0) "${fmtKg(it.weightKg)}×" else "") + "${it.reps}" + (it.rir?.let { r -> " @$r" } ?: "") }
                    },
                    style = MaterialTheme.typography.bodyMedium, color = c.textMuted
                )
                s.next[se.exerciseId]?.let { r ->
                    Spacer(Modifier.height(6.dp))
                    Pill("Next: " + r.action.label, filled = r.action.name == "INCREASE_LOAD")
                    Text(r.explanation, style = MaterialTheme.typography.bodySmall, color = c.text, modifier = Modifier.padding(top = 4.dp))
                }
            }
        }
        BigButton("Done", done, Modifier.fillMaxWidth().testTag("summary_done"))
        Spacer(Modifier.height(12.dp))
    }
}
