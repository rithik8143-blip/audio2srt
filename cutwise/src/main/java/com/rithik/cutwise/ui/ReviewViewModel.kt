package com.rithik.cutwise.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.rithik.cutwise.data.ProjectEntity
import com.rithik.cutwise.data.Repository
import com.rithik.cutwise.engine.AnalysisResult
import com.rithik.cutwise.engine.EditDecision
import com.rithik.cutwise.engine.EditHistory
import com.rithik.cutwise.engine.Edl
import com.rithik.cutwise.engine.Envelope
import com.rithik.cutwise.engine.Word
import com.rithik.cutwise.media.AudioExtractor
import com.rithik.cutwise.repo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

data class ReviewState(
    val loading: Boolean = true,
    val error: String? = null,
    val project: ProjectEntity? = null,
    val words: List<Word> = emptyList(),
    val language: String = "",
    val analysis: AnalysisResult? = null,
    val envelope: Envelope = Envelope.EMPTY,
    val edl: List<EditDecision> = emptyList(),
    val autoEdl: List<EditDecision> = emptyList(),
    val selected: Int? = null,
    val canUndo: Boolean = false,
    val canRedo: Boolean = false,
) {
    val editedMs get() = Edl.editedDuration(edl)
    val selectedDecision get() = selected?.let { s -> edl.firstOrNull { it.id == s } }
}

class ReviewViewModel(app: Application, handle: SavedStateHandle) : AndroidViewModel(app) {
    val id: String = handle.get<String>("id") ?: ""
    private val repo: Repository = app.repo
    private val store = repo.store(id)
    private var history: EditHistory? = null
    private val _state = MutableStateFlow(ReviewState())
    val state: StateFlow<ReviewState> = _state

    init { load() }

    fun load() = viewModelScope.launch {
        try {
            val loaded = withContext(Dispatchers.IO) {
                val p = repo.dao.get(id) ?: error("Project not found")
                val t = store.loadTranscript() ?: error("No transcript yet — run the analysis first.")
                val a = store.loadAnalysis() ?: error("No analysis yet — run the analysis first.")
                val auto = store.loadAutoEdl() ?: emptyList()
                val edl = store.loadEdl() ?: auto
                val env = AudioExtractor.readEnvelope(store.envelope)
                ReviewState(false, null, p, t.first, t.second, a, env, edl, auto)
            }
            history = EditHistory(loaded.edl)
            _state.value = loaded
        } catch (e: Exception) {
            _state.value = ReviewState(loading = false, error = e.message)
        }
    }

    private fun commit(next: List<EditDecision>, select: Int? = _state.value.selected) {
        val h = history ?: return
        h.apply(next)
        publish(select)
    }

    private fun publish(select: Int?) {
        val h = history ?: return
        val edl = h.current
        _state.value = _state.value.copy(edl = edl, canUndo = h.canUndo, canRedo = h.canRedo, selected = select?.takeIf { s -> edl.any { it.id == s } })
        viewModelScope.launch(Dispatchers.IO) {
            store.saveEdl(edl)
            repo.dao.get(id)?.let { p ->
                repo.dao.update(p.copy(editedDurationMs = Edl.editedDuration(edl), reviewCount = edl.count { it.needsReview }, updatedAt = System.currentTimeMillis()))
            }
        }
    }

    fun select(id: Int?) { _state.value = _state.value.copy(selected = id) }
    fun selectAt(ms: Long) { select(_state.value.edl.firstOrNull { ms >= it.startMs && ms < it.endMs }?.id) }

    fun toggle(decisionId: Int) = commit(Edl.toggle(_state.value.edl, decisionId), decisionId)
    fun setRange(a: Long, b: Long, keep: Boolean) = commit(Edl.setRange(_state.value.edl, a, b, keep))

    fun nudge(decisionId: Int, start: Boolean, deltaMs: Long) {
        val d = _state.value.edl.firstOrNull { it.id == decisionId } ?: return
        commit(Edl.moveEdge(_state.value.edl, decisionId, start, (if (start) d.startMs else d.endMs) + deltaMs), decisionId)
    }

    fun chooseTake(groupId: Int, utteranceId: Int) {
        val a = _state.value.analysis ?: return
        val g = a.groups.firstOrNull { it.id == groupId } ?: return
        commit(Edl.chooseTake(_state.value.edl, a.utterances, g.takes, utteranceId))
    }

    fun rejectUtterance(utteranceId: Int, keep: Boolean) {
        val u = _state.value.analysis?.utterances?.getOrNull(utteranceId) ?: return
        setRange(u.startMs, u.endMs, keep)
    }

    fun undo() { if (history?.undo() == true) publish(_state.value.selected) }
    fun redo() { if (history?.redo() == true) publish(_state.value.selected) }

    /** Back to the AI's original decisions (undoable). */
    fun resetToAuto() { val auto = _state.value.autoEdl; if (auto.isNotEmpty()) commit(auto, null) }

    /** Manual transcript correction. Timing is kept; only the words' text changes. */
    fun editUtterance(utteranceId: Int, newText: String) {
        val s = _state.value
        val a = s.analysis ?: return
        val u = a.utterances.getOrNull(utteranceId) ?: return
        val newWords = newText.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }
        if (newWords.isEmpty()) return
        val old = s.words.subList(u.wordStart, u.wordEnd)
        val replaced: List<Word> = if (newWords.size == old.size) old.mapIndexed { i, w -> w.copy(text = newWords[i], prob = 1f, minProb = 1f) }
        else {
            // Different word count: spread the new words evenly over the original time span.
            val span = (u.endMs - u.startMs).coerceAtLeast(newWords.size * 10L)
            newWords.mapIndexed { i, t -> Word(t, u.startMs + span * i / newWords.size, u.startMs + span * (i + 1) / newWords.size - 5, 1f, 1f) }
        }
        val words = s.words.subList(0, u.wordStart) + replaced + s.words.subList(u.wordEnd, s.words.size)
        val delta = replaced.size - old.size
        val utts = a.utterances.map {
            when {
                it.id == u.id -> it.copy(wordEnd = it.wordEnd + delta, text = newWords.joinToString(" "))
                it.wordStart >= u.wordEnd -> it.copy(wordStart = it.wordStart + delta, wordEnd = it.wordEnd + delta)
                else -> it
            }
        }
        val flags = a.flags.filter { it.wordEnd <= u.wordStart || it.wordStart >= u.wordEnd }
            .map { if (it.wordStart >= u.wordEnd) it.copy(wordStart = it.wordStart + delta, wordEnd = it.wordEnd + delta) else it }
        val analysis = a.copy(utterances = utts, flags = flags)
        _state.value = s.copy(words = words, analysis = analysis)
        viewModelScope.launch(Dispatchers.IO) {
            store.saveTranscript(words, s.language)
            store.saveAnalysis(analysis)
            repo.log(id, "Transcript corrected: \"${u.text}\" → \"${newText.trim()}\"")
        }
    }

    /** Re-runs retake detection and edit decisions on the (corrected) transcript. Replaces current edits. */
    fun reanalyse(onStarted: () -> Unit) = viewModelScope.launch(Dispatchers.IO) {
        repo.startAnalysis(id, Repository.RedoFrom.DECISIONS)
        withContext(Dispatchers.Main) { onStarted() }
    }
}
