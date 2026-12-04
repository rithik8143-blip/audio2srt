package com.rithik.academy.mentor

import com.rithik.academy.content.ContentRepository
import com.rithik.academy.content.Question
import com.rithik.academy.curriculum.Curriculum
import com.rithik.academy.data.AcademyDb
import com.rithik.academy.data.AnswerRecord
import com.rithik.academy.data.Attempt
import com.rithik.academy.data.ChapterProgress
import com.rithik.academy.data.LessonState
import com.rithik.academy.data.MemoryItem
import com.rithik.academy.data.MemoryKind
import com.rithik.academy.data.Prefs
import com.rithik.academy.data.RevisionItem
import com.rithik.academy.data.StudySession
import com.rithik.academy.engine.Exams
import com.rithik.academy.engine.Grade
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** The 60-minute daily structure (spec §6). Each step opens an offline activity. */
enum class SessionStep(val label: String, val minutes: Int, val blurb: String) {
    CONCEPT("Concept learning", 10, "read the next sections of the lesson"),
    SOCRATIC("Socratic discussion", 10, "reason it out through guided questions"),
    CASE("Case study", 10, "a real company through today's idea"),
    ASSIGNMENT("Practical assignment", 15, "apply it to your business, check with the rubric"),
    SIMULATION("Business simulation", 10, "decide under realistic (fictional) pressure"),
    EVALUATION("Evaluation", 5, "four quick questions, marked instantly"),
}

object Csv {
    fun read(s: String): Set<String> = s.split('|').filter { it.isNotBlank() }.toSet()
    fun write(set: Set<String>): String = set.sorted().joinToString("|")
}

/** Curriculum progression, sessions and assessment records. No streaks, no penalties. */
class LearnService(
    private val db: AcademyDb,
    private val prefs: Prefs,
    private val curriculum: Curriculum,
    private val content: ContentRepository,
) {
    private val dao get() = db.offline()

    suspend fun currentLessonKey(): String? {
        val s = prefs.current
        val ch = content.chapter(s.currentLevel, s.currentChapter) ?: return null
        val states = dao.lessonStatesNow().associateBy { it.lessonKey }
        return (ch.lessons.firstOrNull { states[it.key]?.completed != true } ?: ch.lessons.lastOrNull())?.key
    }

    /** Resumes an unfinished session (from any day) or starts a new one on the current lesson. */
    suspend fun startOrResume(): Long {
        db.learn().openSession()?.let { open ->
            if (open.lessonKey == null) currentLessonKey()?.let { db.learn().updateSession(open.copy(lessonKey = it)) }
            return open.id
        }
        val s = prefs.current
        return db.learn().addSession(StudySession(day = today(), levelNo = s.currentLevel, chapterNo = s.currentChapter,
            lessonId = null, lessonKey = currentLessonKey()))
    }

    suspend fun markStep(session: StudySession, step: SessionStep, done: Boolean = true) {
        val cur = Csv.read(session.stepsDone)
        val next = if (done) cur + step.name else cur - step.name
        db.learn().updateSession(session.copy(stepsDone = Csv.write(next),
            minutes = SessionStep.values().filter { it.name in next }.sumOf { it.minutes }))
    }

    /** Marks a step done on the open session, if any — called when an activity is completed. */
    suspend fun completeStepIfOpen(step: SessionStep) {
        db.learn().openSession()?.let { markStep(it, step, true) }
    }

    suspend fun finish(session: StudySession) = db.learn().updateSession(session.copy(finishedAt = System.currentTimeMillis()))

    suspend fun toggleSection(key: String, title: String) {
        val s = dao.lessonStateNow(key) ?: LessonState(key)
        val done = Csv.read(s.sectionsDone).let { if (title in it) it - title else it + title }
        dao.upsertLessonState(s.copy(sectionsDone = Csv.write(done)))
    }

    suspend fun opened(key: String) {
        val s = dao.lessonStateNow(key) ?: LessonState(key)
        dao.upsertLessonState(s.copy(lastOpened = System.currentTimeMillis()))
    }

    /** Marks a lesson complete; finishing every lesson completes the chapter and moves the pointer on. */
    suspend fun setLessonCompleted(key: String, completed: Boolean) {
        val s = dao.lessonStateNow(key) ?: LessonState(key)
        dao.upsertLessonState(s.copy(completed = completed, completedAt = if (completed) System.currentTimeMillis() else 0))
        val parts = key.split('.').map { it.toInt() }
        val lv = parts[0]
        val chNo = parts[1]
        val ch = content.chapter(lv, chNo) ?: return
        val states = dao.lessonStatesNow().associateBy { it.lessonKey }
        val chapterDone = ch.lessons.all { states[it.key]?.completed == true }
        val cp = db.learn().chapterNow(lv, chNo) ?: ChapterProgress(lv, chNo, outlineReady = true)
        db.learn().upsertChapter(cp.copy(completed = chapterDone, completedAt = if (chapterDone) System.currentTimeMillis() else 0,
            startedAt = cp.startedAt.takeIf { it > 0 } ?: System.currentTimeMillis()))
        val p = prefs.current
        if (chapterDone && lv == p.currentLevel && chNo == p.currentChapter) {
            curriculum.next(lv, chNo)?.let { (nl, nc) -> if (nl == lv) prefs.update { it.copy(currentChapter = nc) } }
        }
    }

    fun setCurrent(level: Int, chapter: Int) {
        if (level <= prefs.current.unlockedLevel) prefs.update { it.copy(currentLevel = level, currentChapter = chapter) }
    }

    /**
     * Saves a quiz/exam: the attempt, every answer as competency evidence, revision items for wrong answers
     * (and resolves old ones answered correctly). A passed level exam unlocks the next level.
     */
    suspend fun recordAttempt(kind: String, level: Int, chapter: Int, qs: List<Question>, grades: List<Grade>, responses: List<String>): Attempt {
        val objective = qs.indices.filter { grades[it].correct != null }
        val score = objective.sumOf { grades[it].score }
        val max = objective.sumOf { grades[it].max }
        val passed = Exams.passed(score, max)
        val attempt = Attempt(kind = kind, levelNo = level, chapterNo = chapter, score = score, maxScore = max, passed = passed)
        val id = dao.addAttempt(attempt)
        dao.addAnswers(qs.indices.map { i ->
            val g = grades[i]
            AnswerRecord(attemptId = id, questionId = qs[i].id, lessonKey = qs[i].lessonKey, competency = qs[i].competency,
                correct = when (g.correct) { true -> 1; false -> 0; null -> -1 }, score = g.score, maxScore = g.max,
                response = responses.getOrElse(i) { "" }.take(2000))
        })
        val wrong = qs.indices.filter { grades[it].correct == false }
        if (wrong.isNotEmpty()) {
            val already = dao.openRevisionNow().map { it.questionId }.toSet()
            dao.addRevision(wrong.filter { qs[it].id !in already }.map { RevisionItem(lessonKey = qs[it].lessonKey, questionId = qs[it].id, reason = qs[it].objective) })
            db.memory().insertAll(wrong.map { qs[it] }.distinctBy { it.objective }.map {
                MemoryItem(kind = MemoryKind.STRUGGLED, text = "Missed in ${kind.lowercase()} assessment — revise lesson ${it.lessonKey}", topic = it.objective)
            })
        }
        val right = qs.indices.filter { grades[it].correct == true }.map { qs[it].id }
        if (right.isNotEmpty()) dao.resolveRevision(right)
        if (kind == "LEVEL" && passed && level == prefs.current.unlockedLevel && level < curriculum.levels.size) {
            prefs.update { it.copy(unlockedLevel = level + 1, currentLevel = level + 1, currentChapter = 1) }
        }
        return attempt.copy(id = id)
    }

    companion object {
        fun today(): String = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
    }
}
