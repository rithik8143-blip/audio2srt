package com.rithik.ironpath.data.db

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

/*
 * Room is the single local source of truth. Enum values are stored by name; small sets are stored as
 * comma-separated names (see Converters / Csv helpers in Mappers.kt).
 */

@Entity(tableName = "user_profile")
@Serializable
data class UserProfileEntity(
    @PrimaryKey val id: Int = 1,
    val name: String,
    val age: Int,
    val sex: String,
    val heightCm: Double,
    val weightKg: Double,
    val objective: String,
    val level: String,
    val experienceMonths: Int,
    val trainingHistory: String,
    val consistency: Int,
    val techniqueConfidence: Int,
    val equipmentCsv: String,
    val trainingDaysCsv: String,
    val sessionMinutes: Int,
    val diet: String,
    val activity: String,
    val weightGoal: String,
    val exerciseDislikesCsv: String,
    val unavailableExercisesCsv: String,
    val limitationsCsv: String,
    val limitationNotes: String,
    val hasMedicalConditions: Boolean,
    /** "LIFT:weight:reps;LIFT:weight:reps" */
    val baselineText: String,
    val createdAtMs: Long,
    val updatedAtMs: Long
)

/** History of training levels – lets reassessment know how long the user has been on the current level. */
@Entity(tableName = "training_levels", indices = [Index("startedEpochDay")])
@Serializable
data class TrainingLevelEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val level: String,
    val startedEpochDay: Long,
    val reason: String
)

@Entity(tableName = "training_programs", indices = [Index("active")])
@Serializable
data class TrainingProgramEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val level: String,
    val objective: String,
    val name: String,
    val summary: String,
    val suggestedDuration: String,
    val splitRationale: String,
    val startEpochDay: Long,
    val active: Boolean,
    val minRirCompound: Int,
    val minRirIsolation: Int,
    /** Newline separated list of personalisation adjustments. */
    val adjustments: String,
    val createdAtMs: Long
)

@Entity(
    tableName = "training_weeks",
    foreignKeys = [ForeignKey(entity = TrainingProgramEntity::class, parentColumns = ["id"], childColumns = ["programId"], onDelete = ForeignKey.CASCADE)],
    indices = [Index(value = ["programId", "blockIndex", "weekIndex"], unique = true)]
)
@Serializable
data class TrainingWeekEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val programId: Long,
    val blockIndex: Int,
    val blockName: String,
    val blockEmphasis: String,
    val weekIndex: Int,
    val phase: String,
    val targetRir: Int,
    val isDeload: Boolean,
    val setFactor: Double,
    val loadFactor: Double
)

@Entity(
    tableName = "workout_days",
    foreignKeys = [ForeignKey(entity = TrainingProgramEntity::class, parentColumns = ["id"], childColumns = ["programId"], onDelete = ForeignKey.CASCADE)],
    indices = [Index(value = ["programId", "blockIndex", "slot"], unique = true)]
)
@Serializable
data class WorkoutDayEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val programId: Long,
    val blockIndex: Int,
    val slot: Int,
    val name: String,
    val focus: String,
    val estimatedMinutes: Int
)

/** One exercise slot inside a [WorkoutDayEntity]. */
@Entity(
    tableName = "planned_exercises",
    foreignKeys = [ForeignKey(entity = WorkoutDayEntity::class, parentColumns = ["id"], childColumns = ["dayId"], onDelete = ForeignKey.CASCADE)],
    indices = [Index("dayId"), Index("exerciseId")]
)
@Serializable
data class PlannedExerciseEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val dayId: Long,
    val position: Int,
    val exerciseId: String,
    val originalExerciseId: String?,
    val sets: Int,
    val repsMin: Int,
    val repsMax: Int,
    val restSeconds: Int,
    val role: String,
    val technique: String,
    val tempo: String,
    val rirOffset: Int,
    val note: String?
)

@Entity(tableName = "exercises", indices = [Index("primaryMuscle"), Index("pattern")])
@Serializable
data class ExerciseEntity(
    @PrimaryKey val id: String,
    val name: String,
    val primaryMuscle: String,
    val secondaryCsv: String,
    val equipmentCsv: String,
    val difficulty: String,
    val pattern: String,
    val kind: String,
    val loadType: String,
    val setsMin: Int,
    val setsMax: Int,
    val repsMin: Int,
    val repsMax: Int,
    val restSeconds: Int,
    val timed: Boolean,
    val unilateral: Boolean,
    val stressesCsv: String,
    val contentVersion: Int
)

enum class InstructionType { START, STEP, BREATHING, RANGE_OF_MOTION, POSTURE, MISTAKE, SAFETY, EASIER, HARDER, ALTERNATIVE }

@Entity(
    tableName = "exercise_instructions",
    foreignKeys = [ForeignKey(entity = ExerciseEntity::class, parentColumns = ["id"], childColumns = ["exerciseId"], onDelete = ForeignKey.CASCADE)],
    indices = [Index(value = ["exerciseId", "type", "position"])]
)
@Serializable
data class ExerciseInstructionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val exerciseId: String,
    val type: String,
    val position: Int,
    val text: String
)

enum class IllustrationKind { START, FINISH, MOVEMENT, MUSCLE_MAP, CORRECT_VS_INCORRECT }

@Entity(
    tableName = "exercise_illustrations",
    foreignKeys = [ForeignKey(entity = ExerciseEntity::class, parentColumns = ["id"], childColumns = ["exerciseId"], onDelete = ForeignKey.CASCADE)],
    indices = [Index(value = ["exerciseId", "kind"], unique = true)]
)
@Serializable
data class ExerciseIllustrationEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val exerciseId: String,
    val kind: String,
    val template: String,
    /** False = the UI must show a clearly labelled placeholder. */
    val available: Boolean,
    val caption: String
)

enum class SessionStatus { ACTIVE, PAUSED, COMPLETED, INCOMPLETE }

@Entity(tableName = "workout_sessions", indices = [Index("status"), Index("epochDay")])
@Serializable
data class WorkoutSessionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val programId: Long,
    val slot: Int,
    val absoluteWeek: Int,
    val blockIndex: Int,
    val weekInBlock: Int,
    val dayName: String,
    val focus: String,
    val epochDay: Long,
    val startedAtMs: Long,
    val endedAtMs: Long?,
    val status: String,
    /** Milliseconds spent paused so far. */
    val pausedTotalMs: Long,
    val pauseStartedAtMs: Long?,
    val currentExerciseIndex: Int,
    /** When the running rest timer ends (epoch ms); null = no rest running. Survives process death. */
    val restEndsAtMs: Long?,
    val restTotalSeconds: Int,
    val readinessScore: Int?,
    val isDeload: Boolean,
    val notes: String,
    val estimatedMinutes: Int
)

enum class ExerciseStatus { PENDING, DONE, SKIPPED }

@Entity(
    tableName = "session_exercises",
    foreignKeys = [ForeignKey(entity = WorkoutSessionEntity::class, parentColumns = ["id"], childColumns = ["sessionId"], onDelete = ForeignKey.CASCADE)],
    indices = [Index("sessionId"), Index("exerciseId")]
)
@Serializable
data class SessionExerciseEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val sessionId: Long,
    val position: Int,
    val exerciseId: String,
    val originalExerciseId: String?,
    val targetSets: Int,
    val repsMin: Int,
    val repsMax: Int,
    val targetRir: Int,
    val restSeconds: Int,
    val role: String,
    val technique: String,
    val tempo: String,
    val recommendedWeightKg: Double?,
    val recommendationAction: String,
    val recommendationText: String,
    val status: String,
    /** Self-reported: every rep was controlled. IRONPATH does not verify posture. */
    val controlled: Boolean,
    val painReported: Boolean,
    val note: String?
)

@Entity(
    tableName = "workout_sets",
    foreignKeys = [
        ForeignKey(entity = SessionExerciseEntity::class, parentColumns = ["id"], childColumns = ["sessionExerciseId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = WorkoutSessionEntity::class, parentColumns = ["id"], childColumns = ["sessionId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index("sessionExerciseId"), Index("sessionId"), Index(value = ["exerciseId", "epochDay"])]
)
@Serializable
data class WorkoutSetEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val sessionExerciseId: Long,
    val sessionId: Long,
    val exerciseId: String,
    val setIndex: Int,
    val isWarmup: Boolean,
    val targetWeightKg: Double?,
    val weightKg: Double?,
    val reps: Int?,
    val rir: Int?,
    val completed: Boolean,
    val completedAtMs: Long?,
    val epochDay: Long
)

/** Per-exercise progression overrides chosen by the user. */
@Entity(tableName = "progression_rules")
@Serializable
data class ProgressionRuleEntity(
    @PrimaryKey val exerciseId: String,
    val incrementKg: Double?,
    val repsMin: Int?,
    val repsMax: Int?,
    val updatedAtMs: Long
)

@Entity(tableName = "body_measurements", indices = [Index(value = ["epochDay"], unique = true)])
@Serializable
data class BodyMeasurementEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val epochDay: Long,
    val weightKg: Double?,
    val waistCm: Double?,
    val chestCm: Double?,
    val armCm: Double?,
    val thighCm: Double?,
    val hipsCm: Double?
)

@Entity(tableName = "food_items", indices = [Index("name")])
@Serializable
data class FoodItemEntity(
    @PrimaryKey val id: String,
    val name: String,
    val category: String,
    val tag: String,
    val kcalPer100g: Double,
    val proteinPer100g: Double,
    val carbsPer100g: Double,
    val fatPer100g: Double,
    /** "label|grams;label|grams" */
    val servingsText: String,
    val isCustom: Boolean
)

enum class MealType(val label: String) { BREAKFAST("Breakfast"), LUNCH("Lunch"), SNACKS("Snacks"), DINNER("Dinner") }

@Entity(tableName = "nutrition_entries", indices = [Index("epochDay")])
@Serializable
data class NutritionEntryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val epochDay: Long,
    val meal: String,
    val foodId: String,
    val foodName: String,
    val grams: Double,
    val quantityLabel: String,
    val kcal: Double,
    val proteinG: Double,
    val carbsG: Double,
    val fatG: Double,
    val createdAtMs: Long
)

@Entity(tableName = "recovery_entries")
@Serializable
data class RecoveryEntryEntity(
    @PrimaryKey val epochDay: Long,
    val sleepHours: Double,
    val sleepQuality: Int,
    val soreness: Int,
    val energy: Int,
    val perceivedRecovery: Int,
    val sharpPain: Boolean,
    val score: Int,
    val level: String,
    val notes: String,
    val createdAtMs: Long
)

@Entity(
    tableName = "personal_records",
    indices = [Index(value = ["exerciseId", "type"]), Index("epochDay")]
)
@Serializable
data class PersonalRecordEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val exerciseId: String,
    val type: String,
    val value: Double,
    val weightKg: Double,
    val reps: Int,
    val epochDay: Long,
    val sessionId: Long
)
