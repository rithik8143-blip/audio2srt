package com.rithik.ironpath.domain.progression

import com.rithik.ironpath.domain.model.Exercise
import com.rithik.ironpath.domain.model.LoadType
import com.rithik.ironpath.domain.program.WeekPlan
import com.rithik.ironpath.domain.recovery.ReadinessLevel
import kotlin.math.max

data class ExercisePerformance(
    val epochDay: Long,
    val targetReps: IntRange,
    val targetSets: Int,
    val targetRir: Int,
    val sets: List<LoggedSet>,
    /** User confirmed every rep was controlled (self-reported; IRONPATH does not verify posture). */
    val controlled: Boolean = true,
    val painReported: Boolean = false
) {
    val workingSets: List<LoggedSet> get() = sets.filter { !it.isWarmup }
    val completedSets: List<LoggedSet> get() = workingSets.filter { it.completed }
    val topWeight: Double get() = completedSets.maxOfOrNull { it.weightKg } ?: 0.0
}

enum class ProgressionAction(val label: String) {
    START("First session"),
    INCREASE_LOAD("Increase load"),
    INCREASE_REPS("Add reps"),
    MAINTAIN("Maintain"),
    REDUCE_LOAD("Reduce load"),
    DELOAD("Deload"),
    PAIN_STOP("Pain reported"),
    PROGRESS_VARIATION("Progress the variation")
}

data class Recommendation(
    val action: ProgressionAction,
    val weightKg: Double?,
    val reps: IntRange,
    val sets: Int,
    val targetRir: Int,
    val explanation: String
)

/**
 * Hybrid progression: planned week targets (sets, RIR, deloads) combined with performance-based double/load
 * progression and recovery-based adjustments. Loads never rise just because a new week began.
 */
object ProgressionEngine {

    data class Input(
        val exercise: Exercise,
        val reps: IntRange,
        val sets: Int,
        val targetRir: Int,
        val week: WeekPlan,
        /** Most recent first. */
        val history: List<ExercisePerformance>,
        val readiness: ReadinessLevel? = null,
        val startEstimate: StartEstimate? = null,
        /** User's own smallest load jump for this exercise (e.g. 1.25 kg plates); null = equipment default. */
        val incrementOverrideKg: Double? = null
    )

    fun recommend(input: Input): Recommendation {
        val ex = input.exercise
        val last = input.history.firstOrNull()
        val inc = input.incrementOverrideKg?.takeIf { it > 0 } ?: Loads.increment(ex)
        val loaded = ex.loadType.isExternallyLoaded && ex.loadType != LoadType.WEIGHTED_BODYWEIGHT || (ex.loadType == LoadType.WEIGHTED_BODYWEIGHT && (last?.topWeight ?: 0.0) > 0.0)
        val unit = if (ex.timed) "seconds" else "reps"

        if (last == null) {
            val est = input.startEstimate
            return Recommendation(
                ProgressionAction.START, est?.weightKg, input.reps, input.sets, input.targetRir,
                est?.basis ?: "First time: choose a load that leaves about ${input.targetRir} $unit in reserve. Log every set so IRONPATH can calibrate."
            )
        }

        val lastWeight = last.topWeight
        // Pain overrides everything.
        if (last.painReported) {
            val w = if (loaded) Loads.roundDown(ex, lastWeight * 0.8) else lastWeight
            return Recommendation(
                ProgressionAction.PAIN_STOP, w, input.reps, max(1, input.sets - 1), input.targetRir + 1,
                "You reported pain last time. If it is still present, skip this exercise or choose a pain-free alternative and get it assessed by a qualified professional. If it is gone, use the reduced load and stop immediately if pain returns."
            )
        }

        if (input.week.isDeload) {
            val w = if (loaded) Loads.roundDown(ex, lastWeight * input.week.loadFactor) else lastWeight
            return Recommendation(
                ProgressionAction.DELOAD, w, input.reps, input.sets, input.targetRir,
                "Deload week: lighter loads and fewer sets to let fatigue dissipate. Progress resumes next week."
            )
        }

        val evaluation = evaluate(last, input.reps, input.targetRir)
        val previous = input.history.getOrNull(1)
        val previousEval = previous?.let { evaluate(it, it.targetReps, it.targetRir) }

        var rec = when {
            evaluation.allTopReached && evaluation.effortOk && last.controlled -> {
                if (!loaded) {
                    Recommendation(
                        ProgressionAction.PROGRESS_VARIATION, lastWeight.takeIf { it > 0 }, input.reps, input.sets, input.targetRir,
                        "You hit the top of the range on every set with about ${evaluation.avgRirText} in reserve. Add 1–2 $unit per set, or move to a harder variation (see the exercise's Harder variations)."
                    )
                } else {
                    val next = lastWeight + inc
                    Recommendation(
                        ProgressionAction.INCREASE_LOAD, next, input.reps, input.sets, input.targetRir,
                        "You completed all prescribed $unit with approximately ${evaluation.avgRirText} in reserve. Increase to ${fmt(next)} kg and aim for ${input.reps.first}+ $unit per set."
                    )
                }
            }
            evaluation.allTopReached && !evaluation.effortOk -> {
                if (previousEval != null && previousEval.allTopReached && loaded) {
                    val next = lastWeight + inc
                    Recommendation(
                        ProgressionAction.INCREASE_LOAD, next, input.reps, input.sets, input.targetRir,
                        "You reached the top of the range in two consecutive sessions, although the last sets were close to failure. Increase slightly to ${fmt(next)} kg."
                    )
                } else {
                    Recommendation(
                        ProgressionAction.MAINTAIN, lastWeight.takeIf { loaded }, input.reps, input.sets, input.targetRir,
                        "You reached the top of the range but with less than ${input.targetRir} reps in reserve. Keep ${if (loaded) "${fmt(lastWeight)} kg" else "the same difficulty"} and own those reps once more before increasing."
                    )
                }
            }
            evaluation.allTopReached && !last.controlled -> Recommendation(
                ProgressionAction.MAINTAIN, lastWeight.takeIf { loaded }, input.reps, input.sets, input.targetRir,
                "You reached the target reps but marked some reps as not fully controlled. Repeat the load and focus on technique before progressing."
            )
            evaluation.missedBottom -> {
                val missedTwice = previousEval?.missedBottom == true
                if (missedTwice && loaded) {
                    val next = Loads.roundDown(ex, lastWeight * 0.9)
                    Recommendation(
                        ProgressionAction.REDUCE_LOAD, next, input.reps, input.sets, input.targetRir,
                        "You fell short of ${input.reps.first} $unit in two sessions in a row. Reduce to ${fmt(next)} kg and rebuild with good technique."
                    )
                } else {
                    Recommendation(
                        ProgressionAction.MAINTAIN, lastWeight.takeIf { loaded }, input.reps, input.sets, input.targetRir,
                        if (evaluation.incompleteSets) "Not every set was completed last time. Keep the same load and aim to complete all ${input.sets} sets in the ${input.reps.first}–${input.reps.last} range."
                        else "Some sets fell below ${input.reps.first} $unit. Keep the same load and aim to reach the bottom of the range on every set."
                    )
                }
            }
            else -> Recommendation(
                ProgressionAction.INCREASE_REPS, lastWeight.takeIf { loaded }, input.reps, input.sets, input.targetRir,
                "You were inside the ${input.reps.first}–${input.reps.last} range. Keep ${if (loaded) "${fmt(lastWeight)} kg" else "the same difficulty"} and try to add a rep to each set until every set reaches ${input.reps.last}."
            )
        }

        // Recovery-based adjustment.
        when (input.readiness) {
            ReadinessLevel.LOW -> rec = rec.copy(
                weightKg = rec.weightKg?.let { if (rec.action == ProgressionAction.INCREASE_LOAD) lastWeight else it },
                action = if (rec.action == ProgressionAction.INCREASE_LOAD) ProgressionAction.MAINTAIN else rec.action,
                explanation = rec.explanation + " Your readiness is low today, so hold the load steady and stop sets a rep earlier."
            )
            ReadinessLevel.MODERATE -> if (rec.action == ProgressionAction.INCREASE_LOAD) rec = rec.copy(
                explanation = rec.explanation + " Readiness is moderate – if the first set feels heavy, return to ${fmt(lastWeight)} kg."
            )
            else -> Unit
        }
        return rec
    }

    internal data class Evaluation(
        val allTopReached: Boolean,
        val missedBottom: Boolean,
        val incompleteSets: Boolean,
        val effortOk: Boolean,
        val avgRirText: String
    )

    internal fun evaluate(p: ExercisePerformance, reps: IntRange, targetRir: Int): Evaluation {
        val working = p.workingSets
        val completed = p.completedSets
        val incomplete = completed.size < p.targetSets
        val allTop = !incomplete && completed.isNotEmpty() && completed.all { it.reps >= reps.last }
        val missed = incomplete || completed.any { it.reps < reps.first }
        val rirs = completed.mapNotNull { it.rir }
        val avg = if (rirs.isEmpty()) null else rirs.average()
        // Unknown RIR: treat as acceptable effort (double progression on reps alone).
        val effortOk = avg == null || avg >= targetRir - 0.5
        val text = when {
            avg == null -> "the planned reps"
            avg < 0.5 -> "no reps"
            avg < 1.5 -> "one rep"
            else -> "${avg.toInt()} reps"
        }
        return Evaluation(allTop, missed && working.isNotEmpty(), incomplete, effortOk, text)
    }

    private fun fmt(v: Double) = if (v % 1.0 == 0.0) v.toInt().toString() else "%.1f".format(v)
}
