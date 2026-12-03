package com.rithik.productivity.data

import com.rithik.productivity.core.backup.CompletionDto
import com.rithik.productivity.core.backup.DefinitionDto
import com.rithik.productivity.core.backup.PeriodDto
import com.rithik.productivity.core.backup.ProgressDto
import com.rithik.productivity.core.backup.RecordDto
import com.rithik.productivity.core.backup.ReminderDto
import com.rithik.productivity.core.model.PeriodType
import com.rithik.productivity.core.model.Priority
import com.rithik.productivity.core.model.ProgressEntry
import com.rithik.productivity.core.model.ProgressMath
import com.rithik.productivity.core.model.RecordStatus
import com.rithik.productivity.core.model.TaskDefinition
import com.rithik.productivity.core.model.TaskItem
import com.rithik.productivity.core.model.TrackingType
import com.rithik.productivity.data.db.CompletionEntity
import com.rithik.productivity.data.db.PeriodEntity
import com.rithik.productivity.data.db.RecordRow
import com.rithik.productivity.data.db.ReminderEntity
import com.rithik.productivity.data.db.TargetProgressEntity
import com.rithik.productivity.data.db.TaskDefinitionEntity
import com.rithik.productivity.data.db.TaskRecordEntity
import java.time.LocalDate
import java.time.LocalDateTime

internal inline fun <reified E : Enum<E>> enumOr(value: String?, default: E): E =
    value?.let { v -> enumValues<E>().firstOrNull { it.name == v } } ?: default

internal fun RecordRow.toItem(): TaskItem = TaskItem(
    recordId = record.id,
    definitionId = record.taskDefinitionId,
    periodId = record.periodId,
    periodStart = LocalDate.parse(periodStart),
    title = record.taskNameSnapshot,
    description = record.descriptionSnapshot,
    trackingType = enumOr(record.trackingTypeSnapshot, TrackingType.CHECKBOX),
    target = record.targetSnapshot,
    unit = record.unitSnapshot,
    priority = enumOr(record.prioritySnapshot, Priority.NONE),
    status = enumOr(record.status, RecordStatus.PENDING),
    completedAt = record.completedAt,
    progress = ProgressMath.roundSafe(progress).coerceAtLeast(0.0),
    reminderAt = reminderAt?.let { runCatching { LocalDateTime.parse(it) }.getOrNull() },
    displayOrder = record.displayOrder,
)

internal fun TaskDefinitionEntity.toModel() = TaskDefinition(
    id, enumOr(periodType, PeriodType.DAILY), title, description, enumOr(trackingType, TrackingType.CHECKBOX),
    targetValue, unit, enumOr(priority, Priority.NONE), isArchived, isDeleted, displayOrder, reminderOffsetMinutes, createdAt, updatedAt,
)

internal fun TargetProgressEntity.toModel() = ProgressEntry(id, taskRecordId, amount, recordedAt, note)

// ---- backup DTO mapping (1:1 with the tables)
internal fun TaskDefinitionEntity.toDto() = DefinitionDto(id, periodType, title, description, trackingType, targetValue, unit, priority, isArchived, isDeleted, displayOrder, reminderOffsetMinutes, createdAt, updatedAt)
internal fun DefinitionDto.toEntity() = TaskDefinitionEntity(id, periodType, title, description, trackingType, targetValue, unit, priority, isArchived, isDeleted, displayOrder, reminderOffsetMinutes, createdAt, updatedAt)
internal fun PeriodEntity.toDto() = PeriodDto(id, periodType, startDate, endDate, timezoneId, createdAt)
internal fun PeriodDto.toEntity() = PeriodEntity(id, periodType, startDate, endDate, timezoneId, createdAt)
internal fun TaskRecordEntity.toDto() = RecordDto(id, taskDefinitionId, periodId, taskNameSnapshot, descriptionSnapshot, trackingTypeSnapshot, targetSnapshot, unitSnapshot, prioritySnapshot, status, displayOrder, createdAt, updatedAt, completedAt)
internal fun RecordDto.toEntity() = TaskRecordEntity(id, taskDefinitionId, periodId, taskNameSnapshot, descriptionSnapshot, trackingTypeSnapshot, targetSnapshot, unitSnapshot, prioritySnapshot, status, displayOrder, createdAt, updatedAt, completedAt)
internal fun CompletionEntity.toDto() = CompletionDto(id, taskRecordId, completedAt, isCompleted)
internal fun CompletionDto.toEntity() = CompletionEntity(id, taskRecordId, completedAt, isCompleted)
internal fun TargetProgressEntity.toDto() = ProgressDto(id, taskRecordId, amount, recordedAt, note)
internal fun ProgressDto.toEntity() = TargetProgressEntity(id, taskRecordId, amount, recordedAt, note)
internal fun ReminderEntity.toDto() = ReminderDto(id, taskRecordId, localDateTime, triggerAt, enabled, notificationId, firedAt)
internal fun ReminderDto.toEntity() = ReminderEntity(id, taskRecordId, localDateTime, triggerAt, enabled, notificationId, firedAt)
