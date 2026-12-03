package com.rithik.productivity.core.backup

import com.rithik.productivity.core.model.ProgressMath
import com.rithik.productivity.core.model.RecordStatus
import com.rithik.productivity.core.model.TrackingType

/**
 * Combines the data already on the device with an imported backup. The result is a complete,
 * consistent data set that the repository writes in one transaction.
 *
 * Conflict rules (documented in README):
 *  - Task definitions with the same id: the one with the newer `updatedAt` wins (tie -> device).
 *  - Periods are identified by (type, start date). The device's period row is kept; backup rows are
 *    re-pointed to it if their id differs.
 *  - Task records with the same id, or the same (task, period) pair: the newer `updatedAt` wins
 *    (tie -> device). Historical snapshots are never rewritten by the losing side.
 *  - Progress entries are unioned by id for records that exist on both sides with the same id
 *    (an entry with a given id is the same real-world event, so nothing is counted twice). When two
 *    different records collide on (task, period) only the winner's entries are kept.
 *  - Checkbox completion follows the winning record.
 *  - Reminders are unioned by record; colliding notification ids are re-numbered.
 *  - Settings already on the device win; missing keys are added.
 * Numerical statuses are recomputed afterwards so status always matches the stored progress.
 */
object MergePlanner {

    fun merge(device: BackupData, incoming: BackupData): BackupData {
        // ---- definitions
        val defs = LinkedHashMap<String, DefinitionDto>()
        device.taskDefinitions.forEach { defs[it.id] = it }
        incoming.taskDefinitions.forEach { inc ->
            val cur = defs[inc.id]
            if (cur == null || inc.updatedAt > cur.updatedAt) defs[inc.id] = inc
        }

        // ---- periods (identity = type + start)
        val periodByKey = LinkedHashMap<String, PeriodDto>()
        device.periods.forEach { periodByKey["${it.periodType}|${it.startDate}"] = it }
        val periodIdRemap = HashMap<String, String>()
        incoming.periods.forEach { inc ->
            val k = "${inc.periodType}|${inc.startDate}"
            val cur = periodByKey[k]
            if (cur == null) periodByKey[k] = inc else if (cur.id != inc.id) periodIdRemap[inc.id] = cur.id
        }
        // an incoming period whose id is taken by a different device period cannot happen with the
        // deterministic ids this app writes, but guard anyway by re-keying to the device id.

        // ---- records
        data class Side(val rec: RecordDto, val fromDevice: Boolean)
        val byId = LinkedHashMap<String, Side>()
        device.taskRecords.forEach { byId[it.id] = Side(it, true) }
        val incomingRecords = incoming.taskRecords.map { r ->
            r.copy(periodId = periodIdRemap[r.periodId] ?: r.periodId)
        }
        val sharedIds = HashSet<String>()
        incomingRecords.forEach { inc ->
            val cur = byId[inc.id]
            if (cur == null) byId[inc.id] = Side(inc, false)
            else {
                sharedIds += inc.id
                if (inc.updatedAt > cur.rec.updatedAt) byId[inc.id] = Side(inc, false)
            }
        }
        // resolve (task, period) collisions between different ids
        val byPair = LinkedHashMap<String, Side>()
        val dropped = HashSet<String>()
        for (s in byId.values) {
            val k = s.rec.taskDefinitionId + "|" + s.rec.periodId
            val cur = byPair[k]
            if (cur == null) { byPair[k] = s; continue }
            val keepNew = s.rec.updatedAt > cur.rec.updatedAt || (s.rec.updatedAt == cur.rec.updatedAt && s.fromDevice && !cur.fromDevice)
            if (keepNew) { dropped += cur.rec.id; byPair[k] = s } else dropped += s.rec.id
        }
        val records = byPair.values.associateBy { it.rec.id }

        // ---- completions: follow winning side
        val devCompl = device.completions.associateBy { it.taskRecordId }
        val incCompl = incoming.completions.associateBy { it.taskRecordId }
        val completions = records.values.mapNotNull { s ->
            if (s.fromDevice) devCompl[s.rec.id] else incCompl[s.rec.id]
        }

        // ---- progress
        val progress = LinkedHashMap<String, ProgressDto>()
        fun take(list: List<ProgressDto>, fromDevice: Boolean) = list.forEach { e ->
            val owner = records[e.taskRecordId] ?: return@forEach
            val allowed = e.taskRecordId in sharedIds || owner.fromDevice == fromDevice
            if (allowed && e.id !in progress) progress[e.id] = e
        }
        take(device.targetProgress, true)
        take(incoming.targetProgress, false)

        // ---- reminders
        val reminders = LinkedHashMap<String, ReminderDto>() // keyed by record
        val usedNotif = HashSet<Int>()
        device.reminders.filter { it.taskRecordId in records }.forEach { reminders[it.taskRecordId] = it; usedNotif += it.notificationId }
        var nextNotif = (usedNotif.maxOrNull() ?: 1000) + 1
        incoming.reminders.filter { it.taskRecordId in records && it.taskRecordId !in reminders }.forEach { r ->
            var nid = r.notificationId
            if (nid in usedNotif) { nid = nextNotif++ }
            usedNotif += nid
            reminders[r.taskRecordId] = r.copy(notificationId = nid)
        }

        val settings = LinkedHashMap(incoming.settings).apply { putAll(device.settings) }

        val merged = BackupData(
            schemaVersion = BackupData.CURRENT_SCHEMA,
            exportedAt = maxOf(device.exportedAt, incoming.exportedAt),
            appVersion = device.appVersion,
            taskDefinitions = defs.values.toList(),
            periods = periodByKey.values.toList(),
            taskRecords = records.values.map { it.rec },
            completions = completions,
            targetProgress = progress.values.toList(),
            reminders = reminders.values.toList(),
            settings = settings,
        )
        return normalizeStatuses(merged)
    }

    /** Makes numerical record status consistent with the stored progress, and checkbox status with its completion row. */
    fun normalizeStatuses(d: BackupData): BackupData {
        val totals = d.targetProgress.groupBy { it.taskRecordId }
        val compl = d.completions.associateBy { it.taskRecordId }
        val recs = d.taskRecords.map { r ->
            when (r.trackingTypeSnapshot) {
                TrackingType.NUMERICAL.name -> {
                    val entries = totals[r.id].orEmpty()
                    val sum = ProgressMath.roundSafe(entries.sumOf { it.amount })
                    val done = ProgressMath.isComplete(sum, r.targetSnapshot)
                    r.copy(
                        status = if (done) RecordStatus.COMPLETED.name else RecordStatus.PENDING.name,
                        completedAt = if (done) (r.completedAt ?: entries.maxOfOrNull { it.recordedAt }) else null,
                    )
                }
                else -> {
                    val c = compl[r.id]
                    if (c == null) r
                    else r.copy(
                        status = if (c.isCompleted) RecordStatus.COMPLETED.name else RecordStatus.PENDING.name,
                        completedAt = if (c.isCompleted) c.completedAt else null,
                    )
                }
            }
        }
        return d.copy(taskRecords = recs)
    }
}
