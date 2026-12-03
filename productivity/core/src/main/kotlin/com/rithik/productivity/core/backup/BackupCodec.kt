package com.rithik.productivity.core.backup

import com.rithik.productivity.core.model.PeriodType
import com.rithik.productivity.core.model.Priority
import com.rithik.productivity.core.model.RecordStatus
import com.rithik.productivity.core.model.TrackingType
import com.rithik.productivity.core.period.PeriodCalculator
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId

class BackupFormatException(val problems: List<String>) :
    Exception(problems.take(5).joinToString("\n") + if (problems.size > 5) "\n…and ${problems.size - 5} more" else "")

object BackupCodec {
    private val json = Json {
        prettyPrint = true
        encodeDefaults = true
        ignoreUnknownKeys = true // newer optional fields must not break older app versions
        explicitNulls = true
    }

    fun encode(data: BackupData): String = json.encodeToString(BackupData.serializer(), data)

    /** Parses and fully validates a backup. Throws [BackupFormatException] for anything malformed. */
    fun decode(text: String): BackupData {
        val data = try {
            json.decodeFromString(BackupData.serializer(), text)
        } catch (e: SerializationException) {
            throw BackupFormatException(listOf("Not a valid backup file: ${e.message?.lineSequence()?.firstOrNull() ?: "invalid JSON"}"))
        } catch (e: IllegalArgumentException) {
            throw BackupFormatException(listOf("Not a valid backup file: ${e.message ?: "invalid JSON"}"))
        }
        val problems = BackupValidator.validate(data)
        if (problems.isNotEmpty()) throw BackupFormatException(problems)
        return data
    }

    fun suggestedFileName(date: LocalDate): String =
        String.format(java.util.Locale.US, "personal_productivity_backup_%04d_%02d_%02d.json", date.year, date.monthValue, date.dayOfMonth)
}

object BackupValidator {

    fun validate(d: BackupData): List<String> {
        val p = mutableListOf<String>()
        if (d.app != BackupData.APP_ID) p += "This file was not created by Personal Productivity Tracker"
        if (d.schemaVersion < 1) p += "Invalid schema version ${d.schemaVersion}"
        if (d.schemaVersion > BackupData.CURRENT_SCHEMA) p += "Backup schema ${d.schemaVersion} is newer than this app supports (${BackupData.CURRENT_SCHEMA}). Update the app first."
        if (d.exportedAt < 0) p += "Invalid export timestamp"
        if (p.isNotEmpty()) return p

        fun dupes(name: String, ids: List<String>) {
            if (ids.any { it.isBlank() }) p += "$name: blank id"
            ids.groupingBy { it }.eachCount().filter { it.value > 1 }.keys.take(3).forEach { p += "$name: duplicate id $it" }
        }
        dupes("taskDefinitions", d.taskDefinitions.map { it.id })
        dupes("periods", d.periods.map { it.id })
        dupes("taskRecords", d.taskRecords.map { it.id })
        dupes("completions", d.completions.map { it.id })
        dupes("targetProgress", d.targetProgress.map { it.id })
        dupes("reminders", d.reminders.map { it.id })

        val defs = HashMap<String, DefinitionDto>()
        for (x in d.taskDefinitions) {
            defs[x.id] = x
            val ctx = "taskDefinition ${x.id}"
            if (enumOrNull<PeriodType>(x.periodType) == null) p += "$ctx: unknown periodType ${x.periodType}"
            val tt = enumOrNull<TrackingType>(x.trackingType)
            if (tt == null) p += "$ctx: unknown trackingType ${x.trackingType}"
            if (enumOrNull<Priority>(x.priority) == null) p += "$ctx: unknown priority ${x.priority}"
            if (x.title.isBlank()) p += "$ctx: empty title"
            if (tt == TrackingType.NUMERICAL && !validTarget(x.targetValue)) p += "$ctx: numerical task needs a positive target"
            if (x.targetValue != null && !validTarget(x.targetValue)) p += "$ctx: invalid target ${x.targetValue}"
            if (x.createdAt < 0 || x.updatedAt < 0) p += "$ctx: invalid timestamp"
            if (x.reminderOffsetMinutes != null && x.reminderOffsetMinutes < 0) p += "$ctx: invalid reminder offset"
        }

        val periods = HashMap<String, PeriodDto>()
        val periodKeys = HashSet<String>()
        for (x in d.periods) {
            periods[x.id] = x
            val ctx = "period ${x.id}"
            val type = enumOrNull<PeriodType>(x.periodType)
            val start = dateOrNull(x.startDate)
            val end = dateOrNull(x.endDate)
            when {
                type == null -> p += "$ctx: unknown periodType ${x.periodType}"
                start == null || end == null -> p += "$ctx: invalid date"
                else -> {
                    val key = PeriodCalculator.fromStart(type, start)
                    if (key == null || key.end != end) p += "$ctx: ${x.startDate}..${x.endDate} is not a valid ${type.name.lowercase()} period"
                    if (!periodKeys.add("$type:$start")) p += "$ctx: duplicate period $type $start"
                }
            }
            if (runCatching { ZoneId.of(x.timezoneId) }.isFailure) p += "$ctx: invalid time zone ${x.timezoneId}"
        }

        val records = HashMap<String, RecordDto>()
        val recordKeys = HashSet<String>()
        for (x in d.taskRecords) {
            records[x.id] = x
            val ctx = "taskRecord ${x.id}"
            val def = defs[x.taskDefinitionId]
            val per = periods[x.periodId]
            if (def == null) p += "$ctx: missing task definition ${x.taskDefinitionId}"
            if (per == null) p += "$ctx: missing period ${x.periodId}"
            if (def != null && per != null && def.periodType != per.periodType) p += "$ctx: task and period types differ"
            if (!recordKeys.add(x.taskDefinitionId + "|" + x.periodId)) p += "$ctx: duplicate task instance in one period"
            if (x.taskNameSnapshot.isBlank()) p += "$ctx: empty name"
            val tt = enumOrNull<TrackingType>(x.trackingTypeSnapshot)
            if (tt == null) p += "$ctx: unknown trackingType ${x.trackingTypeSnapshot}"
            if (tt == TrackingType.NUMERICAL && !validTarget(x.targetSnapshot)) p += "$ctx: numerical record needs a positive target"
            if (x.prioritySnapshot != null && enumOrNull<Priority>(x.prioritySnapshot) == null) p += "$ctx: unknown priority"
            if (enumOrNull<RecordStatus>(x.status) == null) p += "$ctx: unknown status ${x.status}"
            if (x.createdAt < 0 || x.updatedAt < 0 || (x.completedAt ?: 0) < 0) p += "$ctx: invalid timestamp"
        }

        val completionRecords = HashSet<String>()
        for (x in d.completions) {
            if (x.taskRecordId !in records) p += "completion ${x.id}: missing record ${x.taskRecordId}"
            if (!completionRecords.add(x.taskRecordId)) p += "completion ${x.id}: more than one completion for record ${x.taskRecordId}"
            if (x.completedAt < 0) p += "completion ${x.id}: invalid timestamp"
        }

        val totals = HashMap<String, Double>()
        for (x in d.targetProgress) {
            if (x.taskRecordId !in records) p += "progress ${x.id}: missing record ${x.taskRecordId}"
            if (!x.amount.isFinite()) p += "progress ${x.id}: invalid amount"
            else totals[x.taskRecordId] = (totals[x.taskRecordId] ?: 0.0) + x.amount
            if (x.recordedAt < 0) p += "progress ${x.id}: invalid timestamp"
        }
        totals.filter { it.value < -1e-6 }.keys.take(3).forEach { p += "record $it: progress total is negative" }

        val notifIds = HashSet<Int>()
        val reminderRecords = HashSet<String>()
        for (x in d.reminders) {
            if (x.taskRecordId !in records) p += "reminder ${x.id}: missing record ${x.taskRecordId}"
            if (!reminderRecords.add(x.taskRecordId)) p += "reminder ${x.id}: more than one reminder for record ${x.taskRecordId}"
            if (runCatching { LocalDateTime.parse(x.localDateTime) }.isFailure) p += "reminder ${x.id}: invalid date-time ${x.localDateTime}"
            if (!notifIds.add(x.notificationId)) p += "reminder ${x.id}: duplicate notification id"
        }
        return p
    }

    private fun validTarget(v: Double?) = v != null && v.isFinite() && v > 0.0
    private fun dateOrNull(s: String) = runCatching { LocalDate.parse(s) }.getOrNull()
    internal inline fun <reified E : Enum<E>> enumOrNull(s: String?): E? =
        s?.let { v -> enumValues<E>().firstOrNull { it.name == v } }
}
