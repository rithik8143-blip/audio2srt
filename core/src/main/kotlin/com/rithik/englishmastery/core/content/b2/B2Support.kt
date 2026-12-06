package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.a1.A1Bank
import com.rithik.englishmastery.core.content.grammarLesson
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.GrammarRule
import com.rithik.englishmastery.core.model.Lesson

/**
 * One B2 grammar topic (syllabus number [number], 1–80): its rule (explanation) and its hand-written
 * exercises in the A1Bank line format. The six original B2 lessons stay in GrammarLessons as overviews.
 *
 * Syllabus: A tenses and time (1–9) · B hypothetical meaning (10–19) · C modals (20–28) · D passive and causative (29–36)
 * · E reporting (37–41) · F clauses (42–52) · G emphasis, ellipsis and tags (53–57) · H nouns and modifiers (58–66)
 * · I verb patterns (67–73) · J discourse and register (74–80).
 */
internal class B2Topic(val id: String, val number: Int, val rule: GrammarRule, val summary: String, val lines: String)

internal fun b2Lesson(t: B2Topic): Lesson =
    grammarLesson(t.id, CefrLevel.B2, 10 + t.number, t.rule, summary = t.summary) { A1Bank.parse(this, t.lines, t.id) }

/** All B2 grammar topics written so far. */
internal object B2Grammar {
    private val groups: List<List<B2Topic>> = listOf(B2GrammarTenses.topics, B2GrammarHypothetical.topics, B2GrammarModals.topics, B2GrammarPassive.topics, B2GrammarReporting.topics, B2GrammarClauses.topics, B2GrammarEmphasis.topics, B2GrammarNouns.topics, B2GrammarPatterns.topics, B2GrammarDiscourse.topics)
    val rules: List<GrammarRule> = B2GrammarTenses.rules + B2GrammarHypothetical.rules + B2GrammarModals.rules + B2GrammarPassive.rules + B2GrammarReporting.rules + B2GrammarClauses.rules + B2GrammarEmphasis.rules + B2GrammarNouns.rules + B2GrammarPatterns.rules + B2GrammarDiscourse.rules
    val lessons: List<Lesson> = groups.flatten().sortedBy { it.number }.map { b2Lesson(it) }
}
