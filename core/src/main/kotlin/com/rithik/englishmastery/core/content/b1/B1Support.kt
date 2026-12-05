package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a1.A1Bank
import com.rithik.englishmastery.core.content.grammarLesson
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.GrammarRule
import com.rithik.englishmastery.core.model.Lesson

/**
 * One B1 grammar topic (syllabus number [number], 1–75): its rule (explanation) and its hand-written
 * exercises in the A1Bank line format. The seven original B1 lessons stay in GrammarLessons as overviews.
 */
internal class B1Topic(val id: String, val number: Int, val rule: GrammarRule, val summary: String, val lines: String)

internal fun b1Lesson(t: B1Topic): Lesson =
    grammarLesson(t.id, CefrLevel.B1, 10 + t.number, t.rule, summary = t.summary) { A1Bank.parse(this, t.lines, t.id) }

/** All B1 grammar topics written so far. */
internal object B1Grammar {
    private val groups = listOf(B1GrammarPerfect.topics, B1GrammarPast.topics, B1GrammarFuture.topics, B1GrammarConditionals.topics, B1GrammarModals1.topics, B1GrammarModals2.topics, B1GrammarPassive.topics, B1GrammarReported.topics, B1GrammarClauses.topics, B1GrammarPatterns.topics, B1GrammarLinking.topics)
    val rules: List<GrammarRule> = B1GrammarPerfect.rules + B1GrammarPast.rules + B1GrammarFuture.rules + B1GrammarConditionals.rules + B1GrammarModals1.rules + B1GrammarModals2.rules + B1GrammarPassive.rules + B1GrammarReported.rules + B1GrammarClauses.rules + B1GrammarPatterns.rules + B1GrammarLinking.rules
    val lessons: List<Lesson> = groups.flatten().sortedBy { it.number }.map { b1Lesson(it) }
}
