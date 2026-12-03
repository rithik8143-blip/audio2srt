package com.rithik.productivity.core

import com.rithik.productivity.core.model.PeriodType.DAILY
import com.rithik.productivity.core.model.PeriodType.MONTHLY
import com.rithik.productivity.core.model.PeriodType.WEEKLY
import com.rithik.productivity.core.period.PeriodCalculator
import com.rithik.productivity.core.period.PeriodKey
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId

class PeriodCalculatorTest {
    private fun d(s: String) = LocalDate.parse(s)

    @Test fun dayTransition() {
        val a = PeriodCalculator.periodFor(DAILY, d("2026-12-03"))
        assertEquals(d("2026-12-03"), a.start); assertEquals(a.start, a.end)
        assertEquals(d("2026-12-04"), PeriodCalculator.next(a).start)
        assertEquals("DAILY:2026-12-03", a.id)
    }

    @Test fun weekIsMondayToSunday() {
        // 2026-12-03 is a Thursday
        val w = PeriodCalculator.periodFor(WEEKLY, d("2026-12-03"))
        assertEquals(d("2026-11-30"), w.start); assertEquals(d("2026-12-06"), w.end)
        // Sunday still belongs to the same week, Monday starts the next
        assertEquals(w, PeriodCalculator.periodFor(WEEKLY, d("2026-12-06")))
        assertEquals(d("2026-12-07"), PeriodCalculator.periodFor(WEEKLY, d("2026-12-07")).start)
        assertEquals(w, PeriodCalculator.periodFor(WEEKLY, d("2026-11-30")))
    }

    @Test fun weekSpanningYearEnd() {
        val w = PeriodCalculator.periodFor(WEEKLY, d("2027-01-01")) // Friday
        assertEquals(d("2026-12-28"), w.start); assertEquals(d("2027-01-03"), w.end)
    }

    @Test fun monthTransitionsAndDecemberToJanuary() {
        val dec = PeriodCalculator.periodFor(MONTHLY, d("2026-12-15"))
        assertEquals(d("2026-12-01"), dec.start); assertEquals(d("2026-12-31"), dec.end)
        val jan = PeriodCalculator.next(dec)
        assertEquals(d("2027-01-01"), jan.start); assertEquals(d("2027-01-31"), jan.end)
        assertEquals(dec, PeriodCalculator.previous(jan))
        assertEquals(d("2027-01-01"), PeriodCalculator.next(PeriodCalculator.periodFor(DAILY, d("2026-12-31"))).start)
    }

    @Test fun leapYears() {
        assertEquals(d("2028-02-29"), PeriodCalculator.periodFor(MONTHLY, d("2028-02-10")).end)
        assertEquals(d("2027-02-28"), PeriodCalculator.periodFor(MONTHLY, d("2027-02-10")).end)
        assertEquals(d("2100-02-28"), PeriodCalculator.periodFor(MONTHLY, d("2100-02-01")).end) // not a leap year
        assertEquals(d("2028-03-01"), PeriodCalculator.next(PeriodCalculator.periodFor(DAILY, d("2028-02-29"))).start)
    }

    @Test fun timezoneDecidesTheLocalDay() {
        val instant = Instant.parse("2026-12-03T20:00:00Z")
        assertEquals(d("2026-12-03"), PeriodCalculator.current(DAILY, instant, ZoneId.of("America/New_York")).start)
        assertEquals(d("2026-12-04"), PeriodCalculator.current(DAILY, instant, ZoneId.of("Asia/Kolkata")).start)
    }

    @Test fun daylightSavingDayStillOnePeriod() {
        val ny = ZoneId.of("America/New_York")
        val day = PeriodCalculator.periodFor(DAILY, d("2026-03-08")) // spring forward: 23h day
        val hours = (day.endExclusiveInstant(ny).toEpochMilli() - day.startInstant(ny).toEpochMilli()) / 3_600_000
        assertEquals(23, hours)
        assertEquals(day, PeriodCalculator.current(DAILY, Instant.parse("2026-03-09T03:30:00Z"), ny))
    }

    @Test fun backfillAfterRestartAcrossBoundary() {
        val cur = PeriodCalculator.periodFor(DAILY, d("2026-12-03"))
        val list = PeriodCalculator.periodsToCreate(d("2026-11-30"), cur)
        assertEquals(listOf("2026-12-01", "2026-12-02", "2026-12-03"), list.map { it.start.toString() })
        // already reconciled -> only current (idempotent, no duplicates)
        assertEquals(listOf(cur), PeriodCalculator.periodsToCreate(d("2026-12-03"), cur))
        // clock moved backwards (time zone change) -> only current, nothing invented
        assertEquals(listOf(cur), PeriodCalculator.periodsToCreate(d("2026-12-04"), cur))
        // capped
        val far = PeriodCalculator.periodsToCreate(d("2020-01-01"), cur)
        assertEquals(PeriodCalculator.backfillLimit(DAILY), far.size)
        assertEquals(cur, far.last())
    }

    @Test fun rangeAndStartValidation() {
        val weeks = PeriodCalculator.periodsInRange(WEEKLY, d("2026-12-01"), d("2026-12-31"))
        assertEquals(listOf("2026-12-07", "2026-12-14", "2026-12-21", "2026-12-28"), weeks.map { it.start.toString() })
        assertNull(PeriodCalculator.fromStart(WEEKLY, d("2026-12-03")))
        assertTrue(PeriodCalculator.fromStart(MONTHLY, d("2026-12-01")) is PeriodKey)
    }

    @Test fun repeatingReminderOffsets() {
        val w = PeriodCalculator.periodFor(WEEKLY, d("2026-12-03"))
        val at = LocalDateTime.parse("2026-12-02T07:30")
        val off = PeriodCalculator.offsetMinutes(w, at)
        assertEquals(2 * 1440 + 450L, off)
        assertEquals(LocalDateTime.parse("2026-12-09T07:30"), PeriodCalculator.reminderTimeIn(PeriodCalculator.next(w), off))
        // day 31 offset does not exist in a 30-day month
        val dec = PeriodCalculator.periodFor(MONTHLY, d("2026-12-31"))
        val off31 = PeriodCalculator.offsetMinutes(dec, LocalDateTime.parse("2026-12-31T09:00"))
        assertNull(PeriodCalculator.reminderTimeIn(PeriodCalculator.periodFor(MONTHLY, d("2027-04-01")), off31))
    }
}
