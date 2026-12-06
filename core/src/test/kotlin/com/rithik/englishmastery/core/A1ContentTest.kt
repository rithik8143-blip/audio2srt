package com.rithik.englishmastery.core

import com.rithik.englishmastery.core.content.Curriculum
import com.rithik.englishmastery.core.engine.AssessmentBuilder
import com.rithik.englishmastery.core.engine.CorrectionEngine
import com.rithik.englishmastery.core.engine.DrillGenerator
import com.rithik.englishmastery.core.engine.ErrorPatterns
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.ExerciseType
import com.rithik.englishmastery.core.model.Module
import com.rithik.englishmastery.core.model.Requirement
import com.rithik.englishmastery.core.model.Severity
import com.rithik.englishmastery.core.model.Skill
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test

/** The deep A1 stage: enough words, grammar topics, texts and checked exercises before moving to A2. */
class A1ContentTest {
    private val data = Curriculum.data

    @Test
    fun a1HasDeepCoverage() {
        val words = data.vocabulary.count { it.level == CefrLevel.A1 }
        assertTrue("A1 words: $words", words >= 500)
        val grammar = data.lessons.count { it.level == CefrLevel.A1 && it.module == Module.GRAMMAR_IN_PRACTICE }
        assertTrue("A1 grammar topics: $grammar", grammar >= 20)
        val readings = data.readings.count { it.level == CefrLevel.A1 }
        assertTrue("A1 readings: $readings", readings >= 40)
        val exercises = data.lessons.filter { it.level == CefrLevel.A1 }.sumOf { it.exercises.size }
        val a1 = data.lessons.filter { it.level == CefrLevel.A1 }
        println("A1 COUNTS: non-vocab lesson exercises=" + a1.filter { it.module != Module.VOCABULARY && it.module != Module.READING }.sumOf { it.exercises.size } +
            " reading questions=" + data.readings.filter { it.level == CefrLevel.A1 }.sumOf { it.questions.size } +
            " vocab lesson exercises=" + a1.filter { it.module == Module.VOCABULARY }.sumOf { it.exercises.size } +
            " exam bank=" + (data.examBank.size + data.examReadings.sumOf { it.questions.size }))
        assertTrue("A1 checked exercises: $exercises", exercises >= 1000)
    }

    @Test
    fun drillsAreCheckableAndCorrect() {
        val failures = ArrayList<String>()
        for (t in DrillGenerator.topics) {
            val drills = DrillGenerator.generate(t.ruleId, 60, 7L + t.ruleId.hashCode())
            assertTrue("${t.ruleId}: only ${drills.size} drills", drills.size >= 12)
            for (e in drills) {
                assertTrue(e.id, e.id.startsWith("drill-"))
                assertTrue("${e.id}: unknown rule ${e.ruleIds}", e.ruleIds.all { data.rule(it) != null })
                when (e.type) {
                    ExerciseType.MULTIPLE_CHOICE -> {
                        assertTrue(e.answers.single() in e.options)
                        assertEquals(e.options.size, e.options.toSet().size)
                    }
                    ExerciseType.FILL_BLANK -> assertTrue(e.prompt.contains(CorrectionEngine.BLANK))
                    ExerciseType.ARRANGE_WORDS -> assertTrue(e.pieces.size >= 3)
                    else -> {}
                }
                for (a in e.answers) {
                    val c = CorrectionEngine.check(e, a)
                    if (!c.verdict.countsAsCorrect) failures += "${e.id}: '$a' -> ${c.verdict} ${c.findings.map { it.why }}"
                }
                if (e.type == ExerciseType.CORRECT_SENTENCE && CorrectionEngine.check(e, e.prompt).verdict.countsAsCorrect)
                    failures += "${e.id}: wrong prompt accepted: ${e.prompt}"
                val text = when (e.type) {
                    ExerciseType.FILL_BLANK -> CorrectionEngine.fillSentence(e.prompt, e.answers.first())
                    ExerciseType.MULTIPLE_CHOICE -> null
                    else -> e.answers.first()
                }
                if (text != null) ErrorPatterns.scan(text).hits.filter { it.severity == Severity.ERROR }
                    .forEach { failures += "${e.id}: false alarm '${it.wrong}' [${it.key}] in: $text" }
            }
        }
        if (failures.isNotEmpty()) fail(failures.distinct().take(60).joinToString("\n"))
    }

    @Test
    fun a1StageExamUsesTheSeparateBank() {
        val lessonIds = data.lessons.flatMap { it.exercises }.map { it.id }.toSet()
        assertTrue("exam bank too small: ${data.examBank.size}", data.examBank.size >= 100)
        assertTrue(data.examBank.none { it.id in lessonIds })
        val plan = AssessmentBuilder.stage(data, CefrLevel.A1, emptyMap(), 0L, 5L)
        assertTrue("stage items: ${plan.items.size}", plan.items.size >= 30)
        val outside = plan.items.filter { !it.id.startsWith("exam-a1-") }
        assertTrue("non-bank items in A1 stage exam: ${outside.map { it.id }}", outside.isEmpty())
        assertTrue(plan.items.all { data.exercise(it.id) != null })
        val listening = plan.items.filter { it.skill == com.rithik.englishmastery.core.model.Skill.LISTENING }
        assertTrue("A1 stage exam needs a listening section: ${listening.size}", listening.size >= 5 && listening.all { it.audio != null })
    }

    @Test
    fun handWrittenBankTargetsRealLessons() {
        val ids = data.lessons.map { it.id }.toSet()
        val missing = com.rithik.englishmastery.core.content.a1.A1Bank.lessonIds - ids
        assertTrue("bank lessons not found: $missing", missing.isEmpty())
        val grammar = data.lessons.filter { it.level == CefrLevel.A1 && it.module == Module.GRAMMAR_IN_PRACTICE }
        grammar.forEach { assertTrue("${it.id}: ${it.exercises.size} exercises", it.exercises.size >= 30) }
    }

    @Test
    fun builtInListeningIsSpokenAndChecked() {
        val lessons = data.lessons(Module.LISTENING, CefrLevel.A1)
        assertTrue("listening lessons: ${lessons.size}", lessons.size >= 8)
        val ex = lessons.flatMap { it.exercises }
        assertTrue("listening exercises: ${ex.size}", ex.size >= 100)
        assertTrue(ex.all { !it.audio.isNullOrBlank() && it.skill == com.rithik.englishmastery.core.model.Skill.LISTENING })
        // Dictation never shows the sentence before answering.
        ex.filter { it.type == ExerciseType.DICTATION }.forEach { assertTrue(it.id, it.prompt.isBlank()) }

        val d = ex.first { it.type == ExerciseType.DICTATION && it.answers.first() == "Nice to meet you." }
        assertTrue(CorrectionEngine.check(d, "nice to meet you").verdict.countsAsCorrect)
        assertTrue(!CorrectionEngine.check(d, "Nice to see you.").verdict.countsAsCorrect)
        assertTrue(!CorrectionEngine.check(d, "Nice meet you.").verdict.countsAsCorrect)
        val typo = CorrectionEngine.check(ex.first { it.type == ExerciseType.DICTATION && it.answers.first() == "Thank you very much." }, "Thank you verry much.")
        assertTrue("one-letter slip is a note: ${typo.verdict}", typo.verdict.countsAsCorrect)
        assertTrue("listening misses are not grammar mistakes", typo.errors.isEmpty())
    }

    @Test
    fun realLifeSituationsAreCovered() {
        val lessons = data.lessons(Module.REAL_LIFE, CefrLevel.A1)
        assertTrue("situations: ${lessons.size}", lessons.size >= 12)
        lessons.forEach { l ->
            assertTrue("${l.id}: ${l.exercises.size}", l.exercises.size >= 15)
            assertTrue("${l.id} has no listening", l.exercises.any { it.audio != null })
            assertTrue("${l.id} has no writing", l.exercises.any { it.type.openEnded })
        }
    }

    @Test
    fun a2GrammarIsDeepAndOrdered() {
        val a2 = data.lessons(Module.GRAMMAR_IN_PRACTICE, CefrLevel.A2)
        assertTrue("A2 grammar topics: ${a2.size}", a2.size >= 65)
        assertEquals("orders must be unique", a2.size, a2.map { it.order }.toSet().size)
        a2.filter { it.id.count { c -> c == '-' } > 2 }.forEach { assertTrue("${it.id}: ${it.exercises.size}", it.exercises.size >= 15) }
        assertEquals("gr-a2-past", a2.first().id)
    }

    @Test
    fun a2VocabularyIsUniqueAndTopical() {
        val all = data.vocabulary.map { it.word.lowercase() }
        assertEquals("duplicate words: ${all.groupBy { it }.filter { it.value.size > 1 }.keys}", all.size, all.toSet().size)
        val a2 = data.vocabulary.filter { it.level == CefrLevel.A2 && it.topic.isNotEmpty() }
        assertTrue("A2 topic words: ${a2.size}", a2.size >= 1950)
    }

    @Test
    fun mixedDrillsAreFreshEachTime() {
        val a = DrillGenerator.generate(null, 10, 1L).map { it.prompt }
        val b = DrillGenerator.generate(null, 10, 2L).map { it.prompt }
        assertEquals(10, a.size)
        assertTrue(a != b)
    }

    @Test
    fun a2HasHundredReadingTexts() {
        val a2 = data.readings.filter { it.level == CefrLevel.A2 }
        assertTrue("A2 readings: ${a2.size}", a2.size >= 100)
        val ids = com.rithik.englishmastery.core.content.a2.A2Readings.texts.map { "rd-a2-" + it.id }.toSet()
        assertEquals(100, ids.size)
        a2.filter { it.id in ids }.forEach {
            assertEquals(it.id, 5, it.questions.size)
            assertTrue("${it.id} is short", it.text.split(Regex("\\s+")).size >= 110)
        }
    }

    @Test
    fun a2ListeningAndPronunciation() {
        val lessons = data.lessons(Module.LISTENING, CefrLevel.A2)
        val listening = lessons.filter { it.id.startsWith("li-a2-") }
        val pron = lessons.filter { it.id.startsWith("pr-a2-") }
        assertEquals(60, listening.size)
        assertEquals(25, pron.size)
        (listening + pron).forEach { l ->
            assertTrue("${l.id}: ${l.exercises.size}", l.exercises.size >= 12)
            assertTrue(l.id, l.exercises.all { !it.audio.isNullOrBlank() })
        }
    }

    @Test
    fun a2RealLifeAndWriting() {
        val rl = data.lessons(Module.REAL_LIFE, CefrLevel.A2).filter { it.id.startsWith("rl-a2-") }
        assertEquals(60, rl.size)
        rl.forEach { assertTrue("${it.id}: ${it.exercises.size}", it.exercises.size >= 14) }
        val wr = data.lessons(Module.ORGANIZING_THOUGHTS, CefrLevel.A2).filter { it.id.startsWith("wr-a2-") }
        assertEquals(50, wr.size)
        wr.forEach { l ->
            assertTrue(l.id, l.exercises.size >= 8)
            assertTrue(l.id, l.exercises.count { it.type == com.rithik.englishmastery.core.model.ExerciseType.PARAGRAPH } >= 2)
        }
    }

    @Test
    fun a2SentenceAndOrganizingSteps() {
        val sc = data.lessons(Module.SENTENCE_CONSTRUCTION, CefrLevel.A2)
        val ot = data.lessons(Module.ORGANIZING_THOUGHTS, CefrLevel.A2).filter { it.id.startsWith("ot-a2-") }
        assertTrue("A2 sentence steps: ${sc.size}", sc.size >= 16)
        assertTrue("A2 organizing steps: ${ot.size}", ot.size >= 14)
        (sc + ot).forEach { assertTrue("${it.id}: ${it.exercises.size}", it.exercises.size >= 4) }
        assertEquals(sc.size, sc.map { it.order }.toSet().size)
        assertEquals(ot.size, ot.map { it.order }.toSet().size)
    }

    @Test
    fun examWritingIsScoredWithoutSelfRating() {
        val ce = com.rithik.englishmastery.core.engine.CorrectionEngine
        val open = data.examBank.filter { it.level == CefrLevel.A2 && it.openEnded && it.reference != null }
        assertTrue("open exam tasks: ${open.size}", open.size >= 20)
        // Model answers score as good writing.
        val good = open.map { it to ce.examScore(it, ce.check(it, it.reference!!)) }
        val weak = good.filter { it.second < 0.8 }
        println("AUDIT exam model answers below 0.8: ${weak.size}/${good.size} ${weak.take(5).map { it.first.id to it.second }}")
        assertTrue("model answers below 0.8: ${weak.map { it.first.id }}", weak.size * 10 <= good.size)
        // Paragraphs padded with the required words but about something else score low.
        val paragraphs = open.filter { it.type == ExerciseType.PARAGRAPH }
        val filler = "The volcano erupted at night. Hot lava covered the mountain roads. Scientists measured the ash in the ocean air. The volcano is quiet now."
        val padded = paragraphs.map { ex ->
            val keys = ex.requirements.flatMap {
                when (it) {
                    is Requirement.ContainsAny -> it.words.take(1)
                    is Requirement.ContainsAll -> it.words
                    else -> emptyList()
                }
            }
            ex to ce.examScore(ex, ce.check(ex, (keys.joinToString(" ") + ". " + filler).trim()))
        }
        val high = padded.filter { it.second > 0.3 }
        println("AUDIT off-topic paragraphs above 0.3: ${high.size}/${padded.size} ${high.take(5).map { it.first.id }}")
        assertTrue("off-topic paragraphs accepted: ${high.map { it.first.id }}", high.size * 5 <= padded.size)
    }

    @Test
    fun a2ExamBankAndMocks() {
        val bank = data.examBank.filter { it.level == CefrLevel.A2 }
        assertTrue("A2 exam bank: ${bank.size}", bank.size >= 300)
        assertTrue(com.rithik.englishmastery.core.engine.AssessmentBuilder.hasMocks(data, CefrLevel.A2))
        val mocks = (1..10).map { com.rithik.englishmastery.core.engine.AssessmentBuilder.mock(data, CefrLevel.A2, it) }
        mocks.forEach { m ->
            val skills = m.items.map { it.skill }.toSet()
            assertTrue("mock skills: $skills", skills.containsAll(listOf(Skill.GRAMMAR, Skill.SENTENCE, Skill.ORGANIZING, Skill.VOCABULARY, Skill.LISTENING, Skill.READING)))
            assertTrue("mock size ${m.items.size}", m.items.size >= 40)
            assertEquals(m.items.size, m.items.map { it.id }.toSet().size)
        }
        assertEquals(10, mocks.map { it.items.map { e -> e.id }.toSet() }.toSet().size)
        // The stage exam never reuses mock items, even for a learner who has taken every mock.
        val now = 100L * 86_400_000L
        val mockIds = mocks.flatMap { it.items.map { e -> e.id } }.toSet()
        for (ago in listOf(1L, 5L)) {
            val seen = mockIds.associateWith { now - ago * 86_400_000L }
            val stage = com.rithik.englishmastery.core.engine.AssessmentBuilder.stage(data, CefrLevel.A2, seen, now, 3L)
            assertTrue("stage exam reuses mock items: ${stage.items.count { it.id in mockIds }}", stage.items.none { it.id in mockIds })
            assertTrue(stage.items.any { it.skill == Skill.READING } && stage.items.any { it.skill == Skill.LISTENING })
        }
        val g = com.rithik.englishmastery.core.engine.AssessmentBuilder.grammarTest(data, CefrLevel.A2, emptyMap(), 0L, 1L)
        assertEquals(20, g.items.size)
        val v = com.rithik.englishmastery.core.engine.AssessmentBuilder.vocabularyTest(data, CefrLevel.A2, emptyMap(), 0L, 1L)
        assertEquals(20, v.items.size)
    }

    @Test
    fun b1ExamBankAndMocks() {
        val ab = com.rithik.englishmastery.core.engine.AssessmentBuilder
        val bank = data.examBank.filter { it.level == CefrLevel.B1 }
        val readingQs = data.examReadings.filter { it.level == CefrLevel.B1 }.sumOf { it.questions.size }
        println("AUDIT B1 exam bank: ${bank.size} items + $readingQs reading questions")
        assertTrue("B1 exam questions: ${bank.size + readingQs}", bank.size + readingQs >= 600)
        assertTrue(bank.all { it.id.startsWith("exam-b1-") })
        assertTrue(ab.hasMocks(data, CefrLevel.B1))
        assertEquals(12, ab.mockCount(CefrLevel.B1))
        val mocks = (1..12).map { ab.mock(data, CefrLevel.B1, it) }
        mocks.forEach { m ->
            val skills = m.items.map { it.skill }.toSet()
            assertTrue("mock skills: $skills", skills.containsAll(listOf(Skill.GRAMMAR, Skill.SENTENCE, Skill.ORGANIZING, Skill.VOCABULARY, Skill.LISTENING, Skill.READING)))
            assertTrue("mock size ${m.items.size}", m.items.size >= 40)
            assertEquals(m.items.size, m.items.map { it.id }.toSet().size)
            assertTrue(m.items.all { it.level == CefrLevel.B1 })
        }
        assertEquals(12, mocks.map { it.items.map { e -> e.id }.toSet() }.toSet().size)
        assertEquals(12, mocks.map { m -> m.items.first { it.skill == Skill.READING }.id }.toSet().size)
        val now = 100L * 86_400_000L
        val mockIds = mocks.flatMap { it.items.map { e -> e.id } }.toSet()
        for (ago in listOf(1L, 5L)) {
            val seen = mockIds.associateWith { now - ago * 86_400_000L }
            val stage = ab.stage(data, CefrLevel.B1, seen, now, 3L)
            assertTrue("B1 stage exam reuses mock items: ${stage.items.count { it.id in mockIds }}", stage.items.none { it.id in mockIds })
            assertTrue(stage.items.any { it.skill == Skill.READING } && stage.items.any { it.skill == Skill.LISTENING })
            assertTrue(stage.items.all { it.level == CefrLevel.B1 })
        }
        val ce = com.rithik.englishmastery.core.engine.CorrectionEngine
        val open = bank.filter { it.openEnded && it.reference != null }
        val weak = open.map { it to ce.examScore(it, ce.check(it, it.reference!!)) }.filter { it.second < 0.8 }
        println("AUDIT B1 exam model answers below 0.8: ${weak.map { it.first.id to it.second }}")
        assertTrue("B1 model answers below 0.8: ${weak.map { it.first.id }}", weak.size * 10 <= open.size)
        assertEquals(20, ab.grammarTest(data, CefrLevel.B1, emptyMap(), 0L, 1L).items.size)
        assertEquals(20, ab.vocabularyTest(data, CefrLevel.B1, emptyMap(), 0L, 1L).items.size)
    }

    @Test
    fun b2ExamBankAndMocks() {
        val ab = com.rithik.englishmastery.core.engine.AssessmentBuilder
        val bank = data.examBank.filter { it.level == CefrLevel.B2 }
        val readingQs = data.examReadings.filter { it.level == CefrLevel.B2 }.sumOf { it.questions.size }
        println("AUDIT B2 exam bank: ${bank.size} items + $readingQs reading questions")
        assertTrue("B2 exam questions: ${bank.size + readingQs}", bank.size + readingQs >= 700)
        assertTrue(bank.all { it.id.startsWith("exam-b2-") })
        assertTrue(ab.hasMocks(data, CefrLevel.B2))
        assertEquals(12, ab.mockCount(CefrLevel.B2))
        val mocks = (1..12).map { ab.mock(data, CefrLevel.B2, it) }
        mocks.forEach { m ->
            val skills = m.items.map { it.skill }.toSet()
            assertTrue("mock skills: $skills", skills.containsAll(listOf(Skill.GRAMMAR, Skill.SENTENCE, Skill.ORGANIZING, Skill.VOCABULARY, Skill.LISTENING, Skill.READING)))
            assertTrue("mock size ${m.items.size}", m.items.size >= 40)
            assertEquals(m.items.size, m.items.map { it.id }.toSet().size)
            assertTrue(m.items.all { it.level == CefrLevel.B2 })
        }
        assertEquals(12, mocks.map { it.items.map { e -> e.id }.toSet() }.toSet().size)
        assertEquals(12, mocks.map { m -> m.items.first { it.skill == Skill.READING }.id }.toSet().size)
        val now = 100L * 86_400_000L
        val mockIds = mocks.flatMap { it.items.map { e -> e.id } }.toSet()
        for (ago in listOf(1L, 5L)) {
            val seen = mockIds.associateWith { now - ago * 86_400_000L }
            val stage = ab.stage(data, CefrLevel.B2, seen, now, 3L)
            assertTrue("B2 stage exam reuses mock items: ${stage.items.count { it.id in mockIds }}", stage.items.none { it.id in mockIds })
            assertTrue(stage.items.any { it.skill == Skill.READING } && stage.items.any { it.skill == Skill.LISTENING })
            assertTrue(stage.items.all { it.level == CefrLevel.B2 })
        }
        val ce = com.rithik.englishmastery.core.engine.CorrectionEngine
        val open = bank.filter { it.openEnded && it.reference != null }
        val weak = open.map { it to ce.examScore(it, ce.check(it, it.reference!!)) }.filter { it.second < 0.8 }
        println("AUDIT B2 exam model answers below 0.8: ${weak.map { it.first.id to it.second }}")
        assertTrue("B2 model answers below 0.8: ${weak.map { it.first.id }}", weak.size * 10 <= open.size)
        assertEquals(20, ab.grammarTest(data, CefrLevel.B2, emptyMap(), 0L, 1L).items.size)
        assertEquals(20, ab.vocabularyTest(data, CefrLevel.B2, emptyMap(), 0L, 1L).items.size)
    }

    @Test
    fun a2GrammarTopicsAreDeep() {
        val topics = data.lessons(Module.GRAMMAR_IN_PRACTICE, CefrLevel.A2).filter { it.id.count { c -> c == '-' } > 2 }
        topics.forEach { assertTrue("${it.id}: ${it.exercises.size}", it.exercises.size >= 30) }
        assertEquals(topics.sumOf { it.exercises.size }, topics.flatMap { it.exercises }.map { it.id }.toSet().size)
    }

    @Test
    fun dictationAcceptsDigitsForNumberWords() {
        val e = data.exercise("li-a2-work-intro-1")!!
        assertTrue(CorrectionEngine.check(e, e.answers.first().replace("three", "3")).verdict.countsAsCorrect)
    }
}
