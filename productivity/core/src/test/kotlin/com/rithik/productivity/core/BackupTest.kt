package com.rithik.productivity.core

import com.rithik.productivity.core.backup.BackupCodec
import com.rithik.productivity.core.backup.BackupData
import com.rithik.productivity.core.backup.BackupFormatException
import com.rithik.productivity.core.backup.CompletionDto
import com.rithik.productivity.core.backup.DefinitionDto
import com.rithik.productivity.core.backup.MergePlanner
import com.rithik.productivity.core.backup.PeriodDto
import com.rithik.productivity.core.backup.ProgressDto
import com.rithik.productivity.core.backup.RecordDto
import com.rithik.productivity.core.backup.ReminderDto
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test
import java.time.LocalDate

class BackupTest {

    private fun def(id: String, title: String, updated: Long = 10, type: String = "DAILY", tracking: String = "CHECKBOX", target: Double? = null) =
        DefinitionDto(id, type, title, null, tracking, target, null, "NONE", false, false, 0, null, 1, updated)

    private fun period(start: String, type: String = "DAILY", id: String = "$type:$start") =
        PeriodDto(id, type, start, start, "Asia/Kolkata", 1)

    private fun rec(id: String, def: String, period: String, name: String, updated: Long = 10, tracking: String = "CHECKBOX", target: Double? = null, status: String = "PENDING") =
        RecordDto(id, def, period, name, null, tracking, target, null, null, status, 0, 1, updated, null)

    private fun sample() = BackupData(
        exportedAt = 100, appVersion = "1.0",
        taskDefinitions = listOf(def("d1", "Read books", type = "DAILY"), def("d2", "Run", tracking = "NUMERICAL", target = 5.0)),
        periods = listOf(period("2026-12-01"), period("2026-12-02")),
        taskRecords = listOf(
            rec("d1@DAILY:2026-12-01", "d1", "DAILY:2026-12-01", "Read philosophy", status = "COMPLETED"),
            rec("d1@DAILY:2026-12-02", "d1", "DAILY:2026-12-02", "Read books"),
            rec("d2@DAILY:2026-12-02", "d2", "DAILY:2026-12-02", "Run", tracking = "NUMERICAL", target = 5.0),
        ),
        completions = listOf(CompletionDto("c1", "d1@DAILY:2026-12-01", 50, true)),
        targetProgress = listOf(ProgressDto("p1", "d2@DAILY:2026-12-02", 2.5, 60, "morning")),
        reminders = listOf(ReminderDto("m1", "d1@DAILY:2026-12-02", "2026-12-02T07:00", 0, true, 1001)),
        settings = mapOf("theme" to "DARK"),
    )

    @Test fun roundTripKeepsEverythingIncludingSnapshots() {
        val text = BackupCodec.encode(sample())
        assertTrue(text.contains("\"schemaVersion\""))
        assertTrue(text.contains("Read philosophy"))
        assertEquals(sample(), BackupCodec.decode(text))
    }

    @Test fun suggestedFileName() {
        assertEquals("personal_productivity_backup_2026_12_03.json", BackupCodec.suggestedFileName(LocalDate.parse("2026-12-03")))
    }

    private fun expectInvalid(text: String, fragment: String) {
        try { BackupCodec.decode(text); fail("accepted malformed backup") }
        catch (e: BackupFormatException) {
            assertTrue("expected '$fragment' in ${e.problems}", e.problems.any { it.contains(fragment, ignoreCase = true) })
        }
    }

    @Test fun rejectsMalformedFiles() {
        expectInvalid("{not json", "not a valid backup")
        expectInvalid("""{"hello":1}""", "not a valid backup") // required fields missing
        val good = sample()
        expectInvalid(BackupCodec.encode(good.copy(schemaVersion = 99)), "newer")
        expectInvalid(BackupCodec.encode(good.copy(app = "other")), "not created")
        expectInvalid(BackupCodec.encode(good.copy(taskRecords = good.taskRecords + rec("x", "nope", "DAILY:2026-12-01", "X"))), "missing task definition")
        expectInvalid(BackupCodec.encode(good.copy(periods = good.periods + PeriodDto("w", "WEEKLY", "2026-12-03", "2026-12-09", "UTC", 1))), "not a valid weekly")
        expectInvalid(BackupCodec.encode(good.copy(periods = good.periods + PeriodDto("bad", "DAILY", "2026-02-30", "2026-02-30", "UTC", 1))), "invalid date")
        expectInvalid(BackupCodec.encode(good.copy(targetProgress = listOf(ProgressDto("p1", "d2@DAILY:2026-12-02", -3.0, 1)))), "negative")
        expectInvalid(BackupCodec.encode(good.copy(taskDefinitions = good.taskDefinitions + def("d1", "dup"))), "duplicate id")
        expectInvalid(BackupCodec.encode(good.copy(taskDefinitions = listOf(def("d1", "A"), def("d2", "B", tracking = "NUMERICAL", target = null)))), "positive target")
        expectInvalid(BackupCodec.encode(good.copy(reminders = listOf(ReminderDto("m1", "d1@DAILY:2026-12-02", "yesterday", 0, true, 1)))), "invalid date-time")
    }

    @Test fun mergeAvoidsDuplicatesAndKeepsNewerRecords() {
        val device = sample()
        val incoming = sample().copy(
            exportedAt = 200,
            // newer rename on the definition in the backup
            taskDefinitions = listOf(def("d1", "Read novels", updated = 20), def("d2", "Run", updated = 5, tracking = "NUMERICAL", target = 5.0)),
            periods = sample().periods + period("2026-12-03"),
            taskRecords = sample().taskRecords + rec("d1@DAILY:2026-12-03", "d1", "DAILY:2026-12-03", "Read novels"),
            targetProgress = sample().targetProgress + ProgressDto("p2", "d2@DAILY:2026-12-02", 3.0, 70),
            settings = mapOf("theme" to "LIGHT", "showStreak" to "false"),
        )
        val m = MergePlanner.merge(device, incoming)
        assertEquals(3, m.periods.size)
        assertEquals(4, m.taskRecords.size)
        assertEquals("Read novels", m.taskDefinitions.first { it.id == "d1" }.title)
        // historical snapshot untouched
        assertEquals("Read philosophy", m.taskRecords.first { it.id == "d1@DAILY:2026-12-01" }.taskNameSnapshot)
        // p1 not double counted, p2 added -> 5.5 >= 5 completes the record
        assertEquals(2, m.targetProgress.size)
        assertEquals("COMPLETED", m.taskRecords.first { it.id == "d2@DAILY:2026-12-02" }.status)
        // device settings win, missing keys added
        assertEquals("DARK", m.settings["theme"]); assertEquals("false", m.settings["showStreak"])
        assertTrue(BackupCodec.decode(BackupCodec.encode(m)).taskRecords.isNotEmpty())
    }

    @Test fun mergeNeverOverwritesNewerDeviceRecord() {
        val device = sample().copy(taskRecords = sample().taskRecords.map {
            if (it.id == "d1@DAILY:2026-12-02") it.copy(updatedAt = 999, status = "COMPLETED") else it
        }, completions = sample().completions + CompletionDto("c2", "d1@DAILY:2026-12-02", 999, true))
        val incoming = sample() // older copy where the record is pending
        val m = MergePlanner.merge(device, incoming)
        assertEquals("COMPLETED", m.taskRecords.first { it.id == "d1@DAILY:2026-12-02" }.status)
    }

    @Test fun mergeResolvesSameTaskAndPeriodWithDifferentIds() {
        val incoming = sample().copy(
            taskRecords = sample().taskRecords.filter { it.id != "d1@DAILY:2026-12-02" } + rec("other-id", "d1", "DAILY:2026-12-02", "Read books", updated = 50),
            reminders = emptyList(),
        )
        val m = MergePlanner.merge(sample(), incoming)
        val forPair = m.taskRecords.filter { it.taskDefinitionId == "d1" && it.periodId == "DAILY:2026-12-02" }
        assertEquals(1, forPair.size)
        assertEquals("other-id", forPair.single().id)
        assertTrue(m.reminders.none { it.taskRecordId == "d1@DAILY:2026-12-02" })
        BackupCodec.decode(BackupCodec.encode(m)) // still valid
    }

    @Test fun mergeRenumbersCollidingNotificationIds() {
        val incoming = sample().copy(
            periods = sample().periods + period("2026-12-03"),
            taskRecords = sample().taskRecords + rec("n", "d1", "DAILY:2026-12-03", "Read books"),
            reminders = sample().reminders + ReminderDto("m2", "n", "2026-12-03T07:00", 0, true, 1001),
        )
        val m = MergePlanner.merge(sample(), incoming)
        assertEquals(2, m.reminders.size)
        assertEquals(2, m.reminders.map { it.notificationId }.toSet().size)
    }
}
