package com.rithik.ironpath.domain

import com.rithik.ironpath.domain.analytics.Analytics
import com.rithik.ironpath.domain.analytics.Point
import com.rithik.ironpath.domain.analytics.SessionSummary
import com.rithik.ironpath.domain.analytics.TimeRange
import com.rithik.ironpath.domain.assessment.LevelAssessment
import com.rithik.ironpath.domain.assessment.OnboardingAnswers
import com.rithik.ironpath.domain.assessment.ReassessmentData
import com.rithik.ironpath.domain.catalog.ExerciseCatalog
import com.rithik.ironpath.domain.model.*
import com.rithik.ironpath.domain.nutrition.FoodDatabase
import com.rithik.ironpath.domain.nutrition.FoodTag
import com.rithik.ironpath.domain.nutrition.NutritionCalculator
import com.rithik.ironpath.domain.program.SlotRole
import com.rithik.ironpath.domain.program.Tempo
import com.rithik.ironpath.domain.recovery.DeloadAdvisor
import com.rithik.ironpath.domain.recovery.Readiness
import com.rithik.ironpath.domain.recovery.ReadinessLevel
import com.rithik.ironpath.domain.recovery.RecoveryCheckIn
import com.rithik.ironpath.domain.substitution.SubstitutionEngine
import com.rithik.ironpath.domain.workout.DurationEstimator
import com.rithik.ironpath.domain.workout.ExerciseTimeInput
import com.rithik.ironpath.domain.workout.VolumeCalculator
import com.rithik.ironpath.domain.workout.Warmups
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

class SubstitutionEngineTest {
    @Test
    fun benchPressAlternativesPreserveThePattern() {
        val bench = ExerciseCatalog["barbell_bench_press"]
        val opts = SubstitutionEngine.options(bench, Equipment.FULL_GYM, TrainingLevel.INTERMEDIATE).map { it.exercise.id }
        assertTrue(opts.take(6).containsAll(listOf("db_bench_press", "machine_chest_press")))
        assertTrue("push-up offered", "push_up" in opts)
        assertFalse("curl offered for bench", opts.any { ExerciseCatalog[it].pattern == MovementPattern.ELBOW_FLEXION })
        assertTrue(opts.all { ExerciseCatalog[it].pattern in setOf(MovementPattern.HORIZONTAL_PUSH, MovementPattern.CHEST_FLY) })
    }

    @Test
    fun equipmentAndLevelAreRespected() {
        val bench = ExerciseCatalog["barbell_bench_press"]
        val home = setOf(Equipment.DUMBBELL, Equipment.BENCH)
        val opts = SubstitutionEngine.options(bench, home, TrainingLevel.BEGINNER)
        assertTrue(opts.isNotEmpty())
        opts.forEach {
            assertTrue(SubstitutionEngine.isAvailable(it.exercise, home))
            assertEquals(Difficulty.BEGINNER, it.exercise.difficulty)
        }
        assertEquals("db_bench_press", opts.first().exercise.id)
    }

    @Test
    fun limitationsPushJointFriendlyOptionsUp() {
        val squat = ExerciseCatalog["barbell_back_squat"]
        val best = SubstitutionEngine.best(squat, Equipment.FULL_GYM, TrainingLevel.INTERMEDIATE, avoidJoints = setOf(Joint.LOWER_BACK))!!
        assertFalse(Joint.LOWER_BACK in best.exercise.stresses)
    }
}

class DurationAndVolumeTest {
    @Test
    fun durationGrowsWithSetsRestAndWarmups() {
        val bench = ExerciseCatalog["barbell_bench_press"]
        val a = DurationEstimator.exerciseSeconds(ExerciseTimeInput(bench, 3, 8..12, 120, Tempo.CONTROLLED, SlotRole.SECONDARY))
        val b = DurationEstimator.exerciseSeconds(ExerciseTimeInput(bench, 4, 8..12, 120, Tempo.CONTROLLED, SlotRole.SECONDARY))
        val c = DurationEstimator.exerciseSeconds(ExerciseTimeInput(bench, 3, 8..12, 120, Tempo.CONTROLLED, SlotRole.MAIN))
        assertTrue(b > a); assertTrue(c > a)
        // 3 sets × (10 reps × 4 s + 15 s setup) + 2 × 120 s rest + 1 warm-up × 90 s
        assertEquals(3 * 55 + 240 + 90, a)
    }

    @Test
    fun fullSessionEstimateIncludesFixedBlocks() {
        val ex = ExerciseCatalog["goblet_squat"]
        val d = DurationEstimator.estimate(listOf(ExerciseTimeInput(ex, 3, 8..12, 90, Tempo.STANDARD, SlotRole.MAIN)))
        assertEquals(8, d.warmupMinutes); assertEquals(5, d.cooldownMinutes)
        assertTrue(d.totalMinutes in 18..25)
    }

    @Test
    fun unilateralTimedAndVolume() {
        val split = ExerciseCatalog["split_squat"]
        val plank = ExerciseCatalog["plank"]
        assertTrue(DurationEstimator.secondsPerWorkingSet(split, 8..12, Tempo.STANDARD) > 2 * 10 * 3)
        assertEquals(30 + 15, DurationEstimator.secondsPerWorkingSet(plank, 20..40, Tempo.STANDARD))
        val vol = VolumeCalculator.weeklySets(listOf(ExerciseCatalog["barbell_bench_press"] to 3))
        assertEquals(3.0, vol.getValue(Muscle.CHEST), 0.0)
        assertEquals(1.5, vol.getValue(Muscle.TRICEPS), 0.0)
        assertEquals(1000.0, VolumeCalculator.tonnage(listOf(100.0 to 5, 50.0 to 10)), 0.0)
    }

    @Test
    fun warmupsRampBelowWorkingWeight() {
        val squat = ExerciseCatalog["barbell_back_squat"]
        val w = Warmups.sets(squat, SlotRole.MAIN, 100.0)
        assertEquals(listOf(40.0, 60.0, 80.0), w.map { it.weightKg })
        assertTrue(Warmups.sets(ExerciseCatalog["db_lateral_raise"], SlotRole.ACCESSORY, 8.0).isEmpty())
        assertTrue(Warmups.sets(squat, SlotRole.MAIN, 20.0).isEmpty()) // empty bar: nothing lighter to warm up with
    }
}

class NutritionTest {
    @Test
    fun mifflinStJeorMatchesReference() {
        assertEquals(1780.0, NutritionCalculator.bmr(Sex.MALE, 80.0, 180.0, 30), 1e-9)
        assertEquals(1320.25, NutritionCalculator.bmr(Sex.FEMALE, 60.0, 165.0, 30), 1e-9)
    }

    @Test
    fun targetsAreModerateAndMacrosAddUp() {
        val gain = NutritionCalculator.targets(Sex.MALE, 70.0, 175.0, 25, ActivityLevel.MODERATE, WeightGoal.LEAN_GAIN)
        val maint = NutritionCalculator.targets(Sex.MALE, 70.0, 175.0, 25, ActivityLevel.MODERATE, WeightGoal.MAINTAIN)
        val cut = NutritionCalculator.targets(Sex.MALE, 70.0, 175.0, 25, ActivityLevel.MODERATE, WeightGoal.FAT_LOSS)
        assertTrue(gain.calories - maint.calories in 1..300)
        assertTrue(maint.calories - cut.calories in 1..500)
        assertEquals(112, gain.proteinG)  // 1.6 g/kg
        assertEquals(140, cut.proteinG)   // 2.0 g/kg
        val kcalFromMacros = gain.proteinG * 4 + gain.carbsG * 4 + gain.fatG * 9
        assertTrue(kotlin.math.abs(kcalFromMacros - gain.calories) <= 15)
        assertTrue(gain.fatG >= 42)        // ≥ 0.6 g/kg
        assertEquals(70 * 35 + 500, gain.waterMl)
        assertTrue(gain.warnings.first().contains("estimates"))
    }

    @Test
    fun neverBelowSafeFloorAndWarnsWhenNeeded() {
        val t = NutritionCalculator.targets(Sex.FEMALE, 45.0, 160.0, 40, ActivityLevel.LIGHT, WeightGoal.FAT_LOSS, hasMedicalConditions = true)
        assertTrue(t.calories >= (t.bmr * 1.1).toInt())
        assertTrue(t.warnings.any { it.contains("doctor") })
        assertTrue(t.warnings.any { it.contains("BMI") })
        val teen = NutritionCalculator.targets(Sex.MALE, 60.0, 170.0, 16, ActivityLevel.MODERATE, WeightGoal.LEAN_GAIN)
        assertTrue(teen.warnings.any { it.contains("under 18") })
    }

    @Test
    fun foodDatabaseCoversIndianStaplesAndDiets() {
        val names = FoodDatabase.all.map { it.id }
        listOf("rice_white_cooked", "roti", "dal_cooked", "paneer", "milk_toned", "curd", "soya_chunks_dry", "chickpeas_boiled", "lentils_boiled", "banana", "mixed_veg_sabzi")
            .forEach { assertTrue("missing $it", it in names) }
        assertEquals(FoodDatabase.all.size, names.toSet().size)
        assertTrue(FoodDatabase.search("", DietPreference.VEGAN).all { it.tag == FoodTag.VEGAN })
        assertTrue(FoodDatabase.search("", DietPreference.VEGETARIAN).none { it.tag == FoodTag.EGG || it.tag == FoodTag.NON_VEG })
        assertTrue(FoodDatabase.search("", DietPreference.EGGETARIAN).any { it.tag == FoodTag.EGG })
        assertEquals("paneer", FoodDatabase.search("pan").first().id)
        // Energy roughly consistent with macros (Atwater) for every food.
        FoodDatabase.all.forEach { f ->
            val atwater = f.protein * 4 + f.carbs * 4 + f.fat * 9
            assertTrue("${f.id}: ${f.kcal} vs $atwater", kotlin.math.abs(atwater - f.kcal) <= f.kcal * 0.15 + 12)
        }
        val roti = FoodDatabase.find("roti")!!
        val m = NutritionCalculator.macrosFor(roti, roti.servings.first().grams * 2)
        assertEquals(224.0, m.calories, 0.01)
    }
}

class LevelAndRecoveryTest {
    private fun data(level: TrainingLevel = TrainingLevel.BEGINNER, weeks: Int = 12, adherence: Double = 0.9, sets: Double = 0.95,
                     controlled: Double = 0.95, readiness: Double? = 72.0, strength: Double = 8.0) =
        ReassessmentData(level, weeks, adherence, sets, controlled, readiness, strength, Sex.MALE, 75.0)

    @Test
    fun onboardingRecommendations() {
        assertEquals(TrainingLevel.BEGINNER, LevelAssessment.recommendInitial(OnboardingAnswers(0, 1, 1, Sex.MALE, 70.0)).level)
        assertEquals(TrainingLevel.BEGINNER, LevelAssessment.recommendInitial(OnboardingAnswers(48, 5, 2, Sex.MALE, 70.0)).level)
        assertEquals(TrainingLevel.INTERMEDIATE, LevelAssessment.recommendInitial(OnboardingAnswers(18, 4, 4, Sex.MALE, 70.0)).level)
        val strong = mapOf(BaselineLift.SQUAT to BaselineSet(140.0, 3), BaselineLift.BENCH to BaselineSet(100.0, 3), BaselineLift.DEADLIFT to BaselineSet(170.0, 3))
        assertEquals(TrainingLevel.ADVANCED, LevelAssessment.recommendInitial(OnboardingAnswers(60, 5, 5, Sex.MALE, 75.0, strong)).level)
        val weak = mapOf(BaselineLift.SQUAT to BaselineSet(40.0, 5))
        assertEquals(TrainingLevel.BEGINNER, LevelAssessment.recommendInitial(OnboardingAnswers(18, 4, 4, Sex.MALE, 75.0, weak)).level)
    }

    @Test
    fun timeAloneNeverPromotes() {
        val r = LevelAssessment.reassess(data(weeks = 200, adherence = 0.6, controlled = 0.5, readiness = null, strength = 0.0))
        assertEquals(TrainingLevel.BEGINNER, r.level)
        assertTrue(r.criteria.count { !it.met } >= 3)
    }

    @Test
    fun allCriteriaPromoteAndStrugglingDemotes() {
        assertEquals(TrainingLevel.INTERMEDIATE, LevelAssessment.reassess(data()).level)
        assertEquals(TrainingLevel.BEGINNER, LevelAssessment.reassess(data(weeks = 6)).level)
        assertEquals(TrainingLevel.BEGINNER, LevelAssessment.reassess(data(TrainingLevel.INTERMEDIATE, adherence = 0.4)).level)
        assertEquals(TrainingLevel.ADVANCED, LevelAssessment.reassess(data(TrainingLevel.ADVANCED, weeks = 500)).level)
    }

    @Test
    fun readinessScoring() {
        val great = Readiness.evaluate(RecoveryCheckIn(8.0, 5, 1, 5, 5))
        assertEquals(100, great.score); assertEquals(ReadinessLevel.GOOD, great.level)
        val poor = Readiness.evaluate(RecoveryCheckIn(4.5, 1, 5, 1, 1, sharpPainOrInjury = true))
        assertEquals(ReadinessLevel.LOW, poor.level)
        assertTrue(poor.advice.first().contains("cannot diagnose"))
        assertEquals(ReadinessLevel.MODERATE, Readiness.level(60))
    }

    @Test
    fun deloadAdvisor() {
        assertTrue(DeloadAdvisor.advise(listOf(45, 50, 48, 52), 3, 4, 4).suggest)
        assertFalse(DeloadAdvisor.advise(listOf(75, 80, 72, 78), 0, 2, 4).suggest)
    }
}

class AnalyticsTest {
    private val today = LocalDate.of(2026, 12, 3) // Thursday

    @Test
    fun weeklyCompletionAndStreak() {
        val sessions = buildList {
            for (w in 0..3) for (d in 0..4) add(SessionSummary(LocalDate.of(2026, 11, 2).plusWeeks(w.toLong()).plusDays(d.toLong()), true, 1000.0, 15))
            add(SessionSummary(LocalDate.of(2026, 11, 30), true, 1000.0, 15))
            add(SessionSummary(LocalDate.of(2026, 12, 1), false, 0.0, 0))
        }
        val weeks = Analytics.weeklyCompletion(sessions, today, 5)
        assertEquals(listOf(5, 5, 5, 5, 1), weeks.map { it.completed })
        assertEquals(4, Analytics.consistencyStreakWeeks(sessions, today))
    }

    @Test
    fun seriesNeverInventsData() {
        val pts = Analytics.e1rmSeries(listOf(
            Triple(LocalDate.of(2026, 11, 1), 100.0, 5), Triple(LocalDate.of(2026, 11, 1), 90.0, 8),
            Triple(LocalDate.of(2026, 11, 20), 105.0, 5), Triple(LocalDate.of(2026, 11, 25), 60.0, 30)
        ))
        assertEquals(2, pts.size)
        assertEquals(5.0, Analytics.percentChange(pts)!!, 0.01)
        assertEquals(1, Analytics.filter(pts, TimeRange.MONTH, today).size)
        assertFalse(Analytics.hasEnoughData(Analytics.filter(pts, TimeRange.WEEK, today)))
        assertNull(Analytics.percentChange(listOf(Point(today, 1.0))))
        val bw = Analytics.weeklyAverage(listOf(Point(LocalDate.of(2026, 11, 30), 70.0), Point(LocalDate.of(2026, 12, 2), 71.0)))
        assertEquals(70.5, bw.single().value, 1e-9)
    }
}
