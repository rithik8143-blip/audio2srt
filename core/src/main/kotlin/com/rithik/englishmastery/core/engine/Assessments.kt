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
    MOCK("Mock examination", EvidenceSource.MONTHLY, "A full practice exam in the same format as the stage examination. It never changes your level."),
    VOCAB_TEST("Vocabulary test", EvidenceSource.REVISION, "Twenty questions on words and phrases of your level: meanings, collocations, opposites and use."),
    GRAMMAR_TEST("Grammar mastery test", EvidenceSource.REVISION, "Twenty mixed grammar questions across every topic of your level."),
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
        allowOpen: Boolean, freshFirst: Boolean = false,
    ): List<Exercise> {
        val rnd = java.util.Random(seed)
        val usable = candidates.filter { allowOpen || !it.openEnded }
        // Practice assessments prefer items not seen in the last 3 days (delayed recall), then never-seen.
        // Examinations (freshFirst) prefer never-seen items, so they test transfer, not memory.
        val ordered = usable.shuffled(rnd).sortedBy { ex ->
            val seen = lastSeen[ex.id]
            when {
                seen == null -> if (freshFirst) 0 else 1
                now - seen >= 3 * DAY -> if (freshFirst) 1 else 0
                else -> 2
            }
        }
        return ordered.take(count)
    }

    private fun idOrder(e: Exercise) = e.id.substringBeforeLast('-') to (e.id.substringAfterLast('-').toIntOrNull() ?: 0)

    /** A level's exam items for one skill in a fixed order. */
    private fun examItems(data: CurriculumData, level: CefrLevel, skill: Skill): List<Exercise> =
        data.examBank.filter { it.skill == skill && it.level == level }
            .sortedWith(compareBy<Exercise>({ idOrder(it).first }, { idOrder(it).second }))

    /**
     * When a level has mock examinations, every 5th exam item (and every exam passage after the first [MOCKS])
     * is kept for the stage examination only, so mocks cannot be memorised to pass the stage exam.
     */
    private fun isStageReserve(index: Int) = index % 5 == 4

    private fun mockPool(data: CurriculumData, level: CefrLevel, skill: Skill) =
        examItems(data, level, skill).filterIndexed { i, _ -> !isStageReserve(i) }

    private fun stageReserve(data: CurriculumData, level: CefrLevel, skill: Skill) =
        examItems(data, level, skill).filterIndexed { i, _ -> isStageReserve(i) }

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
        val reserved = hasMocks(data, level)
        // Stage-only items first (never used by mocks), then the rest of the exam bank; never-seen items first.
        fun examPick(skill: Skill, count: Int, open: Boolean, seed2: Long): List<Exercise> {
            val bank = examItems(data, level, skill).filter { it.openEnded == open }
            val first = if (reserved) stageReserve(data, level, skill).filter { it.openEnded == open } else bank
            val chosen = pick(first, count, lastSeen, now, seed2, allowOpen = open, freshFirst = true)
            return if (chosen.size >= count) chosen
            else chosen + pick(bank - chosen.toSet(), count - chosen.size, lastSeen, now, seed2 + 1, allowOpen = open, freshFirst = true)
        }
        for (skill in listOf(Skill.SENTENCE, Skill.GRAMMAR, Skill.ORGANIZING, Skill.VOCABULARY)) {
            // A separate examination bank (items never seen in lessons) is used whenever it covers the level.
            val bank = data.examBank.filter { it.skill == skill && it.level == level }
            if (bank.count { !it.openEnded } >= 6) {
                items += examPick(skill, if (skill == Skill.GRAMMAR) 10 else 7, false, seed + skill.ordinal)
                if (skill == Skill.SENTENCE || skill == Skill.ORGANIZING) {
                    items += examPick(skill, 1, true, seed + 13 + skill.ordinal)
                        .ifEmpty { pick(pool(data, skill, level).filter { it.openEnded }, 1, lastSeen, now, seed + 13 + skill.ordinal, allowOpen = true) }
                }
            } else {
                val p = pool(data, skill, level)
                items += pick(p, 6, lastSeen, now, seed + skill.ordinal, allowOpen = false)
                if (skill == Skill.SENTENCE || skill == Skill.ORGANIZING)
                    items += pick(p.filter { it.openEnded }, 1, lastSeen, now, seed + 13 + skill.ordinal, allowOpen = true)
            }
        }
        // Listening (phone voice): exam-bank items first, otherwise the level's listening lessons. Skipped if the level has none yet.
        val listeningBank = data.examBank.filter { it.skill == Skill.LISTENING && it.level == level }
        items += if (listeningBank.size >= 6) examPick(Skill.LISTENING, 6, false, seed + 29)
        else pick(pool(data, Skill.LISTENING, level).filter { it.audio != null }, 6, lastSeen, now, seed + 29, allowOpen = false)
        // Reading: a stage-only passage when the level has mocks (passages after the first MOCKS), never-seen first.
        val examPassages = data.examReadings.filter { it.level == level }
        val stagePassages = if (reserved && examPassages.size > mockCount(level)) examPassages.drop(mockCount(level)) else examPassages
        items += if (stagePassages.isNotEmpty()) {
            val rnd = java.util.Random(seed + 3)
            stagePassages.shuffled(rnd).sortedBy { p -> if (p.questions.any { it.id in lastSeen }) 1 else 0 }.first().questions
        } else readingSet(data, level, seed + 3, 5)
        return AssessmentPlan(AssessmentType.STAGE, level, items)
    }

    /** Number of fixed mock examinations per level. */
    const val MOCKS = 10

    /** Number of mock examinations for [level]: 12 from B1 upward, 10 below. */
    fun mockCount(level: CefrLevel): Int = if (level.ordinal >= CefrLevel.B1.ordinal) 12 else MOCKS

    /**
     * Mock examination [number] (1..MOCKS) for [level]: a fixed slice of the examination bank, so each
     * mock is different and the same mock is the same every time. Same format as the stage examination.
     */
    fun mock(data: CurriculumData, level: CefrLevel, number: Int): AssessmentPlan {
        val mocks = mockCount(level)
        val n = (number - 1).coerceIn(0, mocks - 1)
        // Items n, n+10, n+20, ... (wrapping round): every mock gets a different spread of the bank.
        fun slice(list: List<Exercise>, count: Int): List<Exercise> {
            val sorted = list
            if (sorted.isEmpty()) return emptyList()
            return (0 until minOf(count, sorted.size)).map { k -> sorted[(n + k * mocks) % sorted.size] }.distinct()
        }
        val items = ArrayList<Exercise>()
        val counts = mapOf(Skill.GRAMMAR to 10, Skill.SENTENCE to 7, Skill.ORGANIZING to 7, Skill.VOCABULARY to 7, Skill.LISTENING to 6)
        for ((skill, count) in counts) {
            val bank = mockPool(data, level, skill)
            items += slice(bank.filter { !it.openEnded }, count)
            if (skill == Skill.SENTENCE || skill == Skill.ORGANIZING) items += slice(bank.filter { it.openEnded }, 1)
        }
        val passages = data.examReadings.filter { it.level == level }.take(mocks)
        if (passages.isNotEmpty()) items += passages[n % passages.size].questions
        return AssessmentPlan(AssessmentType.MOCK, level, items)
    }

    /** True if the level's examination bank is big enough for the mock examinations. */
    fun hasMocks(data: CurriculumData, level: CefrLevel): Boolean =
        data.examBank.count { it.level == level && it.skill == Skill.GRAMMAR } >= mockCount(level) * 5 &&
            data.examReadings.count { it.level == level } >= mockCount(level)

    /** Vocabulary test: 20 questions from the level's vocabulary lessons, preferring items not seen recently. */
    fun vocabularyTest(data: CurriculumData, level: CefrLevel, lastSeen: Map<String, Long>, now: Long, seed: Long): AssessmentPlan {
        val p = data.lessons.filter { it.skill == Skill.VOCABULARY && it.level == level }.flatMap { it.exercises }
        return AssessmentPlan(AssessmentType.VOCAB_TEST, level, pick(p, 20, lastSeen, now, seed, allowOpen = false))
    }

    /** Grammar mastery test: 20 questions, at most two from each grammar lesson of the level, so every topic is covered. */
    fun grammarTest(data: CurriculumData, level: CefrLevel, lastSeen: Map<String, Long>, now: Long, seed: Long): AssessmentPlan {
        val rnd = java.util.Random(seed)
        val perLesson = data.lessons.filter { it.skill == Skill.GRAMMAR && it.level == level }
            .map { l -> pick(l.exercises, 2, lastSeen, now, seed + l.id.hashCode(), allowOpen = false) }
        val items = perLesson.shuffled(rnd).flatten().take(20)
        return AssessmentPlan(AssessmentType.GRAMMAR_TEST, level, items)
    }

    /** Average score per skill, from (exercise, score) results. */
    fun sectionScores(results: List<Pair<Exercise, Double>>): Map<Skill, Double> =
        results.groupBy({ it.first.skill }, { it.second }).mapValues { it.value.average() }

    /** Skills below their threshold, worst first. */
    fun weaknesses(scores: Map<Skill, Double>, policy: MasteryPolicy): List<Skill> =
        scores.filter { it.value < policy.thresholdFor(it.key) }.entries.sortedBy { it.value }.map { it.key }

    fun isObjective(ex: Exercise) = ex.type != ExerciseType.PARAGRAPH && !ex.openEnded
}
