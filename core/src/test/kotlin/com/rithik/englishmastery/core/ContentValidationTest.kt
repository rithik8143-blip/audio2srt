package com.rithik.englishmastery.core

import com.rithik.englishmastery.core.content.Curriculum
import com.rithik.englishmastery.core.content.PlacementSection
import com.rithik.englishmastery.core.engine.CorrectionEngine
import com.rithik.englishmastery.core.engine.ErrorPatterns
import com.rithik.englishmastery.core.engine.TextTools
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.ExerciseType
import com.rithik.englishmastery.core.model.LearningLevel
import com.rithik.englishmastery.core.model.Module
import com.rithik.englishmastery.core.model.Severity
import com.rithik.englishmastery.core.model.TopicCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test

class ContentValidationTest {
    private val data = Curriculum.data

    @Test
    fun idsAreUnique() {
        val lessonIds = data.lessons.map { it.id }
        assertEquals("duplicate lesson ids", lessonIds.size, lessonIds.toSet().size)
        val exerciseIds = (data.lessons.flatMap { it.exercises } + data.placement.map { it.exercise }).map { it.id }
        val dupes = exerciseIds.groupingBy { it }.eachCount().filter { it.value > 1 }.keys
        // Reading questions appear both in their passage and in the reading lesson: same object, same id.
        val readingIds = data.readings.flatMap { it.questions }.map { it.id }.toSet()
        assertTrue("duplicate exercise ids: ${dupes - readingIds}", (dupes - readingIds).isEmpty())
        val ruleIds = data.rules.map { it.id }
        assertEquals("duplicate rule ids", ruleIds.size, ruleIds.toSet().size)
    }

    @Test
    fun everyReferencedRuleExists() {
        val known = data.rules.map { it.id }.toSet()
        val referenced = data.allExercises.flatMap { it.ruleIds } + data.lessons.flatMap { it.ruleIds } +
            ErrorPatterns.referencedRuleIds + Curriculum.engineRuleIds +
            data.allExercises.flatMap { e -> e.knownErrors.mapNotNull { it.ruleId } }
        val missing = referenced.toSet() - known
        assertTrue("missing rules: $missing", missing.isEmpty())
    }

    @Test
    fun everyModuleHasLessonsAtEveryLevel() {
        for (m in Module.entries.filter { it != Module.LISTENING && it != Module.REAL_LIFE }) {
            for (l in CefrLevel.entries) {
                assertTrue("${m.title} has no lesson at $l", data.lessons(m, l).isNotEmpty())
            }
        }
    }

    @Test
    fun everyLessonHasContentAndExercises() {
        for (l in data.lessons) {
            assertTrue("${l.id} has no sections", l.sections.isNotEmpty())
            assertTrue("${l.id} has no exercises", l.exercises.isNotEmpty())
        }
    }

    @Test
    fun exercisesAreWellFormed() {
        for (e in data.allExercises) {
            when (e.type) {
                ExerciseType.MULTIPLE_CHOICE -> {
                    assertTrue("${e.id}: answer not in options", e.answers.single() in e.options)
                    assertEquals("${e.id}: duplicate options", e.options.size, e.options.toSet().size)
                }
                ExerciseType.FILL_BLANK -> {
                    assertTrue("${e.id}: no blank", e.prompt.contains(CorrectionEngine.BLANK))
                    assertTrue("${e.id}: no answers", e.answers.isNotEmpty())
                }
                ExerciseType.ARRANGE_WORDS -> assertTrue("${e.id}: no pieces", e.pieces.size >= 3)
                ExerciseType.ORDER_IDEAS -> assertEquals("${e.id}: pieces", e.answers.toSet(), e.pieces.toSet())
                ExerciseType.CORRECT_SENTENCE, ExerciseType.COMBINE_SENTENCES, ExerciseType.TRANSFORM ->
                    assertTrue("${e.id}: no answers", e.answers.isNotEmpty())
                else -> assertTrue("${e.id}: open task without a reference", !e.reference.isNullOrBlank())
            }
        }
    }

    /** The engine must accept every answer the content itself says is correct. */
    @Test
    fun acceptedAnswersAreMarkedCorrect() {
        val failures = ArrayList<String>()
        for (e in data.allExercises) {
            val answer = when (e.type) {
                ExerciseType.ORDER_IDEAS -> e.answers.joinToString("\n")
                ExerciseType.MULTIPLE_CHOICE, ExerciseType.FILL_BLANK, ExerciseType.ARRANGE_WORDS,
                ExerciseType.CORRECT_SENTENCE, ExerciseType.COMBINE_SENTENCES, ExerciseType.TRANSFORM, ExerciseType.DICTATION -> e.answers.first()
                else -> continue
            }
            for (a in if (e.type == ExerciseType.ORDER_IDEAS) listOf(answer) else e.answers.ifEmpty { listOf(answer) }) {
                val c = CorrectionEngine.check(e, a)
                if (!c.verdict.countsAsCorrect) failures += "${e.id}: '$a' -> ${c.verdict} ${c.findings.map { it.why }}"
            }
        }
        if (failures.isNotEmpty()) fail(failures.joinToString("\n"))
    }

    /** The original incorrect sentences must not be accepted as correct. */
    @Test
    fun incorrectPromptsAreNotAccepted() {
        val failures = data.allExercises.filter { it.type == ExerciseType.CORRECT_SENTENCE }
            .filter { CorrectionEngine.check(it, it.prompt).verdict.countsAsCorrect }
            .map { it.id }
        assertTrue("prompts accepted as correct: $failures", failures.isEmpty())
    }

    /**
     * False-alarm regression test: run the error library over every sentence the content
     * presents as correct English. None of them may be flagged as an error.
     */
    @Test
    fun noFalseAlarmsOnCorrectContent() {
        val texts = ArrayList<Pair<String, String>>()
        for (e in data.allExercises) {
            if (e.type != ExerciseType.MULTIPLE_CHOICE && e.type != ExerciseType.FILL_BLANK) e.answers.forEach { texts += e.id to it }
            if (e.type == ExerciseType.FILL_BLANK) texts += e.id to CorrectionEngine.fillSentence(e.prompt, e.answers.first())
            e.reference?.let { texts += e.id to it }
        }
        data.rules.forEach { r -> r.correct.forEach { texts += r.id to it } }
        data.lessons.forEach { l -> l.sections.forEach { s -> s.examples.filter { it.correct }.forEach { texts += l.id to it.text } } }
        data.readings.forEach { texts += it.id to it.text }
        data.vocabulary.forEach { texts += it.word to it.example }

        val failures = texts.flatMap { (id, t) ->
            ErrorPatterns.scan(t).hits.filter { it.severity == Severity.ERROR }.map { "$id: '${it.wrong}' -> '${it.right}' [${it.key}] in: $t" }
        }
        if (failures.isNotEmpty()) fail("False alarms:\n" + failures.joinToString("\n"))
    }

    @Test
    fun topicsCoverAllCategoriesAtThreeLevels() {
        for (c in TopicCategory.entries) {
            val triples = data.topics.filter { it.category == c }
            assertTrue("no topic for $c", triples.isNotEmpty())
            assertTrue(triples.all { it.beginner.isNotBlank() && it.intermediate.isNotBlank() && it.advanced.isNotBlank() })
        }
    }

    @Test
    fun vocabularyExamplesContainTheWord() {
        for (w in data.vocabulary) {
            val ok = if (w.word.contains(' ')) w.example.lowercase().contains(w.word.lowercase())
                else TextTools.words(w.example).any { it.startsWith(w.word.lowercase()) }
            assertTrue("${w.word}: example lacks the word", ok)
            assertTrue("${w.word}: no collocations", w.collocations.isNotEmpty())
        }
    }

    @Test
    fun placementCoversEveryLevel() {
        for (s in listOf(PlacementSection.GRAMMAR, PlacementSection.VOCABULARY, PlacementSection.SENTENCE, PlacementSection.ORGANIZING)) {
            val levels = data.placement.filter { it.section == s }.map { it.exercise.level }.toSet()
            assertEquals("$s should cover all levels", CefrLevel.entries.toSet(), levels)
        }
        assertTrue(data.placement.any { it.section == PlacementSection.READING })
        assertTrue(data.placement.any { it.section == PlacementSection.WRITING })
    }

    @Test
    fun printContentSummary() {
        println("Lessons: ${data.lessons.size}; exercises: ${data.allExercises.size}; rules: ${data.rules.size}; words: ${data.vocabulary.size}; readings: ${data.readings.size}; placement items: ${data.placement.size}")
        for (m in Module.entries) println("  ${m.title}: " + CefrLevel.entries.joinToString { l -> "$l=${data.lessons(m, l).size}" })
    }

    @Test
    fun correctOptionIsNotAlwaysInTheSamePlace() {
        val mcq = (data.allExercises + data.placement.map { it.exercise }).filter { it.type == ExerciseType.MULTIPLE_CHOICE && it.options.size >= 3 }
        for (pos in 0..2) {
            val share = mcq.count { it.options.indexOf(it.answers.first()) == pos }.toDouble() / mcq.size
            assertTrue("correct option is at position ${pos + 1} in ${(share * 100).toInt()}% of questions", share in 0.2..0.47)
        }
    }
}
