package com.rithik.englishmastery.core.engine

import com.rithik.englishmastery.core.model.Skill
import kotlin.math.max
import kotlin.math.min

enum class RevisionType(val title: String, val weight: Double) {
    MISTAKE("Mistake", 1.3),
    RULE("Grammar rule", 1.1),
    VOCAB("Word", 1.0),
    EXERCISE("Exercise", 1.0),
}

data class RevisionState(
    val key: String,
    val type: RevisionType,
    val refId: String,
    val skill: Skill,
    val ease: Double = 2.5,
    val intervalDays: Double = 0.0,
    val repetitions: Int = 0,
    val lapses: Int = 0,
    val mistakeCount: Int = 0,
    val difficulty: Int = 2,
    val lastReviewedAt: Long? = null,
    val dueAt: Long,
    val createdAt: Long,
) {
    val mastered: Boolean get() = intervalDays >= 30.0
}

/**
 * Local revision scheduler: an SM-2 style spaced repetition schedule adjusted for
 * difficulty and for repeated mistakes, so items you keep getting wrong come back sooner.
 */
object RevisionScheduler {
    const val DAY_MS = 86_400_000L
    const val MAX_INTERVAL_DAYS = 180.0

    fun newItem(key: String, type: RevisionType, refId: String, skill: Skill, difficulty: Int, now: Long, dueInDays: Double = 0.0) =
        RevisionState(key, type, refId, skill, difficulty = difficulty.coerceIn(1, 5), dueAt = now + (dueInDays * DAY_MS).toLong(), createdAt = now)

    /** Register a new mistake on an existing (or new) item: it becomes due soon. */
    fun recordMistake(state: RevisionState, now: Long): RevisionState {
        val count = state.mistakeCount + 1
        val interval = if (count >= 2) 0.25 else 1.0
        return state.copy(
            mistakeCount = count, repetitions = 0, lapses = state.lapses + 1,
            ease = max(1.3, state.ease - 0.15), intervalDays = interval,
            dueAt = now + (interval * DAY_MS).toLong(),
        )
    }

    /**
     * @param quality 0..5 (5 perfect, 4 correct with small notes, 3 correct with effort,
     * 2 wrong but close, 1 wrong, 0 no answer).
     */
    fun review(state: RevisionState, quality: Int, now: Long): RevisionState {
        val q = quality.coerceIn(0, 5)
        return if (q >= 3) {
            val reps = state.repetitions + 1
            var interval = when (reps) {
                1 -> 1.0
                2 -> 3.0
                else -> max(state.intervalDays, 1.0) * state.ease
            }
            interval *= (1.2 - 0.1 * state.difficulty)              // harder items: shorter gaps
            if (state.mistakeCount > 0) interval /= (1.0 + 0.2 * min(state.mistakeCount, 5)) // repeat offenders return sooner
            interval = interval.coerceIn(0.5, MAX_INTERVAL_DAYS)
            val ease = (state.ease + 0.1 - (5 - q) * (0.08 + (5 - q) * 0.02)).coerceIn(1.3, 2.8)
            state.copy(repetitions = reps, intervalDays = interval, ease = ease, lastReviewedAt = now, dueAt = now + (interval * DAY_MS).toLong())
        } else {
            val interval = if (state.mistakeCount >= 2) 0.25 else 1.0
            state.copy(
                repetitions = 0, lapses = state.lapses + 1, ease = max(1.3, state.ease - 0.2),
                intervalDays = interval, lastReviewedAt = now, dueAt = now + (interval * DAY_MS).toLong(),
            )
        }
    }

    fun isDue(state: RevisionState, now: Long) = state.dueAt <= now

    /** Higher = review first. Combines overdue time, mistakes, item type and weak skills. */
    fun priority(state: RevisionState, now: Long, weakSkills: Set<Skill>): Double {
        val overdueDays = (now - state.dueAt).toDouble() / DAY_MS
        val base = 1.0 + max(0.0, overdueDays) / (state.intervalDays + 1.0)
        val mistakes = 1.0 + 0.3 * min(state.mistakeCount, 5)
        val weak = if (state.skill in weakSkills) 1.3 else 1.0
        return base * mistakes * weak * state.type.weight
    }

    fun queue(states: List<RevisionState>, now: Long, weakSkills: Set<Skill>, limit: Int = 20): List<RevisionState> =
        states.filter { isDue(it, now) }.sortedByDescending { priority(it, now, weakSkills) }.take(limit)

    /** Convert a correction verdict into an SM-2 quality grade. */
    fun qualityFor(verdict: Verdict, score: Double): Int = when (verdict) {
        Verdict.CORRECT -> 5
        Verdict.CORRECT_WITH_NOTES -> 4
        Verdict.NO_ISSUES_FOUND -> if (score >= 0.9) 5 else if (score >= 0.7) 4 else 3
        Verdict.CANNOT_ASSESS -> if (score >= 0.7) 4 else 2
        Verdict.NEEDS_WORK -> if (score >= 0.5) 2 else 1
        Verdict.INCORRECT -> if (score > 0.2) 2 else 1
    }
}
