package com.rithik.productivity.ui.components

import com.rithik.productivity.core.model.PeriodType
import com.rithik.productivity.core.model.ProgressMath
import com.rithik.productivity.core.period.PeriodKey
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.time.temporal.IsoFields
import java.util.Locale

object Format {
    private val loc get() = Locale.getDefault()
    private val dayMonthYear get() = DateTimeFormatter.ofPattern("d MMMM yyyy", loc)
    private val dayMonth get() = DateTimeFormatter.ofPattern("d MMM", loc)
    private val dayMonthShortYear get() = DateTimeFormatter.ofPattern("d MMM yyyy", loc)
    private val monthYear get() = DateTimeFormatter.ofPattern("MMMM yyyy", loc)
    private val timeFmt get() = DateTimeFormatter.ofPattern("h:mm a", loc)

    fun weekday(d: LocalDate): String = d.dayOfWeek.getDisplayName(TextStyle.FULL, loc)
    fun weekdayShort(d: LocalDate): String = d.dayOfWeek.getDisplayName(TextStyle.SHORT, loc)
    fun weekdayLetter(d: LocalDate): String = d.dayOfWeek.getDisplayName(TextStyle.NARROW, loc)
    fun fullDate(d: LocalDate): String = d.format(dayMonthYear)
    fun shortDate(d: LocalDate): String = d.format(dayMonth)
    fun month(d: LocalDate): String = d.format(monthYear)
    fun monthShort(d: LocalDate): String = d.month.getDisplayName(TextStyle.SHORT, loc)
    fun time(t: LocalTime): String = t.format(timeFmt)
    fun dateTime(t: LocalDateTime): String = "${t.toLocalDate().format(dayMonthShortYear)}, ${t.toLocalTime().format(timeFmt)}"

    fun weekRange(k: PeriodKey): String =
        if (k.start.year == k.end.year) "${k.start.format(dayMonth)} – ${k.end.format(dayMonthShortYear)}"
        else "${k.start.format(dayMonthShortYear)} – ${k.end.format(dayMonthShortYear)}"

    fun weekNumber(k: PeriodKey): Int = k.start.get(IsoFields.WEEK_OF_WEEK_BASED_YEAR)

    fun periodLabel(k: PeriodKey): String = when (k.type) {
        PeriodType.DAILY -> "${weekdayShort(k.start)}, ${k.start.format(dayMonthShortYear)}"
        PeriodType.WEEKLY -> weekRange(k)
        PeriodType.MONTHLY -> month(k.start)
    }

    fun greeting(hour: Int): String = when (hour) {
        in 5..11 -> "Good morning"
        in 12..16 -> "Good afternoon"
        in 17..21 -> "Good evening"
        else -> "Hello"
    }

    fun num(v: Double): String = ProgressMath.format(v)
    fun pct(v: Double?): String = if (v == null) "–" else "${String.format(Locale.US, "%.0f", v)}%"
    fun pctPrecise(v: Double): String {
        val r = String.format(Locale.US, "%.2f", v).trimEnd('0').trimEnd('.')
        return "$r%"
    }
    fun withUnit(v: Double, unit: String?): String = if (unit.isNullOrBlank()) num(v) else "${num(v)} $unit"

    fun periodNoun(t: PeriodType) = when (t) { PeriodType.DAILY -> "today"; PeriodType.WEEKLY -> "this week"; PeriodType.MONTHLY -> "this month" }
}
