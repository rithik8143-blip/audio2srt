package com.rithik.ironpath.domain.nutrition

import com.rithik.ironpath.domain.model.ActivityLevel
import com.rithik.ironpath.domain.model.Objective
import com.rithik.ironpath.domain.model.Sex
import com.rithik.ironpath.domain.model.UserProfile
import com.rithik.ironpath.domain.model.WeightGoal
import kotlin.math.max
import kotlin.math.roundToInt

data class NutritionTargets(
    val calories: Int,
    val proteinG: Int,
    val carbsG: Int,
    val fatG: Int,
    val waterMl: Int,
    val bmr: Int,
    val maintenance: Int,
    val explanation: List<String>,
    val warnings: List<String>
)

/** Macro totals for any amount of food. */
data class Macros(val calories: Double, val proteinG: Double, val carbsG: Double, val fatG: Double) {
    operator fun plus(o: Macros) = Macros(calories + o.calories, proteinG + o.proteinG, carbsG + o.carbsG, fatG + o.fatG)
    companion object { val ZERO = Macros(0.0, 0.0, 0.0, 0.0) }
}

/**
 * Evidence-based, conservative nutrition targets.
 *
 * - Resting energy: Mifflin–St Jeor equation.
 * - Maintenance: resting energy × an activity factor that already includes five weekly training sessions.
 * - Goal adjustment: lean gain ≈ +10 % (max +300 kcal), fat loss ≈ −15 % (max −500 kcal). Targets never drop below
 *   resting energy × 1.1, so IRONPATH never prescribes an extreme deficit or an aggressive bulk.
 * - Protein: 1.6 g/kg (gain/maintain) or 2.0 g/kg (fat loss), the range supported for resistance-trained people.
 * - Fat: 25 % of calories and at least 0.6 g/kg. Carbohydrates fill the remainder to fuel training.
 * - Water: about 35 ml/kg plus 500 ml for training.
 */
object NutritionCalculator {

    fun bmr(sex: Sex, weightKg: Double, heightCm: Double, age: Int): Double =
        10 * weightKg + 6.25 * heightCm - 5 * age + if (sex == Sex.MALE) 5 else -161

    fun targets(profile: UserProfile): NutritionTargets =
        targets(profile.sex, profile.weightKg, profile.heightCm, profile.age, profile.activity, profile.weightGoal,
            profile.objective, profile.hasMedicalConditions)

    fun targets(
        sex: Sex, weightKg: Double, heightCm: Double, age: Int, activity: ActivityLevel, goal: WeightGoal,
        objective: Objective = Objective.HYPERTROPHY, hasMedicalConditions: Boolean = false
    ): NutritionTargets {
        require(weightKg in 30.0..250.0) { "weight out of range" }
        require(heightCm in 120.0..230.0) { "height out of range" }
        require(age in 13..100) { "age out of range" }

        val bmr = bmr(sex, weightKg, heightCm, age)
        val maintenance = bmr * activity.multiplier
        val explanation = mutableListOf(
            "Resting energy (Mifflin–St Jeor): ${bmr.roundToInt()} kcal.",
            "Maintenance with your activity and 5 training days: about ${maintenance.roundToInt()} kcal."
        )
        val adjusted = when (goal) {
            WeightGoal.LEAN_GAIN -> {
                val add = minOf(maintenance * 0.10, 300.0)
                explanation += "Lean gain: +${add.roundToInt()} kcal – a small surplus limits fat gain while supporting muscle growth."
                maintenance + add
            }
            WeightGoal.MAINTAIN -> {
                explanation += "Maintenance: calories match your estimated needs."
                maintenance
            }
            WeightGoal.FAT_LOSS -> {
                val cut = minOf(maintenance * 0.15, 500.0)
                explanation += "Fat loss: −${cut.roundToInt()} kcal – a moderate deficit that helps preserve muscle and training performance."
                maintenance - cut
            }
        }
        val floor = bmr * 1.1
        val calories = max(adjusted, floor)
        if (calories > adjusted) explanation += "Raised to a safe minimum of ${floor.roundToInt()} kcal (resting energy × 1.1)."

        val proteinPerKg = if (goal == WeightGoal.FAT_LOSS) 2.0 else 1.6
        val protein = proteinPerKg * weightKg
        val fat = max(calories * 0.25 / 9.0, 0.6 * weightKg)
        val carbs = max(0.0, (calories - protein * 4 - fat * 9) / 4.0)
        explanation += "Protein ${"%.1f".format(proteinPerKg)} g per kg bodyweight, spread over 3–5 meals."
        explanation += "Fat about 25 % of calories; carbohydrates make up the rest to fuel your ${objective.label.lowercase()} training."

        val water = (35 * weightKg + 500).roundToInt()
        val warnings = buildList {
            add("All nutrition values are estimates. Adjust by about 100–150 kcal if your weekly average weight moves faster or slower than intended for 2–3 weeks.")
            if (age < 18) add("You are under 18: please follow guidance from a doctor or registered dietitian rather than calorie targets from an app.")
            if (hasMedicalConditions) add("You indicated a medical condition (for example diabetes, kidney, heart or thyroid conditions, pregnancy). Confirm these targets with your doctor or a registered dietitian before following them.")
            val bmi = weightKg / ((heightCm / 100) * (heightCm / 100))
            if (bmi < 18.5 && goal == WeightGoal.FAT_LOSS) add("Your BMI is below 18.5. A fat-loss target is not recommended – please speak to a healthcare professional.")
            if (bmi >= 35) add("At higher body weights, protein targets based on total weight can be high; a dietitian can personalise them.")
        }
        return NutritionTargets(
            calories = calories.roundToInt(), proteinG = protein.roundToInt(), carbsG = carbs.roundToInt(),
            fatG = fat.roundToInt(), waterMl = water, bmr = bmr.roundToInt(), maintenance = maintenance.roundToInt(),
            explanation = explanation, warnings = warnings
        )
    }

    fun macrosFor(food: Food, grams: Double): Macros {
        val f = grams / 100.0
        return Macros(food.kcal * f, food.protein * f, food.carbs * f, food.fat * f)
    }

    /** Compliance score 0–100 for a day: how close calories and protein came to target. */
    fun dayScore(eaten: Macros, targets: NutritionTargets): Int {
        if (eaten.calories <= 0.0) return 0
        val calDev = kotlin.math.abs(eaten.calories - targets.calories) / targets.calories
        val calScore = (1.0 - (calDev / 0.25)).coerceIn(0.0, 1.0)
        val proScore = (eaten.proteinG / targets.proteinG).coerceIn(0.0, 1.0)
        return ((calScore * 0.5 + proScore * 0.5) * 100).roundToInt()
    }
}
