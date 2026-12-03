package com.rithik.productivity.core.period

import com.rithik.productivity.core.model.PeriodType
import java.time.DayOfWeek
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.temporal.ChronoUnit
import java.time.temporal.TemporalAdjusters

/**
 * Identity of one daily / weekly / monthly period. The id is deterministic ("WEEKLY:2026-11-30"),
 * which together with a unique index makes duplicate periods impossible and keeps backups mergeable.
 */
data class PeriodKey(val type: PeriodType, val start: LocalDate, val end: LocalDate) {
    val id: String get() = idOf(type, start)

    operator fun contains(date: LocalDate): Boolean = !date.isBefore(start) && !date.isAfter(end)

    /** First instant of the period in [zone]. DST-safe: uses the zone's start of day. */
    fun startInstant(zone: ZoneId): Instant = start.atStartOfDay(zone).toInstant()

    /** First instant after the period in [zone]. */
    fun endExclusiveInstant(zone: ZoneId): Instant = end.plusDays(1).atStartOfDay(zone).toInstant()

    companion object {
        fun idOf(type: PeriodType, start: LocalDate) = "${type.name}:$start"
    }
}

object PeriodCalculator {

    /** Maximum number of missed periods that are filled in when the app was not opened for a while. */
    fun backfillLimit(type: PeriodType): Int = when (type) {
        PeriodType.DAILY -> 92
        PeriodType.WEEKLY -> 26
        PeriodType.MONTHLY -> 12
    }

    fun periodFor(type: PeriodType, date: LocalDate): PeriodKey = when (type) {
        PeriodType.DAILY -> PeriodKey(type, date, date)
        PeriodType.WEEKLY -> {
            val monday = date.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
            PeriodKey(type, monday, monday.plusDays(6))
        }
        PeriodType.MONTHLY -> {
            val first = date.withDayOfMonth(1)
            PeriodKey(type, first, date.with(TemporalAdjusters.lastDayOfMonth()))
        }
    }

    fun current(type: PeriodType, now: Instant, zone: ZoneId): PeriodKey =
        periodFor(type, LocalDate.ofInstant(now, zone))

    fun next(key: PeriodKey): PeriodKey = periodFor(key.type, key.end.plusDays(1))

    fun previous(key: PeriodKey): PeriodKey = periodFor(key.type, key.start.minusDays(1))

    /** Parses a stored start date into its period; rejects dates that are not a valid period start. */
    fun fromStart(type: PeriodType, start: LocalDate): PeriodKey? {
        val key = periodFor(type, start)
        return if (key.start == start) key else null
    }

    /**
     * Periods strictly after [lastKnownStart] up to and including [current], newest last,
     * capped at [backfillLimit]. When nothing is known yet only [current] is returned.
     */
    fun periodsToCreate(lastKnownStart: LocalDate?, current: PeriodKey): List<PeriodKey> {
        if (lastKnownStart == null || !lastKnownStart.isBefore(current.start)) return listOf(current)
        val out = ArrayDeque<PeriodKey>()
        var k = current
        val limit = backfillLimit(current.type)
        while (k.start.isAfter(lastKnownStart) && out.size < limit) {
            out.addFirst(k)
            k = previous(k)
        }
        return out.toList()
    }

    /** All periods of [type] whose start lies within [from]..[to] (inclusive), oldest first. */
    fun periodsInRange(type: PeriodType, from: LocalDate, to: LocalDate): List<PeriodKey> {
        val out = mutableListOf<PeriodKey>()
        var k = periodFor(type, from)
        if (k.start.isBefore(from)) k = next(k)
        while (!k.start.isAfter(to)) { out += k; k = next(k) }
        return out
    }

    /** Minutes between the start of the period and [at] (local wall-clock), used for repeating reminders. */
    fun offsetMinutes(key: PeriodKey, at: LocalDateTime): Long =
        ChronoUnit.MINUTES.between(key.start.atStartOfDay(), at)

    /** Local date-time of a repeating reminder in [key], or null if the offset falls outside that period. */
    fun reminderTimeIn(key: PeriodKey, offsetMinutes: Long): LocalDateTime? {
        if (offsetMinutes < 0) return null
        val t = key.start.atStartOfDay().plusMinutes(offsetMinutes)
        return if (t.toLocalDate().isAfter(key.end)) null else t
    }
}
