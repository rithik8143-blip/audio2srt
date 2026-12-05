package com.rithik.englishmastery.core.content.a2

import com.rithik.englishmastery.core.content.Ex
import com.rithik.englishmastery.core.content.a1.A1Bank
import com.rithik.englishmastery.core.content.a1.A1Readings
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.Exercise
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.ReadingPassage
import com.rithik.englishmastery.core.model.Skill

/**
 * A2 examination bank: items that never appear in lessons. Used by the A2 stage examination
 * and split into 10 fixed mock examinations.
 */
internal object A2ExamBank {

    private fun section(prefix: String, skill: Skill, cat: MistakeCategory, rules: List<String>, lines: String): List<Exercise> {
        val ex = Ex("exam-a2-$prefix", skill, CefrLevel.A2, cat, rules)
        A1Bank.parse(ex, lines, "exam-a2-$prefix")
        return ex.list
    }

    val items: List<Exercise> =
        section("gr", Skill.GRAMMAR, MistakeCategory.TENSES, emptyList(), A2ExamGrammar.LINES) +
            section("sc", Skill.SENTENCE, MistakeCategory.SENTENCE_STRUCTURE, listOf("sentence-basics", "word-order"), A2ExamSkills.SENTENCE) +
            section("ot", Skill.ORGANIZING, MistakeCategory.THOUGHT_ORGANIZATION, listOf("logical-order"), A2ExamSkills.ORGANIZING) +
            section("vo", Skill.VOCABULARY, MistakeCategory.VOCABULARY, emptyList(), A2ExamSkills.VOCABULARY) +
            section("li", Skill.LISTENING, MistakeCategory.VOCABULARY, emptyList(), A2ExamSkills.LISTENING)

    val readings: List<ReadingPassage> = A1Readings.build(A2ExamReadings.all, CefrLevel.A2, "exam-a2-rd-")
}
