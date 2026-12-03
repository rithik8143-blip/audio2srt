package com.rithik.ironpath.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        UserProfileEntity::class, TrainingLevelEntity::class, TrainingProgramEntity::class, TrainingWeekEntity::class,
        WorkoutDayEntity::class, PlannedExerciseEntity::class, ExerciseEntity::class, ExerciseInstructionEntity::class,
        ExerciseIllustrationEntity::class, WorkoutSessionEntity::class, SessionExerciseEntity::class, WorkoutSetEntity::class,
        ProgressionRuleEntity::class, BodyMeasurementEntity::class, FoodItemEntity::class, NutritionEntryEntity::class,
        RecoveryEntryEntity::class, PersonalRecordEntity::class
    ],
    version = IronPathDatabase.VERSION,
    exportSchema = true
)
abstract class IronPathDatabase : RoomDatabase() {
    abstract fun profileDao(): ProfileDao
    abstract fun programDao(): ProgramDao
    abstract fun exerciseDao(): ExerciseDao
    abstract fun workoutDao(): WorkoutDao
    abstract fun bodyDao(): BodyDao
    abstract fun nutritionDao(): NutritionDao
    abstract fun recoveryDao(): RecoveryDao
    abstract fun backupDao(): BackupDao

    companion object {
        const val VERSION = 1
        const val NAME = "ironpath.db"

        fun build(context: Context): IronPathDatabase =
            Room.databaseBuilder(context, IronPathDatabase::class.java, NAME)
                .addMigrations(*Migrations.ALL)
                .build()
    }
}
