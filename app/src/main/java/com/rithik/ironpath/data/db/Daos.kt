package com.rithik.ironpath.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface ProfileDao {
    @Query("SELECT * FROM user_profile WHERE id = 1")
    fun observe(): Flow<UserProfileEntity?>

    @Query("SELECT * FROM user_profile WHERE id = 1")
    suspend fun get(): UserProfileEntity?

    @Upsert
    suspend fun upsert(profile: UserProfileEntity)

    @Insert
    suspend fun insertLevel(level: TrainingLevelEntity): Long

    @Query("SELECT * FROM training_levels ORDER BY startedEpochDay DESC, id DESC LIMIT 1")
    suspend fun currentLevel(): TrainingLevelEntity?

    @Query("SELECT * FROM training_levels ORDER BY startedEpochDay ASC, id ASC")
    suspend fun levelHistory(): List<TrainingLevelEntity>
}

@Dao
interface ProgramDao {
    @Insert
    suspend fun insertProgram(p: TrainingProgramEntity): Long

    @Insert
    suspend fun insertWeeks(weeks: List<TrainingWeekEntity>)

    @Insert
    suspend fun insertDay(day: WorkoutDayEntity): Long

    @Insert
    suspend fun insertPlanned(items: List<PlannedExerciseEntity>)

    @Query("UPDATE training_programs SET active = 0")
    suspend fun deactivateAll()

    @Query("SELECT * FROM training_programs WHERE active = 1 ORDER BY id DESC LIMIT 1")
    fun observeActive(): Flow<TrainingProgramEntity?>

    @Query("SELECT * FROM training_programs WHERE active = 1 ORDER BY id DESC LIMIT 1")
    suspend fun active(): TrainingProgramEntity?

    @Query("SELECT * FROM training_weeks WHERE programId = :programId ORDER BY blockIndex, weekIndex")
    suspend fun weeks(programId: Long): List<TrainingWeekEntity>

    @Query("SELECT * FROM workout_days WHERE programId = :programId ORDER BY blockIndex, slot")
    suspend fun days(programId: Long): List<WorkoutDayEntity>

    @Query("SELECT * FROM planned_exercises WHERE dayId IN (SELECT id FROM workout_days WHERE programId = :programId) ORDER BY dayId, position")
    suspend fun planned(programId: Long): List<PlannedExerciseEntity>

    @Query("SELECT * FROM planned_exercises WHERE id = :id")
    suspend fun plannedById(id: Long): PlannedExerciseEntity?

    @Update
    suspend fun updatePlanned(item: PlannedExerciseEntity)

    @Query("UPDATE workout_days SET estimatedMinutes = :minutes WHERE id = :dayId")
    suspend fun updateDayMinutes(dayId: Long, minutes: Int)

    @Query("UPDATE training_programs SET startEpochDay = :epochDay WHERE id = :programId")
    suspend fun updateStart(programId: Long, epochDay: Long)
}

@Dao
abstract class ExerciseDao {
    @Query("SELECT COUNT(*) FROM exercises")
    abstract suspend fun count(): Int

    @Query("SELECT * FROM exercises ORDER BY name")
    abstract fun observeAll(): Flow<List<ExerciseEntity>>

    @Query("SELECT * FROM exercises WHERE id = :id")
    abstract suspend fun get(id: String): ExerciseEntity?

    @Query("SELECT * FROM exercise_instructions WHERE exerciseId = :id ORDER BY type, position")
    abstract suspend fun instructions(id: String): List<ExerciseInstructionEntity>

    @Query("SELECT * FROM exercise_illustrations WHERE exerciseId = :id")
    abstract suspend fun illustrations(id: String): List<ExerciseIllustrationEntity>

    @Upsert
    abstract suspend fun upsertExercises(items: List<ExerciseEntity>)

    @Query("DELETE FROM exercise_instructions")
    abstract suspend fun clearInstructions()

    @Query("DELETE FROM exercise_illustrations")
    abstract suspend fun clearIllustrations()

    @Insert
    abstract suspend fun insertInstructions(items: List<ExerciseInstructionEntity>)

    @Insert
    abstract suspend fun insertIllustrations(items: List<ExerciseIllustrationEntity>)

    @Transaction
    open suspend fun reseed(exercises: List<ExerciseEntity>, instructions: List<ExerciseInstructionEntity>, illustrations: List<ExerciseIllustrationEntity>) {
        clearInstructions()
        clearIllustrations()
        upsertExercises(exercises)
        insertInstructions(instructions)
        insertIllustrations(illustrations)
    }

    @Query("SELECT * FROM progression_rules WHERE exerciseId = :id")
    abstract suspend fun rule(id: String): ProgressionRuleEntity?

    @Query("SELECT * FROM progression_rules WHERE exerciseId = :id")
    abstract fun observeRule(id: String): Flow<ProgressionRuleEntity?>

    @Upsert
    abstract suspend fun upsertRule(rule: ProgressionRuleEntity)

    @Query("SELECT * FROM progression_rules")
    abstract suspend fun allRules(): List<ProgressionRuleEntity>
}

/** Row used to rebuild exercise performance history for the progression engine. */
data class HistoryRow(
    val sessionExerciseId: Long,
    val epochDay: Long,
    val repsMin: Int,
    val repsMax: Int,
    val targetSets: Int,
    val targetRir: Int,
    val controlled: Boolean,
    val painReported: Boolean,
    val setId: Long?,
    val weightKg: Double?,
    val reps: Int?,
    val rir: Int?,
    val completed: Boolean?,
    val isWarmup: Boolean?
)

data class CompletedSetRow(val epochDay: Long, val exerciseId: String, val weightKg: Double, val reps: Int)

@Dao
interface WorkoutDao {
    @Insert
    suspend fun insertSession(s: WorkoutSessionEntity): Long

    @Update
    suspend fun updateSession(s: WorkoutSessionEntity)

    /** Child exercises and sets are removed by ON DELETE CASCADE. */
    @Query("DELETE FROM workout_sessions WHERE id = :id")
    suspend fun deleteSession(id: Long)

    @Query("SELECT * FROM workout_sessions WHERE id = :id")
    suspend fun session(id: Long): WorkoutSessionEntity?

    @Query("SELECT * FROM workout_sessions WHERE id = :id")
    fun observeSession(id: Long): Flow<WorkoutSessionEntity?>

    @Query("SELECT * FROM workout_sessions WHERE status IN ('ACTIVE','PAUSED') ORDER BY startedAtMs DESC LIMIT 1")
    suspend fun openSession(): WorkoutSessionEntity?

    @Query("SELECT * FROM workout_sessions WHERE status IN ('ACTIVE','PAUSED') ORDER BY startedAtMs DESC LIMIT 1")
    fun observeOpenSession(): Flow<WorkoutSessionEntity?>

    @Query("SELECT * FROM workout_sessions WHERE status IN ('COMPLETED','INCOMPLETE') ORDER BY startedAtMs DESC")
    fun observeHistory(): Flow<List<WorkoutSessionEntity>>

    @Query("SELECT * FROM workout_sessions WHERE status IN ('COMPLETED','INCOMPLETE') ORDER BY startedAtMs DESC")
    suspend fun history(): List<WorkoutSessionEntity>

    @Insert
    suspend fun insertExercises(items: List<SessionExerciseEntity>): List<Long>

    @Insert
    suspend fun insertExercise(item: SessionExerciseEntity): Long

    @Update
    suspend fun updateExercise(item: SessionExerciseEntity)

    @Query("SELECT * FROM session_exercises WHERE id = :id")
    suspend fun exercise(id: Long): SessionExerciseEntity?

    @Query("SELECT * FROM session_exercises WHERE sessionId = :sessionId ORDER BY position")
    fun observeExercises(sessionId: Long): Flow<List<SessionExerciseEntity>>

    @Query("SELECT * FROM session_exercises WHERE sessionId = :sessionId ORDER BY position")
    suspend fun exercises(sessionId: Long): List<SessionExerciseEntity>

    @Insert
    suspend fun insertSets(items: List<WorkoutSetEntity>)

    @Insert
    suspend fun insertSet(item: WorkoutSetEntity): Long

    @Update
    suspend fun updateSet(item: WorkoutSetEntity)

    @Query("DELETE FROM workout_sets WHERE id = :id")
    suspend fun deleteSet(id: Long)

    @Query("DELETE FROM workout_sets WHERE sessionExerciseId = :sessionExerciseId")
    suspend fun deleteSetsFor(sessionExerciseId: Long)

    @Query("SELECT * FROM workout_sets WHERE id = :id")
    suspend fun set(id: Long): WorkoutSetEntity?

    @Query("SELECT * FROM workout_sets WHERE sessionId = :sessionId ORDER BY sessionExerciseId, isWarmup DESC, setIndex")
    fun observeSets(sessionId: Long): Flow<List<WorkoutSetEntity>>

    @Query("SELECT * FROM workout_sets WHERE sessionId = :sessionId ORDER BY sessionExerciseId, isWarmup DESC, setIndex")
    suspend fun sets(sessionId: Long): List<WorkoutSetEntity>

    @Query(
        """
        SELECT se.id AS sessionExerciseId, s.epochDay AS epochDay, se.repsMin AS repsMin, se.repsMax AS repsMax,
               se.targetSets AS targetSets, se.targetRir AS targetRir, se.controlled AS controlled,
               se.painReported AS painReported, ws.id AS setId, ws.weightKg AS weightKg, ws.reps AS reps,
               ws.rir AS rir, ws.completed AS completed, ws.isWarmup AS isWarmup
        FROM session_exercises se
        JOIN workout_sessions s ON s.id = se.sessionId
        LEFT JOIN workout_sets ws ON ws.sessionExerciseId = se.id
        WHERE se.exerciseId = :exerciseId AND se.status = 'DONE' AND s.status IN ('COMPLETED','INCOMPLETE')
              AND se.sessionId IN (
                  SELECT se2.sessionId FROM session_exercises se2 JOIN workout_sessions s2 ON s2.id = se2.sessionId
                  WHERE se2.exerciseId = :exerciseId AND se2.status = 'DONE' AND s2.status IN ('COMPLETED','INCOMPLETE')
                  ORDER BY s2.startedAtMs DESC LIMIT :sessions)
        ORDER BY s.startedAtMs DESC, ws.setIndex
        """
    )
    suspend fun history(exerciseId: String, sessions: Int): List<HistoryRow>

    @Query(
        """
        SELECT ws.epochDay AS epochDay, ws.exerciseId AS exerciseId, ws.weightKg AS weightKg, ws.reps AS reps
        FROM workout_sets ws JOIN workout_sessions s ON s.id = ws.sessionId
        WHERE ws.completed = 1 AND ws.isWarmup = 0 AND ws.weightKg IS NOT NULL AND ws.reps IS NOT NULL
              AND s.status IN ('COMPLETED','INCOMPLETE')
        ORDER BY ws.epochDay
        """
    )
    fun observeCompletedSets(): Flow<List<CompletedSetRow>>

    @Query("SELECT * FROM personal_records ORDER BY epochDay DESC, id DESC")
    fun observeRecords(): Flow<List<PersonalRecordEntity>>

    @Query("SELECT * FROM personal_records WHERE exerciseId = :exerciseId ORDER BY epochDay DESC")
    suspend fun records(exerciseId: String): List<PersonalRecordEntity>

    @Query("SELECT * FROM personal_records WHERE sessionId = :sessionId")
    suspend fun recordsForSession(sessionId: Long): List<PersonalRecordEntity>

    @Query("SELECT type, MAX(value) AS value FROM personal_records WHERE exerciseId = :exerciseId GROUP BY type")
    suspend fun bestRecords(exerciseId: String): List<TypeValue>

    @Insert
    suspend fun insertRecords(items: List<PersonalRecordEntity>)
}

data class TypeValue(val type: String, val value: Double)

@Dao
interface BodyDao {
    @Upsert
    suspend fun upsert(m: BodyMeasurementEntity)

    @Query("SELECT * FROM body_measurements WHERE epochDay = :epochDay")
    suspend fun forDay(epochDay: Long): BodyMeasurementEntity?

    @Query("SELECT * FROM body_measurements ORDER BY epochDay")
    fun observeAll(): Flow<List<BodyMeasurementEntity>>

    @Query("DELETE FROM body_measurements WHERE id = :id")
    suspend fun delete(id: Long)
}

@Dao
interface NutritionDao {
    @Query("SELECT COUNT(*) FROM food_items WHERE isCustom = 0")
    suspend fun builtInCount(): Int

    @Upsert
    suspend fun upsertFoods(items: List<FoodItemEntity>)

    @Query("SELECT * FROM food_items ORDER BY name")
    fun observeFoods(): Flow<List<FoodItemEntity>>

    @Insert
    suspend fun insertEntry(e: NutritionEntryEntity): Long

    @Query("DELETE FROM nutrition_entries WHERE id = :id")
    suspend fun deleteEntry(id: Long)

    @Query("SELECT * FROM nutrition_entries WHERE epochDay = :epochDay ORDER BY createdAtMs")
    fun observeDay(epochDay: Long): Flow<List<NutritionEntryEntity>>

    @Query("SELECT * FROM nutrition_entries WHERE epochDay BETWEEN :from AND :to ORDER BY epochDay")
    fun observeRange(from: Long, to: Long): Flow<List<NutritionEntryEntity>>

    @Query("SELECT * FROM nutrition_entries ORDER BY epochDay")
    fun observeAllEntries(): Flow<List<NutritionEntryEntity>>
}

@Dao
interface RecoveryDao {
    @Upsert
    suspend fun upsert(e: RecoveryEntryEntity)

    @Query("SELECT * FROM recovery_entries WHERE epochDay = :epochDay")
    suspend fun forDay(epochDay: Long): RecoveryEntryEntity?

    @Query("SELECT * FROM recovery_entries WHERE epochDay = :epochDay")
    fun observeDay(epochDay: Long): Flow<RecoveryEntryEntity?>

    @Query("SELECT * FROM recovery_entries ORDER BY epochDay")
    fun observeAll(): Flow<List<RecoveryEntryEntity>>

    @Query("SELECT * FROM recovery_entries WHERE epochDay >= :from ORDER BY epochDay")
    suspend fun since(from: Long): List<RecoveryEntryEntity>
}

/** Raw access used by backup/restore. */
@Dao
interface BackupDao {
    @Query("SELECT * FROM user_profile") suspend fun profiles(): List<UserProfileEntity>
    @Query("SELECT * FROM training_levels") suspend fun levels(): List<TrainingLevelEntity>
    @Query("SELECT * FROM training_programs") suspend fun programs(): List<TrainingProgramEntity>
    @Query("SELECT * FROM training_weeks") suspend fun weeks(): List<TrainingWeekEntity>
    @Query("SELECT * FROM workout_days") suspend fun days(): List<WorkoutDayEntity>
    @Query("SELECT * FROM planned_exercises") suspend fun planned(): List<PlannedExerciseEntity>
    @Query("SELECT * FROM workout_sessions") suspend fun sessions(): List<WorkoutSessionEntity>
    @Query("SELECT * FROM session_exercises") suspend fun sessionExercises(): List<SessionExerciseEntity>
    @Query("SELECT * FROM workout_sets") suspend fun sets(): List<WorkoutSetEntity>
    @Query("SELECT * FROM progression_rules") suspend fun rules(): List<ProgressionRuleEntity>
    @Query("SELECT * FROM body_measurements") suspend fun body(): List<BodyMeasurementEntity>
    @Query("SELECT * FROM food_items WHERE isCustom = 1") suspend fun customFoods(): List<FoodItemEntity>
    @Query("SELECT * FROM nutrition_entries") suspend fun nutrition(): List<NutritionEntryEntity>
    @Query("SELECT * FROM recovery_entries") suspend fun recovery(): List<RecoveryEntryEntity>
    @Query("SELECT * FROM personal_records") suspend fun records(): List<PersonalRecordEntity>

    @Query("DELETE FROM user_profile") suspend fun clearProfiles()
    @Query("DELETE FROM training_levels") suspend fun clearLevels()
    @Query("DELETE FROM training_programs") suspend fun clearPrograms()
    @Query("DELETE FROM workout_sessions") suspend fun clearSessions()
    @Query("DELETE FROM progression_rules") suspend fun clearRules()
    @Query("DELETE FROM body_measurements") suspend fun clearBody()
    @Query("DELETE FROM food_items WHERE isCustom = 1") suspend fun clearCustomFoods()
    @Query("DELETE FROM nutrition_entries") suspend fun clearNutrition()
    @Query("DELETE FROM recovery_entries") suspend fun clearRecovery()
    @Query("DELETE FROM personal_records") suspend fun clearRecords()

    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertProfiles(i: List<UserProfileEntity>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertLevels(i: List<TrainingLevelEntity>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertPrograms(i: List<TrainingProgramEntity>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertWeeks(i: List<TrainingWeekEntity>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertDays(i: List<WorkoutDayEntity>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertPlanned(i: List<PlannedExerciseEntity>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertSessions(i: List<WorkoutSessionEntity>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertSessionExercises(i: List<SessionExerciseEntity>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertSets(i: List<WorkoutSetEntity>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertRules(i: List<ProgressionRuleEntity>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertBody(i: List<BodyMeasurementEntity>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertFoods(i: List<FoodItemEntity>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertNutrition(i: List<NutritionEntryEntity>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertRecovery(i: List<RecoveryEntryEntity>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertRecords(i: List<PersonalRecordEntity>)
}
