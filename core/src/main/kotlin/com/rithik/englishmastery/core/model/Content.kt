package com.rithik.englishmastery.core.model

/** A requirement an open-ended answer is checked against. Every check is transparent to the learner. */
sealed class Requirement {
    abstract val label: String

    data class MinWords(val count: Int) : Requirement() {
        override val label get() = "At least $count words"
    }
    data class MaxWords(val count: Int) : Requirement() {
        override val label get() = "No more than $count words"
    }
    data class MinSentences(val count: Int) : Requirement() {
        override val label get() = "At least $count sentences"
    }
    /** At least one of [words] (word or phrase) appears. */
    data class ContainsAny(val words: List<String>, override val label: String) : Requirement()
    /** Every phrase in [words] appears. */
    data class ContainsAll(val words: List<String>, override val label: String) : Requirement()
    /** The answer must not be a copy of the source. */
    data class DiffersFrom(val source: String) : Requirement() {
        override val label get() = "Use your own wording (not a copy of the original)"
    }
    /** The answer keeps the key content words of the source. */
    data class KeepsWords(val words: List<String>, override val label: String) : Requirement()
}

/** An exercise-specific wrong answer with a precise diagnosis. Matched after normalisation. */
data class KnownError(
    val answer: String,
    val why: String,
    val category: MistakeCategory,
    val ruleId: String? = null,
)

data class Exercise(
    val id: String,
    val type: ExerciseType,
    val skill: Skill,
    val level: CefrLevel,
    /** Instruction shown above the task. */
    val instruction: String,
    /** The task content: a sentence to correct, a sentence with a blank, a question, a situation... */
    val prompt: String,
    val options: List<String> = emptyList(),
    /** Accepted answers. For MULTIPLE_CHOICE this is the correct option text. For ORDER_IDEAS: the ideas in the correct order. */
    val answers: List<String> = emptyList(),
    /** For ARRANGE_WORDS / ORDER_IDEAS: the pieces in display order. */
    val pieces: List<String> = emptyList(),
    /** Model answer for open tasks and explanation anchor for closed ones. */
    val reference: String? = null,
    val requirements: List<Requirement> = emptyList(),
    val knownErrors: List<KnownError> = emptyList(),
    val ruleIds: List<String> = emptyList(),
    val category: MistakeCategory,
    val hint: String? = null,
    /** Shown after answering: why the right answer is right. */
    val explanation: String? = null,
    val topic: TopicCategory? = null,
    /** 1 (easy) .. 5 (hard) relative to its CEFR level. */
    val difficulty: Int = 2,
    /** Strict exercises have one fixed answer form (e.g. a single missing word). */
    val strict: Boolean = false,
) {
    val openEnded: Boolean get() = type.openEnded
}

data class Example(val text: String, val correct: Boolean = true, val note: String? = null)

data class LessonSection(
    val heading: String,
    val body: String,
    val examples: List<Example> = emptyList(),
)

data class Lesson(
    val id: String,
    val module: Module,
    val level: CefrLevel,
    val order: Int,
    val title: String,
    val summary: String,
    val sections: List<LessonSection>,
    val exercises: List<Exercise>,
    val ruleIds: List<String> = emptyList(),
    val estimatedMinutes: Int = 15,
) {
    val skill: Skill get() = module.skill
}

/**
 * A grammar or construction rule. Grammar concepts in Module C are taught directly from these,
 * and the correction engine links every diagnosed mistake to one.
 */
data class GrammarRule(
    val id: String,
    val title: String,
    val level: CefrLevel,
    val category: MistakeCategory,
    /** 1. Simple explanation. */
    val simple: String,
    /** 2. The rule. */
    val rule: String,
    /** 3. Correct examples. */
    val correct: List<String>,
    /** 4+5. Incorrect examples with the explanation of each mistake (wrong -> why). */
    val incorrect: List<Pair<String, String>>,
    /** 7. Real-life application: where you will use this. */
    val application: String,
    /** Memorable learning tip. */
    val tip: String,
)

data class VocabWord(
    val word: String,
    val partOfSpeech: String,
    val level: CefrLevel,
    val meaning: String,
    val example: String,
    val usage: String,
    val synonyms: List<String>,
    val antonyms: List<String>,
    val collocations: List<String>,
    val related: List<String>,
    val application: String,
    val domain: VocabDomain,
)

enum class VocabDomain(val title: String) {
    EVERYDAY("Everyday"), PROFESSIONAL("Professional"), ACADEMIC("Academic"),
    ANALYTICAL("Analytical"), ADVANCED("Advanced")
}

data class ReadingPassage(
    val id: String,
    val level: CefrLevel,
    val title: String,
    val kind: String,
    val topic: TopicCategory,
    val text: String,
    val questions: List<Exercise>,
)

data class SpeakingPrompt(
    val id: String,
    val level: CefrLevel,
    val topic: TopicCategory,
    val kind: String,
    val prompt: String,
    val prepNotes: List<String>,
    val targetSeconds: Int,
    val modelAnswer: String,
    val usefulLanguage: List<String>,
)

/** A topic with beginner, intermediate and advanced versions, used across modules. */
data class TopicTriple(
    val id: String,
    val category: TopicCategory,
    val beginner: String,
    val intermediate: String,
    val advanced: String,
) {
    fun forLevel(level: CefrLevel): String = when (level.learningLevel) {
        LearningLevel.BEGINNER -> beginner
        LearningLevel.INTERMEDIATE -> intermediate
        LearningLevel.ADVANCED -> advanced
    }
}

/** An organisation framework, e.g. Point → Explanation → Example → Conclusion. */
data class Framework(
    val id: String,
    val name: String,
    val steps: List<String>,
    val whenToUse: String,
    val signals: Map<String, List<String>>,
)
