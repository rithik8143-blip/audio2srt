package com.rithik.productivity.data.db

import androidx.room.ColumnInfo
import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Recurring task definition. Never hard-deleted: "delete" sets [isDeleted] so historical records that
 * reference it keep their foreign key and their snapshots.
 */
@Entity(
    tableName = "task_definitions",
    indices = [Index(value = ["periodType", "isArchived", "isDeleted", "displayOrder"])],
)
data class TaskDefinitionEntity(
    @PrimaryKey val id: String,
    val periodType: String,
    val title: String,
    val description: String?,
    val trackingType: String,
    val targetValue: Double?,
    val unit: String?,
    val priority: String,
    val isArchived: Boolean,
    val isDeleted: Boolean,
    val displayOrder: Int,
    val reminderOffsetMinutes: Long?,
    val createdAt: Long,
    val updatedAt: Long,
)

/** One daily / weekly / monthly period. Unique on (periodType, startDate) -> no duplicate periods. */
@Entity(
    tableName = "periods",
    indices = [Index(value = ["periodType", "startDate"], unique = true)],
)
data class PeriodEntity(
    @PrimaryKey val id: String,
    val periodType: String,
    val startDate: String, // ISO yyyy-MM-dd (sorts chronologically as text)
    val endDate: String,
    val timezoneId: String,
    val createdAt: Long,
)

/**
 * A task instance in one period with an immutable snapshot of the definition at that time.
 * Unique on (taskDefinitionId, periodId) -> a task can never appear twice in the same period.
 */
@Entity(
    tableName = "task_records",
    foreignKeys = [
        ForeignKey(entity = TaskDefinitionEntity::class, parentColumns = ["id"], childColumns = ["taskDefinitionId"], onDelete = ForeignKey.RESTRICT),
        ForeignKey(entity = PeriodEntity::class, parentColumns = ["id"], childColumns = ["periodId"], onDelete = ForeignKey.RESTRICT),
    ],
    indices = [Index(value = ["taskDefinitionId", "periodId"], unique = true), Index("periodId")],
)
data class TaskRecordEntity(
    @PrimaryKey val id: String,
    val taskDefinitionId: String,
    val periodId: String,
    val taskNameSnapshot: String,
    val descriptionSnapshot: String?,
    val trackingTypeSnapshot: String,
    val targetSnapshot: Double?,
    val unitSnapshot: String?,
    val prioritySnapshot: String?,
    val status: String,
    val displayOrder: Int,
    val createdAt: Long,
    val updatedAt: Long,
    val completedAt: Long?,
)

/** Checkbox completion state; at most one row per record (unique index), toggled for undo. */
@Entity(
    tableName = "completions",
    foreignKeys = [ForeignKey(entity = TaskRecordEntity::class, parentColumns = ["id"], childColumns = ["taskRecordId"], onDelete = ForeignKey.CASCADE)],
    indices = [Index(value = ["taskRecordId"], unique = true)],
)
data class CompletionEntity(
    @PrimaryKey val id: String,
    val taskRecordId: String,
    val completedAt: Long,
    val isCompleted: Boolean,
)

/** One numerical progress entry (positive or a correction); the record total is their sum, never < 0. */
@Entity(
    tableName = "target_progress",
    foreignKeys = [ForeignKey(entity = TaskRecordEntity::class, parentColumns = ["id"], childColumns = ["taskRecordId"], onDelete = ForeignKey.CASCADE)],
    indices = [Index("taskRecordId")],
)
data class TargetProgressEntity(
    @PrimaryKey val id: String,
    val taskRecordId: String,
    val amount: Double,
    val recordedAt: Long,
    val note: String?,
)

/** A user-configured reminder for one record. [localDateTime] lets us re-arm correctly after a time zone change. */
@Entity(
    tableName = "reminders",
    foreignKeys = [ForeignKey(entity = TaskRecordEntity::class, parentColumns = ["id"], childColumns = ["taskRecordId"], onDelete = ForeignKey.CASCADE)],
    indices = [Index(value = ["taskRecordId"], unique = true), Index(value = ["notificationId"], unique = true)],
)
data class ReminderEntity(
    @PrimaryKey val id: String,
    val taskRecordId: String,
    val localDateTime: String,
    val triggerAt: Long,
    val enabled: Boolean,
    val notificationId: Int,
    val firedAt: Long?,
)

@Entity(tableName = "app_settings")
data class AppSettingEntity(
    @PrimaryKey val key: String,
    val value: String,
)

/** Query projection: a record plus its progress sum, reminder time and period start. */
data class RecordRow(
    @Embedded val record: TaskRecordEntity,
    @ColumnInfo(name = "progress") val progress: Double,
    @ColumnInfo(name = "reminderAt") val reminderAt: String?,
    @ColumnInfo(name = "periodStart") val periodStart: String,
)
