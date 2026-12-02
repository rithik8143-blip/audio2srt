package com.rithik.ironpath.domain

import com.rithik.ironpath.domain.catalog.ExerciseCatalog
import com.rithik.ironpath.domain.model.BodyRegion
import com.rithik.ironpath.domain.model.Muscle
import com.rithik.ironpath.domain.model.MovementPattern
import com.rithik.ironpath.domain.model.TrainingLevel
import com.rithik.ironpath.domain.program.ProgramTemplates
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExerciseCatalogTest {

    private val all = ExerciseCatalog.all

    @Test
    fun libraryHasAtLeast150Exercises() {
        assertTrue("only ${all.size} exercises", all.size >= 150)
    }

    @Test
    fun idsAreUniqueAndSnakeCase() {
        assertEquals(all.size, all.map { it.id }.toSet().size)
        all.forEach { assertTrue("bad id ${it.id}", it.id.matches(Regex("[a-z0-9_]+"))) }
    }

    @Test
    fun namesAreUnique() {
        assertEquals(all.size, all.map { it.name.lowercase() }.toSet().size)
    }

    @Test
    fun everyExerciseIsFullyDocumented() {
        for (e in all) {
            val where = e.id
            assertTrue("$where name", e.name.isNotBlank())
            assertTrue("$where equipment", e.equipment.isNotEmpty())
            assertTrue("$where start", e.startingPosition.length >= 20)
            assertTrue("$where steps", e.execution.size >= 2)
            assertTrue("$where breathing", e.breathing.isNotBlank())
            assertTrue("$where rom", e.rangeOfMotion.isNotBlank())
            assertTrue("$where posture", e.correctPosture.isNotEmpty())
            assertTrue("$where mistakes", e.commonMistakes.isNotEmpty())
            assertTrue("$where safety", e.safety.isNotEmpty())
            assertTrue("$where sets", e.recommendedSets.first in 1..6 && e.recommendedSets.last >= e.recommendedSets.first)
            assertTrue("$where reps", e.recommendedReps.first >= 1 && e.recommendedReps.last >= e.recommendedReps.first)
            assertTrue("$where rest", e.restSeconds in 30..300)
            assertTrue("$where alternatives", e.alternatives.isNotEmpty())
            assertTrue("$where fault caption", !e.illustration.faultAvailable || e.illustration.faultCaption.isNotBlank())
            assertTrue("$where primary repeated in secondary", e.primaryMuscle !in e.secondaryMuscles)
        }
    }

    @Test
    fun variationAndAlternativeIdsResolve() {
        for (e in all) {
            for (ref in e.alternatives + e.easierVariations + e.harderVariations) {
                val looksLikeId = ref.matches(Regex("[a-z0-9_]+"))
                if (looksLikeId) assertTrue("${e.id} references unknown $ref", ExerciseCatalog.find(ref) != null)
                assertTrue("${e.id} references itself", ref != e.id)
            }
        }
    }

    @Test
    fun everyMuscleGroupIsCovered() {
        for (m in Muscle.entries) {
            val primary = all.count { it.primaryMuscle == m }
            val any = all.count { m in it.allMuscles }
            assertTrue("$m has only $any exercises", any >= 3)
            if (m.region != BodyRegion.CORE || m == Muscle.ABS) assertTrue("$m has no primary exercise", primary >= 1 || m == Muscle.ABDUCTORS || m == Muscle.ADDUCTORS)
        }
        // Major groups need a real choice of primary exercises.
        listOf(Muscle.CHEST, Muscle.LATS, Muscle.QUADS, Muscle.HAMSTRINGS, Muscle.GLUTES, Muscle.SIDE_DELTS, Muscle.BICEPS, Muscle.TRICEPS, Muscle.ABS, Muscle.CALVES)
            .forEach { m -> assertTrue("$m primary count", all.count { it.primaryMuscle == m } >= 4) }
    }

    @Test
    fun beginnerFundamentalPatternsAreTaught() {
        val needed = listOf(
            MovementPattern.SQUAT, MovementPattern.HINGE, MovementPattern.HORIZONTAL_PUSH, MovementPattern.VERTICAL_PUSH,
            MovementPattern.HORIZONTAL_PULL, MovementPattern.VERTICAL_PULL, MovementPattern.CORE_ANTI_EXTENSION
        )
        val beginnerPatterns = ProgramTemplates.beginner.blocks.flatMap { b -> b.days.flatMap { d -> d.prescriptions } }
            .map { ExerciseCatalog[it.exerciseId].pattern }.toSet()
        // Core stabilisation is covered by anti-extension or anti-lateral work.
        needed.filter { it != MovementPattern.CORE_ANTI_EXTENSION }.forEach { assertTrue("beginner program lacks $it", it in beginnerPatterns) }
        assertTrue(MovementPattern.CORE_ANTI_EXTENSION in beginnerPatterns || MovementPattern.CORE_ANTI_LATERAL in beginnerPatterns)
    }

    @Test
    fun templatesOnlyUseKnownExercisesWithinLevelDifficulty() {
        for (t in ProgramTemplates.all) {
            for (b in t.blocks) for (d in b.days) for (p in d.prescriptions) {
                val e = ExerciseCatalog.find(p.exerciseId)
                assertTrue("${t.name} uses unknown ${p.exerciseId}", e != null)
                assertTrue("${t.name}: ${e!!.id} too hard", e.difficulty.rank <= t.level.difficultyCap.rank)
            }
        }
        // Beginner program uses only beginner exercises.
        ProgramTemplates.beginner.blocks.flatMap { it.days }.flatMap { it.prescriptions }
            .forEach { assertEquals(it.exerciseId, 1, ExerciseCatalog[it.exerciseId].difficulty.rank) }
        assertEquals(TrainingLevel.BEGINNER, ProgramTemplates.beginner.level)
    }
}
