package com.rithik.englishmastery.core.content.a1

import com.rithik.englishmastery.core.content.Ex
import com.rithik.englishmastery.core.model.Lesson
import com.rithik.englishmastery.core.model.MistakeCategory

/**
 * Hand-written A1 practice, stored compactly and appended to lessons by id. One exercise per line:
 *   F|sentence with ___|answer;other answer|why          (fill the gap)
 *   X|wrong sentence|correct;other correct|why            (correct the sentence)
 *   M|question|correct option|wrong|wrong|why             (multiple choice)
 *   A|sentence to arrange                                 (arrange the words)
 *   T|instruction|source|answer;other answer|why          (transform)
 *   C|two sentences|answer;other answer|why               (combine)
 *   O|instruction|first idea;second idea;...|why           (put ideas in order)
 *   D|sentence read aloud;accepted alternative             (listening: dictation)
 *   L|text read aloud|sentence with ___|answer;other|why   (listening: complete the gap)
 *   Q|text read aloud|question|correct|wrong|wrong|why     (listening: comprehension)
 *   W|writing task|model answer|minimum words              (write your own)
 */
internal object A1Bank {

    private val sources: Map<String, List<String>> by lazy {
        (A1GrammarBank1.all + A1GrammarBank2.all + A1GrammarBank3.all + A1GrammarBank4.all + A1GrammarBank5.all + A1SentenceBank.all + A1OrganizingBank.all + A1VocabBank.all + A1VocabBank2.all + A1SentenceBank2.all +
            com.rithik.englishmastery.core.content.a2.A2GrammarBank1.all + com.rithik.englishmastery.core.content.a2.A2GrammarBank2.all + com.rithik.englishmastery.core.content.a2.A2GrammarBank3.all + com.rithik.englishmastery.core.content.a2.A2GrammarBank4.all + com.rithik.englishmastery.core.content.a2.A2GrammarBank5.all)
            .groupBy({ it.first }, { it.second })
    }

    val lessonIds: Set<String> get() = sources.keys

    fun apply(lesson: Lesson): Lesson {
        val blocks = sources[lesson.id] ?: return lesson
        val ex = Ex(lesson.id, lesson.skill, lesson.level, lesson.exercises.firstOrNull()?.category ?: MistakeCategory.STYLE,
            lesson.ruleIds, start = lesson.exercises.size)
        blocks.forEach { parse(ex, it, lesson.id) }
        return lesson.copy(exercises = lesson.exercises + ex.list)
    }

    fun parse(ex: Ex, block: String, where: String) {
        block.trimIndent().lines().map { it.trim() }.filter { it.isNotEmpty() && !it.startsWith("#") }.forEach { line ->
            val p = line.split("|").map { it.trim() }
            fun answers(s: String) = s.split(";").map { it.trim() }.filter { it.isNotEmpty() }.toTypedArray()
            fun need(n: Int) = require(p.size == n) { "$where: expected $n fields: $line" }
            when (p[0]) {
                "F" -> { need(4); ex.fill(p[1], *answers(p[2]), why = p[3]) }
                "X" -> { need(4); ex.fix(p[1], *answers(p[2]), why = p[3]) }
                "M" -> { need(6); ex.mcq(p[1], listOf(p[2], p[3], p[4]), 0, p[5]) }
                "A" -> { need(2); ex.arrange(p[1]) }
                "T" -> { need(5); ex.transform(p[1], p[2], *answers(p[3]), why = p[4]) }
                "C" -> { need(4); ex.combine(p[1], *answers(p[2]), why = p[3]) }
                "O" -> { need(4); ex.order(p[1], answers(p[2]).toList(), p[3]) }
                "D" -> { need(2); val a = answers(p[1]); ex.dictation(a.first(), *a.drop(1).toTypedArray()) }
                "L" -> { need(5); ex.listenFill(p[1], p[2], *answers(p[3]), why = p[4]) }
                "Q" -> { need(7); ex.listenChoice(p[1], p[2], listOf(p[3], p[4], p[5]), 0, p[6]) }
                "P" -> {
                    require(p.size == 4 || p.size == 5) { "$where: expected 4 or 5 fields: $line" }
                    val reqs = mutableListOf<com.rithik.englishmastery.core.model.Requirement>(com.rithik.englishmastery.core.content.minW(p[3].toInt()))
                    if (p.size == 5) {
                        val (label, words) = p[4].split(":", limit = 2).map { it.trim() }
                        reqs += com.rithik.englishmastery.core.content.anyOf(label, *words.split(",").map { it.trim() }.toTypedArray())
                    }
                    ex.paragraph(p[1], p[2], *reqs.toTypedArray())
                }
                "W" -> { need(4); ex.free(p[1], p[2], com.rithik.englishmastery.core.content.minW(p[3].toInt())) }
                else -> error("$where: unknown line type: $line")
            }
        }
    }
}
