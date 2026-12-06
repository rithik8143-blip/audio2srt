package com.rithik.englishmastery.core

import com.rithik.englishmastery.core.content.Curriculum
import com.rithik.englishmastery.core.engine.CorrectionEngine
import com.rithik.englishmastery.core.engine.TextTools
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.Exercise
import com.rithik.englishmastery.core.model.ExerciseType
import com.rithik.englishmastery.core.model.Module
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Quality gate that runs on every push for every level that has content: answer keys, distractors,
 * wrong prompts, model answers, duplicates (also against lower levels) and rule levels.
 * Prints "AUDIT" lines with the numbers; fails on problems in A1, A2 and B1.
 */
class LevelQualityTest {
    private val data = Curriculum.data
    private val gated = listOf(CefrLevel.A1, CefrLevel.A2, CefrLevel.B1, CefrLevel.B2)
    private fun out(s: String) = println("AUDIT $s")

    /** The original starter lessons (kept as overviews) are older than this gate; everything new must pass it. */
    private val starter = (com.rithik.englishmastery.core.content.SentenceLessons.all + com.rithik.englishmastery.core.content.OrganizingLessons.all +
        com.rithik.englishmastery.core.content.GrammarLessons.all + com.rithik.englishmastery.core.content.VocabularyContent.lessons +
        com.rithik.englishmastery.core.content.ReadingContent.lessons).map { it.id }.toSet()
    private fun isStarter(e: Exercise) = starter.any { e.id.startsWith("$it-") }

    private fun items(level: CefrLevel): List<Exercise> =
        data.lessons.filter { it.level == level }.flatMap { it.exercises } + data.examBank.filter { it.level == level } +
            data.examReadings.filter { it.level == level }.flatMap { it.questions }

    @Test
    fun contractionsWithHasAndHad() {
        fun same(a: String, b: String) = assertEquals("$a / $b", TextTools.normalize(b), TextTools.normalize(a))
        same("She's worked here for years.", "She has worked here for years.")
        same("He's already left.", "He has already left.")
        same("It's been raining.", "It has been raining.")
        same("He's tired.", "He is tired.")
        same("She's married.", "She is married.")
        same("It's raining.", "It is raining.")
        same("I'd already eaten.", "I had already eaten.")
        same("I'd like a tea.", "I would like a tea.")
        same("You'd better go.", "You had better go.")
        same("They'd never seen snow.", "They had never seen snow.")
    }

    @Test
    fun answerKeysDistractorsAndModels() {
        val problems = ArrayList<String>()
        val info = ArrayList<String>()  // older A1 / A2 open tasks: reported, not gated
        for (level in gated) {
            val ex = items(level)
            var keys = 0; var distract = 0; var prompts = 0; var models = 0
            for (e in ex) {
                if (e.openEnded) {
                    // Vocabulary 'own sentence' tasks must differ from the example, so the example can't be their model.
                    if (e.requirements.any { it is com.rithik.englishmastery.core.model.Requirement.DiffersFrom }) continue
                    val r = e.reference ?: continue
                    val c = CorrectionEngine.check(e, r)
                    // CANNOT_ASSESS is by design for some open tasks (the learner compares with the model answer).
                    if (!c.verdict.countsAsCorrect && c.verdict != com.rithik.englishmastery.core.engine.Verdict.CANNOT_ASSESS) {
                        models++; (if (level.ordinal >= CefrLevel.B1.ordinal && !isStarter(e)) problems else info) += "$level MODEL-REJECTED ${e.id} ${c.verdict} unmet=${c.requirementChecks.filter { !it.met }.map { it.requirement.label }} findings=${c.findings.map { it.why.take(40) }}: ${r.take(60)}"
                    }
                    continue
                }
                if (e.type == ExerciseType.ORDER_IDEAS) {
                    if (!CorrectionEngine.check(e, e.answers.joinToString("\n")).verdict.countsAsCorrect) { keys++; problems += "$level ORDER-KEY ${e.id}" }
                    continue
                }
                for (a in e.answers) if (!CorrectionEngine.check(e, a).verdict.countsAsCorrect) { keys++; problems += "$level KEY-REJECTED ${e.id} '$a'" }
                if (e.type == ExerciseType.MULTIPLE_CHOICE) for (o in e.options - e.answers.toSet())
                    if (CorrectionEngine.check(e, o).verdict.countsAsCorrect) { distract++; problems += "$level DISTRACTOR ${e.id} '$o'" }
                if (e.type == ExerciseType.CORRECT_SENTENCE && CorrectionEngine.check(e, e.prompt).verdict.countsAsCorrect) { prompts++; problems += "$level WRONG-PROMPT ${e.id}" }
            }
            out("$level items=${ex.size} keyRejected=$keys distractorAccepted=$distract wrongPromptAccepted=$prompts modelRejected=$models")
        }
        problems.take(40).forEach { out("  $it") }
        info.take(15).forEach { out("  (info) $it") }
        assertTrue("${problems.size} problems: ${problems.take(10)}", problems.isEmpty())
    }

    private fun key(e: Exercise): String {
        fun n(s: String) = TextTools.normalize(s)
        val generic = e.prompt.length < 40 && (e.prompt.startsWith("Choose") || e.prompt.startsWith("Which") || e.prompt.isBlank())
        return e.type.name + "|" + (if (generic) "" else n(e.prompt)) + "|" + n(e.answers.firstOrNull() ?: e.reference ?: "") + "|" + n(e.audio ?: "")
    }

    @Test
    fun noDuplicatesWithinB1OrAgainstLowerLevels() {
        val b1 = data.lessons.filter { it.level == CefrLevel.B1 && it.exercises.isNotEmpty() && it.id !in starter }
            .flatMap { it.exercises } + data.examBank.filter { it.level == CefrLevel.B1 }
        val lower = data.lessons.filter { it.level.ordinal < CefrLevel.B1.ordinal }.flatMap { it.exercises } +
            data.examBank.filter { it.level.ordinal < CefrLevel.B1.ordinal }
        val lowerKeys = lower.map { key(it) }.toSet()
        val within = b1.groupBy { key(it) }.filter { it.value.size > 1 }
        val against = b1.filter { key(it) in lowerKeys }
        out("B1 duplicates: within=${within.size} againstA1A2=${against.size}")
        within.entries.take(40).forEach { out("  DUP ${it.value.map { e -> e.id }}") }
        against.take(40).forEach { out("  DUP-LOWER ${it.id}: ${it.prompt.take(60)}") }
        assertTrue("B1 duplicates: within=${within.keys.take(5)} lower=${against.map { it.id }.take(5)}", within.isEmpty() && against.isEmpty())
    }

    @Test
    fun b1GrammarTopicsAreFullAndAtLevel() {
        val topics = data.lessons.filter { it.level == CefrLevel.B1 && it.module == Module.GRAMMAR_IN_PRACTICE && it.order > 10 }
        out("B1 grammar topics written=${topics.size} exercises=${topics.sumOf { it.exercises.size }}")
        topics.forEach { assertTrue("${it.id} has ${it.exercises.size} exercises", it.exercises.size >= 40) }
        assertEquals("topic numbers unique", topics.size, topics.map { it.order }.toSet().size)
        val ruleLevel = data.rules.associate { it.id to it.level }
        val above = data.lessons.filter { it.level == CefrLevel.B1 }
            .flatMap { l -> (l.ruleIds + l.exercises.flatMap { it.ruleIds }).map { l.id to it } }
            .filter { (_, r) -> (ruleLevel[r]?.ordinal ?: 0) > CefrLevel.B1.ordinal }.distinct()
        assertTrue("B1 lessons use rules above B1: $above", above.isEmpty())
        val ids = data.rules.map { it.id }
        assertEquals("rule ids unique: ${ids.groupBy { it }.filter { it.value.size > 1 }.keys}", ids.size, ids.toSet().size)
    }

    @Test
    fun noDuplicatesWithinB2OrAgainstLowerLevels() {
        val b2 = data.lessons.filter { it.level == CefrLevel.B2 && it.exercises.isNotEmpty() && it.id !in starter }
            .flatMap { it.exercises } + data.examBank.filter { it.level == CefrLevel.B2 }
        val lower = data.lessons.filter { it.level.ordinal < CefrLevel.B2.ordinal }.flatMap { it.exercises } +
            data.examBank.filter { it.level.ordinal < CefrLevel.B2.ordinal }
        val lowerKeys = lower.map { key(it) }.toSet()
        val within = b2.groupBy { key(it) }.filter { it.value.size > 1 }
        val against = b2.filter { key(it) in lowerKeys }
        out("B2 duplicates: within=${within.size} againstA1B1=${against.size}")
        within.entries.take(40).forEach { out("  B2DUP ${it.value.map { e -> e.id }}") }
        against.take(40).forEach { out("  B2DUP-LOWER ${it.id}: ${it.prompt.take(60)}") }
        assertTrue("B2 duplicates: within=${within.keys.take(5)} lower=${against.map { it.id }.take(5)}", within.isEmpty() && against.isEmpty())
    }

    @Test
    fun b2GrammarTopicsAreFullAndAtLevel() {
        val topics = data.lessons.filter { it.level == CefrLevel.B2 && it.module == Module.GRAMMAR_IN_PRACTICE && it.order > 10 }
        out("B2 grammar topics written=${topics.size} exercises=${topics.sumOf { it.exercises.size }}")
        topics.forEach { assertTrue("${it.id} has ${it.exercises.size} exercises", it.exercises.size >= 44) }
        assertEquals("B2 topic numbers unique", topics.size, topics.map { it.order }.toSet().size)
        val ruleLevel = data.rules.associate { it.id to it.level }
        val above = data.lessons.filter { it.level == CefrLevel.B2 }
            .flatMap { l -> (l.ruleIds + l.exercises.flatMap { it.ruleIds }).map { l.id to it } }
            .filter { (_, r) -> (ruleLevel[r]?.ordinal ?: 0) > CefrLevel.B2.ordinal }.distinct()
        assertTrue("B2 lessons use rules above B2: $above", above.isEmpty())
    }
}
