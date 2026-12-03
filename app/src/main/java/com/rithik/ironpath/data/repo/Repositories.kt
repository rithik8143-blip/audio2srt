package com.rithik.ironpath.data.repo

import androidx.room.withTransaction
import com.rithik.ironpath.data.db.*
import com.rithik.ironpath.data.prefs.SettingsStore
import com.rithik.ironpath.domain.catalog.ExerciseCatalog
import com.rithik.ironpath.domain.model.TrainingLevel
import com.rithik.ironpath.domain.model.UserProfile
import com.rithik.ironpath.domain.model.PoseTemplate
import com.rithik.ironpath.domain.nutrition.Food
import com.rithik.ironpath.domain.nutrition.FoodDatabase
import com.rithik.ironpath.domain.nutrition.NutritionCalculator
import com.rithik.ironpath.domain.recovery.Readiness
import com.rithik.ironpath.domain.recovery.RecoveryCheckIn
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ProfileRepository(
    private val db: IronPathDatabase,
    private val programs: ProgramRepository,
    private val settings: SettingsStore,
    private val time: TimeSource
) {
    private val dao = db.profileDao()

    val profileEntity: Flow<UserProfileEntity?> = dao.observe()
    val profile: Flow<UserProfile?> = dao.observe().map { it?.toDomain() }

    suspend fun get(): UserProfile? = dao.get()?.toDomain()
    suspend fun entity(): UserProfileEntity? = dao.get()
    suspend fun levelHistory(): List<TrainingLevelEntity> = dao.levelHistory()

    /** Saves the onboarding result, records the starting level and generates the personal program. */
    suspend fun completeOnboarding(profile: UserProfile, consistency: Int, levelReason: String) {
        val now = time.now()
        db.withTransaction {
            dao.upsert(profile.toEntity(consistency, now, now))
            dao.insertLevel(TrainingLevelEntity(level = profile.level.name, startedEpochDay = time.today().toEpochDay(), reason = levelReason))
        }
        programs.create(profile)
        settings.setOnboardingComplete(true)
    }

    /**
     * Updates the profile. When anything that shapes the program changes (level, objective, equipment, days, session
     * length, limitations, exclusions) a new program is generated; history is always kept.
     */
    suspend fun update(profile: UserProfile, consistency: Int? = null, levelReason: String? = null): Boolean {
        val old = dao.get() ?: return false
        val oldDomain = old.toDomain()
        val now = time.now()
        dao.upsert(profile.toEntity(consistency ?: old.consistency, old.createdAtMs, now))
        if (profile.level != oldDomain.level) {
            dao.insertLevel(TrainingLevelEntity(level = profile.level.name, startedEpochDay = time.today().toEpochDay(), reason = levelReason ?: "Changed in profile"))
        }
        val programChanged = profile.level != oldDomain.level || profile.objective != oldDomain.objective ||
            profile.equipment != oldDomain.equipment || profile.sessionMinutes != oldDomain.sessionMinutes ||
            profile.limitations != oldDomain.limitations || profile.excludedExerciseIds != oldDomain.excludedExerciseIds ||
            profile.unavailableExerciseIds != oldDomain.unavailableExerciseIds
        if (programChanged) programs.create(profile)
        return programChanged
    }

    /** Records the user's latest bodyweight so nutrition targets stay current. */
    suspend fun updateWeight(kg: Double) {
        val old = dao.get() ?: return
        dao.upsert(old.copy(weightKg = kg, updatedAtMs = time.now()))
    }

    suspend fun weeksOnCurrentLevel(): Int {
        val current = dao.currentLevel() ?: return 0
        return ((time.today().toEpochDay() - current.startedEpochDay) / 7).toInt()
    }
}

data class ExerciseDetail(
    val entity: ExerciseEntity,
    val instructions: Map<InstructionType, List<String>>,
    val illustrations: Map<IllustrationKind, ExerciseIllustrationEntity>
)

class ExerciseRepository(
    private val db: IronPathDatabase,
    private val settings: SettingsStore,
    private val faultCaption: (PoseTemplate) -> String?
) {
    private val dao = db.exerciseDao()

    val all: Flow<List<ExerciseEntity>> = dao.observeAll()

    /** Seeds (or re-seeds after a content update) the exercise tables from the curated catalog. */
    suspend fun seedIfNeeded() {
        if (settings.current().seededExerciseVersion == ExerciseCatalog.CONTENT_VERSION && dao.count() == ExerciseCatalog.all.size) return
        val rows = ExerciseSeed.rows(faultCaption)
        dao.reseed(rows.exercises, rows.instructions, rows.illustrations)
        settings.setSeededExerciseVersion(ExerciseCatalog.CONTENT_VERSION)
    }

    suspend fun detail(id: String): ExerciseDetail? {
        val e = dao.get(id) ?: return null
        val ins = dao.instructions(id).groupBy { enumOr(it.type, InstructionType.STEP) }.mapValues { (_, v) -> v.sortedBy { it.position }.map { it.text } }
        val ill = dao.illustrations(id).associateBy { enumOr(it.kind, IllustrationKind.START) }
        return ExerciseDetail(e, ins, ill)
    }

    fun observeRule(id: String) = dao.observeRule(id)

    suspend fun setIncrement(id: String, incrementKg: Double?) {
        val old = dao.rule(id)
        dao.upsertRule(ProgressionRuleEntity(id, incrementKg, old?.repsMin, old?.repsMax, System.currentTimeMillis()))
    }
}

data class DayNutrition(val entries: List<NutritionEntryEntity>) {
    val kcal get() = entries.sumOf { it.kcal }
    val protein get() = entries.sumOf { it.proteinG }
    val carbs get() = entries.sumOf { it.carbsG }
    val fat get() = entries.sumOf { it.fatG }
}

class NutritionRepository(private val db: IronPathDatabase, private val settings: SettingsStore, private val time: TimeSource) {
    private val dao = db.nutritionDao()

    val foods: Flow<List<Food>> = dao.observeFoods().map { list -> list.map { it.toDomain() } }
    val allEntries: Flow<List<NutritionEntryEntity>> = dao.observeAllEntries()

    suspend fun seedIfNeeded() {
        if (settings.current().seededFoods && dao.builtInCount() == FoodDatabase.all.size) return
        dao.upsertFoods(FoodDatabase.all.map { it.toEntity() })
        settings.setSeededFoods(true)
    }

    fun day(epochDay: Long): Flow<DayNutrition> = dao.observeDay(epochDay).map { DayNutrition(it) }
    fun range(from: Long, to: Long) = dao.observeRange(from, to)

    suspend fun log(epochDay: Long, meal: MealType, food: Food, grams: Double, label: String) {
        val m = NutritionCalculator.macrosFor(food, grams)
        dao.insertEntry(
            NutritionEntryEntity(epochDay = epochDay, meal = meal.name, foodId = food.id, foodName = food.name, grams = grams,
                quantityLabel = label, kcal = m.calories, proteinG = m.proteinG, carbsG = m.carbsG, fatG = m.fatG, createdAtMs = time.now())
        )
    }

    suspend fun delete(entryId: Long) = dao.deleteEntry(entryId)

    suspend fun addCustomFood(food: Food) = dao.upsertFoods(listOf(food.copy(isCustom = true).toEntity()))
}

class RecoveryRepository(private val db: IronPathDatabase, private val time: TimeSource) {
    private val dao = db.recoveryDao()
    val all: Flow<List<RecoveryEntryEntity>> = dao.observeAll()
    fun today(): Flow<RecoveryEntryEntity?> = dao.observeDay(time.today().toEpochDay())
    suspend fun todayNow(): RecoveryEntryEntity? = dao.forDay(time.today().toEpochDay())
    suspend fun since(days: Int): List<RecoveryEntryEntity> = dao.since(time.today().toEpochDay() - days)

    suspend fun save(c: RecoveryCheckIn, notes: String = ""): RecoveryEntryEntity {
        val r = Readiness.evaluate(c)
        val e = RecoveryEntryEntity(
            epochDay = time.today().toEpochDay(), sleepHours = c.sleepHours, sleepQuality = c.sleepQuality, soreness = c.soreness,
            energy = c.energy, perceivedRecovery = c.perceivedRecovery, sharpPain = c.sharpPainOrInjury, score = r.score,
            level = r.level.name, notes = notes, createdAtMs = time.now()
        )
        dao.upsert(e)
        return e
    }
}

class BodyRepository(private val db: IronPathDatabase, private val profiles: ProfileRepository, private val time: TimeSource) {
    private val dao = db.bodyDao()
    val all: Flow<List<BodyMeasurementEntity>> = dao.observeAll()

    suspend fun save(weightKg: Double?, waist: Double?, chest: Double?, arm: Double?, thigh: Double?, hips: Double?) {
        val day = time.today().toEpochDay()
        val old = dao.forDay(day)
        dao.upsert(
            BodyMeasurementEntity(
                id = old?.id ?: 0, epochDay = day, weightKg = weightKg ?: old?.weightKg, waistCm = waist ?: old?.waistCm,
                chestCm = chest ?: old?.chestCm, armCm = arm ?: old?.armCm, thighCm = thigh ?: old?.thighCm, hipsCm = hips ?: old?.hipsCm
            )
        )
        if (weightKg != null) profiles.updateWeight(weightKg)
    }

    suspend fun delete(id: Long) = dao.delete(id)
}

/** Level as stored in the active profile (helper for screens that only need the level). */
fun UserProfile?.levelOrBeginner(): TrainingLevel = this?.level ?: TrainingLevel.BEGINNER
