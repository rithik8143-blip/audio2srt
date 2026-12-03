package com.rithik.productivity.core.backup

import kotlinx.serialization.Serializable

/**
 * Plain, unencrypted JSON backup. Field names mirror the database so the file is readable and stable.
 * Bump [BackupData.CURRENT_SCHEMA] when the format changes and keep reading older versions.
 */
@Serializable
data class BackupData(
    val schemaVersion: Int = CURRENT_SCHEMA,
    val exportedAt: Long,
    val appVersion: String,
    val app: String = APP_ID,
    val taskDefinitions: List<DefinitionDto> = emptyList(),
    val periods: List<PeriodDto> = emptyList(),
    val taskRecords: List<RecordDto> = emptyList(),
    val completions: List<CompletionDto> = emptyList(),
    val targetProgress: List<ProgressDto> = emptyList(),
    val reminders: List<ReminderDto> = emptyList(),
    val settings: Map<String, String> = emptyMap(),
) {
    companion object {
        const val CURRENT_SCHEMA = 1
        const val APP_ID = "personal-productivity-tracker"
    }
}

@Serializable
data class DefinitionDto(
    val id: String,
    val periodType: String,
    val title: String,
    val description: String? = null,
    val trackingType: String,
    val targetValue: Double? = null,
    val unit: String? = null,
    val priority: String = "NONE",
    val isArchived: Boolean = false,
    val isDeleted: Boolean = false,
    val displayOrder: Int = 0,
    val reminderOffsetMinutes: Long? = null,
    val createdAt: Long,
    val updatedAt: Long,
)

@Serializable
data class PeriodDto(
    val id: String,
    val periodType: String,
    val startDate: String,
    val endDate: String,
    val timezoneId: String,
    val createdAt: Long,
)

@Serializable
data class RecordDto(
    val id: String,
    val taskDefinitionId: String,
    val periodId: String,
    val taskNameSnapshot: String,
    val descriptionSnapshot: String? = null,
    val trackingTypeSnapshot: String,
    val targetSnapshot: Double? = null,
    val unitSnapshot: String? = null,
    val prioritySnapshot: String? = null,
    val status: String,
    val displayOrder: Int = 0,
    val createdAt: Long,
    val updatedAt: Long,
    val completedAt: Long? = null,
)

@Serializable
data class CompletionDto(
    val id: String,
    val taskRecordId: String,
    val completedAt: Long,
    val isCompleted: Boolean,
)

@Serializable
data class ProgressDto(
    val id: String,
    val taskRecordId: String,
    val amount: Double,
    val recordedAt: Long,
    val note: String? = null,
)

@Serializable
data class ReminderDto(
    val id: String,
    val taskRecordId: String,
    val localDateTime: String,
    val triggerAt: Long,
    val enabled: Boolean,
    val notificationId: Int,
    val firedAt: Long? = null,
)
