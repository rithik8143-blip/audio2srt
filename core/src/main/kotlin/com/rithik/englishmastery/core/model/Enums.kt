package com.rithik.englishmastery.core.model

/** The seven skills the app develops. The first four are the primary skills. */
enum class Skill(val title: String, val primary: Boolean, val short: String) {
    SENTENCE("Sentence Construction", true, "Sentences"),
    ORGANIZING("Organizing Thoughts", true, "Organizing"),
    GRAMMAR("Grammar in Practice", true, "Grammar"),
    SPEAKING("Speaking Fluency", true, "Speaking"),
    VOCABULARY("Vocabulary", false, "Vocabulary"),
    READING("Reading Comprehension", false, "Reading"),
    LISTENING("Listening Comprehension", false, "Listening");

    companion object {
        val primarySkills = entries.filter { it.primary }
        /** Skills that have built-in, automatically scored content. Listening depends on user audio. */
        val assessedSkills = listOf(SENTENCE, ORGANIZING, GRAMMAR, SPEAKING, VOCABULARY, READING)
    }
}

/** Learning modules A–G map one-to-one to skills. */
enum class Module(val letter: Char, val skill: Skill, val title: String, val description: String) {
    SENTENCE_CONSTRUCTION('A', Skill.SENTENCE, "Sentence Construction",
        "Build natural, complete and grammatically correct sentences."),
    ORGANIZING_THOUGHTS('B', Skill.ORGANIZING, "Organizing Thoughts",
        "Plan ideas before you express them: main idea, support, sequence and argument."),
    GRAMMAR_IN_PRACTICE('C', Skill.GRAMMAR, "Grammar in Practice",
        "Grammar taught through real use: when and why each structure is used."),
    SPEAKING_FLUENCY('D', Skill.SPEAKING, "Speaking Fluency",
        "Prepare, record, review and repeat structured speaking tasks."),
    VOCABULARY('E', Skill.VOCABULARY, "Vocabulary Development",
        "Words in context, with collocations, usage and spaced repetition."),
    READING('F', Skill.READING, "Reading Comprehension",
        "From short stories to complex arguments and abstract passages."),
    LISTENING('G', Skill.LISTENING, "Listening Comprehension",
        "Practise with audio files you import from your device.");

    companion object {
        fun forSkill(skill: Skill): Module = entries.first { it.skill == skill }
    }
}

/** The three main learning levels of the app. */
enum class LearningLevel(val title: String, val description: String) {
    BEGINNER("Level 1 — Beginner", "Foundational English: clear, complete basic sentences."),
    INTERMEDIATE("Level 2 — Intermediate", "Independent communication: paragraphs, opinions, stories."),
    ADVANCED("Level 3 — Advanced", "Sophisticated communication: nuance, argument, abstraction.")
}

/** CEFR proficiency levels. Each one is a "stage" of the curriculum. */
enum class CefrLevel(
    val label: String,
    val learningLevel: LearningLevel,
    val monthStart: Int,
    val monthEnd: Int,
) {
    A1("Beginner", LearningLevel.BEGINNER, 1, 2),
    A2("Elementary", LearningLevel.BEGINNER, 3, 5),
    B1("Intermediate", LearningLevel.INTERMEDIATE, 6, 9),
    B2("Upper Intermediate", LearningLevel.INTERMEDIATE, 10, 15),
    C1("Advanced", LearningLevel.ADVANCED, 16, 20),
    C2("Proficient", LearningLevel.ADVANCED, 21, 24);

    val code: String get() = name
    val display: String get() = "$name — $label"
    val estimatedMonths: Int get() = monthEnd - monthStart + 1

    fun next(): CefrLevel? = entries.getOrNull(ordinal + 1)
    fun previous(): CefrLevel? = entries.getOrNull(ordinal - 1)

    companion object {
        fun min(a: CefrLevel, b: CefrLevel) = if (a.ordinal <= b.ordinal) a else b
        fun max(a: CefrLevel, b: CefrLevel) = if (a.ordinal >= b.ordinal) a else b
        fun parse(s: String?): CefrLevel? = entries.firstOrNull { it.name.equals(s, ignoreCase = true) }
    }
}

/** The eight topic categories used across all modules. */
enum class TopicCategory(val title: String) {
    EVERYDAY("Everyday Life and Conversations"),
    CRITICAL_THINKING("Critical Thinking and Logical Reasoning"),
    PHILOSOPHY("Philosophy and Abstract Ideas"),
    PROFESSIONAL("Professional and Workplace Communication"),
    STORYTELLING("Storytelling and Creative Expression"),
    SCIENCE("Science, Technology and Knowledge"),
    DEBATE("Debates, Arguments and Opinions"),
    SOCIAL("Social Situations and Relationships"),
}

/** Categories used to organise the Mistake Library. */
enum class MistakeCategory(val title: String) {
    ARTICLES("Articles"),
    TENSES("Tenses and verb forms"),
    PREPOSITIONS("Prepositions"),
    SENTENCE_STRUCTURE("Sentence structure"),
    WORD_ORDER("Word order"),
    WORD_CHOICE("Word choice"),
    SUBJECT_VERB_AGREEMENT("Subject-verb agreement"),
    SINGULAR_PLURAL("Singular and plural"),
    PRONOUNS("Pronouns"),
    QUESTIONS_NEGATIVES("Questions and negatives"),
    MODALS("Modal verbs"),
    CONDITIONALS("Conditionals"),
    PASSIVE_VOICE("Passive voice"),
    REPORTED_SPEECH("Reported speech"),
    CLAUSES("Clauses and connectors"),
    PUNCTUATION("Punctuation and capitals"),
    VOCABULARY("Vocabulary use"),
    THOUGHT_ORGANIZATION("Thought organization"),
    READING("Reading comprehension"),
    STYLE("Style and naturalness"),
}

enum class ExerciseType(val title: String, val openEnded: Boolean) {
    MULTIPLE_CHOICE("Choose the correct answer", false),
    FILL_BLANK("Complete the sentence", false),
    ARRANGE_WORDS("Arrange the words", false),
    CORRECT_SENTENCE("Correct the sentence", false),
    COMBINE_SENTENCES("Combine the sentences", false),
    TRANSFORM("Transform the sentence", false),
    ORDER_IDEAS("Put the ideas in order", false),
    EXPAND_SENTENCE("Expand the sentence", true),
    REWRITE("Rewrite naturally", true),
    PARAPHRASE("Say it another way", true),
    DESCRIBE("Describe in words", true),
    FREE_SENTENCE("Write your own sentence", true),
    PARAGRAPH("Write a short text", true),
}

enum class Severity { ERROR, STYLE }
