package com.rithik.productivity.core.model

import java.time.LocalDate

data class Streak(val current: Int, val best: Int)

object Stats {
    /** Groups records by their period start and summarizes each period. Periods with no records are absent. */
    fun byPeriod(items: List<TaskItem>): Map<LocalDate, PeriodSummary> =
        items.groupBy { it.periodStart }.mapValues { ProgressMath.summarize(it.value) }

    /**
     * Informational consistency streak: consecutive days with at least one completed task.
     * Today does not break the streak while it is still in progress. Missed days never delete history.
     */
    fun dailyStreak(byDay: Map<LocalDate, PeriodSummary>, today: LocalDate): Streak {
        fun active(d: LocalDate) = (byDay[d]?.completed ?: 0) > 0
        var current = 0
        var d = if (active(today)) today else today.minusDays(1)
        while (active(d)) { current++; d = d.minusDays(1) }

        var best = 0; var run = 0; var prev: LocalDate? = null
        for (day in byDay.keys.filter { active(it) }.sorted()) {
            run = if (prev != null && prev.plusDays(1) == day) run + 1 else 1
            best = maxOf(best, run); prev = day
        }
        return Streak(current, maxOf(best, current))
    }

    /** Average completion percentage of the non-empty periods, or null when there are none. */
    fun averageCompletion(summaries: Collection<PeriodSummary>): Double? {
        val vals = summaries.mapNotNull { it.completionPercent }
        return if (vals.isEmpty()) null else vals.average()
    }
}
