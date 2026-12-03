package com.rithik.englishmastery.core.engine

import com.rithik.englishmastery.core.content.CurriculumData
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.Lesson
import com.rithik.englishmastery.core.model.Module
import com.rithik.englishmastery.core.model.Skill
import com.rithik.englishmastery.core.model.TopicCategory

enum class BlockKind(val title: String, val minutes: Int, val skill: Skill?) {
    SENTENCE("Sentence Construction", 15, Skill.SENTENCE),
    ORGANIZING("Organizing Thoughts", 15, Skill.ORGANIZING),
    GRAMMAR("Grammar in Practice", 10, Skill.GRAMMAR),
    SPEAKING("Speaking Fluency", 15, Skill.SPEAKING),
    MISTAKE_REVISION("Mistake Revision", 5, null),
}

data class PlanBlock(
    val kind: BlockKind,
    val minutes: Int,
    val title: String,
    val detail: String,
    val lessonId: String? = null,
    val practiceMode: Boolean = false,
    val speakingPromptId: String? = null,
    val readingId: String? = null,
    val vocabWords: List<String> = emptyList(),
    val revisionKeys: List<String> = emptyList(),
)

data class DailyPlan(val epochDay: Long, val blocks: List<PlanBlock>) {
    val totalMinutes: Int get() = blocks.sumOf { it.minutes }
}

data class PlannerInput(
    val epochDay: Long,
    val skillLevels: Map<Skill, CefrLevel>,
    val completedLessons: Set<String>,
    val lessonScores: Map<String, Double>,
    val dueRevisionKeys: List<String>,
    val recentMistakeRuleIds: List<String>,
    val recentSpeakingIds: Set<String>,
    val knownVocab: Set<String>,
    val readingsDone: Set<String>,
)

/**
 * Builds the 60-minute daily programme. Lessons come from each skill's current level, weak rules
 * from recent mistakes are prioritised, vocabulary is woven into sentence work and reading rotates
 * into the organizing block every third day.
 */
object DailyPlanner {

    fun plan(input: PlannerInput, data: CurriculumData): DailyPlan {
        val levelOf = { s: Skill -> input.skillLevels[s] ?: CefrLevel.A1 }

        val vocabLevel = levelOf(Skill.VOCABULARY)
        val words = data.vocabulary
            .filter { it.level.ordinal <= vocabLevel.ordinal && it.word !in input.knownVocab }
            .sortedByDescending { it.level.ordinal }
            .let { list -> rotate(list, input.epochDay) }
            .take(5).map { it.word }

        val blocks = ArrayList<PlanBlock>()

        // A. Sentence construction (+ today's words)
        lessonBlock(BlockKind.SENTENCE, Module.SENTENCE_CONSTRUCTION, levelOf(Skill.SENTENCE), input, data)?.let {
            blocks += it.copy(vocabWords = words,
                detail = it.detail + if (words.isNotEmpty()) " Today's words: ${words.joinToString(", ")}." else "")
        }

        // B. Organizing thoughts, with reading rotated in every third day
        val readingLevel = levelOf(Skill.READING)
        val reading = data.readings
            .filter { it.level.ordinal <= readingLevel.ordinal && it.id !in input.readingsDone }
            .maxByOrNull { it.level.ordinal }
        if (input.epochDay % 3 == 2L && reading != null) {
            blocks += PlanBlock(BlockKind.ORGANIZING, BlockKind.ORGANIZING.minutes, "Read and organize: ${reading.title}",
                "Read the ${reading.kind.lowercase()}, answer the questions, then summarise the main idea and its support in 3–4 sentences.",
                readingId = reading.id)
        } else {
            lessonBlock(BlockKind.ORGANIZING, Module.ORGANIZING_THOUGHTS, levelOf(Skill.ORGANIZING), input, data)?.let { blocks += it }
        }

        // C. Grammar — a rule you recently got wrong comes first
        val weakRuleLesson = input.recentMistakeRuleIds.asSequence()
            .mapNotNull { data.lessonForRule(it) }
            .firstOrNull { it.module == Module.GRAMMAR_IN_PRACTICE && it.level.ordinal <= levelOf(Skill.GRAMMAR).ordinal }
        if (weakRuleLesson != null && input.epochDay % 2 == 0L) {
            blocks += PlanBlock(BlockKind.GRAMMAR, BlockKind.GRAMMAR.minutes, weakRuleLesson.title,
                "Targeted practice: you made mistakes with this recently.", lessonId = weakRuleLesson.id,
                practiceMode = weakRuleLesson.id in input.completedLessons)
        } else {
            lessonBlock(BlockKind.GRAMMAR, Module.GRAMMAR_IN_PRACTICE, levelOf(Skill.GRAMMAR), input, data)?.let { blocks += it }
        }

        // D. Speaking — rotate through the eight topic categories
        val speakLevel = levelOf(Skill.SPEAKING)
        val category = TopicCategory.entries[(input.epochDay % TopicCategory.entries.size).toInt()]
        val candidates = data.speaking.filter { it.level.ordinal <= speakLevel.ordinal }
        val prompt = candidates.filter { it.id !in input.recentSpeakingIds }.let { fresh ->
            fresh.filter { it.topic == category }.maxByOrNull { it.level.ordinal }
                ?: fresh.maxByOrNull { it.level.ordinal }
        } ?: candidates.maxByOrNull { it.level.ordinal }
        if (prompt != null) {
            blocks += PlanBlock(BlockKind.SPEAKING, BlockKind.SPEAKING.minutes, prompt.kind,
                "${prompt.topic.title}: prepare, record, review and repeat.", speakingPromptId = prompt.id,
                vocabWords = words.take(2))
        }

        // E. Mistake revision
        blocks += PlanBlock(BlockKind.MISTAKE_REVISION, BlockKind.MISTAKE_REVISION.minutes, "Mistake revision",
            if (input.dueRevisionKeys.isEmpty()) "Nothing due — review one of your recent mistakes or today's words."
            else "${input.dueRevisionKeys.size.coerceAtMost(8)} item(s) due for review.",
            revisionKeys = input.dueRevisionKeys.take(8))

        return DailyPlan(input.epochDay, blocks)
    }

    private fun <T> rotate(list: List<T>, day: Long): List<T> {
        if (list.isEmpty()) return list
        val k = (day % list.size).toInt()
        return list.drop(k) + list.take(k)
    }

    /** Next unfinished lesson at or below the learner's level; otherwise the weakest completed one for practice. */
    fun nextLesson(module: Module, level: CefrLevel, completed: Set<String>, scores: Map<String, Double>, data: CurriculumData): Pair<Lesson, Boolean>? {
        val available = data.lessons(module).filter { it.level.ordinal <= level.ordinal }
        available.firstOrNull { it.id !in completed }?.let { return it to false }
        val atLevel = available.filter { it.level == level }.ifEmpty { available }
        return atLevel.minByOrNull { scores[it.id] ?: 0.0 }?.let { it to true }
    }

    private fun lessonBlock(kind: BlockKind, module: Module, level: CefrLevel, input: PlannerInput, data: CurriculumData): PlanBlock? {
        val (lesson, practice) = nextLesson(module, level, input.completedLessons, input.lessonScores, data) ?: return null
        val detail = if (practice) "Practice round: strengthen a lesson you have already completed."
        else "${lesson.level.code} · ${lesson.summary}"
        return PlanBlock(kind, kind.minutes, lesson.title, detail, lessonId = lesson.id, practiceMode = practice)
    }
}
