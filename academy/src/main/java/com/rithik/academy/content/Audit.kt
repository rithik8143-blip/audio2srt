package com.rithik.academy.content

/**
 * Content completeness audit. A chapter is "complete" only when every required component has
 * meaningful content — a title alone never counts. Used by the UI (status labels, exam gating)
 * and by unit tests (released levels must pass).
 */
object ContentAudit {
    val THINKING_SKILLS = listOf("observation", "questioning", "evidence", "reasoning", "assumptions", "biases", "contradictions", "conclusions")
    const val MIN_LESSON_WORDS = 700

    /** Missing items for a chapter; empty list means complete. Null content = nothing written. */
    fun missing(c: ChapterContent?): List<String> {
        if (c == null) return listOf("Nothing written yet")
        val m = mutableListOf<String>()
        if (c.intro.split(Regex("\\s+")).size < 60) m += "Chapter introduction"
        if (c.objectives.size !in 5..8) m += "5–8 learning objectives"
        if (c.lessons.size < 2) m += "At least 2 lessons"
        c.lessons.forEach { l ->
            if (l.sections.size < 16) m += "Lesson ${l.no}: all 16 sections"
            if (l.words < MIN_LESSON_WORDS) m += "Lesson ${l.no}: substantial text"
            if (l.sections.any { it.body.isBlank() }) m += "Lesson ${l.no}: empty section"
        }
        if (c.socratic.nodes.isEmpty()) m += "Socratic discussion"
        if (c.inquiry.size < 10) m += "10 Socratic questions"
        if (c.cases.size < 2) m += "At least 2 case studies"
        c.cases.forEachIndexed { i, k -> if (k.questions.size < 2 || k.body.split(Regex("\\s+")).size < 150) m += "Case ${i + 1}: body and analysis questions" }
        if (c.assignments.size < 2) m += "At least 2 assignments"
        c.assignments.forEachIndexed { i, a -> if (a.rubric.size < 3 || a.model.isBlank()) m += "Assignment ${i + 1}: rubric and model answer" }
        val skills = c.practice.flatMap { it.skills }.toSet()
        if (c.practice.size < 3 || !skills.containsAll(THINKING_SKILLS)) m += "Critical-thinking practice (all 8 skills)"
        if (c.practice.any { it.model.isBlank() }) m += "Practice model answers"
        val types = c.questions.map { it.type }.toSet()
        val assessmentOk = c.questions.size >= 8 &&
            (QType.MCQ in types || QType.TF in types) &&
            (QType.WRITTEN in types) &&
            (types.any { it == QType.SCENARIO || it == QType.NUMERIC }) &&
            c.questions.all { it.explanation.isNotBlank() || it.model.isNotBlank() }
        if (!assessmentOk) m += "Chapter assessment (MCQ, short answer, application, analytical, with explanations)"
        return m
    }

    fun complete(c: ChapterContent?) = missing(c).isEmpty()

    /** Number of fully complete chapters in a level (0–10). */
    fun levelComplete(repo: ContentRepository, level: Int): Int = (1..10).count { complete(repo.chapter(level, it)) }
}
