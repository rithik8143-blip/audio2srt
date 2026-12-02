package com.rithik.ironpath.domain.program

import com.rithik.ironpath.domain.catalog.ExerciseCatalog
import com.rithik.ironpath.domain.model.*
import com.rithik.ironpath.domain.substitution.SubstitutionEngine
import com.rithik.ironpath.domain.workout.DurationEstimator
import com.rithik.ironpath.domain.workout.ExerciseTimeInput
import com.rithik.ironpath.domain.workout.SessionDuration

data class PlannedExercise(
    val exerciseId: String,
    val prescription: Prescription,
    /** Exercise from the template, if a substitution was made. */
    val originalExerciseId: String? = null,
    val note: String? = null
)

data class PlannedDay(
    val slot: Int,
    val name: String,
    val focus: String,
    val exercises: List<PlannedExercise>,
    val duration: SessionDuration
)

data class PlannedBlock(val name: String, val emphasis: Objective, val days: List<PlannedDay>, val weeks: List<WeekPlan>)

data class GeneratedProgram(
    val template: ProgramTemplate,
    val objective: Objective,
    val blocks: List<PlannedBlock>,
    val adjustments: List<String>
) {
    val level: TrainingLevel get() = template.level
    val cycleLengthWeeks: Int get() = blocks.sumOf { it.weeks.size }
}

/**
 * Turns a level template into a personal 5-day program: applies objective-specific rep ranges, swaps exercises the
 * user cannot do (equipment, exclusions, limitations) using the substitution engine, and trims accessory volume so
 * every session fits the user's session length.
 */
object ProgramGenerator {

    fun generate(profile: UserProfile, template: ProgramTemplate = ProgramTemplates.forLevel(profile.level, profile.objective)): GeneratedProgram {
        val adjustments = mutableListOf<String>()
        val blocks = template.blocks.map { block ->
            PlannedBlock(
                name = block.name,
                emphasis = block.emphasis,
                days = block.days.map { day -> planDay(day, profile, adjustments) },
                weeks = block.weeks
            )
        }
        return GeneratedProgram(template, profile.objective, blocks, adjustments.distinct())
    }

    private fun planDay(day: DayTemplate, profile: UserProfile, adjustments: MutableList<String>): PlannedDay {
        val used = mutableSetOf<String>()
        var exercises = day.prescriptions.map { p ->
            val planned = resolveExercise(p.copy(reps = p.repsFor(profile.objective)), profile, used, day.name, adjustments)
            used += planned.exerciseId
            planned
        }
        exercises = fitToTime(exercises, profile.sessionMinutes, day.name, adjustments)
        return PlannedDay(day.slot, day.name, day.focus, exercises, durationOf(exercises))
    }

    private fun resolveExercise(
        p: Prescription,
        profile: UserProfile,
        usedToday: Set<String>,
        dayName: String,
        adjustments: MutableList<String>
    ): PlannedExercise {
        val original = ExerciseCatalog[p.exerciseId]
        val blocked = profile.excludedExerciseIds + profile.unavailableExerciseIds
        val equipmentOk = SubstitutionEngine.isAvailable(original, profile.equipment)
        val excluded = original.id in blocked
        val limitationHit = original.stresses.intersect(profile.limitations)
        val needsSwap = !equipmentOk || excluded || limitationHit.isNotEmpty()
        if (!needsSwap) return PlannedExercise(original.id, p)

        val option = SubstitutionEngine.options(
            original, profile.equipment, profile.level, profile.limitations, blocked + usedToday
        ).firstOrNull { opt -> !equipmentOk || excluded || opt.exercise.stresses.intersect(profile.limitations).size < limitationHit.size }

        if (option == null) {
            return if (!equipmentOk || excluded) {
                // Keep the slot honest: no valid substitute exists for this equipment set.
                adjustments += "$dayName: no suitable substitute for ${original.name} with your equipment – kept in the plan, swap it during the workout if needed."
                PlannedExercise(original.id, p, note = "No equivalent available with your listed equipment.")
            } else {
                adjustments += "$dayName: ${original.name} loads your ${limitationHit.joinToString { it.label.lowercase() }}; no lower-stress equivalent exists, so use a pain-free range and lighter load."
                PlannedExercise(original.id, p, note = "Caution: listed limitation (${limitationHit.joinToString { it.label }}). Train pain-free only.")
            }
        }
        val why = when {
            !equipmentOk -> "equipment not available"
            excluded -> "you marked it unavailable or excluded"
            else -> "limitation: ${limitationHit.joinToString { it.label.lowercase() }}"
        }
        val sub = option.exercise
        // Keep the slot's prescription but respect timed vs repetition based measurement.
        val subPrescription = if (sub.timed != original.timed) p.copy(exerciseId = sub.id, reps = sub.recommendedReps) else p.copy(exerciseId = sub.id)
        adjustments += "$dayName: ${original.name} → ${sub.name} ($why)."
        return PlannedExercise(sub.id, subPrescription, originalExerciseId = original.id, note = "Replaces ${original.name}: $why. ${option.reason}.")
    }

    fun durationOf(exercises: List<PlannedExercise>): SessionDuration = DurationEstimator.estimate(
        exercises.map {
            ExerciseTimeInput(ExerciseCatalog[it.exerciseId], it.prescription.sets, it.prescription.reps,
                it.prescription.restSeconds, it.prescription.tempo, it.prescription.role)
        }
    )

    /**
     * Trims volume until the session fits: first accessory sets (never below 2), then the last accessory,
     * then secondary sets (never below 2). Main lifts are never cut – technique is not sacrificed for time.
     */
    fun fitToTime(
        input: List<PlannedExercise>,
        sessionMinutes: Int,
        dayName: String,
        adjustments: MutableList<String>
    ): List<PlannedExercise> {
        var list = input
        val tolerance = 2
        fun over() = durationOf(list).totalMinutes > sessionMinutes + tolerance
        var guard = 0
        while (over() && guard++ < 40) {
            val accIdx = list.indices.lastOrNull { list[it].prescription.role == SlotRole.ACCESSORY && list[it].prescription.sets > 2 }
            if (accIdx != null) {
                list = list.toMutableList().also { it[accIdx] = it[accIdx].copy(prescription = it[accIdx].prescription.copy(sets = it[accIdx].prescription.sets - 1)) }
                continue
            }
            val accessoryCount = list.count { it.prescription.role == SlotRole.ACCESSORY }
            if (accessoryCount > 1 && list.size > 4) {
                val removeIdx = list.indices.last { list[it].prescription.role == SlotRole.ACCESSORY }
                adjustments += "$dayName: removed ${ExerciseCatalog[list[removeIdx].exerciseId].name} to fit $sessionMinutes minutes."
                list = list.filterIndexed { i, _ -> i != removeIdx }
                continue
            }
            val secIdx = list.indices.lastOrNull { list[it].prescription.role == SlotRole.SECONDARY && list[it].prescription.sets > 2 }
            if (secIdx != null) {
                list = list.toMutableList().also { it[secIdx] = it[secIdx].copy(prescription = it[secIdx].prescription.copy(sets = it[secIdx].prescription.sets - 1)) }
                continue
            }
            break
        }
        if (list != input) adjustments += "$dayName: accessory volume trimmed to fit a $sessionMinutes-minute session."
        return list
    }
}
