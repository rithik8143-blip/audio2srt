package com.rithik.productivity

import android.database.sqlite.SQLiteConstraintException
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.rithik.productivity.core.backup.BackupCodec
import com.rithik.productivity.core.domain.RestoreMode
import com.rithik.productivity.core.model.PeriodType
import com.rithik.productivity.core.model.Priority
import com.rithik.productivity.core.model.TaskDraft
import com.rithik.productivity.core.model.TaskItem
import com.rithik.productivity.core.model.TrackingType
import com.rithik.productivity.data.RoomTaskRepository
import com.rithik.productivity.data.db.AppDatabase
import com.rithik.productivity.data.db.TaskRecordEntity
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId

/** Database + repository behaviour: snapshots, fresh starts, period boundaries, reminders, backup. */
@RunWith(AndroidJUnit4::class)
class RepositoryTest {
    private val ctx get() = InstrumentationRegistry.getInstrumentation().targetContext
    private lateinit var db: AppDatabase
    private lateinit var time: FakeTime
    private lateinit var sched: FakeScheduler
    private lateinit var repo: RoomTaskRepository

    @Before fun setUp() {
        db = AppDatabase.build(ctx, name = null)
        time = FakeTime.at("2026-12-03T10:00") // Thursday
        sched = FakeScheduler()
        repo = RoomTaskRepository(db, time, sched)
    }

    @After fun tearDown() = db.close()

    private fun d(s: String) = LocalDate.parse(s)
    private suspend fun active(type: PeriodType, start: String) = repo.observeActiveTasks(type, d(start)).first()
    private suspend fun period(type: PeriodType, start: String) = repo.observePeriodRecords(type, d(start)).first()
    private suspend fun daily(start: String) = active(PeriodType.DAILY, start)
    private fun List<TaskItem>.named(t: String) = first { it.title == t }

    @Test fun createEditDeleteTask() = runBlocking<Unit> {
        val id = repo.createTask(PeriodType.DAILY, TaskDraft("Read a chapter", "Any book", priority = Priority.HIGH))
        val t = daily("2026-12-03").single()
        assertEquals("Read a chapter", t.title); assertEquals("Any book", t.description); assertEquals(Priority.HIGH, t.priority)
        assertEquals(id, t.definitionId)

        repo.updateTask(id, TaskDraft("Read two chapters", null, priority = Priority.LOW))
        assertEquals("Read two chapters", daily("2026-12-03").single().title)
        assertNotNull(repo.getDefinition(id)!!.updatedAt)

        repo.deleteTask(id)
        assertTrue(daily("2026-12-03").isEmpty())
        assertTrue(repo.getDefinition(id)!!.isDeleted)
        try { repo.createTask(PeriodType.DAILY, TaskDraft("  ")); fail("blank name accepted") } catch (_: IllegalArgumentException) { }
    }

    @Test fun checkboxCompleteAndUndo() = runBlocking<Unit> {
        repo.createTask(PeriodType.DAILY, TaskDraft("Read"))
        val t = daily("2026-12-03").single()
        assertTrue(repo.setCompleted(t.recordId, true))
        val done = daily("2026-12-03").single()
        assertTrue(done.isCompleted); assertEquals(time.instant.toEpochMilli(), done.completedAt)
        assertTrue(repo.setCompleted(t.recordId, false))
        val undone = daily("2026-12-03").single()
        assertFalse(undone.isCompleted); assertNull(undone.completedAt)
        repo.setCompleted(t.recordId, true); repo.setCompleted(t.recordId, true)
        assertEquals(1, db.tasks().allCompletions().size) // unique row per record, no duplicates
    }

    @Test fun numericalProgressRules() = runBlocking<Unit> {
        repo.createTask(PeriodType.DAILY, TaskDraft("Read", trackingType = TrackingType.NUMERICAL, target = 60.0, unit = "minutes"))
        val id = daily("2026-12-03").single().recordId
        repo.addProgress(id, 20.0); repo.addProgress(id, 15.0)
        var t = daily("2026-12-03").single()
        assertEquals(35.0, t.progress, 0.0); assertEquals(25.0, t.remaining!!, 0.0); assertFalse(t.isCompleted)

        assertEquals(-35.0, repo.addProgress(id, -100.0), 0.0) // clamped: never negative
        assertEquals(0.0, daily("2026-12-03").single().progress, 0.0)
        assertEquals(0.0, repo.addProgress(id, -1.0), 0.0)

        repo.setProgressTotal(id, 60.0)
        assertTrue(daily("2026-12-03").single().isCompleted)
        repo.addProgress(id, 10.0) // exceeding still complete
        t = daily("2026-12-03").single(); assertTrue(t.isCompleted); assertEquals(70.0, t.progress, 0.0)

        // raise target: recalculated, entries kept
        val entriesBefore = db.tasks().countProgress()
        repo.updateTask(t.definitionId, TaskDraft("Read", trackingType = TrackingType.NUMERICAL, target = 120.0, unit = "minutes"))
        t = daily("2026-12-03").single()
        assertFalse(t.isCompleted); assertEquals(70.0, t.progress, 0.0); assertEquals(120.0, t.target!!, 0.0)
        assertEquals(entriesBefore, db.tasks().countProgress())

        // removing an entry recalculates too
        val entries = repo.observeProgressEntries(id).first()
        repo.deleteProgressEntry(entries.first { it.amount == 10.0 }.id)
        assertEquals(60.0, daily("2026-12-03").single().progress, 0.0)
    }

    @Test fun renamingKeepsHistoricalSnapshots() = runBlocking<Unit> {
        val id = repo.createTask(PeriodType.DAILY, TaskDraft("Read philosophy"))
        time.setLocal("2026-12-04T08:00"); repo.reconcile()
        time.setLocal("2026-12-11T08:00"); repo.reconcile()
        repo.updateTask(id, TaskDraft("Read books"))
        assertEquals("Read philosophy", period(PeriodType.DAILY, "2026-12-03").single().title)
        assertEquals("Read philosophy", period(PeriodType.DAILY, "2026-12-10").single().title)
        assertEquals("Read books", period(PeriodType.DAILY, "2026-12-11").single().title)
        time.setLocal("2026-12-12T08:00"); repo.reconcile()
        assertEquals("Read books", daily("2026-12-12").single().title)
    }

    @Test fun freshStartDoesNotCarryOverAndKeepsHistory() = runBlocking<Unit> {
        repo.createTask(PeriodType.DAILY, TaskDraft("Done today"))
        repo.createTask(PeriodType.DAILY, TaskDraft("Unfinished"))
        repo.setCompleted(daily("2026-12-03").named("Done today").recordId, true)

        time.setLocal("2026-12-04T00:05"); repo.reconcile()
        val tomorrow = daily("2026-12-04")
        assertEquals(2, tomorrow.size)
        assertTrue(tomorrow.none { it.isCompleted }) // fresh instances
        val yesterday = period(PeriodType.DAILY, "2026-12-03")
        assertTrue(yesterday.named("Done today").isCompleted)
        assertFalse(yesterday.named("Unfinished").isCompleted) // stays unfinished in history, not carried forward
        assertFalse(repo.setCompleted(yesterday.named("Unfinished").recordId, true)) // past periods are read-only
    }

    @Test fun archiveStopsFutureInstances() = runBlocking<Unit> {
        val keep = repo.createTask(PeriodType.WEEKLY, TaskDraft("Gym", trackingType = TrackingType.NUMERICAL, target = 5.0, unit = "sessions"))
        val gone = repo.createTask(PeriodType.WEEKLY, TaskDraft("Old habit"))
        repo.addProgress(active(PeriodType.WEEKLY, "2026-11-30").named("Gym").recordId, 3.0)
        repo.archiveTask(gone)
        assertEquals(listOf("Gym"), active(PeriodType.WEEKLY, "2026-11-30").map { it.title })
        time.setLocal("2026-12-07T09:00"); repo.reconcile()
        assertEquals(listOf("Gym"), active(PeriodType.WEEKLY, "2026-12-07").map { it.title })
        assertEquals(3.0, period(PeriodType.WEEKLY, "2026-11-30").named("Gym").progress, 0.0)
        // unarchive brings it back from now on
        repo.unarchiveTask(gone)
        assertEquals(setOf("Gym", "Old habit"), active(PeriodType.WEEKLY, "2026-12-07").map { it.title }.toSet())
        assertEquals(keep, repo.getDefinition(keep)!!.id)
    }

    @Test fun deletingKeepsHistoricalRecords() = runBlocking<Unit> {
        val id = repo.createTask(PeriodType.DAILY, TaskDraft("Meditate"))
        repo.setCompleted(daily("2026-12-03").single().recordId, true)
        time.setLocal("2026-12-04T09:00"); repo.reconcile()
        repo.deleteTask(id)
        time.setLocal("2026-12-05T09:00"); repo.reconcile()
        assertTrue(daily("2026-12-05").isEmpty())
        assertTrue(period(PeriodType.DAILY, "2026-12-03").single().isCompleted)
        assertEquals(1, db.tasks().countRecords()) // untouched 12-04 instance removed, 12-03 history kept
    }

    @Test fun reconcileIsIdempotentAcrossRestarts() = runBlocking<Unit> {
        repo.createTask(PeriodType.DAILY, TaskDraft("A"))
        repo.createTask(PeriodType.WEEKLY, TaskDraft("B"))
        repo.createTask(PeriodType.MONTHLY, TaskDraft("C"))
        repeat(3) { repo.reconcile() }
        val restarted = RoomTaskRepository(db, time, sched) // "app restart"
        restarted.reconcile(); restarted.reconcile()
        assertEquals(3, db.tasks().countPeriods())
        assertEquals(3, db.tasks().countRecords())
    }

    @Test fun missedDaysAreBackfilledAsUnfinishedNotCompleted() = runBlocking<Unit> {
        repo.createTask(PeriodType.DAILY, TaskDraft("Walk"))
        time.setLocal("2026-12-07T09:00") // app not opened for 3 days (device off)
        RoomTaskRepository(db, time, sched).reconcile()
        listOf("2026-12-04", "2026-12-05", "2026-12-06", "2026-12-07").forEach { day ->
            val l = period(PeriodType.DAILY, day)
            assertEquals(day, 1, l.size); assertFalse(l.single().isCompleted)
        }
        // weekly: 2026-12-07 starts a new week
        assertEquals(LocalDate.parse("2026-12-07"), db.tasks().latestPeriodStart("WEEKLY")?.let(LocalDate::parse))
    }

    @Test fun tasksDoNotAppearBeforeTheyExisted() = runBlocking<Unit> {
        time.setLocal("2026-12-01T09:00"); repo.reconcile()
        time.setLocal("2026-12-03T09:00")
        repo.createTask(PeriodType.DAILY, TaskDraft("New habit"))
        repo.reconcile()
        assertTrue(period(PeriodType.DAILY, "2026-12-02").isEmpty())
        assertEquals(1, daily("2026-12-03").size)
    }

    @Test fun weekMonthAndYearBoundaries() = runBlocking<Unit> {
        time.setLocal("2026-12-31T23:50")
        repo.createTask(PeriodType.DAILY, TaskDraft("D"))
        repo.createTask(PeriodType.WEEKLY, TaskDraft("W"))
        repo.createTask(PeriodType.MONTHLY, TaskDraft("M"))
        time.setLocal("2027-01-01T00:10"); repo.reconcile()
        assertEquals(1, daily("2027-01-01").size)
        assertEquals(1, active(PeriodType.WEEKLY, "2026-12-28").size) // same Mon–Sun week, no new weekly instance
        assertEquals(1, active(PeriodType.MONTHLY, "2027-01-01").size)
        assertEquals(1, period(PeriodType.MONTHLY, "2026-12-01").size)
        time.setLocal("2027-01-04T07:00"); repo.reconcile()
        assertEquals(1, active(PeriodType.WEEKLY, "2027-01-04").size)
    }

    @Test fun leapDay() = runBlocking<Unit> {
        time.setLocal("2028-02-28T21:00")
        repo.createTask(PeriodType.DAILY, TaskDraft("Leap"))
        time.setLocal("2028-02-29T06:00"); repo.reconcile()
        assertEquals(1, daily("2028-02-29").size)
        time.setLocal("2028-03-01T06:00"); repo.reconcile()
        assertEquals(1, daily("2028-03-01").size)
    }

    @Test fun timezoneChangeUsesNewLocalDateWithoutDuplicates() = runBlocking<Unit> {
        time = FakeTime.at("2026-12-03T22:00", "Asia/Kolkata"); repo = RoomTaskRepository(db, time, sched)
        repo.createTask(PeriodType.DAILY, TaskDraft("Travel"))
        // fly west: same instant is still 2026-12-03 in New York -> nothing new
        time.zoneId = ZoneId.of("America/New_York"); repo.reconcile()
        assertEquals(1, db.tasks().countRecords())
        // fly east: same instant is 2026-12-04 in Tokyo -> exactly one new daily period
        time.zoneId = ZoneId.of("Asia/Tokyo"); repo.reconcile(); repo.reconcile()
        assertEquals(1, daily("2026-12-04").size)
        assertEquals(2, db.tasks().countRecords())
    }

    @Test fun remindersAreScheduledCancelledAndRescheduled() = runBlocking<Unit> {
        val at = LocalDateTime.parse("2026-12-03T18:00")
        val id = repo.createTask(PeriodType.DAILY, TaskDraft("Call mom", reminderAt = at))
        val remId = sched.scheduled.keys.single()
        assertEquals(at.atZone(time.zone()).toInstant().toEpochMilli(), sched.scheduled[remId])
        assertNotNull(daily("2026-12-03").single().reminderAt)

        repo.updateTask(id, TaskDraft("Call mom", reminderAt = LocalDateTime.parse("2026-12-03T19:30")))
        assertEquals(1, sched.scheduled.size)
        assertEquals(LocalDateTime.parse("2026-12-03T19:30").atZone(time.zone()).toInstant().toEpochMilli(), sched.scheduled[remId])

        // a fired reminder is only shown once
        assertNotNull(repo.onReminderFired(remId)); assertNull(repo.onReminderFired(remId))

        repo.updateTask(id, TaskDraft("Call mom", reminderAt = null))
        assertTrue(sched.scheduled.isEmpty()); assertTrue(remId in sched.cancelled)

        // time zone change re-arms with the same local time
        repo.updateTask(id, TaskDraft("Call mom", reminderAt = LocalDateTime.parse("2026-12-03T20:00")))
        time.zoneId = ZoneId.of("Asia/Dubai"); repo.rescheduleReminders()
        assertEquals(LocalDateTime.parse("2026-12-03T20:00").atZone(ZoneId.of("Asia/Dubai")).toInstant().toEpochMilli(), sched.scheduled.values.single())

        repo.deleteTask(id)
        assertTrue(sched.scheduled.isEmpty())
        assertEquals(0, db.tasks().countReminders())
    }

    @Test fun repeatingReminderIsCreatedForEachNewPeriodOnly() = runBlocking<Unit> {
        repo.createTask(PeriodType.DAILY, TaskDraft("Stretch", reminderAt = LocalDateTime.parse("2026-12-03T21:00"), reminderRepeats = true))
        assertNotNull(sched.rollover)
        time.setLocal("2026-12-04T07:00"); repo.reconcile()
        assertEquals(LocalDateTime.parse("2026-12-04T21:00"), daily("2026-12-04").single().reminderAt)
        repo.reconcile()
        assertEquals(2, db.tasks().countReminders()) // no duplicates
        // a non-repeating reminder does not create new ones
        repo.createTask(PeriodType.DAILY, TaskDraft("Once", reminderAt = LocalDateTime.parse("2026-12-04T22:00")))
        time.setLocal("2026-12-05T07:00"); repo.reconcile()
        assertNull(daily("2026-12-05").named("Once").reminderAt)
    }

    @Test fun foreignKeysAreEnforced() = runBlocking<Unit> {
        try {
            db.tasks().insertRecordIgnore(TaskRecordEntity("x", "no-def", "no-period", "X", null, "CHECKBOX", null, null, null, "PENDING", 0, 0, 0, null))
            fail("orphan record accepted")
        } catch (_: SQLiteConstraintException) { }
    }

    @Test fun backupRoundTripReplaceAndMerge() = runBlocking<Unit> {
        val id = repo.createTask(PeriodType.DAILY, TaskDraft("Read philosophy", trackingType = TrackingType.NUMERICAL, target = 30.0, unit = "pages"))
        repo.addProgress(daily("2026-12-03").single().recordId, 12.0)
        time.setLocal("2026-12-04T09:00"); repo.reconcile()
        repo.updateTask(id, TaskDraft("Read books", trackingType = TrackingType.NUMERICAL, target = 30.0, unit = "pages"))
        val json = BackupCodec.encode(repo.exportBackup("test"))

        // restore into a brand-new database
        val db2 = AppDatabase.build(ctx, name = null)
        val repo2 = RoomTaskRepository(db2, time, FakeScheduler())
        repo2.createTask(PeriodType.WEEKLY, TaskDraft("Will be replaced"))
        repo2.restore(BackupCodec.decode(json), RestoreMode.REPLACE)
        assertEquals("Read philosophy", repo2.observePeriodRecords(PeriodType.DAILY, d("2026-12-03")).first().single().title)
        assertEquals(12.0, repo2.observePeriodRecords(PeriodType.DAILY, d("2026-12-03")).first().single().progress, 0.0)
        assertTrue(repo2.observeActiveTasks(PeriodType.WEEKLY, d("2026-11-30")).first().isEmpty())

        // merging the same backup again creates no duplicates
        val before = db2.tasks().countRecords() to db2.tasks().countProgress()
        repo2.restore(BackupCodec.decode(json), RestoreMode.MERGE)
        assertEquals(before, db2.tasks().countRecords() to db2.tasks().countProgress())
        db2.close()
    }

    @Test fun failedRestoreRollsBackAndKeepsOriginalData() = runBlocking<Unit> {
        repo.createTask(PeriodType.DAILY, TaskDraft("Precious"))
        val good = repo.exportBackup("test")
        // bypass validation to force a constraint failure in the middle of the transaction
        val broken = good.copy(taskRecords = good.taskRecords.map { it.copy(periodId = "DAILY:1999-01-01") })
        try { repo.replaceAll(broken); fail("broken data written") } catch (_: Exception) { }
        assertEquals("Precious", daily("2026-12-03").single().title)
        // and the validated path refuses it up-front
        try { repo.restore(broken, RestoreMode.REPLACE); fail() } catch (_: Exception) { }
        assertEquals(1, db.tasks().countRecords())
    }

    @Test fun reorderPersists() = runBlocking<Unit> {
        val a = repo.createTask(PeriodType.DAILY, TaskDraft("A"))
        val b = repo.createTask(PeriodType.DAILY, TaskDraft("B"))
        val c = repo.createTask(PeriodType.DAILY, TaskDraft("C"))
        repo.reorder(PeriodType.DAILY, listOf(c, a, b))
        assertEquals(listOf("C", "A", "B"), daily("2026-12-03").map { it.title })
        time.setLocal("2026-12-04T09:00"); repo.reconcile()
        assertEquals(listOf("C", "A", "B"), daily("2026-12-04").map { it.title })
    }
}
