package com.rithik.englishmastery.core.content

import com.rithik.englishmastery.core.engine.CorrectionEngine
import com.rithik.englishmastery.core.engine.TextTools
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.Example
import com.rithik.englishmastery.core.model.Exercise
import com.rithik.englishmastery.core.model.ExerciseType
import com.rithik.englishmastery.core.model.GrammarRule
import com.rithik.englishmastery.core.model.KnownError
import com.rithik.englishmastery.core.model.Lesson
import com.rithik.englishmastery.core.model.LessonSection
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Module
import com.rithik.englishmastery.core.model.Requirement
import com.rithik.englishmastery.core.model.Skill
import com.rithik.englishmastery.core.model.TopicCategory

/* Compact helpers used to author the curriculum. */

internal fun minW(n: Int) = Requirement.MinWords(n)
internal fun maxW(n: Int) = Requirement.MaxWords(n)
internal fun sentences(n: Int) = Requirement.MinSentences(n)
internal fun anyOf(label: String, vararg words: String) = Requirement.ContainsAny(words.toList(), label)
internal fun allOf(label: String, vararg words: String) = Requirement.ContainsAll(words.toList(), label)
internal fun differs(src: String) = Requirement.DiffersFrom(src)
internal fun keeps(label: String, vararg words: String) = Requirement.KeepsWords(words.toList(), label)

/** Common discourse-signal requirements for organizing tasks. */
internal object Signals {
    val reason = anyOf("Gives a reason (because, since, as, so)", "because", "since", "as", "so", "due to", "the reason")
    val example = anyOf("Gives an example (for example, for instance, such as)", "for example", "for instance", "such as", "e.g", "like when", "to illustrate")
    val conclusion = anyOf("Has a conclusion (in conclusion, overall, therefore, so)", "in conclusion", "overall", "therefore", "to sum up", "in short", "that is why", "this shows", "so")
    val sequence = anyOf("Uses sequence words (first, then, after that, finally)", "first", "firstly", "then", "after that", "next", "finally", "later")
    val contrast = anyOf("Shows contrast (however, but, although, on the other hand)", "however", "but", "although", "on the other hand", "whereas", "while", "in contrast")
    val effect = anyOf("Shows a result (so, as a result, therefore, this leads to)", "so", "as a result", "therefore", "this leads to", "consequently", "which means")
    val solution = anyOf("Proposes a solution (should, could, one solution, the answer is)", "should", "could", "one solution", "the solution", "we need to", "it would help")
    val hedge = anyOf("Shows degree of certainty (may, might, perhaps, it seems, likely)", "may", "might", "perhaps", "it seems", "likely", "probably", "to some extent", "arguably", "it is possible")
    val evidence = anyOf("Refers to evidence (research, data, studies, evidence shows)", "research", "data", "study", "studies", "evidence", "statistics", "survey", "experiment")
    val counter = anyOf("Addresses another view (some people argue, critics, however)", "some people", "others", "critics", "opponents", "it could be argued", "on the other hand", "however")
}

internal class Ex(
    private val prefix: String,
    private val skill: Skill,
    private val level: CefrLevel,
    private val cat: MistakeCategory,
    private val rules: List<String>,
    private val topic: TopicCategory? = null,
    start: Int = 0,
) {
    private var n = start
    val list = ArrayList<Exercise>()
    private fun id() = "$prefix-${++n}"

    private fun add(e: Exercise): Exercise { list += e; return e }

    fun mcq(q: String, options: List<String>, correct: Int, why: String, cat: MistakeCategory = this.cat,
            rules: List<String> = this.rules, instruction: String = "Choose the correct answer.", diff: Int = 2) =
        add(Exercise(id(), ExerciseType.MULTIPLE_CHOICE, skill, level, instruction, q, options = options.shuffled(java.util.Random("$prefix-$n|$q".hashCode().toLong())),
            answers = listOf(options[correct]), category = cat, ruleIds = rules, explanation = why, topic = topic, difficulty = diff, strict = true))

    /** [sentence] contains ___ for the blank. */
    fun fill(sentence: String, vararg answers: String, why: String, known: List<Pair<String, String>> = emptyList(),
             cat: MistakeCategory = this.cat, rules: List<String> = this.rules, instruction: String = "Complete the sentence.", hint: String? = null) =
        add(Exercise(id(), ExerciseType.FILL_BLANK, skill, level, instruction, sentence, answers = answers.toList(),
            knownErrors = known.map { KnownError(it.first, it.second, cat, rules.firstOrNull()) },
            category = cat, ruleIds = rules, explanation = why, hint = hint, topic = topic, strict = true))

    fun fix(wrong: String, vararg answers: String, why: String, known: List<Pair<String, String>> = emptyList(),
            cat: MistakeCategory = this.cat, rules: List<String> = this.rules, hint: String? = null) =
        add(Exercise(id(), ExerciseType.CORRECT_SENTENCE, skill, level, "Correct the sentence.", wrong, answers = answers.toList(),
            knownErrors = known.map { KnownError(it.first, it.second, cat, rules.firstOrNull()) },
            category = cat, ruleIds = rules, explanation = why, hint = hint, topic = topic, reference = answers.first()))

    fun arrange(answer: String, vararg alternatives: String, why: String? = null, cat: MistakeCategory = MistakeCategory.WORD_ORDER,
                rules: List<String> = listOf("word-order") + this.rules) =
        add(Exercise(id(), ExerciseType.ARRANGE_WORDS, skill, level, "Arrange the words into a correct sentence.", "",
            answers = listOf(answer) + alternatives, pieces = TextTools.stableShuffle(arrangePieces(answer), answer),
            category = cat, ruleIds = rules.distinct(), explanation = why ?: "Correct order: $answer", topic = topic, reference = answer))

    fun combine(parts: String, vararg answers: String, why: String, hint: String? = null,
                cat: MistakeCategory = MistakeCategory.CLAUSES, rules: List<String> = this.rules) =
        add(Exercise(id(), ExerciseType.COMBINE_SENTENCES, skill, level, "Combine the sentences into one.", parts,
            answers = answers.toList(), category = cat, ruleIds = rules, explanation = why, hint = hint, topic = topic, reference = answers.first()))

    fun transform(instruction: String, source: String, vararg answers: String, why: String, hint: String? = null,
                  known: List<Pair<String, String>> = emptyList(), cat: MistakeCategory = this.cat, rules: List<String> = this.rules) =
        add(Exercise(id(), ExerciseType.TRANSFORM, skill, level, instruction, source, answers = answers.toList(),
            knownErrors = known.map { KnownError(it.first, it.second, cat, rules.firstOrNull()) },
            category = cat, ruleIds = rules, explanation = why, hint = hint, topic = topic, reference = answers.first()))

    fun expand(base: String, reference: String, vararg reqs: Requirement, hint: String? = null, instruction: String = "Expand the sentence with more detail.") =
        add(Exercise(id(), ExerciseType.EXPAND_SENTENCE, skill, level, instruction, base, reference = reference,
            requirements = reqs.toList() + differs(base), category = MistakeCategory.SENTENCE_STRUCTURE, ruleIds = rules, hint = hint, topic = topic))

    fun rewrite(instruction: String, source: String, reference: String, vararg reqs: Requirement, hint: String? = null) =
        add(Exercise(id(), ExerciseType.REWRITE, skill, level, instruction, source, reference = reference,
            requirements = reqs.toList() + differs(source), category = cat, ruleIds = rules, hint = hint, topic = topic))

    fun paraphrase(source: String, reference: String, vararg keep: String, hint: String? = null) =
        add(Exercise(id(), ExerciseType.PARAPHRASE, skill, level, "Express the same idea in a different way.", source, reference = reference,
            requirements = listOf(differs(source)) + (if (keep.isEmpty()) emptyList() else listOf(keeps("Keeps the key ideas", *keep))),
            category = MistakeCategory.STYLE, ruleIds = rules, hint = hint, topic = topic))

    fun describe(situation: String, reference: String, vararg reqs: Requirement, hint: String? = null) =
        add(Exercise(id(), ExerciseType.DESCRIBE, skill, level, "Describe the situation in words.", situation, reference = reference,
            requirements = reqs.toList(), category = MistakeCategory.SENTENCE_STRUCTURE, ruleIds = rules, hint = hint, topic = topic))

    fun free(task: String, reference: String, vararg reqs: Requirement, hint: String? = null, cat: MistakeCategory = this.cat) =
        add(Exercise(id(), ExerciseType.FREE_SENTENCE, skill, level, "Write your own sentence.", task, reference = reference,
            requirements = reqs.toList(), category = cat, ruleIds = rules, hint = hint, topic = topic))

    fun order(instruction: String, ideasInOrder: List<String>, why: String) =
        add(Exercise(id(), ExerciseType.ORDER_IDEAS, skill, level, instruction, "", answers = ideasInOrder,
            pieces = TextTools.stableShuffle(ideasInOrder, ideasInOrder.first()), category = MistakeCategory.THOUGHT_ORGANIZATION,
            ruleIds = listOf("logical-order"), explanation = why, topic = topic))

    /** Listening: the phone reads [sentence] aloud and the learner types it. */
    fun dictation(sentence: String, vararg alternatives: String) =
        add(Exercise(id(), ExerciseType.DICTATION, skill, level, "Listen and type exactly what you hear.", "",
            answers = listOf(sentence) + alternatives, category = MistakeCategory.VOCABULARY, ruleIds = emptyList(),
            explanation = "The speaker said: $sentence", topic = topic, reference = sentence, audio = sentence, strict = true))

    /** Listening: the phone reads [audio] aloud; the learner completes the written gap in [sentence]. */
    fun listenFill(audio: String, sentence: String, vararg answers: String, why: String) =
        add(Exercise(id(), ExerciseType.FILL_BLANK, skill, level, "Listen and complete the sentence.", sentence, answers = answers.toList(),
            category = MistakeCategory.VOCABULARY, ruleIds = emptyList(), explanation = why, topic = topic, strict = true, audio = audio))

    /** Listening: the phone reads [audio] aloud; the learner answers a question about it. */
    fun listenChoice(audio: String, question: String, options: List<String>, correct: Int, why: String) =
        add(Exercise(id(), ExerciseType.MULTIPLE_CHOICE, skill, level, "Listen and choose the answer.", question, options = options.shuffled(java.util.Random("$prefix-$n|$audio".hashCode().toLong())),
            answers = listOf(options[correct]), category = MistakeCategory.READING, ruleIds = emptyList(), explanation = why,
            topic = topic, strict = true, audio = audio))

    fun paragraph(task: String, reference: String, vararg reqs: Requirement, hint: String? = null, topic: TopicCategory? = this.topic,
                  cat: MistakeCategory = MistakeCategory.THOUGHT_ORGANIZATION) =
        add(Exercise(id(), ExerciseType.PARAGRAPH, skill, level, "Write a short text.", task, reference = reference,
            requirements = reqs.toList(), category = cat, ruleIds = rules, hint = hint, topic = topic))

    companion object {
        /** Words of a sentence without the final punctuation, keeping the original capitalisation. */
        fun arrangePieces(answer: String): List<String> =
            answer.trim().trimEnd('.', '!', '?').split(Regex("\\s+")).filter { it.isNotBlank() }
    }
}

internal class LessonBuilder(
    private val id: String,
    private val module: Module,
    private val level: CefrLevel,
) {
    val sections = ArrayList<LessonSection>()
    val exercises = ArrayList<Exercise>()

    /** Examples starting with "✗ " are incorrect; " | " separates an optional note. */
    fun section(heading: String, body: String, vararg examples: String) {
        sections += LessonSection(heading.trim(), body.trimIndent().trim(), examples.map { parseExample(it) })
    }

    fun exercises(cat: MistakeCategory, rules: List<String>, topic: TopicCategory? = null, block: Ex.() -> Unit) {
        val ex = Ex(id, module.skill, level, cat, rules, topic, start = exercises.size)
        ex.block()
        exercises += ex.list
    }

    companion object {
        fun parseExample(s: String): Example {
            val wrong = s.startsWith("✗")
            val body = s.removePrefix("✗").trim()
            val parts = body.split(" | ", limit = 2)
            return Example(parts[0].trim(), !wrong, parts.getOrNull(1)?.trim())
        }
    }
}

internal fun lesson(
    id: String, module: Module, level: CefrLevel, order: Int, title: String, summary: String,
    rules: List<String> = emptyList(), minutes: Int = 15, block: LessonBuilder.() -> Unit,
): Lesson {
    val b = LessonBuilder(id, module, level)
    b.block()
    return Lesson(id, module, level, order, title, summary, b.sections, b.exercises, rules, minutes)
}

internal fun rule(
    id: String, title: String, level: CefrLevel, category: MistakeCategory,
    simple: String, rule: String, correct: List<String>, incorrect: List<Pair<String, String>>,
    application: String, tip: String,
) = GrammarRule(id, title, level, category, simple.trimIndent().trim(), rule.trimIndent().trim(), correct, incorrect, application, tip)

/** Grammar lessons are generated from their rules: explanation, rule, examples, mistakes, application. */
internal fun grammarLesson(
    id: String, level: CefrLevel, order: Int, mainRule: GrammarRule, extraRules: List<GrammarRule> = emptyList(),
    summary: String, cat: MistakeCategory = mainRule.category, block: Ex.() -> Unit,
): Lesson {
    val rules = listOf(mainRule) + extraRules
    return lesson(id, Module.GRAMMAR_IN_PRACTICE, level, order, mainRule.title, summary, rules.map { it.id }, minutes = 10) {
        for (r in rules) {
            val prefix = if (rules.size > 1) "${r.title}: " else ""
            section("${prefix}In simple words", r.simple)
            section("${prefix}The rule", r.rule, *r.correct.toTypedArray())
            section("${prefix}Common mistakes", "Each of these is wrong. Read why.",
                *r.incorrect.map { (w, why) -> "✗ $w | $why" }.toTypedArray())
            section("${prefix}Where you will use it", r.application + "\n\nTip: " + r.tip)
        }
        section("Revision", "After the exercises, any rule you get wrong is added to your Revision Centre and comes back on a spaced schedule until you get it right consistently.")
        exercises(cat, rules.map { it.id }, block = block)
    }
}

internal fun blank(s: String) = s.replace("___", CorrectionEngine.BLANK)
