package com.rithik.ironpath.data.repo

import androidx.room.withTransaction
import com.rithik.ironpath.data.db.*
import com.rithik.ironpath.data.prefs.SettingsStore
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

/** Everything the user created. Built-in exercise and food content is not exported – it ships with the app. */
@Serializable
data class BackupData(
    val format: String = FORMAT,
    val schemaVersion: Int,
    val exportedAtMs: Long,
    val profiles: List<UserProfileEntity>,
    val levels: List<TrainingLevelEntity>,
    val programs: List<TrainingProgramEntity>,
    val weeks: List<TrainingWeekEntity>,
    val days: List<WorkoutDayEntity>,
    val planned: List<PlannedExerciseEntity>,
    val sessions: List<WorkoutSessionEntity>,
    val sessionExercises: List<SessionExerciseEntity>,
    val sets: List<WorkoutSetEntity>,
    val rules: List<ProgressionRuleEntity>,
    val body: List<BodyMeasurementEntity>,
    val customFoods: List<FoodItemEntity>,
    val nutrition: List<NutritionEntryEntity>,
    val recovery: List<RecoveryEntryEntity>,
    val records: List<PersonalRecordEntity>
) {
    companion object { const val FORMAT = "ironpath-backup" }
}

data class RestoreSummary(val sessions: Int, val sets: Int, val nutritionEntries: Int, val recoveryEntries: Int)

class BackupRepository(private val db: IronPathDatabase, private val settings: SettingsStore, private val time: TimeSource) {
    private val dao = db.backupDao()
    private val json = Json { prettyPrint = true; ignoreUnknownKeys = true; encodeDefaults = true }

    suspend fun export(): String {
        val data = BackupData(
            schemaVersion = IronPathDatabase.VERSION, exportedAtMs = time.now(),
            profiles = dao.profiles(), levels = dao.levels(), programs = dao.programs(), weeks = dao.weeks(), days = dao.days(),
            planned = dao.planned(), sessions = dao.sessions(), sessionExercises = dao.sessionExercises(), sets = dao.sets(),
            rules = dao.rules(), body = dao.body(), customFoods = dao.customFoods(), nutrition = dao.nutrition(),
            recovery = dao.recovery(), records = dao.records()
        )
        return json.encodeToString(data)
    }

    fun parse(text: String): BackupData {
        val data = json.decodeFromString(BackupData.serializer(), text)
        require(data.format == BackupData.FORMAT) { "This file is not an IRONPATH backup." }
        require(data.schemaVersion <= IronPathDatabase.VERSION) { "This backup was made by a newer version of IRONPATH. Update the app first." }
        return data
    }

    /** Replaces all personal data with the backup in a single transaction (all or nothing). */
    suspend fun restore(text: String): RestoreSummary {
        val d = parse(text)
        db.withTransaction {
            dao.clearRecords(); dao.clearSessions(); dao.clearPrograms(); dao.clearLevels(); dao.clearProfiles()
            dao.clearRules(); dao.clearBody(); dao.clearCustomFoods(); dao.clearNutrition(); dao.clearRecovery()
            dao.insertProfiles(d.profiles); dao.insertLevels(d.levels)
            dao.insertPrograms(d.programs); dao.insertWeeks(d.weeks); dao.insertDays(d.days); dao.insertPlanned(d.planned)
            dao.insertSessions(d.sessions); dao.insertSessionExercises(d.sessionExercises); dao.insertSets(d.sets)
            dao.insertRules(d.rules); dao.insertBody(d.body); dao.insertFoods(d.customFoods); dao.insertNutrition(d.nutrition)
            dao.insertRecovery(d.recovery); dao.insertRecords(d.records)
        }
        settings.setOnboardingComplete(d.profiles.isNotEmpty())
        return RestoreSummary(d.sessions.size, d.sets.size, d.nutrition.size, d.recovery.size)
    }
}
