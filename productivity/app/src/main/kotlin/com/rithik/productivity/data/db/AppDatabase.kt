package com.rithik.productivity.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration

@Database(
    entities = [
        TaskDefinitionEntity::class,
        PeriodEntity::class,
        TaskRecordEntity::class,
        CompletionEntity::class,
        TargetProgressEntity::class,
        ReminderEntity::class,
        AppSettingEntity::class,
    ],
    version = AppDatabase.VERSION,
    exportSchema = true,
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun tasks(): TaskDao
    abstract fun settings(): SettingsDao

    companion object {
        const val VERSION = 1
        const val NAME = "productivity.db"

        /**
         * Every schema change must add an explicit [Migration] here (schemas are exported to app/schemas).
         * Destructive migration is deliberately never enabled: user history must survive app updates.
         */
        val MIGRATIONS: Array<Migration> = emptyArray()

        fun build(context: Context, name: String? = NAME): AppDatabase {
            val builder = if (name == null) Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            else Room.databaseBuilder(context, AppDatabase::class.java, name)
            return builder.addMigrations(*MIGRATIONS).build()
        }
    }
}
