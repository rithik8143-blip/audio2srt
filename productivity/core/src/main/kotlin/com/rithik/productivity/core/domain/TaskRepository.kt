package com.rithik.productivity.core.domain

import com.rithik.productivity.core.backup.BackupData
import com.rithik.productivity.core.model.PeriodType
import com.rithik.productivity.core.model.ProgressEntry
import com.rithik.productivity.core.model.TaskDefinition
import com.rithik.productivity.core.model.TaskDraft
import com.rithik.productivity.core.model.TaskItem
import kotlinx.coroutines.flow.Flow
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

/** Abstraction of "now" so period logic can be tested across midnights, month ends and time zones. */
interface TimeSource {
    fun now(): Instant
    fun zone(): ZoneId
    fun today(): LocalDate = LocalDate.ofInstant(now(), zone())

    object System : TimeSource {
        override fun now(): Instant = Instant.now()
        override fun zone(): ZoneId = ZoneId.systemDefault()
    }
}

enum class RestoreMode { REPLACE, MERGE }

data class RestoreResult(val definitions: Int, val records: Int, val progressEntries: Int)

data class DatabaseStats(
    val activeTasks: Int,
    val archivedTasks: Int,
    val periods: Int,
    val records: Int,
    val progressEntries: Int,
    val reminders: Int,
)

/** Domain-facing repository. The Room implementation lives in the app module. */
interface TaskRepository {
    /** Creates the current period (and any missed ones) plus fresh task instances. Idempotent. */
    suspend fun reconcile()

    /** Active (not archived/deleted) tasks of one period, in display order. */
    fun observeActiveTasks(type: PeriodType, periodStart: LocalDate): Flow<List<TaskItem>>

    /** Every recorded task of one period, including tasks archived or deleted later (history view). */
    fun observePeriodRecords(type: PeriodType, periodStart: LocalDate): Flow<List<TaskItem>>

    /** All records whose period starts within [from]..[to] (for charts and calendars). */
    fun observeRecordsInRange(type: PeriodType, from: LocalDate, to: LocalDate): Flow<List<TaskItem>>

    fun observeRecord(recordId: String): Flow<TaskItem?>
    fun observeProgressEntries(recordId: String): Flow<List<ProgressEntry>>
    fun observeArchived(): Flow<List<TaskDefinition>>
    suspend fun getDefinition(id: String): TaskDefinition?
    /** Current-period record of a definition (for editing its reminder). */
    suspend fun currentItemFor(definitionId: String): TaskItem?

    suspend fun createTask(type: PeriodType, draft: TaskDraft): String
    suspend fun updateTask(definitionId: String, draft: TaskDraft)
    suspend fun archiveTask(definitionId: String)
    suspend fun unarchiveTask(definitionId: String)
    suspend fun deleteTask(definitionId: String)
    suspend fun reorder(type: PeriodType, orderedDefinitionIds: List<String>)

    /** Checkbox completion / undo. Returns false when the record is not in its current period (read-only). */
    suspend fun setCompleted(recordId: String, completed: Boolean): Boolean
    /** Adds a (possibly negative) amount; never lets the total drop below zero. Returns the stored delta. */
    suspend fun addProgress(recordId: String, delta: Double, note: String? = null): Double
    suspend fun setProgressTotal(recordId: String, total: Double): Double
    suspend fun deleteProgressEntry(entryId: String)

    suspend fun exportBackup(appVersion: String): BackupData
    suspend fun restore(data: BackupData, mode: RestoreMode): RestoreResult
    suspend fun eraseAllData()
    suspend fun databaseStats(): DatabaseStats

    /** Re-arms alarms for all pending reminders (after boot, time or time zone change). */
    suspend fun rescheduleReminders()
}
