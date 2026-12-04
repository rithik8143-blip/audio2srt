package com.rithik.academy.mentor

import com.rithik.academy.curriculum.Curriculum
import com.rithik.academy.data.AcademyDb
import com.rithik.academy.data.ChapterProgress
import com.rithik.academy.data.LessonEntity
import com.rithik.academy.data.Prefs
import com.rithik.academy.data.StudySession
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** The 60-minute daily structure (spec §5). */
enum class SessionStep(val label: String, val minutes: Int, val mode: MentorMode?) {
    CONCEPT("Concept learning", 10, null),
    SOCRATIC("Socratic discussion", 10, MentorMode.SOCRATIC),
    CASE("Case study", 10, MentorMode.CASE_STUDY),
    ASSIGNMENT("Practical assignment", 15, MentorMode.ASSIGNMENT),
    SIMULATION("Business simulation", 10, MentorMode.SIMULATION),
    EVALUATION("Evaluation", 5, MentorMode.EVALUATION),
}

object Csv {
    fun read(s: String): Set<String> = s.split('|').filter { it.isNotBlank() }.toSet()
    fun write(set: Set<String>): String = set.sorted().joinToString("|")
}

/** Curriculum progression and daily sessions. No streaks, no penalties: a missed day simply resumes. */
class LearnService(private val db: AcademyDb, private val prefs: Prefs, private val curriculum: Curriculum) {

    suspend fun currentLesson(): LessonEntity? {
        val s = prefs.current
        return db.learn().lessonsNow(s.currentLevel, s.currentChapter).firstOrNull { !it.completed }
    }

    /** Resumes an unfinished session (from any day) or starts a new one on the current lesson. */
    suspend fun startOrResume(): Long {
        db.learn().openSession()?.let { open ->
            if (open.lessonId == null) currentLesson()?.let { db.learn().updateSession(open.copy(lessonId = it.id)) }
            return open.id
        }
        val s = prefs.current
        return db.learn().addSession(StudySession(day = today(), levelNo = s.currentLevel, chapterNo = s.currentChapter,
            lessonId = currentLesson()?.id))
    }

    suspend fun toggleStep(session: StudySession, step: SessionStep) {
        val done = Csv.read(session.stepsDone).let { if (step.name in it) it - step.name else it + step.name }
        db.learn().updateSession(session.copy(stepsDone = Csv.write(done),
            minutes = SessionStep.values().filter { it.name in done }.sumOf { it.minutes }))
    }

    suspend fun finish(session: StudySession) {
        db.learn().updateSession(session.copy(finishedAt = System.currentTimeMillis()))
    }

    suspend fun toggleSection(lesson: LessonEntity, section: String) {
        val done = Csv.read(lesson.sectionsDone).let { if (section in it) it - section else it + section }
        db.learn().updateLesson(lesson.copy(sectionsDone = Csv.write(done)))
    }

    /** Marks a lesson complete and moves the "current chapter" pointer when the chapter is finished. */
    suspend fun setLessonCompleted(lesson: LessonEntity, completed: Boolean) {
        db.learn().updateLesson(lesson.copy(completed = completed))
        val all = db.learn().lessonsNow(lesson.levelNo, lesson.chapterNo)
        val chapterDone = all.isNotEmpty() && all.all { if (it.id == lesson.id) completed else it.completed }
        val cp = db.learn().chapterNow(lesson.levelNo, lesson.chapterNo) ?: ChapterProgress(lesson.levelNo, lesson.chapterNo, outlineReady = true)
        db.learn().upsertChapter(cp.copy(completed = chapterDone, completedAt = if (chapterDone) System.currentTimeMillis() else 0))
        val s = prefs.current
        if (chapterDone && lesson.levelNo == s.currentLevel && lesson.chapterNo == s.currentChapter) {
            val next = curriculum.next(lesson.levelNo, lesson.chapterNo)
            // Within a level we move on freely; crossing into the next level needs the level exam.
            if (next != null && next.first == lesson.levelNo) prefs.update { it.copy(currentChapter = next.second) }
        }
    }

    /** Lets the learner jump to any chapter inside unlocked levels. */
    fun setCurrent(level: Int, chapter: Int) {
        if (level <= prefs.current.unlockedLevel) prefs.update { it.copy(currentLevel = level, currentChapter = chapter) }
    }

    companion object {
        fun today(): String = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
    }
}
