package com.rithik.academy.mentor

import com.rithik.academy.ai.AiException
import com.rithik.academy.ai.AiMessage
import com.rithik.academy.ai.AiOrchestrator
import com.rithik.academy.ai.AiResult
import com.rithik.academy.ai.BudgetExceededException
import com.rithik.academy.ai.TaskType
import com.rithik.academy.curriculum.Curriculum
import com.rithik.academy.data.AcademyDb
import com.rithik.academy.data.AssessmentResult
import com.rithik.academy.data.ChapterProgress
import com.rithik.academy.data.ChatMessage
import com.rithik.academy.data.ChatThread
import com.rithik.academy.data.DocSection
import com.rithik.academy.data.LessonEntity
import com.rithik.academy.data.MemoryItem
import com.rithik.academy.data.MemoryKind
import com.rithik.academy.data.Prefs
import com.rithik.academy.data.RoadmapProposal
import com.rithik.academy.data.WorkspaceDoc
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class BudgetAsk(val estimateInr: Double, val spentInr: Double, val budgetInr: Int, val retry: () -> Unit)
data class MemoryReview(val threadId: Long, val items: List<MemoryCandidate>)

/**
 * Everything that talks to the AI on behalf of a screen. Work runs in the app scope, so leaving a screen
 * never loses an answer; results land in Room and screens observe them.
 */
class MentorService(
    private val scope: CoroutineScope,
    private val db: AcademyDb,
    private val prefs: Prefs,
    private val ai: AiOrchestrator,
    private val curriculum: Curriculum,
) {
    private val _busy = MutableStateFlow<Set<String>>(emptySet())
    val busy: StateFlow<Set<String>> = _busy
    private val _errors = MutableStateFlow<Map<String, String>>(emptyMap())
    val errors: StateFlow<Map<String, String>> = _errors
    private val _budgetAsk = MutableStateFlow<BudgetAsk?>(null)
    val budgetAsk: StateFlow<BudgetAsk?> = _budgetAsk
    private val _memoryReview = MutableStateFlow<MemoryReview?>(null)
    val memoryReview: StateFlow<MemoryReview?> = _memoryReview

    fun clearError(key: String) = _errors.update { it - key }
    fun dismissBudgetAsk() { _budgetAsk.value = null }
    fun dismissMemoryReview() { _memoryReview.value = null }

    private fun launch(key: String, approved: Boolean = false, block: suspend (approved: Boolean) -> Unit) {
        if (key in _busy.value) return
        scope.launch {
            _busy.update { it + key }
            _errors.update { it - key }
            try {
                block(approved)
            } catch (e: BudgetExceededException) {
                _budgetAsk.value = BudgetAsk(e.estimateInr, e.spentInr, e.budgetInr) {
                    _budgetAsk.value = null
                    launch(key, true, block)
                }
            } catch (e: AiException) {
                _errors.update { it + (key to (e.message ?: "AI request failed.")) }
            } catch (e: Exception) {
                _errors.update { it + (key to "Something went wrong: ${e.message ?: e.javaClass.simpleName}") }
            } finally {
                _busy.update { it - key }
            }
        }
    }

    // ---------------------------------------------------------------- context

    private suspend fun memoryText(): String {
        val items = db.memory().allNow().take(60)
        if (items.isEmpty()) return ""
        return items.groupBy { it.kind }.entries.joinToString("\n") { (k, list) ->
            "${MemoryKind.label(k)}: " + list.joinToString("; ") { if (it.topic.isNotBlank()) "${it.topic} — ${it.text}" else it.text }
        }.take(4000)
    }

    private suspend fun businessText(): String {
        val docs = db.workspace().docsNow()
        val vision = docs.firstOrNull { it.section == DocSection.VISION }?.markdown?.take(1500).orEmpty()
        val report = docs.filter { it.section == DocSection.REPORT }.maxByOrNull { it.updatedAt }?.markdown?.take(2500).orEmpty()
        val milestones = db.workspace().milestonesNow().filter { !it.done }.take(8).joinToString("\n") { "- ${it.title}" }
        return buildString {
            if (vision.isNotBlank()) appendLine("Vision:\n$vision")
            if (report.isNotBlank()) appendLine("Latest assessment report (excerpt):\n$report")
            if (milestones.isNotBlank()) appendLine("Open roadmap milestones:\n$milestones")
        }.trim()
    }

    suspend fun contextText(ref: String): String {
        val (type, idStr) = ref.split(":", limit = 2).let { (it.getOrNull(0) ?: "") to (it.getOrNull(1) ?: "") }
        return when (type) {
            "lesson" -> {
                val l = db.learn().lessonNow(idStr.toLongOrNull() ?: return "") ?: return ""
                val lv = curriculum.level(l.levelNo)
                val ch = curriculum.chapter(l.levelNo, l.chapterNo)
                "Lesson ${l.lessonNo}: \"${l.title}\" — Level ${lv.no} (${lv.title}), Chapter ${ch.no} \"${ch.title}\".\nFocus: ${l.focus}\n" +
                    if (l.markdown.isNotBlank()) "Lesson text:\n${l.markdown.take(7000)}" else "(Lesson text not generated yet; teach from the focus.)"
            }
            "level" -> {
                val lv = curriculum.level(idStr.toIntOrNull() ?: return "")
                "Level ${lv.no}: ${lv.title}\nObjectives:\n" + lv.objectives.joinToString("\n") { "- $it" } +
                    "\nAssessment criteria:\n" + lv.assessment.joinToString("\n") { "- $it" } +
                    "\nChapters:\n" + lv.chapters.joinToString("\n") { "${it.no}. ${it.title} — ${it.summary}" }
            }
            "project" -> {
                val id = idStr.toLongOrNull() ?: return ""
                val p = db.workspace().projectNow(id) ?: return ""
                val tasks = db.workspace().tasksNow(id)
                "Project: ${p.name} (${p.kind}), progress ${p.progress}%\nObjectives: ${p.objectives.ifBlank { "(not written yet)" }}\n" +
                    "Strategy: ${p.strategy.ifBlank { "(not written yet)" }}\nTasks:\n" +
                    tasks.joinToString("\n") { "- [${if (it.done) "x" else " "}] ${it.title}" }.ifBlank { "(none)" }
            }
            "doc" -> {
                val d = db.workspace().docNow(idStr.toLongOrNull() ?: return "") ?: return ""
                "Workspace document \"${d.title}\" (${d.section}):\n${d.markdown.take(6000)}"
            }
            else -> ""
        }
    }

    // ---------------------------------------------------------------- chat

    suspend fun createThread(mode: MentorMode, title: String, contextRef: String = ""): Long {
        val id = db.chat().addThread(ChatThread(mode = mode.name, title = title, contextRef = contextRef,
            keep = mode == MentorMode.AUDIT || mode == MentorMode.LEVEL_EXAM))
        mode.kickoff?.let {
            db.chat().addMessage(ChatMessage(threadId = id, role = "kickoff", content = it))
            reply(id)
        }
        return id
    }

    /** Reuses the latest thread for (mode, context) — e.g. today's Socratic discussion for a lesson. */
    suspend fun threadFor(mode: MentorMode, title: String, contextRef: String): Long =
        db.chat().latestFor(mode.name, contextRef)?.id ?: createThread(mode, title, contextRef)

    fun send(threadId: Long, text: String) {
        if (text.isBlank()) return
        scope.launch {
            db.chat().addMessage(ChatMessage(threadId = threadId, role = "user", content = text.trim()))
            db.chat().threadNow(threadId)?.let { db.chat().updateThread(it.copy(updatedAt = System.currentTimeMillis())) }
            reply(threadId)
        }
    }

    fun reply(threadId: Long) = launch("thread:$threadId") { approved ->
        val t = db.chat().threadNow(threadId) ?: return@launch
        val mode = MentorMode.of(t.mode)
        val history = db.chat().messagesNow(threadId).filter { it.role != "note" }.takeLast(30)
            .map { AiMessage(if (it.role == "assistant") "assistant" else "user", it.content) }
        val system = Prompts.system(mode, prefs.current.currentLevel, memoryText(), businessText(), contextText(t.contextRef))
        val r = ai.run(mode.task, system, history, wantWeb = mode.web,
            approvedOverBudget = approved)
        db.chat().addMessage(assistantMessage(threadId, r))
        db.chat().updateThread(t.copy(updatedAt = System.currentTimeMillis()))
        afterReply(t, mode, r.text)
    }

    private fun assistantMessage(threadId: Long, r: AiResult) = ChatMessage(
        threadId = threadId, role = "assistant", content = r.text, provider = r.provider.label, model = r.model,
        citations = r.citations.joinToString("\n") { "${it.title}\t${it.url}" },
    )

    private suspend fun afterReply(t: ChatThread, mode: MentorMode, text: String) {
        val proposals = Parsing.proposals(text)
        if (proposals.isNotEmpty()) {
            val projectId = t.contextRef.removePrefix("project:").toLongOrNull()?.takeIf { t.contextRef.startsWith("project:") }
            db.workspace().addProposals(proposals.map {
                RoadmapProposal(projectId = projectId, title = it.title, detail = it.detail, rationale = it.rationale, sourceThreadId = t.id)
            })
        }
        val score = Parsing.score(text) ?: return
        when (mode) {
            MentorMode.EVALUATION -> {
                val lesson = t.contextRef.removePrefix("lesson:").toLongOrNull()?.let { db.learn().lessonNow(it) }
                db.learn().addAssessment(AssessmentResult(scope = "QUIZ", levelNo = lesson?.levelNo ?: prefs.current.currentLevel,
                    chapterNo = lesson?.chapterNo ?: 0, score = score.score, maxScore = score.max,
                    passed = score.score * 100 >= score.max * 60, feedback = score.weak.joinToString("; ")))
                rememberWeak(score.weak, t.id)
            }
            MentorMode.LEVEL_EXAM -> {
                val level = t.contextRef.removePrefix("level:").toIntOrNull() ?: return
                val passed = Parsing.examPassed(score)
                db.learn().addAssessment(AssessmentResult(scope = "LEVEL", levelNo = level, score = score.score,
                    maxScore = score.max, passed = passed, feedback = score.weak.joinToString("; ")))
                rememberWeak(score.weak, t.id)
                db.chat().updateThread(t.copy(closed = true, updatedAt = System.currentTimeMillis()))
                if (passed && level == prefs.current.unlockedLevel && level < curriculum.levels.size) {
                    prefs.update { it.copy(unlockedLevel = level + 1, currentLevel = level + 1, currentChapter = 1) }
                }
            }
            else -> Unit
        }
    }

    private suspend fun rememberWeak(topics: List<String>, threadId: Long) {
        if (topics.isEmpty()) return
        db.memory().insertAll(topics.map { MemoryItem(kind = MemoryKind.STRUGGLED, text = "Needs revision (from assessment)", topic = it, sourceThreadId = threadId) })
    }

    fun retry(threadId: Long) = reply(threadId)

    // ---------------------------------------------------------------- memory

    fun proposeMemory(threadId: Long) = launch("memory:$threadId") { approved ->
        val transcript = transcript(threadId)
        if (transcript.isBlank()) return@launch
        val r = ai.run(TaskType.MEMORY_EXTRACT, "You extract learning memory. Reply only with JSON.",
            listOf(AiMessage("user", Prompts.memoryExtraction(transcript))), approvedOverBudget = approved)
        _memoryReview.value = MemoryReview(threadId, Parsing.memories(r.text, MemoryKind.all))
        if (Parsing.memories(r.text, MemoryKind.all).isEmpty()) _errors.update { it + ("memory:$threadId" to "Nothing durable to remember from this conversation yet.") }
    }

    suspend fun saveMemory(threadId: Long, items: List<MemoryCandidate>) {
        db.memory().insertAll(items.map { MemoryItem(kind = it.kind, text = it.text, topic = it.topic, sourceThreadId = threadId) })
        db.chat().threadNow(threadId)?.let { db.chat().updateThread(it.copy(keep = true)) }
        _memoryReview.value = null
    }

    private suspend fun transcript(threadId: Long): String =
        db.chat().messagesNow(threadId).filter { it.role == "user" || it.role == "assistant" }
            .joinToString("\n\n") { "${if (it.role == "user") "LEARNER" else "MENTOR"}: ${Parsing.display(it.content)}" }
            .takeLast(24000)

    // ---------------------------------------------------------------- audit report

    fun generateAuditReport(threadId: Long, onDone: (Long) -> Unit) = launch("report:$threadId") { approved ->
        val r = ai.run(TaskType.REPORT, Prompts.system(MentorMode.ANALYST, 1, "", "", ""),
            listOf(AiMessage("user", Prompts.report(transcript(threadId)))), approvedOverBudget = approved)
        val docId = db.workspace().upsertDoc(WorkspaceDoc(section = DocSection.REPORT, title = "Business Assessment Report",
            markdown = r.text + "\n\n---\n_Generated by ${r.provider.label} (${r.model}) from the audit interview._"))
        prefs.update { it.copy(auditDone = true, auditThreadId = threadId) }
        onDone(docId)
    }

    // ---------------------------------------------------------------- lessons

    fun generateOutline(levelNo: Int, chapterNo: Int) = launch("outline:$levelNo:$chapterNo") { approved ->
        val lv = curriculum.level(levelNo)
        val ch = curriculum.chapter(levelNo, chapterNo)
        val r = ai.run(TaskType.OUTLINE, Prompts.system(MentorMode.TUTOR, levelNo, memoryText(), "", ""),
            listOf(AiMessage("user", Prompts.outline(lv.title, ch.title, ch.summary, levelNo))), approvedOverBudget = approved)
        val items = Parsing.outline(r.text)
        if (items.isEmpty()) throw AiException("The AI didn't return a usable lesson plan. Try again.", retryable = true)
        db.learn().insertLessons(items.mapIndexed { i, it ->
            LessonEntity(levelNo = levelNo, chapterNo = chapterNo, lessonNo = i + 1, title = it.title, focus = it.focus)
        })
        val cp = db.learn().chapterNow(levelNo, chapterNo) ?: ChapterProgress(levelNo, chapterNo)
        db.learn().upsertChapter(cp.copy(outlineReady = true, startedAt = cp.startedAt.takeIf { it > 0 } ?: System.currentTimeMillis()))
    }

    fun generateLesson(lessonId: Long) = launch("lesson:$lessonId") { approved ->
        val l = db.learn().lessonNow(lessonId) ?: return@launch
        val lv = curriculum.level(l.levelNo)
        val ch = curriculum.chapter(l.levelNo, l.chapterNo)
        val others = db.learn().lessonsNow(l.levelNo, l.chapterNo).filter { it.id != l.id }.joinToString("; ") { it.title }
        val r = ai.run(TaskType.LESSON, Prompts.system(MentorMode.TUTOR, l.levelNo, memoryText(), businessText(), ""),
            listOf(AiMessage("user", Prompts.lesson(l.levelNo, lv.title, ch.title, l.title, l.focus, others))),
            approvedOverBudget = approved)
        db.learn().updateLesson(l.copy(markdown = r.text, model = "${r.provider.label} · ${r.model}", generatedAt = System.currentTimeMillis(),
            sectionsDone = ""))
    }
}
