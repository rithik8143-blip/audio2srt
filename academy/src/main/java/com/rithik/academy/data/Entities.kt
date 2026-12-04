package com.rithik.academy.data

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/** A generated lesson, cached so it can be read offline. */
@Entity(tableName = "lessons", indices = [Index(value = ["levelNo", "chapterNo", "lessonNo"], unique = true)])
data class LessonEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val levelNo: Int,
    val chapterNo: Int,
    val lessonNo: Int,
    val title: String,
    val focus: String,
    val markdown: String = "",
    val model: String = "",
    val generatedAt: Long = 0,
    val sectionsDone: String = "",
    val completed: Boolean = false,
    val minutesSpent: Int = 0,
    val lastOpened: Long = 0,
)

/** Per-chapter state. The lesson outline is generated once and stored here. */
@Entity(tableName = "chapter_progress", primaryKeys = ["levelNo", "chapterNo"])
data class ChapterProgress(
    val levelNo: Int,
    val chapterNo: Int,
    val outlineReady: Boolean = false,
    val completed: Boolean = false,
    val startedAt: Long = 0,
    val completedAt: Long = 0,
)

@Entity(tableName = "bookmarks")
data class Bookmark(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val lessonId: Long,
    val sectionTitle: String,
    val excerpt: String,
    val createdAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "notes")
data class Note(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val body: String,
    val category: String = NoteCategory.NOTE,
    val lessonId: Long? = null,
    val projectId: Long? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    /** v2: link to offline content, e.g. "lesson:1.3.2", "doc:5", "case:1.4". */
    val ref: String? = null,
)

object NoteCategory {
    const val NOTE = "Note"
    const val HIGHLIGHT = "Highlight"
    const val INSIGHT = "Insight"
    const val DECISION = "Decision"
    const val MISTAKE = "Mistake learned"
    const val RESEARCH = "Research"
    val all = listOf(NOTE, HIGHLIGHT, INSIGHT, DECISION, MISTAKE, RESEARCH)
}

@Entity(tableName = "threads")
data class ChatThread(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val mode: String,
    val title: String,
    /** e.g. "lesson:12", "project:3", "session:5" — gives the mentor its context. */
    val contextRef: String = "",
    /** Kept threads go to the library; unkept ones can be cleaned up after 30 days. */
    val keep: Boolean = false,
    val closed: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "messages", indices = [Index("threadId")])
data class ChatMessage(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val threadId: Long,
    val role: String, // "user" | "assistant" | "system-note"
    val content: String,
    val provider: String = "",
    val model: String = "",
    val costInr: Double = 0.0,
    val citations: String = "", // "title\turl" lines
    val createdAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "memory")
data class MemoryItem(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val kind: String,
    val text: String,
    val topic: String = "",
    val sourceThreadId: Long? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
)

object MemoryKind {
    const val UNDERSTOOD = "UNDERSTOOD"
    const val STRUGGLED = "STRUGGLED"
    const val DECISION = "DECISION"
    const val MISTAKE = "MISTAKE"
    const val GOAL = "GOAL"
    const val PREFERENCE = "PREFERENCE"
    const val INSIGHT = "INSIGHT"
    const val FACT = "BUSINESS_FACT"
    val all = listOf(UNDERSTOOD, STRUGGLED, DECISION, MISTAKE, GOAL, PREFERENCE, INSIGHT, FACT)
    fun label(k: String) = when (k) {
        UNDERSTOOD -> "Understood"
        STRUGGLED -> "Struggled with"
        DECISION -> "Business decision"
        MISTAKE -> "Mistake & lesson"
        GOAL -> "Goal"
        PREFERENCE -> "Learning preference"
        INSIGHT -> "Insight"
        FACT -> "About my business"
        else -> k
    }
}

@Entity(tableName = "sessions")
data class StudySession(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val day: String, // yyyy-MM-dd
    val levelNo: Int,
    val chapterNo: Int,
    val lessonId: Long?,
    val stepsDone: String = "",
    val minutes: Int = 0,
    val startedAt: Long = System.currentTimeMillis(),
    val finishedAt: Long = 0,
    /** v2: offline lesson key ("1.3.2"). `lessonId` refers to legacy AI lessons. */
    val lessonKey: String? = null,
)

@Entity(tableName = "projects")
data class Project(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val kind: String,
    val name: String,
    val objectives: String = "",
    val strategy: String = "",
    val progress: Int = 0,
    val updatedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "tasks", indices = [Index("projectId")])
data class ProjectTask(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val projectId: Long,
    val title: String,
    val done: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val doneAt: Long = 0,
)

@Entity(tableName = "docs")
data class WorkspaceDoc(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val section: String,
    val projectId: Long? = null,
    val title: String,
    val markdown: String = "",
    val updatedAt: Long = System.currentTimeMillis(),
)

object DocSection {
    const val VISION = "Business Vision"
    const val AUDIENCE = "Audience Research"
    const val BRAND = "Brand Strategy"
    const val CONTENT = "Content Strategy"
    const val PRODUCT = "Product Development"
    const val FINANCE = "Financial Education"
    const val OPERATIONS = "Operations"
    const val REPORT = "Reports"
    const val PROJECT = "Project document"
    val workspace = listOf(VISION, AUDIENCE, BRAND, CONTENT, PRODUCT, FINANCE, OPERATIONS, REPORT)
}

/** Official roadmap. Rows only appear here after the user approves them. */
@Entity(tableName = "milestones")
data class Milestone(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val projectId: Long? = null,
    val title: String,
    val detail: String = "",
    val done: Boolean = false,
    val approvedAt: Long = System.currentTimeMillis(),
    val doneAt: Long = 0,
)

@Entity(tableName = "proposals")
data class RoadmapProposal(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val projectId: Long? = null,
    val title: String,
    val detail: String,
    val rationale: String,
    val status: String = "PENDING", // PENDING | APPROVED | REJECTED
    val sourceThreadId: Long? = null,
    val createdAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "assessments")
data class AssessmentResult(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val scope: String,
    val levelNo: Int,
    val chapterNo: Int = 0,
    val score: Int,
    val maxScore: Int,
    val passed: Boolean,
    val feedback: String,
    val createdAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "usage")
data class AiUsage(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val provider: String,
    val model: String,
    val taskType: String,
    val inputTokens: Int,
    val outputTokens: Int,
    val costInr: Double,
    val createdAt: Long = System.currentTimeMillis(),
)

// ============================================================ v2 (offline) tables

/** Progress on a bundled lesson, keyed "level.chapter.lesson". */
@Entity(tableName = "lesson_state")
data class LessonState(
    @PrimaryKey val lessonKey: String,
    val sectionsDone: String = "",
    val completed: Boolean = false,
    val lastOpened: Long = 0,
    val completedAt: Long = 0,
)

/** One quiz, chapter test, level exam or revision quiz. */
@Entity(tableName = "attempts")
data class Attempt(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val kind: String, // SESSION | CHAPTER | LEVEL | REVISION
    val levelNo: Int,
    val chapterNo: Int,
    val score: Double,
    val maxScore: Double,
    val passed: Boolean,
    val createdAt: Long = System.currentTimeMillis(),
)

/** Evidence for competency scores and revision planning. `correct`: 1 / 0, or -1 for self-assessed. */
@Entity(tableName = "answers")
data class AnswerRecord(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val attemptId: Long,
    val questionId: String,
    val lessonKey: String,
    val competency: String,
    val correct: Int,
    val score: Double,
    val maxScore: Double,
    val response: String,
    val createdAt: Long = System.currentTimeMillis(),
)

/** Written work: Socratic reflections, case answers, assignments (with rubric self-scores). */
@Entity(tableName = "reflections")
data class Reflection(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val kind: String, // SOCRATIC | CASE | ASSIGNMENT
    val ref: String,  // "1.3" chapter or "1.3:s2" node
    val prompt: String,
    val text: String,
    val selfScore: Int = -1,
    val maxScore: Int = 0,
    val createdAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "sim_runs")
data class SimRun(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val simId: String,
    val path: String,
    val finished: Boolean,
    val quality: Int,
    val maxQuality: Int,
    val metrics: String,
    val startedAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "revision")
data class RevisionItem(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val lessonKey: String,
    val questionId: String,
    val reason: String,
    val done: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "documents")
data class DocumentEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val fileName: String,
    val mime: String,
    val localPath: String,
    val sizeBytes: Long,
    val sha256: String,
    val pages: Int,
    /** EXTRACTED | NO_TEXT (scanned, needs OCR) | UNSUPPORTED */
    val textStatus: String,
    val textPath: String?,
    val resourceId: String?,
    val lastPage: Int = 0,
    val importedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "doc_marks")
data class DocMark(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val docId: Long,
    val page: Int,
    val label: String,
    val createdAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "audit_answers")
data class AuditAnswerEntity(
    @PrimaryKey val qid: String,
    val value: String,
    val followUp: String?,
    val updatedAt: Long = System.currentTimeMillis(),
)
