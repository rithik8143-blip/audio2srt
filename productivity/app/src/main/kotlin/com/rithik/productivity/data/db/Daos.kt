package com.rithik.productivity.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

private const val ROW_SELECT = """
    SELECT r.*,
      COALESCE((SELECT SUM(tp.amount) FROM target_progress tp WHERE tp.taskRecordId = r.id), 0.0) AS progress,
      (SELECT rm.localDateTime FROM reminders rm WHERE rm.taskRecordId = r.id AND rm.enabled = 1) AS reminderAt,
      p.startDate AS periodStart
    FROM task_records r INNER JOIN periods p ON p.id = r.periodId
"""

@Dao
interface TaskDao {
    // ---------- definitions
    @Insert suspend fun insertDefinition(d: TaskDefinitionEntity)
    @Update suspend fun updateDefinition(d: TaskDefinitionEntity)
    @Query("SELECT * FROM task_definitions WHERE id = :id") suspend fun definition(id: String): TaskDefinitionEntity?
    @Query("SELECT * FROM task_definitions WHERE periodType = :type AND isArchived = 0 AND isDeleted = 0 ORDER BY displayOrder, createdAt")
    suspend fun activeDefinitions(type: String): List<TaskDefinitionEntity>
    @Query("SELECT COUNT(*) FROM task_definitions WHERE isArchived = 0 AND isDeleted = 0 AND reminderOffsetMinutes IS NOT NULL")
    suspend fun repeatingReminderCount(): Int
    @Query("SELECT COALESCE(MAX(displayOrder), -1) FROM task_definitions WHERE periodType = :type") suspend fun maxOrder(type: String): Int
    @Query("SELECT * FROM task_definitions WHERE isArchived = 1 AND isDeleted = 0 ORDER BY periodType, title")
    fun observeArchived(): Flow<List<TaskDefinitionEntity>>
    @Query("UPDATE task_definitions SET displayOrder = :order WHERE id = :id") suspend fun setDefinitionOrder(id: String, order: Int)

    // ---------- periods
    @Insert(onConflict = OnConflictStrategy.IGNORE) suspend fun insertPeriod(p: PeriodEntity): Long
    @Query("SELECT * FROM periods WHERE id = :id") suspend fun period(id: String): PeriodEntity?
    @Query("SELECT MAX(startDate) FROM periods WHERE periodType = :type") suspend fun latestPeriodStart(type: String): String?

    // ---------- records
    @Insert(onConflict = OnConflictStrategy.IGNORE) suspend fun insertRecordIgnore(r: TaskRecordEntity): Long
    @Update suspend fun updateRecord(r: TaskRecordEntity)
    @Query("DELETE FROM task_records WHERE id = :id") suspend fun deleteRecord(id: String)
    @Query("SELECT * FROM task_records WHERE id = :id") suspend fun record(id: String): TaskRecordEntity?
    @Query("SELECT * FROM task_records WHERE taskDefinitionId = :defId AND periodId = :periodId") suspend fun recordFor(defId: String, periodId: String): TaskRecordEntity?
    @Query("UPDATE task_records SET displayOrder = :order WHERE taskDefinitionId = :defId AND periodId = :periodId")
    suspend fun setRecordOrder(defId: String, periodId: String, order: Int)

    @Query("$ROW_SELECT INNER JOIN task_definitions d ON d.id = r.taskDefinitionId WHERE p.periodType = :type AND p.startDate = :start AND d.isArchived = 0 AND d.isDeleted = 0 ORDER BY d.displayOrder, r.createdAt")
    fun observeActive(type: String, start: String): Flow<List<RecordRow>>

    @Query("$ROW_SELECT WHERE p.periodType = :type AND p.startDate = :start ORDER BY r.displayOrder, r.createdAt")
    fun observePeriod(type: String, start: String): Flow<List<RecordRow>>

    @Query("$ROW_SELECT WHERE p.periodType = :type AND p.startDate BETWEEN :from AND :to ORDER BY p.startDate, r.displayOrder")
    fun observeRange(type: String, from: String, to: String): Flow<List<RecordRow>>

    @Query("$ROW_SELECT WHERE r.id = :id") fun observeRow(id: String): Flow<RecordRow?>
    @Query("$ROW_SELECT WHERE r.id = :id") suspend fun row(id: String): RecordRow?

    // ---------- completion
    @Upsert suspend fun upsertCompletion(c: CompletionEntity)
    @Query("SELECT * FROM completions WHERE taskRecordId = :recordId") suspend fun completionFor(recordId: String): CompletionEntity?

    // ---------- progress
    @Insert suspend fun insertProgress(p: TargetProgressEntity)
    @Query("SELECT COALESCE(SUM(amount), 0.0) FROM target_progress WHERE taskRecordId = :recordId") suspend fun progressSum(recordId: String): Double
    @Query("SELECT COUNT(*) FROM target_progress WHERE taskRecordId = :recordId") suspend fun progressCount(recordId: String): Int
    @Query("SELECT * FROM target_progress WHERE taskRecordId = :recordId ORDER BY recordedAt DESC")
    fun observeProgress(recordId: String): Flow<List<TargetProgressEntity>>
    @Query("SELECT * FROM target_progress WHERE id = :id") suspend fun progressEntry(id: String): TargetProgressEntity?
    @Query("DELETE FROM target_progress WHERE id = :id") suspend fun deleteProgress(id: String)

    // ---------- reminders
    @Upsert suspend fun upsertReminder(r: ReminderEntity)
    @Query("SELECT * FROM reminders WHERE taskRecordId = :recordId") suspend fun reminderFor(recordId: String): ReminderEntity?
    @Query("SELECT * FROM reminders WHERE id = :id") suspend fun reminder(id: String): ReminderEntity?
    @Query("DELETE FROM reminders WHERE id = :id") suspend fun deleteReminder(id: String)
    @Query("SELECT * FROM reminders WHERE enabled = 1 AND firedAt IS NULL") suspend fun pendingReminders(): List<ReminderEntity>
    @Query("SELECT COALESCE(MAX(notificationId), 1000) FROM reminders") suspend fun maxNotificationId(): Int
    @Query("UPDATE reminders SET firedAt = :at WHERE id = :id") suspend fun markFired(id: String, at: Long)
    @Query("UPDATE reminders SET triggerAt = :at WHERE id = :id") suspend fun setTrigger(id: String, at: Long)

    // ---------- bulk (backup / restore / erase)
    @Query("SELECT * FROM task_definitions") suspend fun allDefinitions(): List<TaskDefinitionEntity>
    @Query("SELECT * FROM periods ORDER BY periodType, startDate") suspend fun allPeriods(): List<PeriodEntity>
    @Query("SELECT * FROM task_records") suspend fun allRecords(): List<TaskRecordEntity>
    @Query("SELECT * FROM completions") suspend fun allCompletions(): List<CompletionEntity>
    @Query("SELECT * FROM target_progress") suspend fun allProgress(): List<TargetProgressEntity>
    @Query("SELECT * FROM reminders") suspend fun allReminders(): List<ReminderEntity>

    @Insert suspend fun insertDefinitions(x: List<TaskDefinitionEntity>)
    @Insert suspend fun insertPeriods(x: List<PeriodEntity>)
    @Insert suspend fun insertRecords(x: List<TaskRecordEntity>)
    @Insert suspend fun insertCompletions(x: List<CompletionEntity>)
    @Insert suspend fun insertProgressList(x: List<TargetProgressEntity>)
    @Insert suspend fun insertReminders(x: List<ReminderEntity>)

    @Query("DELETE FROM target_progress") suspend fun clearProgress()
    @Query("DELETE FROM completions") suspend fun clearCompletions()
    @Query("DELETE FROM reminders") suspend fun clearReminders()
    @Query("DELETE FROM task_records") suspend fun clearRecords()
    @Query("DELETE FROM periods") suspend fun clearPeriods()
    @Query("DELETE FROM task_definitions") suspend fun clearDefinitions()

    @Query("SELECT COUNT(*) FROM task_definitions WHERE isArchived = 0 AND isDeleted = 0") suspend fun countActive(): Int
    @Query("SELECT COUNT(*) FROM task_definitions WHERE isArchived = 1 AND isDeleted = 0") suspend fun countArchived(): Int
    @Query("SELECT COUNT(*) FROM periods") suspend fun countPeriods(): Int
    @Query("SELECT COUNT(*) FROM task_records") suspend fun countRecords(): Int
    @Query("SELECT COUNT(*) FROM target_progress") suspend fun countProgress(): Int
    @Query("SELECT COUNT(*) FROM reminders") suspend fun countReminders(): Int
}

@Dao
interface SettingsDao {
    @Query("SELECT * FROM app_settings") fun observeAll(): Flow<List<AppSettingEntity>>
    @Query("SELECT * FROM app_settings") suspend fun all(): List<AppSettingEntity>
    @Upsert suspend fun put(s: AppSettingEntity)
    @Insert suspend fun insertAll(x: List<AppSettingEntity>)
    @Query("DELETE FROM app_settings") suspend fun clear()
}
