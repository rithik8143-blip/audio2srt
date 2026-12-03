package com.rithik.productivity.ui.tasks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rithik.productivity.AppContainer
import com.rithik.productivity.core.model.PeriodSummary
import com.rithik.productivity.core.model.PeriodType
import com.rithik.productivity.core.model.ProgressMath
import com.rithik.productivity.core.model.Stats
import com.rithik.productivity.core.model.Streak
import com.rithik.productivity.core.model.TaskItem
import com.rithik.productivity.core.model.TrackingType
import com.rithik.productivity.core.period.PeriodCalculator
import com.rithik.productivity.core.period.PeriodKey
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDateTime

data class PeriodUiState(
    val key: PeriodKey,
    val tasks: List<TaskItem> = emptyList(),
    val summary: PeriodSummary = PeriodSummary.EMPTY,
    val streak: Streak? = null,
    val hour: Int = 12,
    val loading: Boolean = true,
)

sealed interface UiEvent {
    data class Message(val text: String, val undoLabel: String? = null, val undo: (suspend () -> Unit)? = null) : UiEvent
}

/** Step used by the quick +/− buttons, scaled to the size of the target. */
fun stepFor(target: Double?): Double {
    val t = target ?: return 1.0
    return when {
        t <= 3 -> 0.5
        t <= 20 -> 1.0
        t <= 120 -> 5.0
        t <= 1000 -> 10.0
        else -> 50.0
    }
}

@OptIn(ExperimentalCoroutinesApi::class)
class PeriodViewModel(val type: PeriodType, private val c: AppContainer) : ViewModel() {
    private val repo = c.repository

    private val key: Flow<PeriodKey> =
        c.now.map { PeriodCalculator.current(type, it, c.time.zone()) }.distinctUntilChanged()

    private val streak: Flow<Streak?> =
        if (type != PeriodType.DAILY) flowOf(null)
        else combine(key, c.settings.settings) { k, s -> k to s.showStreak }.distinctUntilChanged().flatMapLatest { (k, show) ->
            if (!show) flowOf(null)
            else repo.observeRecordsInRange(PeriodType.DAILY, k.start.minusDays(400), k.start)
                .map { Stats.dailyStreak(Stats.byPeriod(it), k.start) }
        }

    val state: StateFlow<PeriodUiState> = key.flatMapLatest { k ->
        combine(repo.observeActiveTasks(type, k.start), streak, c.now) { tasks, st, now ->
            PeriodUiState(k, tasks, ProgressMath.summarize(tasks), st, LocalDateTime.ofInstant(now, c.time.zone()).hour, loading = false)
        }
    }.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5_000),
        PeriodUiState(PeriodCalculator.current(type, c.time.now(), c.time.zone())),
    )

    private val _events = Channel<UiEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    /** Record ids with a write in flight: repeated taps are ignored to prevent double counting. */
    private val busy = HashSet<String>()

    private fun guarded(recordId: String, block: suspend () -> Unit) {
        if (!busy.add(recordId)) return
        viewModelScope.launch {
            try { block() } catch (e: Exception) { _events.send(UiEvent.Message(e.message ?: "Something went wrong")) } finally { busy.remove(recordId) }
        }
    }

    fun toggle(item: TaskItem) = guarded(item.recordId) {
        if (item.trackingType != TrackingType.CHECKBOX) return@guarded
        val target = !item.isCompleted
        if (repo.setCompleted(item.recordId, target)) {
            _events.send(
                UiEvent.Message(
                    if (target) "Completed “${item.title}”" else "Marked “${item.title}” as not done",
                    "Undo",
                ) { repo.setCompleted(item.recordId, !target) },
            )
        }
    }

    fun step(item: TaskItem, sign: Int) = guarded(item.recordId) {
        val stored = repo.addProgress(item.recordId, sign * stepFor(item.target))
        if (stored != 0.0) {
            val text = (if (stored > 0) "+" else "−") + com.rithik.productivity.ui.components.Format.withUnit(kotlin.math.abs(stored), item.unit)
            _events.send(UiEvent.Message("$text · ${item.title}", "Undo") { repo.addProgress(item.recordId, -stored, "Undo") })
        }
    }

    fun addAmount(item: TaskItem, amount: Double) = guarded(item.recordId) {
        val stored = repo.addProgress(item.recordId, amount)
        if (stored == 0.0) _events.send(UiEvent.Message("Nothing to change – progress can't go below zero"))
    }

    fun setTotal(item: TaskItem, total: Double) = guarded(item.recordId) { repo.setProgressTotal(item.recordId, total) }

    fun reorder(ids: List<String>) {
        viewModelScope.launch { repo.reorder(type, ids) }
    }

    fun runUndo(undo: suspend () -> Unit) {
        viewModelScope.launch { runCatching { undo() } }
    }
}
