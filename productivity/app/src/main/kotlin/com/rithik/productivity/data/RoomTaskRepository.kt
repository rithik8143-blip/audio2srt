package com.rithik.productivity.data

import androidx.room.withTransaction
import com.rithik.productivity.core.backup.BackupData
import com.rithik.productivity.core.backup.BackupFormatException
import com.rithik.productivity.core.backup.BackupValidator
import com.rithik.productivity.core.backup.MergePlanner
import com.rithik.productivity.core.domain.DatabaseStats
import com.rithik.productivity.core.domain.ReminderScheduler
import com.rithik.productivity.core.domain.RestoreMode
import com.rithik.productivity.core.domain.RestoreResult
import com.rithik.productivity.core.domain.TaskRepository
import com.rithik.productivity.core.domain.TimeSource
import com.rithik.productivity.core.model.PeriodType
import com.rithik.productivity.core.model.ProgressEntry
import com.rithik.productivity.core.model.ProgressMath
import com.rithik.productivity.core.model.RecordStatus
import com.rithik.productivity.core.model.TaskDefinition
import com.rithik.productivity.core.model.TaskDraft
import com.rithik.productivity.core.model.TaskItem
import com.rithik.productivity.core.model.TrackingType
import com.rithik.productivity.core.period.PeriodCalculator
import com.rithik.productivity.core.period.PeriodKey
import com.rithik.productivity.data.db.AppDatabase
import com.rithik.productivity.data.db.AppSettingEntity
import com.rithik.productivity.data.db.CompletionEntity
import com.rithik.productivity.data.db.PeriodEntity
import com.rithik.productivity.data.db.ReminderEntity
import com.rithik.productivity.data.db.TargetProgressEntity
import com.rithik.productivity.data.db.TaskDefinitionEntity
import com.rithik.productivity.data.db.TaskRecordEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.UUID

/** What a fired reminder should show. */
data class ReminderNotice(val notificationId: Int, val title: String, val periodType: PeriodType)

class RoomTaskRepository(
    private val db: AppDatabase,
    private val time: TimeSource,
    private val scheduler: ReminderScheduler,
) : TaskRepository {

    private val dao = db.tasks()

    private fun nowMs() = time.now().toEpochMilli()
    private fun currentKey(type: PeriodType) = PeriodCalculator.current(type, time.now(), time.zone())
    private fun recordId(defId: String, key: PeriodKey) = "$defId@${key.id}"
    private fun LocalDateTime.toMillis() = atZone(time.zone()).toInstant().toEpochMilli()

    private class ReminderChange(val cancel: ReminderEntity?, val schedule: ReminderEntity?)

    private fun apply(changes: List<ReminderChange>) {
        changes.forEach { c -> c.cancel?.let { scheduler.cancel(it.id, it.notificationId) } }
        changes.forEach { c -> c.schedule?.let { scheduler.schedule(it.id, it.notificationId, it.triggerAt) } }
    }

    // ------------------------------------------------------------------ periods

    override suspend fun reconcile() {
        val scheduled = mutableListOf<ReminderEntity>()
        db.withTransaction {
            for (type in PeriodType.entries) reconcileType(type, scheduled)
        }
        scheduled.forEach { scheduler.schedule(it.id, it.notificationId, it.triggerAt) }
        updateRollover()
    }

    /**
     * Closes nothing and deletes nothing: previous periods simply stay in the table. Creates the current
     * period (plus periods missed while the app was closed) and one fresh record per active definition.
     * Unique indexes + INSERT OR IGNORE make this safe to run any number of times.
     */
    private suspend fun reconcileType(type: PeriodType, scheduled: MutableList<ReminderEntity>) {
        val cur = currentKey(type)
        val latest = dao.latestPeriodStart(type.name)?.let { runCatching { LocalDate.parse(it) }.getOrNull() }
        val keys = PeriodCalculator.periodsToCreate(latest, cur)
        val defs = dao.activeDefinitions(type.name)
        for (key in keys) {
            ensurePeriod(key)
            val endMs = key.endExclusiveInstant(time.zone()).toEpochMilli()
            for (d in defs) {
                if (d.createdAt >= endMs) continue // the task did not exist yet in that period
                val inserted = insertRecordFor(d, key) ?: continue
                if (key == cur) repeatingReminderFor(d, key, inserted.id)?.let(scheduled::add)
            }
        }
    }

    private suspend fun ensurePeriod(key: PeriodKey) {
        dao.insertPeriod(PeriodEntity(key.id, key.type.name, key.start.toString(), key.end.toString(), time.zone().id, nowMs()))
    }

    /** Inserts the period instance of [d] with a snapshot of its current values; null if it already existed. */
    private suspend fun insertRecordFor(d: TaskDefinitionEntity, key: PeriodKey): TaskRecordEntity? {
        val now = nowMs()
        val rec = TaskRecordEntity(
            id = recordId(d.id, key), taskDefinitionId = d.id, periodId = key.id,
            taskNameSnapshot = d.title, descriptionSnapshot = d.description, trackingTypeSnapshot = d.trackingType,
            targetSnapshot = d.targetValue, unitSnapshot = d.unit, prioritySnapshot = d.priority,
            status = RecordStatus.PENDING.name, displayOrder = d.displayOrder, createdAt = now, updatedAt = now, completedAt = null,
        )
        return if (dao.insertRecordIgnore(rec) != -1L) rec else null
    }

    private suspend fun repeatingReminderFor(d: TaskDefinitionEntity, key: PeriodKey, recordId: String): ReminderEntity? {
        val offset = d.reminderOffsetMinutes ?: return null
        val local = PeriodCalculator.reminderTimeIn(key, offset) ?: return null
        val trigger = local.toMillis()
        if (trigger <= nowMs() || dao.reminderFor(recordId) != null) return null
        val r = ReminderEntity("rem@$recordId", recordId, local.toString(), trigger, true, dao.maxNotificationId() + 1, null)
        dao.upsertReminder(r)
        return r
    }

    private suspend fun updateRollover() {
        val needed = dao.repeatingReminderCount() > 0
        val at = if (needed) time.today().plusDays(1).atStartOfDay(time.zone()).toInstant().toEpochMilli() + 60_000 else null
        scheduler.scheduleRollover(at)
    }

    private suspend fun isCurrent(rec: TaskRecordEntity): Boolean {
        val p = dao.period(rec.periodId) ?: return false
        return currentKey(enumOr(p.periodType, PeriodType.DAILY)).id == rec.periodId
    }

    // ------------------------------------------------------------------ observe

    override fun observeActiveTasks(type: PeriodType, periodStart: LocalDate): Flow<List<TaskItem>> =
        dao.observeActive(type.name, periodStart.toString()).map { rows -> rows.map { it.toItem() } }

    override fun observePeriodRecords(type: PeriodType, periodStart: LocalDate): Flow<List<TaskItem>> =
        dao.observePeriod(type.name, periodStart.toString()).map { rows -> rows.map { it.toItem() } }

    override fun observeRecordsInRange(type: PeriodType, from: LocalDate, to: LocalDate): Flow<List<TaskItem>> =
        dao.observeRange(type.name, from.toString(), to.toString()).map { rows -> rows.map { it.toItem() } }

    override fun observeRecord(recordId: String): Flow<TaskItem?> = dao.observeRow(recordId).map { it?.toItem() }

    override fun observeProgressEntries(recordId: String): Flow<List<ProgressEntry>> =
        dao.observeProgress(recordId).map { l -> l.map { it.toModel() } }

    override fun observeArchived(): Flow<List<TaskDefinition>> = dao.observeArchived().map { l -> l.map { it.toModel() } }

    override suspend fun getDefinition(id: String): TaskDefinition? = dao.definition(id)?.toModel()

    override suspend fun currentItemFor(definitionId: String): TaskItem? {
        val d = dao.definition(definitionId) ?: return null
        val key = currentKey(enumOr(d.periodType, PeriodType.DAILY))
        return dao.row(recordId(d.id, key))?.toItem()
    }

    // ------------------------------------------------------------------ task CRUD

    private fun TaskDraft.cleanTarget() = if (trackingType == TrackingType.NUMERICAL) target else null
    private fun TaskDraft.cleanUnit() = if (trackingType == TrackingType.NUMERICAL) unit?.trim()?.ifBlank { null } else null

    private fun requireValid(draft: TaskDraft) {
        val errors = draft.validate()
        require(errors.isEmpty()) { errors.joinToString("\n") }
    }

    override suspend fun createTask(type: PeriodType, draft: TaskDraft): String {
        requireValid(draft)
        val id = UUID.randomUUID().toString()
        val key = currentKey(type)
        val changes = mutableListOf<ReminderChange>()
        val scheduled = mutableListOf<ReminderEntity>()
        db.withTransaction {
            reconcileType(type, scheduled) // never skip missed periods, even if this is the first action
            val now = nowMs()
            val def = TaskDefinitionEntity(
                id = id, periodType = type.name, title = draft.title.trim(),
                description = draft.description?.trim()?.ifBlank { null },
                trackingType = draft.trackingType.name, targetValue = draft.cleanTarget(), unit = draft.cleanUnit(),
                priority = draft.priority.name, isArchived = false, isDeleted = false,
                displayOrder = dao.maxOrder(type.name) + 1,
                reminderOffsetMinutes = repeatOffset(draft, key),
                createdAt = now, updatedAt = now,
            )
            dao.insertDefinition(def)
            val rec = insertRecordFor(def, key) ?: error("instance already exists")
            changes.add(setReminder(rec.id, draft.reminderAt))
        }
        changes.addAll(scheduled.map { ReminderChange(null, it) })
        apply(changes)
        updateRollover()
        return id
    }

    private fun repeatOffset(draft: TaskDraft, key: PeriodKey): Long? {
        val at = draft.reminderAt ?: return null
        if (!draft.reminderRepeats) return null
        return PeriodCalculator.offsetMinutes(key, at).takeIf { it >= 0 && PeriodCalculator.reminderTimeIn(key, it) != null }
    }

    private suspend fun setReminder(recordId: String, at: LocalDateTime?): ReminderChange {
        val old = dao.reminderFor(recordId)
        if (at == null) {
            old?.let { dao.deleteReminder(it.id) }
            return ReminderChange(old, null)
        }
        val trigger = at.toMillis()
        val r = ReminderEntity(
            id = old?.id ?: "rem@$recordId", taskRecordId = recordId, localDateTime = at.toString(), triggerAt = trigger,
            enabled = true, notificationId = old?.notificationId ?: (dao.maxNotificationId() + 1), firedAt = null,
        )
        dao.upsertReminder(r)
        return ReminderChange(old, if (trigger > nowMs()) r else null)
    }

    /** Recomputes status from stored completion rows / progress entries so status can never drift. */
    private suspend fun withRecomputedStatus(rec: TaskRecordEntity): TaskRecordEntity {
        val now = nowMs()
        return if (rec.trackingTypeSnapshot == TrackingType.NUMERICAL.name) {
            val done = ProgressMath.isComplete(dao.progressSum(rec.id), rec.targetSnapshot)
            rec.copy(status = (if (done) RecordStatus.COMPLETED else RecordStatus.PENDING).name, completedAt = if (done) rec.completedAt ?: now else null)
        } else {
            val c = dao.completionFor(rec.id)
            val done = c?.isCompleted == true
            rec.copy(status = (if (done) RecordStatus.COMPLETED else RecordStatus.PENDING).name, completedAt = if (done) c?.completedAt else null)
        }
    }

    /**
     * Edits the definition and the *current* period's instance only. Records of earlier periods keep
     * their snapshots (e.g. "Read philosophy" stays in history after renaming to "Read books").
     */
    override suspend fun updateTask(definitionId: String, draft: TaskDraft) {
        requireValid(draft)
        val changes = mutableListOf<ReminderChange>()
        val scheduled = mutableListOf<ReminderEntity>()
        db.withTransaction {
            val d = dao.definition(definitionId) ?: throw IllegalArgumentException("Task not found")
            val type = enumOr(d.periodType, PeriodType.DAILY)
            val key = currentKey(type)
            reconcileType(type, scheduled)
            val nd = d.copy(
                title = draft.title.trim(), description = draft.description?.trim()?.ifBlank { null },
                trackingType = draft.trackingType.name, targetValue = draft.cleanTarget(), unit = draft.cleanUnit(),
                priority = draft.priority.name, reminderOffsetMinutes = repeatOffset(draft, key), updatedAt = nowMs(),
            )
            dao.updateDefinition(nd)
            val rec = dao.recordFor(d.id, key.id) ?: if (!nd.isArchived && !nd.isDeleted) insertRecordFor(nd, key) else null
            if (rec != null) {
                val snap = rec.copy(
                    taskNameSnapshot = nd.title, descriptionSnapshot = nd.description, trackingTypeSnapshot = nd.trackingType,
                    targetSnapshot = nd.targetValue, unitSnapshot = nd.unit, prioritySnapshot = nd.priority, updatedAt = nowMs(),
                )
                dao.updateRecord(withRecomputedStatus(snap))
                changes.add(setReminder(rec.id, draft.reminderAt))
            }
        }
        changes.addAll(0, scheduled.map { ReminderChange(null, it) })
        apply(changes)
        updateRollover()
    }

    private suspend fun retire(definitionId: String, archive: Boolean) {
        val changes = mutableListOf<ReminderChange>()
        db.withTransaction {
            val d = dao.definition(definitionId) ?: return@withTransaction
            dao.updateDefinition(if (archive) d.copy(isArchived = true, updatedAt = nowMs()) else d.copy(isDeleted = true, updatedAt = nowMs()))
            val key = currentKey(enumOr(d.periodType, PeriodType.DAILY))
            val rec = dao.recordFor(d.id, key.id) ?: return@withTransaction
            dao.reminderFor(rec.id)?.let { dao.deleteReminder(it.id); changes.add(ReminderChange(it, null)) }
            val untouched = rec.status != RecordStatus.COMPLETED.name && dao.progressCount(rec.id) == 0 && dao.completionFor(rec.id) == null
            // An untouched current instance is not history yet; anything the user already did is kept.
            if (untouched) dao.deleteRecord(rec.id)
        }
        apply(changes)
        updateRollover()
    }

    override suspend fun archiveTask(definitionId: String) = retire(definitionId, archive = true)
    override suspend fun deleteTask(definitionId: String) = retire(definitionId, archive = false)

    override suspend fun unarchiveTask(definitionId: String) {
        db.withTransaction {
            val d = dao.definition(definitionId) ?: return@withTransaction
            dao.updateDefinition(d.copy(isArchived = false, displayOrder = dao.maxOrder(d.periodType) + 1, updatedAt = nowMs()))
        }
        reconcile()
    }

    override suspend fun reorder(type: PeriodType, orderedDefinitionIds: List<String>) {
        val key = currentKey(type)
        db.withTransaction {
            orderedDefinitionIds.forEachIndexed { i, id ->
                dao.setDefinitionOrder(id, i)
                dao.setRecordOrder(id, key.id, i)
            }
        }
    }

    // ------------------------------------------------------------------ completion & progress

    override suspend fun setCompleted(recordId: String, completed: Boolean): Boolean = db.withTransaction {
        val rec = dao.record(recordId) ?: return@withTransaction false
        if (!isCurrent(rec) || rec.trackingTypeSnapshot != TrackingType.CHECKBOX.name) return@withTransaction false
        val now = nowMs()
        dao.upsertCompletion(CompletionEntity("c@$recordId", recordId, now, completed))
        dao.updateRecord(withRecomputedStatus(rec.copy(updatedAt = now)))
        true
    }

    private suspend fun addProgressInTx(rec: TaskRecordEntity, requested: Double, note: String?): Double {
        val sum = dao.progressSum(rec.id)
        val delta = ProgressMath.allowedDelta(sum, requested)
        if (delta == 0.0) return 0.0
        val now = nowMs()
        dao.insertProgress(TargetProgressEntity(UUID.randomUUID().toString(), rec.id, delta, now, note?.trim()?.ifBlank { null }))
        dao.updateRecord(withRecomputedStatus(rec.copy(updatedAt = now)))
        return delta
    }

    private suspend fun editableNumerical(recordId: String): TaskRecordEntity? {
        val rec = dao.record(recordId) ?: return null
        if (rec.trackingTypeSnapshot != TrackingType.NUMERICAL.name || !isCurrent(rec)) return null
        return rec
    }

    override suspend fun addProgress(recordId: String, delta: Double, note: String?): Double = db.withTransaction {
        val rec = editableNumerical(recordId) ?: return@withTransaction 0.0
        addProgressInTx(rec, delta, note)
    }

    override suspend fun setProgressTotal(recordId: String, total: Double): Double = db.withTransaction {
        val rec = editableNumerical(recordId) ?: return@withTransaction 0.0
        if (!total.isFinite()) return@withTransaction 0.0
        addProgressInTx(rec, ProgressMath.deltaToReach(dao.progressSum(rec.id), total), "Set total to ${ProgressMath.format(total.coerceAtLeast(0.0))}")
    }

    override suspend fun deleteProgressEntry(entryId: String) {
        db.withTransaction {
            val e = dao.progressEntry(entryId) ?: return@withTransaction
            val rec = editableNumerical(e.taskRecordId) ?: return@withTransaction
            if (dao.progressSum(rec.id) - e.amount < -1e-9) throw IllegalStateException("Removing this entry would make the total negative")
            dao.deleteProgress(entryId)
            dao.updateRecord(withRecomputedStatus(rec.copy(updatedAt = nowMs())))
        }
    }

    // ------------------------------------------------------------------ reminders

    override suspend fun rescheduleReminders() {
        val now = nowMs()
        for (r in dao.pendingReminders()) {
            val local = runCatching { LocalDateTime.parse(r.localDateTime) }.getOrNull() ?: continue
            val trigger = local.toMillis() // re-evaluated in the current time zone
            if (trigger != r.triggerAt) dao.setTrigger(r.id, trigger)
            scheduler.cancel(r.id, r.notificationId)
            if (trigger > now) scheduler.schedule(r.id, r.notificationId, trigger)
        }
        updateRollover()
    }

    /** Called by the alarm receiver. Returns what to show, or null if nothing should be shown (prevents duplicates). */
    suspend fun onReminderFired(reminderId: String): ReminderNotice? = db.withTransaction {
        val r = dao.reminder(reminderId) ?: return@withTransaction null
        if (!r.enabled || r.firedAt != null) return@withTransaction null
        dao.markFired(r.id, nowMs())
        val row = dao.row(r.taskRecordId) ?: return@withTransaction null
        val def = dao.definition(row.record.taskDefinitionId)
        if (def == null || def.isDeleted || def.isArchived) return@withTransaction null
        if (row.record.status == RecordStatus.COMPLETED.name) return@withTransaction null
        ReminderNotice(r.notificationId, row.record.taskNameSnapshot, enumOr(def.periodType, PeriodType.DAILY))
    }

    // ------------------------------------------------------------------ backup / restore

    override suspend fun exportBackup(appVersion: String): BackupData = db.withTransaction {
        BackupData(
            exportedAt = nowMs(), appVersion = appVersion,
            taskDefinitions = dao.allDefinitions().map { it.toDto() },
            periods = dao.allPeriods().map { it.toDto() },
            taskRecords = dao.allRecords().map { it.toDto() },
            completions = dao.allCompletions().map { it.toDto() },
            targetProgress = dao.allProgress().map { it.toDto() },
            reminders = dao.allReminders().map { it.toDto() },
            settings = db.settings().all().associate { it.key to it.value },
        )
    }

    override suspend fun restore(data: BackupData, mode: RestoreMode): RestoreResult {
        BackupValidator.validate(data).let { if (it.isNotEmpty()) throw BackupFormatException(it) }
        val oldReminders = dao.allReminders()
        val final = when (mode) {
            RestoreMode.REPLACE -> data
            RestoreMode.MERGE -> MergePlanner.merge(exportBackup(data.appVersion), data)
        }
        BackupValidator.validate(final).let { if (it.isNotEmpty()) throw BackupFormatException(it) }
        replaceAll(final) // single transaction: on any failure the original data is untouched
        oldReminders.forEach { scheduler.cancel(it.id, it.notificationId) }
        rescheduleReminders()
        reconcile()
        return RestoreResult(final.taskDefinitions.size, final.taskRecords.size, final.targetProgress.size)
    }

    /** Writes a complete data set atomically. Visible for tests (rollback behaviour). */
    internal suspend fun replaceAll(d: BackupData) = db.withTransaction {
        dao.clearProgress(); dao.clearCompletions(); dao.clearReminders(); dao.clearRecords(); dao.clearPeriods(); dao.clearDefinitions()
        db.settings().clear()
        dao.insertDefinitions(d.taskDefinitions.map { it.toEntity() })
        dao.insertPeriods(d.periods.map { it.toEntity() })
        dao.insertRecords(d.taskRecords.map { it.toEntity() })
        dao.insertCompletions(d.completions.map { it.toEntity() })
        dao.insertProgressList(d.targetProgress.map { it.toEntity() })
        dao.insertReminders(d.reminders.map { it.toEntity() })
        db.settings().insertAll(d.settings.map { AppSettingEntity(it.key, it.value) })
    }

    override suspend fun eraseAllData() {
        val old = dao.allReminders()
        db.withTransaction {
            dao.clearProgress(); dao.clearCompletions(); dao.clearReminders(); dao.clearRecords(); dao.clearPeriods(); dao.clearDefinitions()
        }
        old.forEach { scheduler.cancel(it.id, it.notificationId) }
        reconcile()
    }

    override suspend fun databaseStats() = DatabaseStats(
        dao.countActive(), dao.countArchived(), dao.countPeriods(), dao.countRecords(), dao.countProgress(), dao.countReminders(),
    )
}
