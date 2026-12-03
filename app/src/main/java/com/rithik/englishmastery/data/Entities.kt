package com.rithik.englishmastery.data

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

/* Every table is @Serializable so the versioned backup can include it as-is. */

@Serializable
@Entity(tableName = "attempts", indices = [Index("exerciseId"), Index("createdAt")])
data class AttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val exerciseId: String,
    val lessonId: String?,
    val skill: String,
    val level: String,
    val source: String,
    val verdict: String,
    val score: Double,
    val answer: String,
    val createdAt: Long,
)

@Serializable
@Entity(tableName = "evidence", indices = [Index("skill", "level")])
data class EvidenceEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val skill: String,
    val level: String,
    val score: Double,
    val source: String,
    val createdAt: Long,
)

@Serializable
@Entity(tableName = "mistakes", indices = [Index(value = ["signature"], unique = true), Index("category")])
data class MistakeEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val signature: String,
    val exerciseId: String?,
    val category: String,
    val ruleId: String?,
    val original: String,
    val corrected: String,
    val wrongPart: String,
    val rightPart: String,
    val explanation: String,
    val ruleText: String?,
    val exerciseCategory: String,
    val skill: String,
    val level: String,
    val firstSeen: Long,
    val lastSeen: Long,
    val count: Int,
    /** NEW, REVISING or RESOLVED. */
    val status: String,
)

@Serializable
@Entity(tableName = "revision_items", indices = [Index("dueAt")])
data class RevisionEntity(
    @PrimaryKey val key: String,
    val type: String,
    val refId: String,
    val skill: String,
    val ease: Double,
    val intervalDays: Double,
    val repetitions: Int,
    val lapses: Int,
    val mistakeCount: Int,
    val difficulty: Int,
    val lastReviewedAt: Long?,
    val dueAt: Long,
    val createdAt: Long,
)

@Serializable
@Entity(tableName = "lesson_progress")
data class LessonProgressEntity(
    @PrimaryKey val lessonId: String,
    val startedAt: Long,
    val completedAt: Long?,
    val bestScore: Double,
    val lastScore: Double,
    val attempts: Int,
)

@Serializable
@Entity(tableName = "assessments", indices = [Index("type")])
data class AssessmentEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val type: String,
    val level: String,
    val overall: Double,
    /** skill=score;skill=score */
    val sections: String,
    val passed: Boolean?,
    val notes: String,
    val createdAt: Long,
)

@Serializable
@Entity(tableName = "skill_levels")
data class SkillLevelEntity(
    @PrimaryKey val skill: String,
    val level: String,
    val updatedAt: Long,
)

@Serializable
@Entity(tableName = "placement_profiles")
data class PlacementEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val json: String,
    val createdAt: Long,
)

@Serializable
@Entity(tableName = "study_sessions", indices = [Index("epochDay")])
data class StudySessionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val epochDay: Long,
    val block: String,
    val refId: String?,
    val minutes: Double,
    val startedAt: Long,
    val endedAt: Long,
    val completed: Boolean,
)

@Serializable
@Entity(tableName = "recordings", indices = [Index("promptId")])
data class RecordingEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val promptId: String,
    val fileName: String,
    val durationMs: Long,
    val transcript: String?,
    /** ON_DEVICE, MANUAL or NONE. */
    val transcriptSource: String,
    val rubric: String?,
    val selfScore: Double?,
    val longPauses: Int?,
    val speakingRatio: Double?,
    val createdAt: Long,
)

@Serializable
@Entity(tableName = "audio_imports")
data class AudioImportEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val uri: String,
    val displayName: String,
    val durationMs: Long,
    val notes: String,
    val transcript: String,
    val summary: String,
    val createdAt: Long,
)

@Serializable
@Entity(tableName = "listening_questions", indices = [Index("audioId")])
data class ListeningQuestionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val audioId: Long,
    val question: String,
    val answer: String,
    val myAnswer: String,
    /** null = not yet checked; otherwise the learner's self-mark. */
    val correct: Boolean?,
    val createdAt: Long,
)
