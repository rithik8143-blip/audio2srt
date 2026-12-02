package com.rithik.ironpath.domain.analytics

import com.rithik.ironpath.domain.progression.OneRepMax
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.temporal.TemporalAdjusters

enum class TimeRange(val label: String, val days: Int) { WEEK("Week", 7), MONTH("Month", 30), YEAR("Year", 365) }

data class Point(val date: LocalDate, val value: Double)

data class SessionSummary(val date: LocalDate, val completed: Boolean, val tonnageKg: Double, val workingSets: Int)

data class WeekStat(val weekStart: LocalDate, val completed: Int, val planned: Int)

/** Pure analytics helpers. They only ever aggregate real logged data – missing days are not interpolated. */
object Analytics {

    fun weekStart(d: LocalDate): LocalDate = d.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))

    /** Completed sessions per week for the last [weeks] weeks (oldest first). */
    fun weeklyCompletion(sessions: List<SessionSummary>, today: LocalDate, weeks: Int, plannedPerWeek: Int = 5): List<WeekStat> {
        val thisWeek = weekStart(today)
        return (weeks - 1 downTo 0).map { i ->
            val ws = thisWeek.minusWeeks(i.toLong())
            val n = sessions.count { it.completed && weekStart(it.date) == ws }
            WeekStat(ws, n, plannedPerWeek)
        }
    }

    /** Consecutive weeks (ending with last full or current week) in which at least [minSessions] sessions were completed. */
    fun consistencyStreakWeeks(sessions: List<SessionSummary>, today: LocalDate, minSessions: Int = 4): Int {
        fun count(ws: LocalDate) = sessions.count { it.completed && weekStart(it.date) == ws }
        var ws = weekStart(today)
        if (count(ws) < minSessions) ws = ws.minusWeeks(1) // current week may still be in progress
        var streak = 0
        while (streak < 520 && count(ws) >= minSessions) { streak++; ws = ws.minusWeeks(1) }
        return streak
    }

    /** Best estimated 1RM per day from (date, weight, reps) sets. Days without a valid set are skipped. */
    fun e1rmSeries(sets: List<Triple<LocalDate, Double, Int>>): List<Point> =
        sets.mapNotNull { (d, w, r) -> OneRepMax.epley(w, r)?.let { d to it } }
            .groupBy({ it.first }, { it.second })
            .map { (d, v) -> Point(d, v.max()) }
            .sortedBy { it.date }

    fun filter(points: List<Point>, range: TimeRange, today: LocalDate): List<Point> =
        points.filter { !it.date.isBefore(today.minusDays(range.days.toLong() - 1)) && !it.date.isAfter(today) }

    /** True when enough data exists to draw a meaningful chart for a range. */
    fun hasEnoughData(points: List<Point>, minPoints: Int = 2): Boolean = points.size >= minPoints

    /** Percent change between the first and last point; null with fewer than two points. */
    fun percentChange(points: List<Point>): Double? {
        if (points.size < 2 || points.first().value == 0.0) return null
        return (points.last().value - points.first().value) / points.first().value * 100.0
    }

    /** Weekly average of a daily series (e.g. bodyweight) – smooths day-to-day water fluctuations. */
    fun weeklyAverage(points: List<Point>): List<Point> =
        points.groupBy { weekStart(it.date) }.map { (ws, p) -> Point(ws, p.map { it.value }.average()) }.sortedBy { it.date }
}
