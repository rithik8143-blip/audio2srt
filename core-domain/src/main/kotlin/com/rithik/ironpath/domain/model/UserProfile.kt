package com.rithik.ironpath.domain.model

import java.time.DayOfWeek

/** A lift the user may optionally enter during onboarding as a strength baseline. */
enum class BaselineLift(val label: String, val anchorExerciseId: String) {
    SQUAT("Back squat", "barbell_back_squat"),
    BENCH("Bench press", "barbell_bench_press"),
    DEADLIFT("Deadlift", "conventional_deadlift"),
    OVERHEAD_PRESS("Overhead press", "overhead_press"),
    ROW("Barbell row", "barbell_row")
}

/** A recent working set (weight × reps) the user can perform; converted to an estimated 1RM. */
data class BaselineSet(val weightKg: Double, val reps: Int)

data class UserProfile(
    val name: String = "",
    val age: Int,
    val sex: Sex,
    val heightCm: Double,
    val weightKg: Double,
    val objective: Objective,
    val level: TrainingLevel,
    val experienceMonths: Int,
    val trainingHistory: String = "",
    val techniqueConfidence: Int = 3,
    val equipment: Set<Equipment> = Equipment.FULL_GYM,
    val trainingDays: List<DayOfWeek> = DEFAULT_DAYS,
    val sessionMinutes: Int = 60,
    val diet: DietPreference = DietPreference.VEGETARIAN,
    val activity: ActivityLevel = ActivityLevel.MODERATE,
    val weightGoal: WeightGoal = WeightGoal.LEAN_GAIN,
    val excludedExerciseIds: Set<String> = emptySet(),
    val unavailableExerciseIds: Set<String> = emptySet(),
    val limitations: Set<Joint> = emptySet(),
    val limitationNotes: String = "",
    val hasMedicalConditions: Boolean = false,
    val baseline: Map<BaselineLift, BaselineSet> = emptyMap()
) {
    init {
        require(trainingDays.size == 5) { "IRONPATH programs use exactly 5 training days" }
    }

    val bmi: Double get() = weightKg / ((heightCm / 100.0) * (heightCm / 100.0))

    companion object {
        val DEFAULT_DAYS = listOf(
            DayOfWeek.MONDAY, DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY, DayOfWeek.THURSDAY, DayOfWeek.FRIDAY
        )
    }
}
