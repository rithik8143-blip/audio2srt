package com.rithik.cutwise.engine

import kotlin.math.max
import kotlin.math.min

/**
 * Builds the Edit Decision List from the analysis.
 *
 * Rules: keep chronological order; never reorder; cut only inside gaps between words (snapped to
 * the quietest 10 ms frame nearby so syllables are not clipped); leave natural breathing space that
 * depends on the sentence boundary; never trim a pause that contains speech the recogniser did not
 * transcribe.
 */
object AutomaticEditingEngine {

    private class Removal(
        var start: Long, var end: Long, val reason: Reason, val detail: String, val confidence: Float,
        val utts: List<Int>, val group: Int?, val alts: List<Int>, val review: Boolean,
    )

    private val PRIORITY = listOf(Reason.REJECTED_TAKE, Reason.FAILED_TAKE, Reason.CORRECTION, Reason.RESTART, Reason.STUTTER, Reason.FILLER)

    fun generate(
        words: List<Word>,
        analysis: AnalysisResult,
        env: Envelope,
        speech: List<SpeechSegment>,
        durationMs: Long,
        settings: EditSettings,
    ): List<EditDecision> {
        if (durationMs <= 0) return emptyList()
        if (words.isEmpty()) return listOf(EditDecision(0, 0, durationMs, true, Reason.KEPT, "No speech recognised — nothing removed", 1f))

        val n = words.size
        val reason = arrayOfNulls<Reason>(n)
        val detail = arrayOfNulls<String>(n)
        val conf = FloatArray(n) { 1f }
        val review = BooleanArray(n)
        val group = arrayOfNulls<Int>(n)
        fun mark(k: Int, r: Reason, d: String, c: Float, rv: Boolean, g: Int?) {
            val cur = reason[k]
            if (cur != null && PRIORITY.indexOf(cur) <= PRIORITY.indexOf(r)) return
            reason[k] = r; detail[k] = d; conf[k] = c; review[k] = rv; group[k] = g
        }
        for (f in analysis.flags) {
            if (!f.autoRemove) continue
            if (f.reason == Reason.FILLER && !settings.removeFillers) continue
            for (k in f.wordStart until f.wordEnd) mark(k, f.reason, f.note, f.confidence, f.confidence < 0.6f, null)
        }
        val uttOfWord = IntArray(n) { -1 }
        for (u in analysis.utterances) for (k in u.wordStart until u.wordEnd) uttOfWord[k] = u.id
        for (g in analysis.groups) {
            for (t in g.takes) {
                if (t == g.selected) continue
                val u = analysis.utterances[t]
                val s = g.scores[t]
                val r = if (s != null && !s.complete) Reason.FAILED_TAKE else Reason.REJECTED_TAKE
                val d = "Take ${g.takes.indexOf(t) + 1} of ${g.takes.size} — take ${g.takes.indexOf(g.selected) + 1} sounded best"
                for (k in u.wordStart until u.wordEnd) { reason[k] = null; mark(k, r, d, g.confidence, g.needsReview, g.id) }
            }
        }
        val keep = BooleanArray(n) { reason[it] == null }
        val removals = ArrayList<Removal>()
        val notes = ArrayList<String>()

        fun groupInfo(g: Int?): Pair<Int?, List<Int>> {
            if (g == null) return null to emptyList()
            val gr = analysis.groups.firstOrNull { it.id == g } ?: return null to emptyList()
            return g to gr.takes
        }

        // ---- (a) runs of removed words ----
        var i = 0
        while (i < n) {
            if (keep[i]) { i++; continue }
            var j = i
            while (j + 1 < n && !keep[j + 1]) j++
            // Split the run where the reason / utterance changes so each part can be restored on its own.
            val parts = ArrayList<IntRange>()
            var s = i
            for (k in i + 1..j) {
                if (reason[k] != reason[s] || uttOfWord[k] != uttOfWord[s] || group[k] != group[s]) { parts.add(s until k); s = k }
            }
            parts.add(s..j)
            val prev = if (i > 0) words[i - 1] else null
            val next = if (j + 1 < n) words[j + 1] else null
            val gb = if (prev == null) words[i].startMs else max(0, words[i].startMs - prev.endMs)
            val ga = if (next == null) durationMs - words[j].endMs else max(0, next.startMs - words[j].endMs)
            val target = when {
                prev == null -> settings.leadInMs
                next == null -> settings.leadOutMs
                settings.pauseMode == PauseMode.OFF -> max(gb, ga)
                TextNorm.endsSentence(prev.text) -> settings.sentencePause().second
                TextNorm.endsClause(prev.text) -> settings.commaPause().second
                // Joining mid-sentence: the restart usually follows a reset pause; keep it short.
                else -> settings.wordPause().second
            }
            var leftKeep = if (prev == null) 0 else min(gb, target / 2)
            var rightKeep = min(ga, target - leftKeep)
            if (prev != null) leftKeep = min(gb, target - rightKeep)
            if (next == null) rightKeep = 0
            if (prev == null) leftKeep = 0
            val leftEdge = prev?.endMs ?: 0L
            val rightEdge = next?.startMs ?: durationMs
            var cutStart = if (prev == null) 0L else leftEdge + leftKeep
            var cutEnd = if (next == null) durationMs else rightEdge - rightKeep
            // Leading / trailing removal still leaves lead-in / lead-out silence next to kept speech.
            if (prev == null && next != null) cutEnd = max(cutStart, rightEdge - min(ga, settings.leadInMs))
            if (next == null && prev != null) cutStart = min(cutEnd, leftEdge + min(gb, settings.leadOutMs))
            // Snap into the quietest frame, staying inside the gaps.
            var tight = false
            if (prev != null) {
                val lo = if (gb < 30) leftEdge - 15 else leftEdge + 15
                val hi = if (gb < 30) leftEdge + 25 else words[i].startMs + 10
                if (gb < 30) tight = true
                cutStart = snap(env, cutStart, lo, hi)
            }
            if (next != null) {
                val lo = if (ga < 30) rightEdge - 25 else words[j].endMs - 10
                val hi = if (ga < 30) rightEdge + 15 else rightEdge - 15
                if (ga < 30) tight = true
                cutEnd = snap(env, cutEnd, lo, hi)
            }
            if (cutEnd - cutStart >= 40) {
                // Internal boundaries between parts: quietest point between the neighbouring words.
                val bounds = ArrayList<Long>()
                bounds.add(cutStart)
                for (p in 1 until parts.size) {
                    val a = words[parts[p - 1].last]; val b = words[parts[p].first]
                    bounds.add(snap(env, (a.endMs + b.startMs) / 2, min(a.endMs, b.startMs), max(a.endMs, b.startMs)).coerceIn(cutStart, cutEnd))
                }
                bounds.add(cutEnd)
                for ((pi, part) in parts.withIndex()) {
                    val a = bounds[pi]; val b = bounds[pi + 1]
                    if (b - a < 1) continue
                    val k0 = part.first
                    val (g, alts) = groupInfo(group[k0])
                    val utts = part.map { uttOfWord[it] }.filter { it >= 0 }.distinct()
                    val words0 = words.subList(part.first, part.last + 1).joinToString(" ") { it.text.trim() }
                    removals.add(Removal(a, b, reason[k0]!!, (detail[k0] ?: reason[k0]!!.label) + " · \"" + ellipsize(words0) + "\"",
                        part.minOf { conf[it] }, utts, g, alts, part.any { review[it] } || tight))
                }
            }
            i = j + 1
        }

        // ---- (b) long pauses between kept words ----
        if (settings.pauseMode != PauseMode.OFF) {
            for (k in 0 until n - 1) {
                if (!keep[k] || !keep[k + 1]) continue
                val w = words[k]; val nx = words[k + 1]
                val gap = nx.startMs - w.endMs
                val (limit, target) = when {
                    TextNorm.endsSentence(w.text) -> settings.sentencePause()
                    TextNorm.endsClause(w.text) -> settings.commaPause()
                    else -> settings.wordPause()
                }
                if (gap <= limit) continue
                if (untranscribedSpeech(speech, w.endMs + 120, nx.startMs - 120) >= 300) continue
                val a = snap(env, w.endMs + target / 2, w.endMs + 40, w.endMs + target)
                val b = snap(env, nx.startMs - target / 2, nx.startMs - target, nx.startMs - 40)
                if (b - a >= 80) removals.add(Removal(a, b, Reason.PAUSE, "Pause of ${fmtSec(gap)} shortened to ${fmtSec(gap - (b - a))}", 0.9f,
                    listOf(uttOfWord[k], uttOfWord[k + 1]).filter { it >= 0 }.distinct(), null, emptyList(), false))
            }
        }

        // ---- (c) leading / trailing silence when the first / last word is kept ----
        if (keep[0]) {
            val end = words[0].startMs - settings.leadInMs
            if (end >= 200 && untranscribedSpeech(speech, 0, end) < 300) removals.add(Removal(0, snap(env, end, end - 100, words[0].startMs - 60), Reason.LEADING_SILENCE, "Silence before the first word", 0.95f, emptyList(), null, emptyList(), false))
        }
        if (keep[n - 1]) {
            val start = words[n - 1].endMs + settings.leadOutMs
            if (durationMs - start >= 200 && untranscribedSpeech(speech, start, durationMs) < 300) removals.add(Removal(snap(env, start, words[n - 1].endMs + 60, start + 100), durationMs, Reason.TRAILING_SILENCE, "Silence after the last word", 0.95f, emptyList(), null, emptyList(), false))
        }

        // ---- assemble the partition ----
        removals.sortBy { it.start }
        val merged = ArrayList<Removal>()
        for (r in removals) {
            r.start = r.start.coerceIn(0, durationMs); r.end = r.end.coerceIn(0, durationMs)
            if (r.end - r.start < 40) continue
            val last = merged.lastOrNull()
            if (last != null && r.start < last.end) {
                if (r.end <= last.end) continue
                r.start = last.end
                if (r.end - r.start < 40) continue
            }
            merged.add(r)
        }
        val selectedRanges = analysis.groups.map { g -> analysis.utterances[g.selected].let { Triple(it.startMs, it.endMs, g) } }
        val out = ArrayList<EditDecision>()
        var cursor = 0L
        fun addKeep(a: Long, b: Long) {
            if (b <= a) return
            val sel = selectedRanges.firstOrNull { (s, e, _) -> s < b && e > a && min(e, b) - max(s, a) >= (e - s) / 2 }
            val utts = analysis.utterances.filter { it.startMs < b && it.endMs > a }.map { it.id }
            if (sel != null) out.add(EditDecision(out.size, a, b, true, Reason.SELECTED_TAKE, sel.third.note, sel.third.confidence, utts, sel.third.id, sel.third.takes, sel.third.needsReview))
            else out.add(EditDecision(out.size, a, b, true, Reason.KEPT, "Kept", 1f, utts))
        }
        for (r in merged) {
            if (r.start > cursor) {
                // A kept sliver of pure silence between two cuts is just a blip — fold it into the cut.
                val sliver = r.start - cursor < 120 && out.isNotEmpty() && !out.last().keep &&
                    words.indices.none { keep[it] && words[it].startMs < r.start && words[it].endMs > cursor }
                if (sliver) out[out.size - 1] = out.last().copy(endMs = r.start) else addKeep(cursor, r.start)
            }
            out.add(EditDecision(out.size, max(cursor, r.start), r.end, false, r.reason, r.detail, r.confidence, r.utts, r.group, r.alts, r.review))
            cursor = r.end
        }
        if (cursor < durationMs) addKeep(cursor, durationMs)
        return out.mapIndexed { idx, d -> d.copy(id = idx) }
    }

    /** ms of VAD speech inside [a, b]. */
    fun untranscribedSpeech(speech: List<SpeechSegment>, a: Long, b: Long): Long {
        if (b <= a) return 0
        var t = 0L
        for (s in speech) { val o = min(b, s.endMs) - max(a, s.startMs); if (o > 0) t += o }
        return t
    }

    /** Moves [t] to the quietest 10 ms frame within [lo, hi] (ties → closest to t). */
    fun snap(env: Envelope, t: Long, lo: Long, hi: Long): Long {
        val a = min(lo, hi); val b = max(lo, hi)
        val target = t.coerceIn(a, b)
        if (env.db.isEmpty()) return target
        var best = target; var bestDb = env.dbAt(target)
        var x = a
        while (x <= b) {
            val d = env.dbAt(x)
            if (d < bestDb - 0.5f || (d <= bestDb + 0.5f && kotlin.math.abs(x - target) < kotlin.math.abs(best - target) && d <= bestDb)) { best = x; bestDb = d }
            x += env.frameMs
        }
        return best
    }

    private fun ellipsize(s: String) = if (s.length <= 60) s else s.take(57) + "…"
    private fun fmtSec(ms: Long) = String.format(java.util.Locale.US, "%.1fs", ms / 1000.0)
}

object Edl {
    fun keptClips(edl: List<EditDecision>): List<Clip> {
        val out = ArrayList<Clip>()
        for (d in edl) {
            if (!d.keep || d.endMs <= d.startMs) continue
            val last = out.lastOrNull()
            if (last != null && d.startMs - last.endMs <= 1) out[out.size - 1] = Clip(last.startMs, d.endMs)
            else out.add(Clip(d.startMs, d.endMs))
        }
        return out
    }

    fun editedDuration(edl: List<EditDecision>) = edl.filter { it.keep }.sumOf { it.durationMs }

    /** Original-timeline position → position in the edited video (or the next kept point). */
    fun toEdited(edl: List<EditDecision>, sourceMs: Long): Long {
        var acc = 0L
        for (d in edl) {
            if (sourceMs < d.startMs) break
            if (d.keep) acc += min(sourceMs, d.endMs) - d.startMs
        }
        return acc
    }

    /** Edited-video position → original-timeline position. */
    fun toSource(edl: List<EditDecision>, editedMs: Long): Long {
        var acc = 0L
        for (d in edl) {
            if (!d.keep) continue
            if (editedMs < acc + d.durationMs) return d.startMs + (editedMs - acc)
            acc += d.durationMs
        }
        return edl.lastOrNull()?.endMs ?: 0
    }

    /** Keep / remove everything in [a, b), splitting decisions at the edges. */
    fun setRange(edl: List<EditDecision>, a: Long, b: Long, keep: Boolean): List<EditDecision> {
        if (b <= a) return edl
        val out = ArrayList<EditDecision>()
        for (d in edl) {
            if (d.endMs <= a || d.startMs >= b) { out.add(d); continue }
            if (d.startMs < a) out.add(d.copy(endMs = a))
            val s = max(a, d.startMs); val e = min(b, d.endMs)
            out.add(if (d.keep == keep) d.copy(startMs = s, endMs = e) else d.copy(startMs = s, endMs = e, keep = keep, userModified = true, needsReview = false))
            if (d.endMs > b) out.add(d.copy(startMs = b))
        }
        return renumber(out)
    }

    fun toggle(edl: List<EditDecision>, id: Int): List<EditDecision> =
        edl.map { if (it.id == id) it.copy(keep = !it.keep, userModified = true, needsReview = false) else it }

    /** Moves the start (or end) edge of decision [id]; the neighbour shrinks/grows so the partition stays intact. */
    fun moveEdge(edl: List<EditDecision>, id: Int, start: Boolean, newMs: Long): List<EditDecision> {
        val i = edl.indexOfFirst { it.id == id }
        if (i < 0) return edl
        val d = edl[i]
        val list = edl.toMutableList()
        if (start) {
            if (i == 0) return edl
            val p = edl[i - 1]
            val t = newMs.coerceIn(p.startMs + 30, d.endMs - 30)
            list[i - 1] = p.copy(endMs = t, userModified = true); list[i] = d.copy(startMs = t, userModified = true)
        } else {
            if (i == edl.size - 1) return edl
            val nx = edl[i + 1]
            val t = newMs.coerceIn(d.startMs + 30, nx.endMs - 30)
            list[i] = d.copy(endMs = t, userModified = true); list[i + 1] = nx.copy(startMs = t, userModified = true)
        }
        return list
    }

    /** Uses take [chosen] for its retake group: keeps its range, removes the other takes. */
    fun chooseTake(edl: List<EditDecision>, utterances: List<Utterance>, takes: List<Int>, chosen: Int): List<EditDecision> {
        var out = edl
        for (t in takes) {
            val u = utterances.getOrNull(t) ?: continue
            if (t != chosen) out = setRange(out, u.startMs, u.endMs, false)
        }
        val c = utterances.getOrNull(chosen) ?: return out
        return setRange(out, c.startMs, c.endMs, true)
    }

    fun renumber(edl: List<EditDecision>) = edl.filter { it.endMs > it.startMs }.mapIndexed { i, d -> d.copy(id = i) }

    fun isValidPartition(edl: List<EditDecision>, durationMs: Long): Boolean {
        if (edl.isEmpty()) return durationMs == 0L
        if (edl.first().startMs != 0L || edl.last().endMs != durationMs) return false
        for (i in 1 until edl.size) if (edl[i].startMs != edl[i - 1].endMs) return false
        return edl.all { it.endMs > it.startMs }
    }
}

/** Undo / redo over immutable EDL snapshots. */
class EditHistory(initial: List<EditDecision>, private val limit: Int = 200) {
    private val undo = ArrayDeque<List<EditDecision>>()
    private val redo = ArrayDeque<List<EditDecision>>()
    var current: List<EditDecision> = initial
        private set

    val canUndo get() = undo.isNotEmpty()
    val canRedo get() = redo.isNotEmpty()

    fun apply(next: List<EditDecision>) {
        if (next == current) return
        undo.addLast(current); if (undo.size > limit) undo.removeFirst()
        redo.clear(); current = next
    }

    fun undo(): Boolean { val p = undo.removeLastOrNull() ?: return false; redo.addLast(current); current = p; return true }
    fun redo(): Boolean { val p = redo.removeLastOrNull() ?: return false; undo.addLast(current); current = p; return true }
}
