package com.rithik.academy.engine

import com.rithik.academy.content.QType
import com.rithik.academy.content.Question
import kotlin.math.abs
import kotlin.random.Random

/** What the learner submitted. */
sealed class Response {
    data class Choice(val index: Int) : Response()
    data class Bool(val value: Boolean) : Response()
    /** For each left item (in original order), the index of the chosen right item (original order). */
    data class Matching(val rightIndexForLeft: List<Int>) : Response()
    data class Ordering(val items: List<String>) : Response()
    data class Text(val text: String) : Response()
    /** Written answer: the learner's own rubric scores (0 = missing, 1 = partly, 2 = fully) per criterion. */
    data class Written(val text: String, val selfScores: List<Int>) : Response()
}

data class Grade(
    val score: Double,
    val max: Double,
    /** null for self-assessed written answers. */
    val correct: Boolean?,
    val feedback: String,
    val selfAssessed: Boolean = false,
    /** Written answers: which keywords appeared — shown as a hint only, never as a grade. */
    val keywordsFound: List<String> = emptyList(),
)

object Grader {
    fun normalize(s: String): String = s.lowercase().replace(Regex("[^\\p{L}\\p{N}₹%.\\- ]"), " ").replace(Regex("\\s+"), " ").trim().trimEnd('.')

    fun parseNumber(s: String): Double? {
        val cleaned = s.replace("₹", "").replace(",", "").replace("%", "").replace("rs", "", ignoreCase = true).trim()
        return cleaned.toDoubleOrNull()
    }

    fun grade(q: Question, r: Response): Grade = when (q.type) {
        QType.MCQ, QType.SCENARIO -> {
            val ok = (r as? Response.Choice)?.index == q.answerIndex
            Grade(if (ok) 1.0 else 0.0, 1.0, ok, explain(ok, q, "Correct answer: ${q.options.getOrNull(q.answerIndex)}"))
        }
        QType.TF -> {
            val ok = (r as? Response.Bool)?.value == q.answerBool
            Grade(if (ok) 1.0 else 0.0, 1.0, ok, explain(ok, q, "The statement is ${if (q.answerBool) "true" else "false"}."))
        }
        QType.MATCH -> {
            val picks = (r as? Response.Matching)?.rightIndexForLeft ?: emptyList()
            val right = q.pairs.indices.count { i -> picks.getOrNull(i) == i }
            val ok = right == q.pairs.size
            Grade(right.toDouble(), q.pairs.size.toDouble(), ok,
                explain(ok, q, "Correct pairs:\n" + q.pairs.joinToString("\n") { "• ${it.first} → ${it.second}" }))
        }
        QType.ORDER -> {
            val given = (r as? Response.Ordering)?.items ?: emptyList()
            val right = q.items.indices.count { i -> given.getOrNull(i) == q.items[i] }
            val ok = right == q.items.size
            Grade(right.toDouble(), q.items.size.toDouble(), ok,
                explain(ok, q, "Correct order:\n" + q.items.mapIndexed { i, s -> "${i + 1}. $s" }.joinToString("\n")))
        }
        QType.FILL -> {
            val t = normalize((r as? Response.Text)?.text ?: "")
            val ok = t.isNotEmpty() && q.accept.any { normalize(it) == t }
            Grade(if (ok) 1.0 else 0.0, 1.0, ok, explain(ok, q, "Accepted answer: ${q.accept.first()}"))
        }
        QType.NUMERIC -> {
            val v = parseNumber((r as? Response.Text)?.text ?: "")
            val tol = maxOf(q.tolerance, 1e-9)
            val ok = v != null && abs(v - q.answerNumber) <= tol
            Grade(if (ok) 1.0 else 0.0, 1.0, ok, explain(ok, q,
                if (v == null) "Enter a number. Correct answer: ${fmt(q.answerNumber)}" else "Correct answer: ${fmt(q.answerNumber)}"))
        }
        QType.WRITTEN -> {
            val w = r as? Response.Written
            val text = w?.text.orEmpty()
            val scores = q.rubric.indices.map { (w?.selfScores?.getOrNull(it) ?: 0).coerceIn(0, 2) }
            val found = q.keywords.filter { k -> text.contains(k, ignoreCase = true) }
            Grade(scores.sum().toDouble(), (q.rubric.size * 2).toDouble(), null,
                "Self-assessed against the rubric. Compare with the model answer:\n\n${q.model}", selfAssessed = true, keywordsFound = found)
        }
    }

    private fun explain(ok: Boolean, q: Question, answer: String) =
        (if (ok) "Correct. " else "Not quite. $answer\n\n") + q.explanation

    fun fmt(d: Double): String = if (d == Math.floor(d) && abs(d) < 1e15) "%,d".format(d.toLong()) else "%,.2f".format(d)
}

/** Builds quizzes and exams from the question banks. Deterministic for a given seed. */
object Exams {
    const val PASS_PERCENT = 70

    /** Session evaluation: up to [n] objective questions from one lesson, then the rest of the chapter. */
    fun sessionQuiz(chapterQs: List<Question>, lesson: Int, n: Int = 4, seed: Long): List<Question> {
        val obj = chapterQs.filter { it.isObjective }
        val r = Random(seed)
        val fromLesson = obj.filter { it.lesson == lesson }.shuffled(r)
        val rest = obj.filter { it.lesson != lesson }.shuffled(r)
        return (fromLesson + rest).take(n)
    }

    /** Chapter test: every question in the chapter, objective first. */
    fun chapterTest(chapterQs: List<Question>): List<Question> = chapterQs.sortedBy { if (it.isObjective) 0 else 1 }

    /** Level exam: three objective questions per chapter (harder first), so every chapter is examined. */
    fun levelExam(levelQs: List<Question>, seed: Long): List<Question> {
        val r = Random(seed)
        return levelQs.filter { it.isObjective }.groupBy { it.chapter }.toSortedMap().values.flatMap { qs ->
            qs.shuffled(r).sortedByDescending { it.difficulty }.take(3)
        }
    }

    /** Revision quiz: questions the learner got wrong before, plus their chapter siblings if too few. */
    fun revisionQuiz(all: List<Question>, wrongIds: Set<String>, n: Int = 8, seed: Long): List<Question> {
        val r = Random(seed)
        val wrong = all.filter { it.id in wrongIds && it.isObjective }.shuffled(r)
        val siblings = all.filter { it.isObjective && it.id !in wrongIds && wrong.any { w -> w.lesson == it.lesson && w.chapter == it.chapter } }.shuffled(r)
        return (wrong + siblings).take(n)
    }

    fun percent(score: Double, max: Double): Int = if (max <= 0) 0 else Math.round(score * 100 / max).toInt()
    fun passed(score: Double, max: Double): Boolean = max > 0 && score * 100 >= max * PASS_PERCENT
}

/** Transparent competency scores: share of correct answers per dimension, with evidence counts. */
object Competency {
    val dimensions = listOf(
        "STRATEGY" to "Strategic thinking", "FINANCE" to "Financial intelligence", "MARKETING" to "Marketing knowledge",
        "SALES" to "Sales ability", "COMMUNICATION" to "Communication", "LEADERSHIP" to "Leadership",
        "PROBLEM_SOLVING" to "Problem-solving", "DECISION_MAKING" to "Decision-making", "CREATIVITY" to "Creativity",
        "RISK" to "Risk assessment",
    )
    const val MIN_EVIDENCE = 3

    data class Evidence(val competency: String, val score: Double, val max: Double)
    data class Score(val key: String, val label: String, val percent: Int?, val evidence: Int, val points: Double, val maxPoints: Double)

    /** Only objective, auto-marked answers and simulation decisions count; fewer than 3 pieces of evidence → no score. */
    fun profile(evidence: List<Evidence>): List<Score> = dimensions.map { (key, label) ->
        val e = evidence.filter { it.competency == key && it.max > 0 }
        val pts = e.sumOf { it.score }
        val max = e.sumOf { it.max }
        Score(key, label, if (e.size >= MIN_EVIDENCE) Math.round(pts * 100 / max).toInt() else null, e.size, pts, max)
    }
}
