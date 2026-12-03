package com.rithik.productivity.ui.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rithik.productivity.AppContainer
import com.rithik.productivity.core.model.PeriodSummary
import com.rithik.productivity.core.model.PeriodType
import com.rithik.productivity.core.model.ProgressMath
import com.rithik.productivity.core.model.Stats
import com.rithik.productivity.core.model.TaskItem
import com.rithik.productivity.core.period.PeriodCalculator
import com.rithik.productivity.core.period.PeriodKey
import com.rithik.productivity.ui.components.Format
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import java.time.LocalDate
import java.time.YearMonth

enum class ChartKind { BAR, LINE }

data class ChartSpec(
    val title: String,
    val subtitle: String,
    val kind: ChartKind,
    val values: List<Double?>,
    val labels: List<String>,
    val highlight: Int = -1,
)

data class HistoryUiState(
    val key: PeriodKey,
    val current: PeriodKey,
    val tasks: List<TaskItem> = emptyList(),
    val summary: PeriodSummary = PeriodSummary.EMPTY,
    val charts: List<ChartSpec> = emptyList(),
    val calendarMonth: YearMonth? = null,
    val calendar: Map<LocalDate, Double?> = emptyMap(),
    val comparison: String? = null,
    val loading: Boolean = true,
) {
    val isCurrent get() = key == current
    val canGoNext get() = key.start.isBefore(current.start)
}

@OptIn(ExperimentalCoroutinesApi::class)
class HistoryViewModel(val type: PeriodType, private val c: AppContainer) : ViewModel() {
    private val repo = c.repository
    private fun currentKey() = PeriodCalculator.current(type, c.time.now(), c.time.zone())

    private val selected = MutableStateFlow(currentKey())
    private val current: Flow<PeriodKey> = c.now.map { PeriodCalculator.current(type, it, c.time.zone()) }.distinctUntilChanged()

    private fun pctMap(items: List<TaskItem>): Map<LocalDate, Double?> = Stats.byPeriod(items).mapValues { it.value.completionPercent }

    private fun chartsFor(key: PeriodKey): Flow<Triple<List<ChartSpec>, Map<LocalDate, Double?>, String?>> = when (type) {
        PeriodType.DAILY -> {
            val ym = YearMonth.from(key.start)
            val a = ym.minusMonths(5).atDay(1); val b = key.start.minusDays(6)
            val from = if (a.isBefore(b)) a else b
            val to = if (ym.atEndOfMonth().isAfter(key.start)) ym.atEndOfMonth() else key.start
            repo.observeRecordsInRange(PeriodType.DAILY, from, to).map { items ->
                val byDay = Stats.byPeriod(items)
                val pct = byDay.mapValues { it.value.completionPercent }
                val days = (6 downTo 0).map { key.start.minusDays(it.toLong()) }
                val week = ChartSpec(
                    "Last 7 days", "Daily completion ending ${Format.shortDate(key.start)}", ChartKind.BAR,
                    days.map { pct[it] }, days.map { Format.weekdayShort(it) }, highlight = 6,
                )
                val months = (5 downTo 0).map { ym.minusMonths(it.toLong()) }
                val trend = ChartSpec(
                    "Monthly trend", "Average daily completion", ChartKind.LINE,
                    months.map { m -> Stats.averageCompletion(byDay.filterKeys { YearMonth.from(it) == m }.values) },
                    months.map { Format.monthShort(it.atDay(1)) },
                )
                Triple(listOf(week, trend), pct.filterKeys { YearMonth.from(it) == ym }, null)
            }
        }
        PeriodType.WEEKLY -> {
            val daily = repo.observeRecordsInRange(PeriodType.DAILY, key.start, key.end)
            val weeks = repo.observeRecordsInRange(PeriodType.WEEKLY, key.start.minusWeeks(7), key.start)
            combine(daily, weeks) { d, w ->
                val dp = pctMap(d)
                val days = (0..6).map { key.start.plusDays(it.toLong()) }
                val consistency = ChartSpec(
                    "Daily consistency", "Daily task completion during this week", ChartKind.BAR,
                    days.map { dp[it] }, days.map { Format.weekdayShort(it) },
                )
                val wp = pctMap(w)
                val starts = (7 downTo 0).map { key.start.minusWeeks(it.toLong()) }
                val history = ChartSpec(
                    "Weekly completion", "Weeks starting ${Format.shortDate(starts.first())} – ${Format.shortDate(starts.last())}", ChartKind.BAR,
                    starts.map { wp[it] }, starts.map { "${it.dayOfMonth}" }, highlight = 7,
                )
                Triple(listOf(consistency, history), emptyMap(), null)
            }
        }
        PeriodType.MONTHLY -> {
            repo.observeRecordsInRange(PeriodType.MONTHLY, key.start.minusMonths(5), key.start).map { items ->
                val sums = Stats.byPeriod(items)
                val starts = (5 downTo 0).map { key.start.minusMonths(it.toLong()) }
                val trend = ChartSpec(
                    "Monthly trend", "Objective completion, last 6 months", ChartKind.LINE,
                    starts.map { sums[it]?.completionPercent }, starts.map { Format.monthShort(it) },
                )
                val now = sums[key.start]?.completionPercent
                val prev = sums[key.start.minusMonths(1)]?.completionPercent
                val cmp = when {
                    now == null -> null
                    prev == null -> "No objectives recorded in ${Format.month(key.start.minusMonths(1))} to compare with."
                    else -> {
                        val d = now - prev
                        val dir = if (d > 0.5) "up" else if (d < -0.5) "down" else "about the same as"
                        if (dir == "about the same as") "Completion is about the same as ${Format.month(key.start.minusMonths(1))} (${Format.pct(prev)})."
                        else "Completion is $dir ${Format.pct(kotlin.math.abs(d))} vs ${Format.month(key.start.minusMonths(1))} (${Format.pct(prev)})."
                    }
                }
                Triple(listOf(trend), emptyMap(), cmp)
            }
        }
    }

    val state: StateFlow<HistoryUiState> = combine(selected, current) { s, cur -> s to cur }.flatMapLatest { (key, cur) ->
        combine(repo.observePeriodRecords(type, key.start), chartsFor(key)) { tasks, (charts, cal, cmp) ->
            HistoryUiState(
                key = key, current = cur, tasks = tasks, summary = ProgressMath.summarize(tasks), charts = charts,
                calendarMonth = if (type == PeriodType.DAILY) YearMonth.from(key.start) else null,
                calendar = cal, comparison = cmp, loading = false,
            )
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HistoryUiState(selected.value, selected.value))

    fun previous() { selected.value = PeriodCalculator.previous(selected.value) }
    fun next() { val n = PeriodCalculator.next(selected.value); if (!n.start.isAfter(currentKey().start)) selected.value = n }
    fun goToCurrent() { selected.value = currentKey() }
    fun select(date: LocalDate) { if (!date.isAfter(c.time.today())) selected.value = PeriodCalculator.periodFor(type, date) }
    fun showMonth(month: YearMonth) {
        val today = c.time.today()
        val d = if (month == YearMonth.from(today)) today else month.atEndOfMonth().let { if (it.isAfter(today)) today else it }
        selected.value = PeriodCalculator.periodFor(type, d)
    }
}
