package com.rithik.ironpath.domain

import com.rithik.ironpath.domain.catalog.ExerciseCatalog
import com.rithik.ironpath.domain.model.BaselineLift
import com.rithik.ironpath.domain.model.BaselineSet
import com.rithik.ironpath.domain.program.Phase
import com.rithik.ironpath.domain.program.WeekPlan
import com.rithik.ironpath.domain.progression.*
import com.rithik.ironpath.domain.recovery.ReadinessLevel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressionEngineTest {
    private val dbBench = ExerciseCatalog["db_bench_press"]
    private val build = WeekPlan(Phase.BUILD, 2)

    private fun perf(vararg reps: Int, w: Double = 5.0, rir: Int? = 2, day: Long = 100, pain: Boolean = false, controlled: Boolean = true) =
        ExercisePerformance(day, 8..12, 3, 2, reps.map { LoggedSet(w, it, rir) }, controlled = controlled, painReported = pain)

    private fun rec(history: List<ExercisePerformance>, week: WeekPlan = build, readiness: ReadinessLevel? = null) =
        ProgressionEngine.recommend(ProgressionEngine.Input(dbBench, 8..12, 3, 2, week, history, readiness))

    @Test
    fun specExampleThreeByTenMaintainsWeightAndAddsReps() {
        val r = rec(listOf(perf(10, 10, 10)))
        assertEquals(ProgressionAction.INCREASE_REPS, r.action)
        assertEquals(5.0, r.weightKg!!, 0.0)
        assertTrue(r.explanation.contains("add a rep"))
    }

    @Test
    fun topOfRangeWithTwoInReserveIncreasesLoad() {
        val r = rec(listOf(perf(12, 12, 12)))
        assertEquals(ProgressionAction.INCREASE_LOAD, r.action)
        assertEquals(7.0, r.weightKg!!, 0.0) // dumbbells go up 2 kg per hand
        assertTrue(r.explanation.contains("approximately 2 reps in reserve"))
    }

    @Test
    fun topOfRangeButAtFailureMaintainsUntilRepeated() {
        val once = rec(listOf(perf(12, 12, 12, rir = 0)))
        assertEquals(ProgressionAction.MAINTAIN, once.action)
        val twice = rec(listOf(perf(12, 12, 12, rir = 0), perf(12, 12, 12, rir = 0, day = 96)))
        assertEquals(ProgressionAction.INCREASE_LOAD, twice.action)
    }

    @Test
    fun uncontrolledRepsDoNotProgress() {
        assertEquals(ProgressionAction.MAINTAIN, rec(listOf(perf(12, 12, 12, controlled = false))).action)
    }

    @Test
    fun missingTheRangeTwiceReducesLoad() {
        assertEquals(ProgressionAction.MAINTAIN, rec(listOf(perf(7, 6, 6))).action)
        val r = rec(listOf(perf(7, 6, 6, w = 10.0), perf(7, 7, 6, w = 10.0, day = 96)))
        assertEquals(ProgressionAction.REDUCE_LOAD, r.action)
        assertTrue(r.weightKg!! < 10.0)
    }

    @Test
    fun painOverridesEverything() {
        val r = rec(listOf(perf(12, 12, 12, pain = true, w = 10.0)))
        assertEquals(ProgressionAction.PAIN_STOP, r.action)
        assertTrue(r.weightKg!! < 10.0)
        assertTrue(r.explanation.contains("qualified professional"))
    }

    @Test
    fun deloadWeekReducesLoad() {
        val r = rec(listOf(perf(12, 12, 12, w = 20.0)), WeekPlan(Phase.DELOAD, 4, true, 0.5, 0.9))
        assertEquals(ProgressionAction.DELOAD, r.action)
        assertEquals(18.0, r.weightKg!!, 0.0)
    }

    @Test
    fun newWeekAloneNeverIncreasesLoad() {
        val history = listOf(perf(10, 9, 9, w = 20.0))
        val a = rec(history, WeekPlan(Phase.BUILD, 2))
        val b = rec(history, WeekPlan(Phase.INTENSIFICATION, 1))
        assertEquals(20.0, a.weightKg!!, 0.0)
        assertEquals(20.0, b.weightKg!!, 0.0)
    }

    @Test
    fun lowReadinessHoldsLoad() {
        val r = rec(listOf(perf(12, 12, 12, w = 20.0)), readiness = ReadinessLevel.LOW)
        assertEquals(ProgressionAction.MAINTAIN, r.action)
        assertEquals(20.0, r.weightKg!!, 0.0)
    }

    @Test
    fun incompleteSetsAreNotProgress() {
        val p = ExercisePerformance(1, 8..12, 3, 2, listOf(LoggedSet(5.0, 12, 2), LoggedSet(5.0, 12, 2), LoggedSet(5.0, 0, null, completed = false)))
        assertEquals(ProgressionAction.MAINTAIN, rec(listOf(p)).action)
    }

    @Test
    fun bodyweightExercisesProgressByVariation() {
        val pushUp = ExerciseCatalog["push_up"]
        val p = ExercisePerformance(1, 8..15, 3, 2, List(3) { LoggedSet(0.0, 15, 3) })
        val r = ProgressionEngine.recommend(ProgressionEngine.Input(pushUp, 8..15, 3, 2, build, listOf(p)))
        assertEquals(ProgressionAction.PROGRESS_VARIATION, r.action)
    }

    @Test
    fun startingWeightsAreConservativeAndLoadable() {
        val pBeg = profile()
        val est = StartingWeightEstimator.estimate(dbBench, pBeg, 8..12, 2)
        assertNotNull(est.weightKg)
        assertTrue("${est.weightKg}", est.weightKg!! in 2.0..20.0)
        assertEquals(0.0, est.weightKg!! % 2.0, 1e-9)
        val squat = ExerciseCatalog["barbell_back_squat"]
        val withBaseline = pBeg.copy(baseline = mapOf(BaselineLift.SQUAT to BaselineSet(100.0, 5)))
        val e2 = StartingWeightEstimator.estimate(squat, withBaseline, 6..10, 2)
        // 100x5 ≈ 117 e1RM; 6 reps + 3 RIR ≈ 91 → rounded down to 2.5 kg steps.
        assertTrue("${e2.weightKg}", e2.weightKg!! in 80.0..95.0)
        assertEquals(0.0, e2.weightKg!! % 2.5, 1e-9)
        assertTrue(e2.basis.contains("baseline"))
        assertTrue(Loads.roundDown(squat, 5.0) >= 20.0) // never below an empty barbell
    }

    @Test
    fun oneRepMaxAndPersonalRecords() {
        assertEquals(100.0, OneRepMax.epley(100.0, 1)!!, 1e-9)
        assertEquals(116.67, OneRepMax.epley(100.0, 5)!!, 0.01)
        assertEquals(null, OneRepMax.epley(50.0, 20))
        val prs = PersonalRecords.detect(
            listOf(LoggedSet(60.0, 8), LoggedSet(65.0, 5), LoggedSet(40.0, 10, isWarmup = true)),
            mapOf(PrType.HEAVIEST_WEIGHT to 62.5, PrType.BEST_E1RM to 80.0, PrType.BEST_SET_VOLUME to 450.0)
        )
        assertEquals(setOf(PrType.HEAVIEST_WEIGHT, PrType.BEST_SET_VOLUME), prs.map { it.type }.toSet())
        assertTrue(PersonalRecords.detect(listOf(LoggedSet(0.0, 0, completed = false)), emptyMap()).isEmpty())
        val bw = PersonalRecords.detect(listOf(LoggedSet(0.0, 15), LoggedSet(0.0, 12)), mapOf(PrType.MOST_REPS to 14.0))
        assertEquals(PrType.MOST_REPS, bw.single().type)
    }
}
