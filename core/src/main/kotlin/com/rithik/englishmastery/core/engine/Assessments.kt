package com.rithik.englishmastery.core.engine

import com.rithik.englishmastery.core.content.CurriculumData
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.Exercise
import com.rithik.englishmastery.core.model.ExerciseType
import com.rithik.englishmastery.core.model.Skill

enum class AssessmentType(val title: String, val source: EvidenceSource, val description: String) {
    LESSON("Lesson assessment", EvidenceSource.LESSON_ASSESSMENT, "The exercises at the end of a lesson."),
    WEEKLY("Weekly skill assessment", EvidenceSource.WEEKLY, "A short skill-by-skill check of the past week, with weaknesses identified."),
    MONTHLY("Monthly comprehensive examination", EvidenceSource.MONTHLY, "A broad examination including writing, sentence construction and thought organization."),
    STAGE("Stage mastery examination", EvidenceSource.STAGE_EXAM, "A CEFR-aligned examination. Every skill must reach its threshold to move to the next stage."),
    REVISION("Revision session", EvidenceSource.REVISION, "Delayed review of items that are due."),
}

data class AssessmentPlan(
    val type: AssessmentType,
    val level: CefrLevel,
    val items: List<Exercise>,
)

/**
 * Builds weekly, monthly and stage assessments from the content bank. Items the learner has not
 * seen recently are preferred, so assessments measure retained (delayed) knowledge.
 */
object AssessmentBuilder {

    private const val DAY = 86_400_000L

    private fun pool(data: CurriculumData, skill: Skill, level: CefrLevel): List<Exercise> = when (skill) {
        Skill.READING -> data.readings.filter { it.level == level }.flatMap { it.questions }
        else -> data.lessons.filter { it.skill == skill && it.level == level }.flatMap { it.exercises }
    }

    private fun pick(
        candidates: List<Exercise>, count: Int, lastSeen: Map<String, Long>, now: Long, seed: Long,
        allowOpen: Boolean,
    ): List<Exercise> {
        val rnd = java.util.Random(seed)
        val usable = candidates.filter { allowOpen || !it.openEnded }
        // Prefer items not seen in the last 3 days (delayed recall), then never-seen, then oldest.
        val ordered = usable.shuffled(rnd).sortedBy { ex ->
            val seen = lastSeen[ex.id]
            when {
                seen == null -> 1
                now - seen >= 3 * DAY -> 0
                else -> 2
            }
        }
        return ordered.take(count)
    }

    /** Reading questions must stay together with their passage. */
    private fun readingSet(data: CurriculumData, level: CefrLevel, seed: Long, maxQuestions: Int): List<Exercise> {
        val passages = data.readings.filter { it.level == level }.ifEmpty {
            data.readings.filter { it.level.ordinal <= level.ordinal }
        }
        if (passages.isEmpty()) return emptyList()
        val p = passages[(seed % passages.size).toInt().let { if (it < 0) -it else it }]
        return p.questions.take(maxQuestions)
    }

    fun weekly(data: CurriculumData, levels: Map<Skill, CefrLevel>, lastSeen: Map<String, Long>, now: Long, seed: Long): AssessmentPlan {
        val items = ArrayList<Exercise>()
        for (skill in listOf(Skill.SENTENCE, Skill.GRAMMAR, Skill.ORGANIZING, Skill.VOCABULARY)) {
            val lvl = levels[skill] ?: CefrLevel.A1
            items += pick(pool(data, skill, lvl).ifEmpty { pool(data, skill, lvl.previous() ?: lvl) }, 4, lastSeen, now, seed + skill.ordinal, allowOpen = false)
        }
        items += readingSet(data, levels[Skill.READING] ?: CefrLevel.A1, seed, 3)
        val overall = Skill.primarySkills.mapNotNull { levels[it] }.minByOrNull { it.ordinal } ?: CefrLevel.A1
        return AssessmentPlan(AssessmentType.WEEKLY, overall, items)
    }

    fun monthly(data: CurriculumData, levels: Map<Skill, CefrLevel>, lastSeen: Map<String, Long>, now: Long, seed: Long): AssessmentPlan {
        val items = ArrayList<Exercise>()
        for (skill in listOf(Skill.SENTENCE, Skill.GRAMMAR, Skill.ORGANIZING, Skill.VOCABULARY)) {
            val lvl = levels[skill] ?: CefrLevel.A1
            val p = pool(data, skill, lvl) + pool(data, skill, lvl.previous() ?: lvl)
            items += pick(p, 6, lastSeen, now, seed + skill.ordinal, allowOpen = false)
        }
        // Writing and thought-organization tasks (open)
        for (skill in listOf(Skill.SENTENCE, Skill.ORGANIZING)) {
            val lvl = levels[skill] ?: CefrLevel.A1
            items += pick(pool(data, skill, lvl).filter { it.openEnded }, 1, lastSeen, now, seed + 31 + skill.ordinal, allowOpen = true)
        }
        items += readingSet(data, levels[Skill.READING] ?: CefrLevel.A1, seed + 7, 5)
        val overall = Skill.primarySkills.mapNotNull { levels[it] }.minByOrNull { it.ordinal } ?: CefrLevel.A1
        return AssessmentPlan(AssessmentType.MONTHLY, overall, items)
    }

    fun stage(data: CurriculumData, level: CefrLevel, lastSeen: Map<String, Long>, now: Long, seed: Long): AssessmentPlan {
        val items = ArrayList<Exercise>()
        for (skill in listOf(Skill.SENTENCE, Skill.GRAMMAR, Skill.ORGANIZING, Skill.VOCABULARY)) {
            // A separate examination bank (items never seen in lessons) is used whenever it covers the level.
            val bank = data.examBank.filter { it.skill == skill && it.level == level }
            val p = if (bank.count { !it.openEnded } >= 6) bank else pool(data, skill, level)
            val count = if (p === bank) (if (skill == Skill.GRAMMAR) 10 else 7) else 6
            items += pick(p, count, lastSeen, now, seed + skill.ordinal, allowOpen = false)
            if (skill == Skill.SENTENCE || skill == Skill.ORGANIZING) {
                val open = p.filter { it.openEnded }.ifEmpty { pool(data, skill, level).filter { it.openEnded } }
                items += pick(open, 1, lastSeen, now, seed + 13 + skill.ordinal, allowOpen = true)
            }
        }
        // Listening (phone voice): exam-bank items first, otherwise the level's listening lessons. Skipped if the level has none yet.
        val listeningBank = data.examBank.filter { it.skill == Skill.LISTENING && it.level == level }
        val listeningPool = listeningBank.ifEmpty { pool(data, Skill.LISTENING, level) }.filter { it.audio != null }
        items += pick(listeningPool, 6, lastSeen, now, seed + 29, allowOpen = false)
        val examPassages = data.examReadings.filter { it.level == level }
        items += if (examPassages.isNotEmpty()) examPassages[((seed + 3) % examPassages.size).toInt().let { if (it < 0) -it else it }].questions
        else readingSet(data, level, seed + 3, 5)
        return AssessmentPlan(AssessmentType.STAGE, level, items)
    }

    /** Average score per skill, from (exercise, score) results. */
    fun sectionScores(results: List<Pair<Exercise, Double>>): Map<Skill, Double> =
        results.groupBy({ it.first.skill }, { it.second }).mapValues { it.value.average() }

    /** Skills below their threshold, worst first. */
    fun weaknesses(scores: Map<Skill, Double>, policy: MasteryPolicy): List<Skill> =
        scores.filter { it.value < policy.thresholdFor(it.key) }.entries.sortedBy { it.value }.map { it.key }

    fun isObjective(ex: Exercise) = ex.type != ExerciseType.PARAGRAPH && !ex.openEnded
}
