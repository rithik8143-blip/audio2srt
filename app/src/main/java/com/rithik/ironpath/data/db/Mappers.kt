package com.rithik.ironpath.data.db

import com.rithik.ironpath.domain.catalog.ExerciseCatalog
import com.rithik.ironpath.domain.model.*
import com.rithik.ironpath.domain.nutrition.Food
import com.rithik.ironpath.domain.nutrition.FoodCategory
import com.rithik.ironpath.domain.nutrition.FoodTag
import com.rithik.ironpath.domain.nutrition.Serving
import java.time.DayOfWeek

object Csv {
    fun <E : Enum<E>> of(items: Collection<E>): String = items.joinToString(",") { it.name }
    fun ofStrings(items: Collection<String>): String = items.joinToString(",")
    fun strings(csv: String): List<String> = csv.split(',').map { it.trim() }.filter { it.isNotEmpty() }
    inline fun <reified E : Enum<E>> enums(csv: String): List<E> =
        strings(csv).mapNotNull { name -> enumValues<E>().firstOrNull { it.name == name } }
}

inline fun <reified E : Enum<E>> enumOr(name: String, default: E): E = enumValues<E>().firstOrNull { it.name == name } ?: default

fun UserProfileEntity.toDomain(): UserProfile = UserProfile(
    name = name,
    age = age,
    sex = enumOr(sex, Sex.MALE),
    heightCm = heightCm,
    weightKg = weightKg,
    objective = enumOr(objective, Objective.HYPERTROPHY),
    level = enumOr(level, TrainingLevel.BEGINNER),
    experienceMonths = experienceMonths,
    trainingHistory = trainingHistory,
    techniqueConfidence = techniqueConfidence,
    equipment = Csv.enums<Equipment>(equipmentCsv).toSet() + Equipment.BODYWEIGHT,
    trainingDays = Csv.enums<DayOfWeek>(trainingDaysCsv).takeIf { it.size == 5 } ?: UserProfile.DEFAULT_DAYS,
    sessionMinutes = sessionMinutes,
    diet = enumOr(diet, DietPreference.VEGETARIAN),
    activity = enumOr(activity, ActivityLevel.MODERATE),
    weightGoal = enumOr(weightGoal, WeightGoal.LEAN_GAIN),
    excludedExerciseIds = Csv.strings(exerciseDislikesCsv).toSet(),
    unavailableExerciseIds = Csv.strings(unavailableExercisesCsv).toSet(),
    limitations = Csv.enums<Joint>(limitationsCsv).toSet(),
    limitationNotes = limitationNotes,
    hasMedicalConditions = hasMedicalConditions,
    baseline = parseBaseline(baselineText)
)

fun UserProfile.toEntity(consistency: Int, createdAtMs: Long, now: Long): UserProfileEntity = UserProfileEntity(
    name = name, age = age, sex = sex.name, heightCm = heightCm, weightKg = weightKg, objective = objective.name,
    level = level.name, experienceMonths = experienceMonths, trainingHistory = trainingHistory, consistency = consistency,
    techniqueConfidence = techniqueConfidence, equipmentCsv = Csv.of(equipment), trainingDaysCsv = Csv.of(trainingDays),
    sessionMinutes = sessionMinutes, diet = diet.name, activity = activity.name, weightGoal = weightGoal.name,
    exerciseDislikesCsv = Csv.ofStrings(excludedExerciseIds), unavailableExercisesCsv = Csv.ofStrings(unavailableExerciseIds),
    limitationsCsv = Csv.of(limitations), limitationNotes = limitationNotes, hasMedicalConditions = hasMedicalConditions,
    baselineText = baseline.entries.joinToString(";") { (k, v) -> "${k.name}:${v.weightKg}:${v.reps}" },
    createdAtMs = createdAtMs, updatedAtMs = now
)

fun parseBaseline(text: String): Map<BaselineLift, BaselineSet> = text.split(';').mapNotNull { part ->
    val p = part.split(':')
    if (p.size != 3) return@mapNotNull null
    val lift = BaselineLift.entries.firstOrNull { it.name == p[0] } ?: return@mapNotNull null
    val w = p[1].toDoubleOrNull() ?: return@mapNotNull null
    val r = p[2].toIntOrNull() ?: return@mapNotNull null
    lift to BaselineSet(w, r)
}.toMap()

/** Built-in catalog → Room rows (exercise, instruction and illustration tables). */
object ExerciseSeed {
    data class Rows(
        val exercises: List<ExerciseEntity>,
        val instructions: List<ExerciseInstructionEntity>,
        val illustrations: List<ExerciseIllustrationEntity>
    )

    fun rows(faultDrawn: (PoseTemplate) -> String?): Rows {
        val ex = mutableListOf<ExerciseEntity>()
        val ins = mutableListOf<ExerciseInstructionEntity>()
        val ill = mutableListOf<ExerciseIllustrationEntity>()
        for (e in ExerciseCatalog.all) {
            ex += ExerciseEntity(
                id = e.id, name = e.name, primaryMuscle = e.primaryMuscle.name, secondaryCsv = Csv.of(e.secondaryMuscles),
                equipmentCsv = Csv.of(e.equipment), difficulty = e.difficulty.name, pattern = e.pattern.name, kind = e.kind.name,
                loadType = e.loadType.name, setsMin = e.recommendedSets.first, setsMax = e.recommendedSets.last,
                repsMin = e.recommendedReps.first, repsMax = e.recommendedReps.last, restSeconds = e.restSeconds,
                timed = e.timed, unilateral = e.unilateral, stressesCsv = Csv.of(e.stresses), contentVersion = ExerciseCatalog.CONTENT_VERSION
            )
            fun add(type: InstructionType, texts: List<String>) =
                texts.forEachIndexed { i, t -> ins += ExerciseInstructionEntity(exerciseId = e.id, type = type.name, position = i, text = t) }
            add(InstructionType.START, listOf(e.startingPosition))
            add(InstructionType.STEP, e.execution)
            add(InstructionType.BREATHING, listOf(e.breathing))
            add(InstructionType.RANGE_OF_MOTION, listOf(e.rangeOfMotion))
            add(InstructionType.POSTURE, e.correctPosture)
            add(InstructionType.MISTAKE, e.commonMistakes)
            add(InstructionType.SAFETY, e.safety)
            add(InstructionType.EASIER, e.easierVariations)
            add(InstructionType.HARDER, e.harderVariations)
            add(InstructionType.ALTERNATIVE, e.alternatives)

            val t = e.illustration.template
            val fault = faultDrawn(t)
            ill += ExerciseIllustrationEntity(exerciseId = e.id, kind = IllustrationKind.START.name, template = t.name, available = true, caption = "Starting position")
            ill += ExerciseIllustrationEntity(exerciseId = e.id, kind = IllustrationKind.FINISH.name, template = t.name, available = true, caption = "Finishing position")
            ill += ExerciseIllustrationEntity(exerciseId = e.id, kind = IllustrationKind.MOVEMENT.name, template = t.name, available = true, caption = "Movement path")
            ill += ExerciseIllustrationEntity(exerciseId = e.id, kind = IllustrationKind.MUSCLE_MAP.name, template = t.name, available = true, caption = "Target muscles")
            ill += ExerciseIllustrationEntity(
                exerciseId = e.id, kind = IllustrationKind.CORRECT_VS_INCORRECT.name, template = t.name,
                available = fault != null, caption = fault ?: "Correct-vs-incorrect drawing not available yet for this exercise"
            )
        }
        return Rows(ex, ins, ill)
    }
}

fun FoodItemEntity.toDomain(): Food = Food(
    id = id, name = name, category = enumOr(category, FoodCategory.SNACKS), tag = enumOr(tag, FoodTag.VEGAN),
    kcal = kcalPer100g, protein = proteinPer100g, carbs = carbsPer100g, fat = fatPer100g,
    servings = servingsText.split(';').mapNotNull { s ->
        val p = s.split('|'); if (p.size == 2) p[1].toDoubleOrNull()?.let { Serving(p[0], it) } else null
    },
    isCustom = isCustom
)

fun Food.toEntity(): FoodItemEntity = FoodItemEntity(
    id = id, name = name, category = category.name, tag = tag.name, kcalPer100g = kcal, proteinPer100g = protein,
    carbsPer100g = carbs, fatPer100g = fat, servingsText = servings.joinToString(";") { "${it.label}|${it.grams}" }, isCustom = isCustom
)
