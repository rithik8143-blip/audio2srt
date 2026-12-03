package com.rithik.englishmastery.core

import com.rithik.englishmastery.core.content.Curriculum
import com.rithik.englishmastery.core.engine.CorrectionEngine
import com.rithik.englishmastery.core.engine.ErrorPatterns
import com.rithik.englishmastery.core.engine.SelfRating
import com.rithik.englishmastery.core.engine.Verdict
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.Exercise
import com.rithik.englishmastery.core.model.ExerciseType
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Requirement
import com.rithik.englishmastery.core.model.Severity
import com.rithik.englishmastery.core.model.Skill
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test

class CorrectionEngineTest {

    private fun errors(s: String) = ErrorPatterns.scan(s).hits.filter { it.severity == Severity.ERROR }

    private fun assertFixed(wrong: String, expected: String) {
        val scan = ErrorPatterns.scan(wrong)
        assertTrue("no error found in '$wrong'", scan.hits.any { it.severity == Severity.ERROR })
        assertEquals("correction of '$wrong'", expected, scan.corrected)
    }

    @Test
    fun detectsCommonLearnerErrors() {
        assertFixed("I go gym.", "I go to the gym.")
        assertFixed("She go to school every day.", "She goes to school every day.")
        assertFixed("He doesn't likes coffee.", "He doesn't like coffee.")
        assertFixed("Does she speaks English?", "Does she speak English?")
        assertFixed("I have 25 years.", "I am 25 years old.")
        assertFixed("Did you went to the party?", "Did you go to the party?")
        assertFixed("I didn't saw him.", "I didn't see him.")
        assertFixed("I am agree with you.", "I agree with you.")
        assertFixed("We discussed about the budget.", "We discussed the budget.")
        assertFixed("I have lived here since five years.", "I have lived here for five years.")
        assertFixed("If it will rain, we will stay home.", "If it rains, we will stay home.")
        assertFixed("He can to swim.", "He can swim.")
        assertFixed("There is many people here.", "There are many people here.")
        assertFixed("I ate a apple.", "I ate an apple.")
        assertFixed("We waited for a hour.", "We waited for an hour.")
        assertFixed("This is more better.", "This is better.")
        assertFixed("I need some informations.", "I need some information.")
        assertFixed("People is friendly here.", "People are friendly here.")
        assertFixed("The man which lives here is kind.", "The man who lives here is kind.")
        assertFixed("I enjoy to cook.", "I enjoy cooking.")
        assertFixed("I want go home.", "I want to go home.")
        assertFixed("I don't know nothing.", "I don't know anything.")
        assertFixed("You should of told me.", "You should have told me.")
        assertFixed("I did a mistake.", "I made a mistake.")
        assertFixed("See you in Monday.", "See you on Monday.")
        assertFixed("One of my friend is a pilot.", "One of my friends is a pilot.")
        assertFixed("i like tea.", "I like tea.")
        assertFixed("He is having a car.", "He has a car.")
        assertFixed("Where do he live?", "Where does he live?")
        assertFixed("They was late.", "They were late.")
    }

    @Test
    fun doesNotRaiseFalseAlarms() {
        val valid = listOf(
            "Does he go to school?", "Let it go.", "What she does needs improvement.", "I have 5 years of experience.",
            "The best thing for you is rest.", "Please make the best of it.", "Can you explain them to me?",
            "She looks good in clothing from that shop.", "This is a research project.", "Many work in factories.",
            "One of my favourite books is Dune.", "There is some news.", "Seeing is believing.", "She is very understanding.",
            "Keep to the left.", "He is considered to be an expert.", "The house needs work.", "Will has a car.",
            "May has 31 days.", "I go home at six.", "Let's go park the car.", "Plan A is better.", "I have an MBA.",
            "It was a one-time offer.", "She was born on the morning of 5 May.", "All he does is talk.",
            "What I did was go home.", "The company is run by volunteers.", "Can you say her name?",
            "We borrowed them from the library.", "If I were you, I would wait.", "I was late.", "It depends on you.",
            "I wish it were true.", "They insisted that he pay.", "Make it work.", "Did it work?", "Why does it matter?",
            "We have a university nearby.", "It's an honest answer.", "He's a European citizen.", "I think it is a useful idea.",
            "He and I went out.", "One of the best is missing.", "The police are here.", "Everyone is welcome.",
            "This is the house where I was born.", "She will have finished by then.", "Could you lend me a pen?",
            "If you will excuse me, I have a meeting.",
        )
        val alarms = valid.filter { errors(it).isNotEmpty() }.map { "$it -> ${errors(it).map { h -> h.key }}" }
        if (alarms.isNotEmpty()) fail("False alarms:\n" + alarms.joinToString("\n"))
    }

    private fun closed(type: ExerciseType, prompt: String, vararg answers: String) = Exercise(
        "t-1", type, Skill.SENTENCE, CefrLevel.B1, "x", prompt, answers = answers.toList(),
        category = MistakeCategory.SENTENCE_STRUCTURE, ruleIds = listOf("compound-sentences"),
    )

    @Test
    fun validAlternativeIsNotMarkedWrong() {
        val ex = closed(ExerciseType.COMBINE_SENTENCES, "It was raining. We stayed at home.", "It was raining, so we stayed at home.")
        val c = CorrectionEngine.check(ex, "Since it was raining, we decided not to go out.")
        assertEquals(Verdict.CANNOT_ASSESS, c.verdict)
        assertTrue(c.needsSelfRating)
    }

    @Test
    fun acceptedAnswerIgnoresCaseAndContractions() {
        val ex = closed(ExerciseType.TRANSFORM, "I like it.", "I do not like it.")
        assertTrue(CorrectionEngine.check(ex, "i don't like it").verdict.countsAsCorrect)
    }

    @Test
    fun unchangedSentenceIsIncorrect() {
        val ex = closed(ExerciseType.CORRECT_SENTENCE, "She go to work by bus.", "She goes to work by bus.")
        val c = CorrectionEngine.check(ex, "She go to work by bus.")
        assertEquals(Verdict.INCORRECT, c.verdict)
        assertTrue(c.findings.any { it.category == MistakeCategory.SUBJECT_VERB_AGREEMENT })
    }

    @Test
    fun singleWordArticleDiffIsDiagnosed() {
        val ex = closed(ExerciseType.CORRECT_SENTENCE, "I saw cat.", "I saw a cat.")
        val c = CorrectionEngine.check(ex, "I saw the cat.")
        assertEquals(Verdict.INCORRECT, c.verdict)
        assertEquals(MistakeCategory.ARTICLES, c.findings.first().category)
    }

    @Test
    fun fillBlankKnownErrorAndSpelling() {
        val ex = Curriculum.data.exercise("gr-a2-past-1")!!
        val wrong = CorrectionEngine.check(ex, "go")
        assertEquals(Verdict.INCORRECT, wrong.verdict)
        assertTrue(wrong.findings.first().why.contains("went"))
        assertEquals("Yesterday I went to the market.", wrong.corrected)
        val full = CorrectionEngine.check(ex, "Yesterday I went to the market.")
        assertTrue("typing the whole sentence should work", full.verdict.countsAsCorrect)
    }

    @Test
    fun openTaskChecksRequirementsAndPatterns() {
        val ex = Exercise("t-open", ExerciseType.EXPAND_SENTENCE, Skill.SENTENCE, CefrLevel.A2, "x", "I go to the gym.",
            reference = "I go to the gym five days a week to improve my strength.",
            requirements = listOf(Requirement.MinWords(9), Requirement.ContainsAny(listOf("because", "to"), "Adds a purpose")),
            category = MistakeCategory.SENTENCE_STRUCTURE)
        val good = CorrectionEngine.check(ex, "I go to the gym every morning because I want to feel stronger.")
        assertEquals(Verdict.NO_ISSUES_FOUND, good.verdict)
        assertTrue(good.needsSelfRating)
        val bad = CorrectionEngine.check(ex, "She go gym.")
        assertEquals(Verdict.NEEDS_WORK, bad.verdict)
        assertTrue(bad.errors.size >= 2)
        assertTrue(CorrectionEngine.applySelfRating(good, SelfRating.MINOR) in 0.7..0.8)
    }

    @Test
    fun orderIdeasPartialCredit() {
        val ex = Curriculum.data.exercise("ot-a2-sequence-1")!!
        val right = ex.answers
        val swapped = listOf(right[1], right[0]) + right.drop(2)
        val c = CorrectionEngine.check(ex, swapped.joinToString("\n"))
        assertEquals(Verdict.INCORRECT, c.verdict)
        assertTrue(c.score > 0.0)
        assertEquals(MistakeCategory.THOUGHT_ORGANIZATION, c.findings.first().category)
    }
}
