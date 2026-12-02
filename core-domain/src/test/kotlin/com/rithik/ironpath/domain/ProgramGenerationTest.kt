package com.rithik.ironpath.domain

import com.rithik.ironpath.domain.catalog.ExerciseCatalog
import com.rithik.ironpath.domain.model.*
import com.rithik.ironpath.domain.program.*
import com.rithik.ironpath.domain.recovery.ReadinessLevel
import com.rithik.ironpath.domain.substitution.SubstitutionEngine
import com.rithik.ironpath.domain.workout.VolumeCalculator
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

fun profile(
    level: TrainingLevel = TrainingLevel.BEGINNER,
    objective: Objective = Objective.HYPERTROPHY,
    equipment: Set<Equipment> = Equipment.FULL_GYM,
    limitations: Set<Joint> = emptySet(),
    minutes: Int = 60,
    sex: Sex = Sex.MALE,
    weight: Double = 72.0
) = UserProfile(
    age = 28, sex = sex, heightCm = 175.0, weightKg = weight, objective = objective, level = level,
    experienceMonths = 12, equipment = equipment, limitations = limitations, sessionMinutes = minutes
)

class ProgramGenerationTest {

    private val dumbbellHome = setOf(Equipment.DUMBBELL, Equipment.BENCH, Equipment.BODYWEIGHT, Equipment.PULL_UP_BAR, Equipment.BAND)

    @Test
    fun eachLevelIsAnIndependentFiveDayProgram() {
        val names = mutableSetOf<String>()
        for (level in TrainingLevel.entries) {
            val g = ProgramGenerator.generate(profile(level))
            assertEquals(level, g.level)
            names += g.template.name
            for (b in g.blocks) {
                assertEquals("five training days", 5, b.days.size)
                assertEquals(listOf("Upper Body", "Lower Body", "Push", "Pull", "Legs & Core"), b.days.map { it.name })
                assertTrue("deload planned", b.weeks.any { it.isDeload } || g.blocks.any { o -> o.weeks.any { it.isDeload } })
            }
        }
        assertEquals("three distinct programs", 3, names.size)
    }

    @Test
    fun everySessionFitsSixtyMinutesForEveryLevelAndObjective() {
        for (level in TrainingLevel.entries) for (obj in Objective.entries) {
            val g = ProgramGenerator.generate(profile(level, obj))
            for (b in g.blocks) for (d in b.days) {
                assertTrue("$level $obj ${d.name}: ${d.duration.totalMinutes} min", d.duration.totalMinutes <= 62)
                assertTrue("$level ${d.name} has ${d.exercises.size} exercises", d.exercises.size in 4..7)
                assertEquals("no duplicate exercise in ${d.name}", d.exercises.size, d.exercises.map { it.exerciseId }.toSet().size)
                assertTrue("main lift kept", d.exercises.any { it.prescription.role == SlotRole.MAIN })
            }
        }
    }

    @Test
    fun shorterSessionTrimsAccessoriesButNeverMainLifts() {
        val full = ProgramGenerator.generate(profile(TrainingLevel.INTERMEDIATE))
        val short = ProgramGenerator.generate(profile(TrainingLevel.INTERMEDIATE, minutes = 45))
        for ((a, b) in full.blocks.first().days.zip(short.blocks.first().days)) {
            val mainA = a.exercises.filter { it.prescription.role == SlotRole.MAIN }
            val mainB = b.exercises.filter { it.prescription.role == SlotRole.MAIN }
            assertEquals(mainA, mainB)
            assertTrue(b.exercises.sumOf { it.prescription.sets } <= a.exercises.sumOf { it.prescription.sets })
        }
        assertTrue(short.adjustments.isNotEmpty())
    }

    @Test
    fun weeklyVolumeIsBalancedForMajorMuscles() {
        for (level in TrainingLevel.entries) {
            val g = ProgramGenerator.generate(profile(level))
            for (b in g.blocks) {
                val vol = VolumeCalculator.weeklySets(b.days.flatMap { d -> d.exercises.map { ExerciseCatalog[it.exerciseId] to it.prescription.sets } })
                for (m in listOf(Muscle.CHEST, Muscle.LATS, Muscle.UPPER_BACK, Muscle.QUADS, Muscle.GLUTES, Muscle.HAMSTRINGS, Muscle.TRICEPS, Muscle.BICEPS)) {
                    val v = vol.getValue(m)
                    assertTrue("$level ${b.name} $m = $v sets", v in 6.0..22.0)
                }
                assertTrue("$level side delts", vol.getValue(Muscle.SIDE_DELTS) >= 4.0)
                assertTrue("$level calves", vol.getValue(Muscle.CALVES) >= 3.0)
            }
        }
    }

    @Test
    fun heavyHingesAreSeparatedAndPullDayIsLowerBackFriendly() {
        for (t in ProgramTemplates.all) for (b in t.blocks) {
            val pull = b.days.first { it.name == "Pull" }
            val heavyLowBack = pull.prescriptions.map { ExerciseCatalog[it.exerciseId] }
                .filter { it.pattern == MovementPattern.HINGE || it.id in setOf("barbell_row", "pendlay_row", "t_bar_row") }
            assertTrue("${t.name} pull day loads the lower back: $heavyLowBack", heavyLowBack.isEmpty())
            // Hinges are allowed on Tuesday (Lower) and Friday (Legs & Core) only.
            b.days.filter { it.name !in setOf("Lower Body", "Legs & Core") }.forEach { d ->
                assertFalse(d.prescriptions.any { ExerciseCatalog[it.exerciseId].pattern == MovementPattern.HINGE })
            }
        }
    }

    @Test
    fun strengthObjectiveUsesLowerRepsOnMainLifts() {
        val h = ProgramGenerator.generate(profile(TrainingLevel.INTERMEDIATE, Objective.HYPERTROPHY))
        val s = ProgramGenerator.generate(profile(TrainingLevel.INTERMEDIATE, Objective.STRENGTH))
        val hMain = h.blocks[0].days[1].exercises.first { it.prescription.role == SlotRole.MAIN }
        val sMain = s.blocks[0].days[1].exercises.first { it.prescription.role == SlotRole.MAIN }
        assertEquals(hMain.exerciseId, sMain.exerciseId)
        assertTrue(sMain.prescription.reps.last < hMain.prescription.reps.last)
        // Advanced strength-focused users start with the strength block.
        assertEquals(Objective.STRENGTH, ProgramGenerator.generate(profile(TrainingLevel.ADVANCED, Objective.STRENGTH)).blocks.first().emphasis)
    }

    @Test
    fun missingEquipmentIsSubstitutedWithSamePattern() {
        val g = ProgramGenerator.generate(profile(equipment = dumbbellHome))
        for (b in g.blocks) for (d in b.days) for (pe in d.exercises) {
            val e = ExerciseCatalog[pe.exerciseId]
            if (pe.originalExerciseId != null) {
                val orig = ExerciseCatalog[pe.originalExerciseId!!]
                assertTrue("${orig.id} -> ${e.id} not available", SubstitutionEngine.isAvailable(e, dumbbellHome))
                assertTrue("${orig.id} -> ${e.id} pattern drift", e.pattern == orig.pattern || e.primaryMuscle == orig.primaryMuscle)
            } else if (!SubstitutionEngine.isAvailable(e, dumbbellHome)) {
                assertTrue("kept unavailable ${e.id} without a note", pe.note != null)
            }
        }
        val legsDay = g.blocks[0].days.first { it.name == "Legs & Core" }
        assertTrue("trap bar deadlift should become a loaded hinge", legsDay.exercises.any { ExerciseCatalog[it.exerciseId].pattern == MovementPattern.HINGE })
    }

    @Test
    fun kneeLimitationReducesKneeStress() {
        val normal = ProgramGenerator.generate(profile(TrainingLevel.INTERMEDIATE))
        val knee = ProgramGenerator.generate(profile(TrainingLevel.INTERMEDIATE, limitations = setOf(Joint.KNEE)))
        fun kneeLoad(g: GeneratedProgram) = g.blocks.sumOf { b -> b.days.sumOf { d -> d.exercises.count { Joint.KNEE in ExerciseCatalog[it.exerciseId].stresses } } }
        assertTrue(kneeLoad(knee) <= kneeLoad(normal))
        assertTrue(knee.adjustments.isNotEmpty())
    }

    @Test
    fun sessionPlannerAppliesWeekRirDeloadAndReadiness() {
        val g = ProgramGenerator.generate(profile(TrainingLevel.INTERMEDIATE))
        val wk0 = SessionPlanner.plan(g, 0, 0)
        val wk3 = SessionPlanner.plan(g, 3, 0)
        val deload = SessionPlanner.plan(g, 4, 0)
        assertTrue(wk0.exercises.first().targetRir > wk3.exercises.first().targetRir)
        assertTrue(deload.week.plan.isDeload)
        assertTrue(deload.exercises.sumOf { it.sets } < wk0.exercises.sumOf { it.sets })
        // Cycles repeat.
        assertEquals(wk0.week.plan, SessionPlanner.plan(g, 5, 0).week.plan)
        val low = SessionPlanner.plan(g, 1, 0, ReadinessLevel.LOW)
        val normal = SessionPlanner.plan(g, 1, 0)
        assertTrue(low.exercises.sumOf { it.sets } < normal.exercises.sumOf { it.sets })
        assertTrue(low.exercises.zip(normal.exercises).all { (l, n) -> l.targetRir >= n.targetRir })
        // Advanced: compounds never prescribed below 1 RIR.
        val adv = ProgramGenerator.generate(profile(TrainingLevel.ADVANCED))
        for (w in 0 until adv.cycleLengthWeeks) for (slot in 0..4) {
            SessionPlanner.plan(adv, w, slot).exercises.forEach { ex ->
                if (ExerciseCatalog[ex.exerciseId].kind == ExerciseKind.COMPOUND) assertTrue(ex.targetRir >= 1)
            }
        }
    }
}
