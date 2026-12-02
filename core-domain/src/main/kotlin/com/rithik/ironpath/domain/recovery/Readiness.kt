package com.rithik.ironpath.domain.recovery

import kotlin.math.roundToInt

enum class ReadinessLevel(val label: String) { GOOD("Ready to train"), MODERATE("Train, but ease off"), LOW("Recovery is low") }

/** Daily recovery check-in. Ratings are 1 (worst) … 5 (best) except soreness: 1 = none, 5 = very sore. */
data class RecoveryCheckIn(
    val sleepHours: Double,
    val sleepQuality: Int,
    val soreness: Int,
    val energy: Int,
    val perceivedRecovery: Int,
    val sharpPainOrInjury: Boolean = false
) {
    init {
        require(sleepQuality in 1..5 && soreness in 1..5 && energy in 1..5 && perceivedRecovery in 1..5)
        require(sleepHours in 0.0..16.0)
    }
}

data class ReadinessResult(val score: Int, val level: ReadinessLevel, val advice: List<String>)

object Readiness {
    private fun rating(v: Int) = (v - 1) / 4.0 * 100.0

    fun sleepScore(hours: Double): Double = when {
        hours >= 8.0 -> 100.0
        hours <= 4.0 -> 10.0
        else -> 10.0 + (hours - 4.0) / 4.0 * 90.0
    }

    fun score(c: RecoveryCheckIn): Int {
        val s = 0.20 * sleepScore(c.sleepHours) +
            0.15 * rating(c.sleepQuality) +
            0.20 * (100.0 - rating(c.soreness)) +
            0.20 * rating(c.energy) +
            0.25 * rating(c.perceivedRecovery)
        return s.roundToInt().coerceIn(0, 100)
    }

    fun level(score: Int): ReadinessLevel = when {
        score >= 70 -> ReadinessLevel.GOOD
        score >= 50 -> ReadinessLevel.MODERATE
        else -> ReadinessLevel.LOW
    }

    fun evaluate(c: RecoveryCheckIn): ReadinessResult {
        val score = score(c)
        val level = level(score)
        val advice = buildList {
            if (c.sharpPainOrInjury) {
                add("You reported sharp pain or an injury. Do not train the affected area today. Stop any exercise that causes pain and get it assessed by a doctor or physiotherapist. IRONPATH cannot diagnose injuries.")
            }
            when (level) {
                ReadinessLevel.GOOD -> add("Train as planned.")
                ReadinessLevel.MODERATE -> add("Train, but keep main lifts one rep further from failure and skip top sets today.")
                ReadinessLevel.LOW -> add("Reduce today's volume (one set fewer on bigger exercises) and stay further from failure, or swap the session for an easy walk and mobility.")
            }
            if (c.sleepHours < 6.0) add("Short sleep: aim for 7–9 hours tonight – it is one of the strongest recovery levers.")
            if (c.soreness >= 4) add("High soreness: warm up longer and use the first working set to judge your loads.")
        }
        return ReadinessResult(score, level, advice)
    }
}

data class DeloadAdvice(val suggest: Boolean, val reasons: List<String>)

/** Suggests an unplanned deload from recovery trends and performance – the user decides whether to take it. */
object DeloadAdvisor {
    fun advise(
        recentReadiness: List<Int>,
        exercisesWithDecline: Int,
        weeksSinceDeload: Int,
        plannedDeloadEveryWeeks: Int
    ): DeloadAdvice {
        val reasons = mutableListOf<String>()
        if (recentReadiness.size >= 4 && recentReadiness.average() < 55) {
            reasons += "Average readiness over your last ${recentReadiness.size} check-ins is ${recentReadiness.average().roundToInt()} (below 55)."
        }
        if (exercisesWithDecline >= 3) {
            reasons += "Performance dropped on $exercisesWithDecline exercises over the last two sessions."
        }
        if (weeksSinceDeload >= plannedDeloadEveryWeeks + 2) {
            reasons += "It has been $weeksSinceDeload weeks since your last deload."
        }
        val suggest = reasons.size >= 2 || (reasons.isNotEmpty() && exercisesWithDecline >= 3 && recentReadiness.isNotEmpty() && recentReadiness.average() < 55)
        return DeloadAdvice(suggest, reasons)
    }
}
