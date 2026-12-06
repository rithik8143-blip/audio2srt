package com.rithik.englishmastery.core

import com.rithik.englishmastery.core.content.Curriculum
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.Exercise
import com.rithik.englishmastery.core.model.ExerciseType
import com.rithik.englishmastery.core.model.Module
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Structural audit of every B2 lesson and exam item: explanations, examples, exercise shape,
 * lesson order and difficulty spread. Prints "B2AUDIT" lines and fails on structural problems.
 */
class B2AuditTest {
    private val data = Curriculum.data
    /** The original starter overview lessons predate this gate (as in LevelQualityTest); everything written for B2 must pass it. */
    private val starter = (com.rithik.englishmastery.core.content.SentenceLessons.all + com.rithik.englishmastery.core.content.OrganizingLessons.all +
        com.rithik.englishmastery.core.content.GrammarLessons.all + com.rithik.englishmastery.core.content.VocabularyContent.lessons +
        com.rithik.englishmastery.core.content.ReadingContent.lessons).map { it.id }.toSet()
    private val b2 = data.lessons.filter { it.level == CefrLevel.B2 && it.id !in starter }
    private fun out(s: String) = println("B2AUDIT $s")

    private fun shapeProblems(e: Exercise): List<String> {
        val p = ArrayList<String>()
        fun bad(s: String) { p += "${e.id} $s" }
        if (e.instruction.isBlank()) bad("blank instruction")
        if (!e.type.openEnded && e.explanation.isNullOrBlank()) bad("no explanation")
        when (e.type) {
            ExerciseType.MULTIPLE_CHOICE -> {
                if (e.options.size < 3) bad("only ${e.options.size} options")
                if (e.answers.isEmpty() || e.answers.any { it !in e.options }) bad("answer not among options")
                if (e.options.map { it.trim().lowercase() }.toSet().size != e.options.size) bad("options not distinct")
                if (e.prompt.isBlank() && e.audio.isNullOrBlank()) bad("blank question")
            }
            ExerciseType.FILL_BLANK -> {
                val blanks = Regex("_{3,}").findAll(e.prompt).count()
                if (blanks != 1) bad("$blanks blanks in '${e.prompt.take(60)}'")
                if (e.answers.isEmpty() || e.answers.any { it.isBlank() }) bad("empty answer")
            }
            ExerciseType.ARRANGE_WORDS -> {
                if (e.pieces.size < 3) bad("only ${e.pieces.size} pieces")
                if (e.answers.isNotEmpty() && e.pieces.joinToString(" ").lowercase() == e.answers.first().lowercase().trimEnd('.', '?', '!')) bad("pieces already in order")
            }
            ExerciseType.ORDER_IDEAS -> {
                if (e.pieces.size < 3) bad("only ${e.pieces.size} ideas")
                if (e.pieces == e.answers) bad("ideas already in order")
            }
            ExerciseType.DICTATION -> if (e.audio.isNullOrBlank()) bad("dictation without audio")
            ExerciseType.CORRECT_SENTENCE, ExerciseType.TRANSFORM, ExerciseType.COMBINE_SENTENCES ->
                if (e.answers.isEmpty() || e.prompt.isBlank()) bad("missing prompt or answer")
            else -> if (e.type.openEnded && e.reference.isNullOrBlank() && e.requirements.isEmpty()) bad("open task with no model or requirements")
        }
        if (e.skill.name == "LISTENING" && e.type != ExerciseType.DICTATION && e.audio.isNullOrBlank() && e.id.startsWith("li-b2")) bad("listening item without audio")
        return p
    }

    @Test
    fun b2StructureAudit() {
        val problems = ArrayList<String>()
        out("lessons=${b2.size} exercises=${b2.sumOf { it.exercises.size }} exam=${data.examBank.count { it.level == CefrLevel.B2 }}")
        for (m in Module.entries) {
            val ls = b2.filter { it.module == m }.sortedBy { it.order }
            if (ls.isEmpty()) continue
            val sizes = ls.map { it.exercises.size }
            out("${m.name}: lessons=${ls.size} exercises=${sizes.sum()} min=${sizes.min()} max=${sizes.max()} " +
                "noExamples=${ls.count { l -> l.sections.all { it.examples.isEmpty() } }}")
            val dupOrders = ls.groupBy { it.order }.filter { it.value.size > 1 }.keys
            if (dupOrders.isNotEmpty()) problems += "${m.name} duplicate orders $dupOrders"
            // Difficulty spread: average difficulty per quarter of the module, in lesson order.
            if (ls.size >= 8) {
                val q = ls.chunked((ls.size + 3) / 4).map { c -> c.flatMap { it.exercises }.map { it.difficulty }.average() }
                out("${m.name}: difficulty by quarter ${q.map { "%.2f".format(it) }}")
                if (q.last() <= q.first()) problems += "${m.name} difficulty does not rise: $q"
            }
        }
        for (l in b2) {
            if (l.title.isBlank() || l.summary.isBlank()) problems += "${l.id} blank title/summary"
            if (l.sections.isEmpty()) problems += "${l.id} no teaching sections"
            l.sections.filter { it.body.isBlank() && it.examples.isEmpty() }.forEach { problems += "${l.id} empty section '${it.heading}'" }
            val minEx = if (l.module == Module.READING) 5 else 4
            if (l.exercises.size < minEx) problems += "${l.id} only ${l.exercises.size} exercises"
            if (l.exercises.map { it.id }.toSet().size != l.exercises.size) problems += "${l.id} duplicate exercise ids"
            l.exercises.forEach { problems += shapeProblems(it) }
            if (l.exercises.any { it.level != CefrLevel.B2 }) problems += "${l.id} exercise with wrong level"
        }
        data.examBank.filter { it.level == CefrLevel.B2 }.forEach { problems += shapeProblems(it) }
        val allIds = (b2.flatMap { it.exercises } + data.examBank.filter { it.level == CefrLevel.B2 }).map { it.id }
        allIds.groupBy { it }.filter { it.value.size > 1 }.keys.take(10).forEach { problems += "duplicate id $it" }
        out("problems=${problems.size}")
        problems.take(80).forEach { out("  $it") }
        assertTrue("${problems.size} B2 structure problems: ${problems.take(10)}", problems.isEmpty())
    }
}
