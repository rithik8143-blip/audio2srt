package com.rithik.ironpath.domain.assessment

import com.rithik.ironpath.domain.model.BaselineLift
import com.rithik.ironpath.domain.model.BaselineSet
import com.rithik.ironpath.domain.model.Sex
import com.rithik.ironpath.domain.model.TrainingLevel
import com.rithik.ironpath.domain.progression.OneRepMax

/** What the user tells IRONPATH during onboarding. */
data class OnboardingAnswers(
    val experienceMonths: Int,
    /** 1 = never trained consistently … 5 = trained 3+ times a week for most of the last year. */
    val consistency: Int,
    /** 1 = unsure how to perform the main lifts … 5 = confident with squat, hinge, press and pull technique. */
    val techniqueConfidence: Int,
    val sex: Sex,
    val bodyweightKg: Double,
    val baseline: Map<BaselineLift, BaselineSet> = emptyMap()
)

/** Training data used when the user asks for a reassessment. All fields come from logged workouts. */
data class ReassessmentData(
    val currentLevel: TrainingLevel,
    val weeksOnCurrentLevel: Int,
    /** Completed / planned sessions over the last 8 weeks (0–1). */
    val adherence: Double,
    /** Completed / prescribed working sets over the last 4 weeks (0–1). */
    val setCompletion: Double,
    /** Share of logged sets that the user marked as controlled (self-reported, 0–1). */
    val controlledShare: Double,
    /** Average readiness score over the last 2–4 weeks, or null when no check-ins exist. */
    val averageReadiness: Double?,
    /** Percent change of estimated 1RM on main lifts over the last 8 weeks, averaged. */
    val strengthChangePercent: Double,
    val sex: Sex,
    val bodyweightKg: Double,
    /** Best recent estimated 1RMs for the anchor lifts that the user has logged. */
    val bestE1rm: Map<BaselineLift, Double> = emptyMap()
)

data class Criterion(val name: String, val met: Boolean, val detail: String)

data class LevelRecommendation(
    val level: TrainingLevel,
    val criteria: List<Criterion>,
    val summary: String
)

/**
 * Recommends a starting level and evaluates level changes. Elapsed time alone never promotes anyone: promotion
 * requires consistency, completed volume, controlled technique (self-reported), adequate recovery and measurable
 * strength progress.
 */
object LevelAssessment {

    /** Relative-strength thresholds (estimated 1RM ÷ bodyweight) for "intermediate" and "advanced" on each lift. */
    private val thresholds: Map<BaselineLift, Pair<Double, Double>> = mapOf(
        BaselineLift.SQUAT to (1.25 to 1.75),
        BaselineLift.BENCH to (1.0 to 1.35),
        BaselineLift.DEADLIFT to (1.5 to 2.1),
        BaselineLift.OVERHEAD_PRESS to (0.6 to 0.85),
        BaselineLift.ROW to (0.9 to 1.2)
    )

    private fun sexScale(sex: Sex, lift: BaselineLift): Double = when (sex) {
        Sex.MALE -> 1.0
        Sex.FEMALE -> if (lift == BaselineLift.SQUAT || lift == BaselineLift.DEADLIFT) 0.75 else 0.6
    }

    /** 0 = below intermediate, 1 = intermediate, 2 = advanced, per lift. */
    fun strengthTier(lift: BaselineLift, e1rm: Double, bodyweightKg: Double, sex: Sex): Int {
        val (mid, high) = thresholds.getValue(lift)
        val ratio = e1rm / bodyweightKg / sexScale(sex, lift)
        return when {
            ratio >= high -> 2
            ratio >= mid -> 1
            else -> 0
        }
    }

    private fun strengthLevel(e1rms: Map<BaselineLift, Double>, bw: Double, sex: Sex): Int? {
        if (e1rms.isEmpty()) return null
        val tiers = e1rms.map { (lift, v) -> strengthTier(lift, v, bw, sex) }.sorted()
        return tiers[tiers.size / 2] // median tier
    }

    fun recommendInitial(a: OnboardingAnswers): LevelRecommendation {
        require(a.consistency in 1..5 && a.techniqueConfidence in 1..5)
        val e1rms = a.baseline.mapValues { (_, s) -> OneRepMax.epley(s.weightKg, s.reps.coerceAtMost(12)) ?: s.weightKg }
        val strength = strengthLevel(e1rms, a.bodyweightKg, a.sex)

        val criteria = mutableListOf<Criterion>()
        val expInter = a.experienceMonths >= 9
        val expAdv = a.experienceMonths >= 36
        criteria += Criterion("Training experience", expInter, "${a.experienceMonths} months of structured training")
        val consistent = a.consistency >= 4
        criteria += Criterion("Consistency", consistent, if (consistent) "Trains regularly" else "Training has been irregular")
        val technique = a.techniqueConfidence >= 4
        criteria += Criterion("Technique confidence", technique, if (technique) "Confident with the main lifts" else "Still learning the main lifts")
        criteria += Criterion(
            "Strength baseline",
            (strength ?: 0) >= 1,
            if (strength == null) "No baseline entered – level based on experience and technique" else "Median relative-strength tier: ${listOf("novice", "intermediate", "advanced")[strength]}"
        )

        val level = when {
            !consistent || !technique || !expInter -> TrainingLevel.BEGINNER
            expAdv && a.consistency == 5 && a.techniqueConfidence == 5 && (strength == null || strength >= 2) -> TrainingLevel.ADVANCED
            strength == 0 -> TrainingLevel.BEGINNER
            else -> TrainingLevel.INTERMEDIATE
        }
        val summary = when (level) {
            TrainingLevel.BEGINNER -> "Beginner is recommended: it builds technique and a strength base with manageable volume. You can still choose another level, and you can request a reassessment later."
            TrainingLevel.INTERMEDIATE -> "Intermediate is recommended: you have consistent experience and solid technique, so you can handle more volume, variations and RIR-based effort."
            TrainingLevel.ADVANCED -> "Advanced is recommended: long consistent experience, confident technique and strong lifts justify periodized blocks and top sets."
        }
        return LevelRecommendation(level, criteria, summary)
    }

    /**
     * Reassessment: a promotion is recommended only when ALL readiness criteria are met. A step down is recommended when
     * adherence or set completion show the current volume is not manageable.
     */
    fun reassess(d: ReassessmentData): LevelRecommendation {
        val minWeeks = when (d.currentLevel) {
            TrainingLevel.BEGINNER -> 8
            TrainingLevel.INTERMEDIATE -> 24
            TrainingLevel.ADVANCED -> Int.MAX_VALUE
        }
        val strength = strengthLevel(d.bestE1rm, d.bodyweightKg, d.sex)
        val criteria = listOf(
            Criterion("Time on current level (required, but never sufficient)", d.weeksOnCurrentLevel >= minWeeks,
                "${d.weeksOnCurrentLevel} of at least $minWeeks weeks"),
            Criterion("Consistency", d.adherence >= 0.8, "${(d.adherence * 100).toInt()}% of planned sessions completed (need 80%)"),
            Criterion("Handles current volume", d.setCompletion >= 0.9, "${(d.setCompletion * 100).toInt()}% of prescribed sets completed (need 90%)"),
            Criterion("Technique (self-reported)", d.controlledShare >= 0.9, "${(d.controlledShare * 100).toInt()}% of sets marked controlled (need 90%)"),
            Criterion("Recovery", (d.averageReadiness ?: 0.0) >= 60, d.averageReadiness?.let { "Average readiness ${it.toInt()} (need 60)" } ?: "No recovery check-ins logged"),
            Criterion("Strength development", d.strengthChangePercent >= 5.0 || (strength != null && strength > d.currentLevel.order - 1),
                "Main lifts changed ${"%.1f".format(d.strengthChangePercent)}% over 8 weeks")
        )
        val struggling = d.adherence < 0.5 || d.setCompletion < 0.7
        val allMet = criteria.all { it.met }
        val level = when {
            struggling && d.currentLevel != TrainingLevel.BEGINNER -> TrainingLevel.entries[d.currentLevel.ordinal - 1]
            allMet && d.currentLevel != TrainingLevel.ADVANCED -> TrainingLevel.entries[d.currentLevel.ordinal + 1]
            else -> d.currentLevel
        }
        val summary = when {
            level.order > d.currentLevel.order -> "All criteria are met. Moving to ${level.label} is recommended – it is your decision."
            level.order < d.currentLevel.order -> "Completed sessions and sets suggest the current volume is hard to sustain. ${level.label} is recommended until consistency improves."
            d.currentLevel == TrainingLevel.ADVANCED -> "You are on the highest level. Keep progressing through the periodized blocks."
            else -> "Stay on ${d.currentLevel.label} for now. Criteria not yet met: ${criteria.filterNot { it.met }.joinToString { it.name.substringBefore(" (") }}."
        }
        return LevelRecommendation(level, criteria, summary)
    }
}
