package com.rithik.englishmastery.core.engine

import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.Skill
import kotlin.math.pow

/** Where a piece of evidence about a skill came from. Assessments count more than practice. */
enum class EvidenceSource(val weight: Double, val title: String) {
    EXERCISE(1.0, "Lesson exercise"),
    LESSON_ASSESSMENT(1.5, "Lesson assessment"),
    REVISION(1.25, "Delayed revision"),
    WEEKLY(2.0, "Weekly assessment"),
    MONTHLY(2.5, "Monthly examination"),
    STAGE_EXAM(3.0, "Stage examination"),
    PLACEMENT(1.0, "Placement"),
    SELF_RATED(0.5, "Self-rated task"),
}

data class Evidence(
    val skill: Skill,
    val level: CefrLevel,
    val score: Double,
    val source: EvidenceSource,
    val timestamp: Long,
)

enum class Confidence(val title: String) { NONE("No evidence yet"), LOW("Little evidence"), MEDIUM("Some evidence"), HIGH("Strong evidence") }

data class SkillMastery(
    val skill: Skill,
    val level: CefrLevel,
    /** Weighted, recency-adjusted score 0..1 at this level. */
    val mastery: Double,
    val evidenceWeight: Double,
    val items: Int,
    val confidence: Confidence,
) {
    val percent: Int get() = (mastery * 100).toInt()
}

/**
 * Configurable mastery policy. The base threshold starts at 80 %.
 *
 * Validation against difficulty: objective items (multiple choice, fill-in, ordering) are scored
 * exactly, and with 3–4 options an 80 % score is far above the guessing floor, so the base
 * threshold applies to them. Open tasks are scored by transparent checks plus the learner's own
 * rating, which is noisier and tends to underrate partially good answers, so their threshold is
 * 10 points lower but they need more evidence before they count.
 */
data class MasteryPolicy(
    val threshold: Double = DEFAULT_THRESHOLD,
    val minEvidenceWeight: Double = 10.0,
    val halfLifeDays: Double = 30.0,
    val maxItems: Int = 60,
) {
    val openTaskThreshold: Double get() = (threshold - 0.10).coerceIn(0.5, 0.95)

    fun thresholdFor(skill: Skill): Double = when (skill) {
        Skill.SPEAKING, Skill.ORGANIZING -> openTaskThreshold
        else -> threshold
    }

    companion object {
        const val DEFAULT_THRESHOLD = 0.80
        const val MIN_THRESHOLD = 0.60
        const val MAX_THRESHOLD = 0.95
    }
}

object MasteryEngine {
    private const val DAY = 86_400_000.0

    fun mastery(
        evidence: List<Evidence>, skill: Skill, level: CefrLevel, now: Long,
        policy: MasteryPolicy = MasteryPolicy(),
    ): SkillMastery {
        val relevant = evidence.filter { it.skill == skill && it.level == level }
            .sortedByDescending { it.timestamp }
            .take(policy.maxItems)
        if (relevant.isEmpty()) return SkillMastery(skill, level, 0.0, 0.0, 0, Confidence.NONE)
        var sumW = 0.0
        var sum = 0.0
        for (e in relevant) {
            val age = ((now - e.timestamp).coerceAtLeast(0L)) / DAY
            val w = e.source.weight * 0.5.pow(age / policy.halfLifeDays)
            sumW += w
            sum += w * e.score.coerceIn(0.0, 1.0)
        }
        val raw = if (sumW == 0.0) 0.0 else sum / sumW
        val totalWeight = relevant.sumOf { it.source.weight }
        val confidence = when {
            totalWeight >= policy.minEvidenceWeight * 2 -> Confidence.HIGH
            totalWeight >= policy.minEvidenceWeight -> Confidence.MEDIUM
            else -> Confidence.LOW
        }
        return SkillMastery(skill, level, raw, totalWeight, relevant.size, confidence)
    }

    data class SkillReadiness(
        val skill: Skill,
        val mastery: SkillMastery,
        val lessonsDone: Int,
        val lessonsTotal: Int,
        val ready: Boolean,
        val reason: String,
    )

    /**
     * Is the learner ready to sit the stage examination for [level]?
     * Every assessed skill must show enough evidence; a strong skill cannot hide a weak one.
     */
    fun stageReadiness(
        evidence: List<Evidence>, level: CefrLevel, now: Long, policy: MasteryPolicy,
        lessonsBySkill: Map<Skill, Pair<Int, Int>>,
    ): List<SkillReadiness> = Skill.assessedSkills.map { skill ->
        val m = mastery(evidence, skill, level, now, policy)
        val (done, total) = lessonsBySkill[skill] ?: (0 to 0)
        val target = policy.thresholdFor(skill) - 0.05
        val lessonsOk = total == 0 || done >= (total * 0.6).toInt().coerceAtLeast(1)
        val reason = when {
            !lessonsOk -> "Complete more ${skill.short.lowercase()} lessons at ${level.code} ($done of $total done)."
            m.confidence == Confidence.NONE || m.confidence == Confidence.LOW -> "More ${skill.short.lowercase()} practice is needed to measure mastery."
            m.mastery < target -> "${skill.short} mastery is ${m.percent}% — aim for ${(target * 100).toInt()}% before the exam."
            else -> "Ready."
        }
        SkillReadiness(skill, m, done, total, reason == "Ready.", reason)
    }

    data class SectionResult(val skill: Skill, val score: Double, val threshold: Double) {
        val passed: Boolean get() = score >= threshold
    }

    /** Stage exam result: passed only when every section reaches its own threshold. */
    fun stageExamResult(sectionScores: Map<Skill, Double>, policy: MasteryPolicy): Pair<Boolean, List<SectionResult>> {
        val sections = sectionScores.map { (s, v) -> SectionResult(s, v, policy.thresholdFor(s)) }
        return (sections.isNotEmpty() && sections.all { it.passed }) to sections
    }
}
