package com.rithik.academy.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Update
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface LearnDao {
    @Query("SELECT * FROM lessons WHERE levelNo = :level AND chapterNo = :chapter ORDER BY lessonNo")
    fun lessons(level: Int, chapter: Int): Flow<List<LessonEntity>>

    @Query("SELECT * FROM lessons WHERE levelNo = :level AND chapterNo = :chapter ORDER BY lessonNo")
    suspend fun lessonsNow(level: Int, chapter: Int): List<LessonEntity>

    @Query("SELECT * FROM lessons WHERE id = :id")
    fun lesson(id: Long): Flow<LessonEntity?>

    @Query("SELECT * FROM lessons WHERE id = :id")
    suspend fun lessonNow(id: Long): LessonEntity?

    @Query("SELECT * FROM lessons ORDER BY levelNo, chapterNo, lessonNo")
    fun allLessons(): Flow<List<LessonEntity>>

    @Query("SELECT * FROM lessons ORDER BY levelNo, chapterNo, lessonNo")
    suspend fun allLessonsNow(): List<LessonEntity>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertLessons(l: List<LessonEntity>): List<Long>

    @Update
    suspend fun updateLesson(l: LessonEntity)

    @Query("UPDATE lessons SET lastOpened = :t WHERE id = :id")
    suspend fun touchLesson(id: Long, t: Long)

    @Query("SELECT * FROM chapter_progress")
    fun chapterProgress(): Flow<List<ChapterProgress>>

    @Query("SELECT * FROM chapter_progress WHERE levelNo = :level AND chapterNo = :chapter")
    suspend fun chapterNow(level: Int, chapter: Int): ChapterProgress?

    @Upsert
    suspend fun upsertChapter(c: ChapterProgress)

    @Query("SELECT * FROM bookmarks ORDER BY createdAt DESC")
    fun bookmarks(): Flow<List<Bookmark>>

    @Query("SELECT * FROM bookmarks WHERE lessonId = :lessonId")
    fun bookmarksFor(lessonId: Long): Flow<List<Bookmark>>

    @Insert
    suspend fun addBookmark(b: Bookmark): Long

    @Delete
    suspend fun deleteBookmark(b: Bookmark)

    @Query("SELECT * FROM sessions ORDER BY startedAt DESC")
    fun sessions(): Flow<List<StudySession>>

    @Query("SELECT * FROM sessions WHERE id = :id")
    fun session(id: Long): Flow<StudySession?>

    @Query("SELECT * FROM sessions WHERE finishedAt = 0 ORDER BY startedAt DESC LIMIT 1")
    suspend fun openSession(): StudySession?

    @Insert
    suspend fun addSession(s: StudySession): Long

    @Update
    suspend fun updateSession(s: StudySession)

    @Query("SELECT * FROM assessments ORDER BY createdAt DESC")
    fun assessments(): Flow<List<AssessmentResult>>

    @Insert
    suspend fun addAssessment(a: AssessmentResult): Long
}

@Dao
interface NoteDao {
    @Query("SELECT * FROM notes ORDER BY updatedAt DESC")
    fun all(): Flow<List<Note>>

    @Query("SELECT * FROM notes WHERE lessonId = :lessonId ORDER BY updatedAt DESC")
    fun forLesson(lessonId: Long): Flow<List<Note>>

    @Query("SELECT * FROM notes WHERE id = :id")
    suspend fun get(id: Long): Note?

    @Upsert
    suspend fun upsert(n: Note): Long

    @Delete
    suspend fun delete(n: Note)
}

@Dao
interface ChatDao {
    @Query("SELECT * FROM threads ORDER BY updatedAt DESC")
    fun threads(): Flow<List<ChatThread>>

    @Query("SELECT * FROM threads WHERE id = :id")
    fun thread(id: Long): Flow<ChatThread?>

    @Query("SELECT * FROM threads WHERE id = :id")
    suspend fun threadNow(id: Long): ChatThread?

    @Query("SELECT * FROM threads WHERE mode = :mode AND contextRef = :ref ORDER BY updatedAt DESC LIMIT 1")
    suspend fun latestFor(mode: String, ref: String): ChatThread?

    @Insert
    suspend fun addThread(t: ChatThread): Long

    @Update
    suspend fun updateThread(t: ChatThread)

    @Query("DELETE FROM threads WHERE id = :id")
    suspend fun deleteThread(id: Long)

    @Query("DELETE FROM messages WHERE threadId = :id")
    suspend fun deleteMessagesOf(id: Long)

    @Query("SELECT * FROM messages WHERE threadId = :threadId ORDER BY createdAt, id")
    fun messages(threadId: Long): Flow<List<ChatMessage>>

    @Query("SELECT * FROM messages WHERE threadId = :threadId ORDER BY createdAt, id")
    suspend fun messagesNow(threadId: Long): List<ChatMessage>

    @Insert
    suspend fun addMessage(m: ChatMessage): Long

    @Query("SELECT id FROM threads WHERE keep = 0 AND updatedAt < :before")
    suspend fun staleThreadIds(before: Long): List<Long>
}

@Dao
interface MemoryDao {
    @Query("SELECT * FROM memory ORDER BY updatedAt DESC")
    fun all(): Flow<List<MemoryItem>>

    @Query("SELECT * FROM memory ORDER BY updatedAt DESC")
    suspend fun allNow(): List<MemoryItem>

    @Upsert
    suspend fun upsert(m: MemoryItem): Long

    @Insert
    suspend fun insertAll(m: List<MemoryItem>)

    @Delete
    suspend fun delete(m: MemoryItem)

    @Query("DELETE FROM memory")
    suspend fun clear()
}

@Dao
interface WorkspaceDao {
    @Query("SELECT * FROM projects ORDER BY id")
    fun projects(): Flow<List<Project>>

    @Query("SELECT * FROM projects ORDER BY id")
    suspend fun projectsNow(): List<Project>

    @Query("SELECT * FROM projects WHERE id = :id")
    fun project(id: Long): Flow<Project?>

    @Query("SELECT * FROM projects WHERE id = :id")
    suspend fun projectNow(id: Long): Project?

    @Insert
    suspend fun addProjects(p: List<Project>)

    @Update
    suspend fun updateProject(p: Project)

    @Query("SELECT * FROM tasks ORDER BY done, createdAt")
    fun allTasks(): Flow<List<ProjectTask>>

    @Query("SELECT * FROM tasks WHERE projectId = :projectId ORDER BY done, createdAt")
    fun tasks(projectId: Long): Flow<List<ProjectTask>>

    @Query("SELECT * FROM tasks WHERE projectId = :projectId")
    suspend fun tasksNow(projectId: Long): List<ProjectTask>

    @Upsert
    suspend fun upsertTask(t: ProjectTask): Long

    @Delete
    suspend fun deleteTask(t: ProjectTask)

    @Query("SELECT * FROM docs ORDER BY updatedAt DESC")
    fun docs(): Flow<List<WorkspaceDoc>>

    @Query("SELECT * FROM docs ORDER BY updatedAt DESC")
    suspend fun docsNow(): List<WorkspaceDoc>

    @Query("SELECT * FROM docs WHERE id = :id")
    fun doc(id: Long): Flow<WorkspaceDoc?>

    @Query("SELECT * FROM docs WHERE id = :id")
    suspend fun docNow(id: Long): WorkspaceDoc?

    @Upsert
    suspend fun upsertDoc(d: WorkspaceDoc): Long

    @Delete
    suspend fun deleteDoc(d: WorkspaceDoc)

    @Query("SELECT * FROM milestones ORDER BY done, approvedAt")
    fun milestones(): Flow<List<Milestone>>

    @Query("SELECT * FROM milestones ORDER BY done, approvedAt")
    suspend fun milestonesNow(): List<Milestone>

    @Upsert
    suspend fun upsertMilestone(m: Milestone): Long

    @Delete
    suspend fun deleteMilestone(m: Milestone)

    @Query("SELECT * FROM proposals ORDER BY createdAt DESC")
    fun proposals(): Flow<List<RoadmapProposal>>

    @Insert
    suspend fun addProposals(p: List<RoadmapProposal>)

    @Update
    suspend fun updateProposal(p: RoadmapProposal)
}

@Dao
interface UsageDao {
    @Query("SELECT * FROM usage ORDER BY createdAt DESC")
    fun all(): Flow<List<AiUsage>>

    @Query("SELECT COALESCE(SUM(costInr), 0) FROM usage WHERE createdAt >= :since")
    suspend fun spentSince(since: Long): Double

    @Query("SELECT COALESCE(SUM(costInr), 0) FROM usage WHERE createdAt >= :since")
    fun spentSinceFlow(since: Long): Flow<Double>

    @Insert
    suspend fun add(u: AiUsage)
}

@Dao
interface OfflineDao {
    // lesson progress
    @Query("SELECT * FROM lesson_state")
    fun lessonStates(): Flow<List<LessonState>>

    @Query("SELECT * FROM lesson_state WHERE lessonKey = :key")
    fun lessonState(key: String): Flow<LessonState?>

    @Query("SELECT * FROM lesson_state WHERE lessonKey = :key")
    suspend fun lessonStateNow(key: String): LessonState?

    @Query("SELECT * FROM lesson_state")
    suspend fun lessonStatesNow(): List<LessonState>

    @Upsert
    suspend fun upsertLessonState(s: LessonState)

    // assessments
    @Insert
    suspend fun addAttempt(a: Attempt): Long

    @Query("SELECT * FROM attempts ORDER BY createdAt DESC")
    fun attempts(): Flow<List<Attempt>>

    @Insert
    suspend fun addAnswers(a: List<AnswerRecord>)

    @Query("SELECT * FROM answers ORDER BY createdAt DESC")
    fun answers(): Flow<List<AnswerRecord>>

    @Query("SELECT * FROM answers ORDER BY createdAt DESC")
    suspend fun answersNow(): List<AnswerRecord>

    // written work
    @Insert
    suspend fun addReflection(r: Reflection): Long

    @Query("SELECT * FROM reflections ORDER BY createdAt DESC")
    fun reflections(): Flow<List<Reflection>>

    @Query("SELECT * FROM reflections WHERE ref LIKE :prefix || '%' ORDER BY createdAt DESC")
    fun reflectionsFor(prefix: String): Flow<List<Reflection>>

    @Delete
    suspend fun deleteReflection(r: Reflection)

    // simulations
    @Upsert
    suspend fun upsertSimRun(r: SimRun): Long

    @Query("SELECT * FROM sim_runs ORDER BY updatedAt DESC")
    fun simRuns(): Flow<List<SimRun>>

    @Query("SELECT * FROM sim_runs WHERE simId = :simId AND finished = 0 ORDER BY updatedAt DESC LIMIT 1")
    suspend fun openSimRun(simId: String): SimRun?

    // revision
    @Insert
    suspend fun addRevision(r: List<RevisionItem>)

    @Query("SELECT * FROM revision WHERE done = 0 ORDER BY createdAt")
    fun openRevision(): Flow<List<RevisionItem>>

    @Query("SELECT * FROM revision WHERE done = 0")
    suspend fun openRevisionNow(): List<RevisionItem>

    @Query("UPDATE revision SET done = 1 WHERE questionId IN (:ids)")
    suspend fun resolveRevision(ids: List<String>)

    // documents
    @Insert
    suspend fun addDocument(d: DocumentEntity): Long

    @Update
    suspend fun updateDocument(d: DocumentEntity)

    @Delete
    suspend fun deleteDocument(d: DocumentEntity)

    @Query("SELECT * FROM documents ORDER BY importedAt DESC")
    fun documents(): Flow<List<DocumentEntity>>

    @Query("SELECT * FROM documents ORDER BY importedAt DESC")
    suspend fun documentsNow(): List<DocumentEntity>

    @Query("SELECT * FROM documents WHERE id = :id")
    fun document(id: Long): Flow<DocumentEntity?>

    @Query("SELECT * FROM documents WHERE sha256 = :sha LIMIT 1")
    suspend fun documentByHash(sha: String): DocumentEntity?

    @Query("SELECT * FROM doc_marks WHERE docId = :docId ORDER BY page")
    fun marks(docId: Long): Flow<List<DocMark>>

    @Insert
    suspend fun addMark(m: DocMark): Long

    @Delete
    suspend fun deleteMark(m: DocMark)

    @Query("DELETE FROM doc_marks WHERE docId = :docId")
    suspend fun deleteMarksOf(docId: Long)

    // audit
    @Query("SELECT * FROM audit_answers")
    fun auditAnswers(): Flow<List<AuditAnswerEntity>>

    @Query("SELECT * FROM audit_answers")
    suspend fun auditAnswersNow(): List<AuditAnswerEntity>

    @Upsert
    suspend fun upsertAudit(a: AuditAnswerEntity)

    @Query("DELETE FROM audit_answers")
    suspend fun clearAudit()
}

@Database(
    entities = [
        LessonEntity::class, ChapterProgress::class, Bookmark::class, Note::class, ChatThread::class,
        ChatMessage::class, MemoryItem::class, StudySession::class, Project::class, ProjectTask::class,
        WorkspaceDoc::class, Milestone::class, RoadmapProposal::class, AssessmentResult::class, AiUsage::class,
        LessonState::class, Attempt::class, AnswerRecord::class, Reflection::class, SimRun::class,
        RevisionItem::class, DocumentEntity::class, DocMark::class, AuditAnswerEntity::class,
    ],
    version = 2,
    exportSchema = true,
)
abstract class AcademyDb : RoomDatabase() {
    abstract fun learn(): LearnDao
    abstract fun notes(): NoteDao
    abstract fun chat(): ChatDao
    abstract fun memory(): MemoryDao
    abstract fun workspace(): WorkspaceDao
    abstract fun usage(): UsageDao
    abstract fun offline(): OfflineDao

    companion object {
        fun create(context: Context): AcademyDb =
            Room.databaseBuilder(context, AcademyDb::class.java, "academy.db")
                // Explicit migrations only; no destructive fallback, so learning history is never silently wiped.
                .addMigrations(Migrations.MIGRATION_1_2)
                .build()
    }
}
