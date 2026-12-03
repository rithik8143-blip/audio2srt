package com.rithik.productivity.core.model

import java.time.LocalDate
import java.time.LocalDateTime

enum class PeriodType { DAILY, WEEKLY, MONTHLY }

enum class TrackingType { CHECKBOX, NUMERICAL }

enum class Priority { NONE, LOW, MEDIUM, HIGH }

enum class RecordStatus { PENDING, COMPLETED }

/** A user-defined, recurring task definition (the "template" that generates one record per period). */
data class TaskDefinition(
    val id: String,
    val periodType: PeriodType,
    val title: String,
    val description: String?,
    val trackingType: TrackingType,
    val targetValue: Double?,
    val unit: String?,
    val priority: Priority,
    val isArchived: Boolean,
    val isDeleted: Boolean,
    val displayOrder: Int,
    /** Minutes after the start of each period at which a repeating reminder fires; null = no repeating reminder. */
    val reminderOffsetMinutes: Long?,
    val createdAt: Long,
    val updatedAt: Long,
)

/** One task inside one concrete period, with its immutable snapshot of name/target/etc. */
data class TaskItem(
    val recordId: String,
    val definitionId: String,
    val periodId: String,
    val periodStart: LocalDate,
    val title: String,
    val description: String?,
    val trackingType: TrackingType,
    val target: Double?,
    val unit: String?,
    val priority: Priority,
    val status: RecordStatus,
    val completedAt: Long?,
    val progress: Double,
    val reminderAt: LocalDateTime?,
    val displayOrder: Int,
) {
    val isCompleted: Boolean get() = status == RecordStatus.COMPLETED
    val remaining: Double? get() = target?.let { (it - progress).coerceAtLeast(0.0) }
    val fraction: Double
        get() = when (trackingType) {
            TrackingType.CHECKBOX -> if (isCompleted) 1.0 else 0.0
            TrackingType.NUMERICAL -> ProgressMath.fraction(progress, target)
        }
}

data class ProgressEntry(
    val id: String,
    val recordId: String,
    val amount: Double,
    val recordedAt: Long,
    val note: String?,
)

/** What the editor submits when creating or editing a task. */
data class TaskDraft(
    val title: String,
    val description: String? = null,
    val trackingType: TrackingType = TrackingType.CHECKBOX,
    val target: Double? = null,
    val unit: String? = null,
    val priority: Priority = Priority.NONE,
    val reminderAt: LocalDateTime? = null,
    val reminderRepeats: Boolean = false,
) {
    /** Returns a list of human readable problems; empty when the draft can be saved. */
    fun validate(): List<String> = buildList {
        if (title.isBlank()) add("Task name is required")
        if (title.length > 120) add("Task name is too long (max 120 characters)")
        if (trackingType == TrackingType.NUMERICAL) {
            val t = target
            if (t == null || !t.isFinite() || t <= 0.0) add("Target must be a number greater than 0")
            else if (t > 1_000_000_000) add("Target is too large")
        }
    }
}

/** Summary of one period computed from its tasks. */
data class PeriodSummary(
    val total: Int,
    val completed: Int,
    val checkboxTotal: Int,
    val checkboxCompleted: Int,
    val numericalTotal: Int,
    val numericalCompleted: Int,
    val numericalProgressSum: Double,
    val numericalTargetSum: Double,
) {
    val remaining: Int get() = total - completed
    val isEmpty: Boolean get() = total == 0
    /** Task completion percentage (0..100), or null for an empty period (never shown as 100%). */
    val completionPercent: Double? get() = if (total == 0) null else completed * 100.0 / total
    val checkboxRate: Double? get() = if (checkboxTotal == 0) null else checkboxCompleted * 100.0 / checkboxTotal
    /** Sum of valid progress / sum of targets x 100, capped at 100 for display. */
    val numericalAchievement: Double?
        get() = if (numericalTotal == 0 || numericalTargetSum <= 0.0) null
        else (numericalProgressSum / numericalTargetSum * 100.0).coerceIn(0.0, 100.0)

    companion object {
        val EMPTY = PeriodSummary(0, 0, 0, 0, 0, 0, 0.0, 0.0)
    }
}
