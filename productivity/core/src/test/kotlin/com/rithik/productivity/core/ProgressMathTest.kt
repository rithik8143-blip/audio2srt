package com.rithik.productivity.core

import com.rithik.productivity.core.model.Priority
import com.rithik.productivity.core.model.ProgressMath
import com.rithik.productivity.core.model.RecordStatus
import com.rithik.productivity.core.model.Stats
import com.rithik.productivity.core.model.TaskDraft
import com.rithik.productivity.core.model.TaskItem
import com.rithik.productivity.core.model.TrackingType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

class ProgressMathTest {

    private fun item(
        tracking: TrackingType, done: Boolean, progress: Double = 0.0, target: Double? = null,
        day: LocalDate = LocalDate.parse("2026-12-03"),
    ) = TaskItem(
        "r" + Math.random(), "d", "p", day, "t", null, tracking, target, null, Priority.NONE,
        if (done) RecordStatus.COMPLETED else RecordStatus.PENDING, null, progress, null, 0,
    )

    @Test fun readingExampleFromSpec() {
        assertEquals(58.33, ProgressMath.percent(35.0, 60.0), 0.01)
        assertEquals(25.0, item(TrackingType.NUMERICAL, false, 35.0, 60.0).remaining!!, 0.0)
        assertFalse(ProgressMath.isComplete(35.0, 60.0))
    }

    @Test fun completionMeansReachingOrExceeding() {
        assertTrue(ProgressMath.isComplete(60.0, 60.0))
        assertTrue(ProgressMath.isComplete(75.0, 60.0))
        assertTrue(ProgressMath.isComplete(0.1 + 0.2, 0.3)) // floating point noise
        assertEquals(1.0, ProgressMath.fraction(75.0, 60.0), 0.0) // capped for display
    }

    @Test fun neverNegative() {
        assertEquals(-5.0, ProgressMath.allowedDelta(5.0, -8.0), 0.0)
        assertEquals(0.0, ProgressMath.allowedDelta(0.0, -1.0), 0.0)
        assertEquals(0.0, ProgressMath.allowedDelta(3.0, Double.NaN), 0.0)
        assertEquals(-3.0, ProgressMath.deltaToReach(3.0, -10.0), 0.0)
        assertEquals(7.0, ProgressMath.deltaToReach(3.0, 10.0), 0.0)
    }

    @Test fun targetChangeRecalculatesWithoutLosingProgress() {
        assertEquals(50.0, ProgressMath.percent(30.0, 60.0), 0.0)
        assertTrue(ProgressMath.isComplete(30.0, 30.0)) // target lowered: same 30 now completes
        assertEquals(25.0, ProgressMath.percent(30.0, 120.0), 0.0)
    }

    @Test fun summaryForSpecExample() {
        val tasks = listOf(
            item(TrackingType.CHECKBOX, true), item(TrackingType.CHECKBOX, true), item(TrackingType.CHECKBOX, false),
            item(TrackingType.NUMERICAL, true, 60.0, 60.0), item(TrackingType.NUMERICAL, false, 35.0, 60.0),
        )
        val s = ProgressMath.summarize(tasks)
        assertEquals(5, s.total); assertEquals(3, s.completed); assertEquals(2, s.remaining)
        assertEquals(60.0, s.completionPercent!!, 1e-9)
        assertEquals(66.67, s.checkboxRate!!, 0.01)
        assertEquals(95.0 / 120.0 * 100, s.numericalAchievement!!, 1e-9)
    }

    @Test fun overshootIsCappedPerTaskAndForDisplay() {
        val s = ProgressMath.summarize(listOf(item(TrackingType.NUMERICAL, true, 500.0, 10.0), item(TrackingType.NUMERICAL, false, 0.0, 10.0)))
        assertEquals(50.0, s.numericalAchievement!!, 1e-9)
    }

    @Test fun emptyPeriodIsNotHundredPercent() {
        val s = ProgressMath.summarize(emptyList())
        assertTrue(s.isEmpty)
        assertNull(s.completionPercent); assertNull(s.checkboxRate); assertNull(s.numericalAchievement)
        assertNull(Stats.averageCompletion(listOf(s)))
    }

    @Test fun draftValidation() {
        assertEquals(1, TaskDraft("  ").validate().size)
        assertTrue(TaskDraft("Read").validate().isEmpty())
        assertFalse(TaskDraft("Read", trackingType = TrackingType.NUMERICAL, target = 0.0).validate().isEmpty())
        assertFalse(TaskDraft("Read", trackingType = TrackingType.NUMERICAL, target = -2.0).validate().isEmpty())
        assertTrue(TaskDraft("Read", trackingType = TrackingType.NUMERICAL, target = 1.5, unit = "hours").validate().isEmpty())
    }

    @Test fun formatting() {
        assertEquals("35", ProgressMath.format(35.0))
        assertEquals("2.5", ProgressMath.format(2.5))
        assertEquals("0.3", ProgressMath.format(0.1 + 0.2))
    }

    @Test fun streakIsInformationalAndMissingDaysKeepHistory() {
        fun day(s: String) = LocalDate.parse(s)
        val items = listOf(
            item(TrackingType.CHECKBOX, true, day = day("2026-11-28")),
            item(TrackingType.CHECKBOX, true, day = day("2026-11-29")),
            item(TrackingType.CHECKBOX, true, day = day("2026-11-30")),
            // 12-01 missed
            item(TrackingType.CHECKBOX, true, day = day("2026-12-02")),
            item(TrackingType.CHECKBOX, false, day = day("2026-12-03")), // today, not yet done
        )
        val byDay = Stats.byPeriod(items)
        val s = Stats.dailyStreak(byDay, day("2026-12-03"))
        assertEquals(1, s.current)
        assertEquals(3, s.best)
        assertEquals(5, byDay.size) // the missed day did not erase anything
    }
}
