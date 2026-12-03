package com.rithik.cutwise.engine

import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToLong

/** Turns per-frame speech probabilities (Silero VAD) into speech segments, with hysteresis. */
object VadSegmenter {
    data class Params(
        val threshold: Float = 0.5f,
        val minSpeechMs: Long = 120,
        val minSilenceMs: Long = 200,
        val padMs: Long = 40,
    )

    fun segments(probs: FloatArray, frameMs: Double, durationMs: Long, p: Params = Params()): List<SpeechSegment> {
        val off = p.threshold - 0.15f
        val raw = ArrayList<SpeechSegment>()
        var inSpeech = false
        var start = 0L
        var silenceStart = -1L
        for (i in probs.indices) {
            val t = (i * frameMs).roundToLong()
            val pr = probs[i]
            if (!inSpeech) {
                if (pr >= p.threshold) { inSpeech = true; start = t; silenceStart = -1 }
            } else {
                if (pr < off) {
                    if (silenceStart < 0) silenceStart = t
                    if (t + frameMs.roundToLong() - silenceStart >= p.minSilenceMs) {
                        raw.add(SpeechSegment(start, silenceStart)); inSpeech = false; silenceStart = -1
                    }
                } else silenceStart = -1
            }
        }
        if (inSpeech) raw.add(SpeechSegment(start, (probs.size * frameMs).roundToLong()))
        val out = ArrayList<SpeechSegment>()
        for (s in raw) {
            if (s.endMs - s.startMs < p.minSpeechMs) continue
            val a = max(0, s.startMs - p.padMs)
            val b = min(durationMs, s.endMs + p.padMs)
            if (out.isNotEmpty() && a <= out.last().endMs) out[out.size - 1] = SpeechSegment(out.last().startMs, max(b, out.last().endMs))
            else out.add(SpeechSegment(a, b))
        }
        return out
    }

    /** Fallback when no VAD model is available: adaptive energy threshold on the envelope. */
    fun fromEnvelope(env: Envelope, durationMs: Long): List<SpeechSegment> {
        if (env.db.isEmpty()) return emptyList()
        val sorted = env.db.copyOf().also { it.sort() }
        val floor = sorted[(sorted.size * 0.10).toInt().coerceAtMost(sorted.size - 1)]
        val loud = sorted[(sorted.size * 0.90).toInt().coerceAtMost(sorted.size - 1)]
        val thr = floor + max(6f, (loud - floor) * 0.35f)
        val probs = FloatArray(env.db.size) { if (env.db[it] >= thr) 1f else 0f }
        return segments(probs, env.frameMs.toDouble(), durationMs, Params(minSilenceMs = 250))
    }
}

/** A slice of audio sent to the recogniser. Words are kept only if their midpoint is in the core. */
data class Chunk(val index: Int, val startMs: Long, val endMs: Long, val coreStartMs: Long, val coreEndMs: Long)

object ChunkPlanner {
    const val MAX_CHUNK_MS = 28_000L
    private const val MIN_SPLIT_MS = 12_000L
    private const val OVERLAP_MS = 1_200L
    private const val PAD_MS = 250L

    /**
     * Groups speech into ≤ ~28 s chunks split at silences, so no word straddles a boundary.
     * Long silences are skipped entirely (silence is where Whisper hallucinates).
     * A speech region longer than one chunk is split at its quietest moment with an overlap.
     */
    fun plan(speech: List<SpeechSegment>, durationMs: Long, env: Envelope): List<Chunk> {
        if (speech.isEmpty()) return emptyList()
        // Pad + merge regions.
        val regions = ArrayList<SpeechSegment>()
        for (s in speech) {
            val a = max(0, s.startMs - PAD_MS); val b = min(durationMs, s.endMs + PAD_MS)
            if (regions.isNotEmpty() && a - regions.last().endMs < 150) regions[regions.size - 1] = SpeechSegment(regions.last().startMs, max(b, regions.last().endMs))
            else regions.add(SpeechSegment(a, b))
        }
        // Split regions longer than a chunk into overlapping pieces.
        data class Piece(val s: Long, val e: Long, val cs: Long, val ce: Long)
        val pieces = ArrayList<Piece>()
        for (r in regions) {
            if (r.endMs - r.startMs <= MAX_CHUNK_MS) { pieces.add(Piece(r.startMs, r.endMs, r.startMs, r.endMs)); continue }
            var coreStart = r.startMs
            while (r.endMs - coreStart > MAX_CHUNK_MS) {
                val cut = quietest(env, coreStart + MIN_SPLIT_MS, coreStart + MAX_CHUNK_MS - OVERLAP_MS)
                pieces.add(Piece(max(r.startMs, coreStart - if (coreStart == r.startMs) 0 else OVERLAP_MS), min(r.endMs, cut + OVERLAP_MS), coreStart, cut))
                coreStart = cut
            }
            pieces.add(Piece(max(r.startMs, coreStart - OVERLAP_MS), r.endMs, coreStart, r.endMs))
        }
        // Pack consecutive pieces into chunks while they fit.
        val chunks = ArrayList<Chunk>()
        var i = 0
        while (i < pieces.size) {
            var j = i
            while (j + 1 < pieces.size && pieces[j + 1].s >= pieces[j].e && pieces[j + 1].e - pieces[i].s <= MAX_CHUNK_MS) j++
            val first = pieces[i]; val last = pieces[j]
            // Core spans the gap between packed pieces too: anything recognised there belongs here.
            chunks.add(Chunk(chunks.size, first.s, last.e, first.cs, last.ce))
            i = j + 1
        }
        // Give each core boundary the full gap to its neighbour so no word falls between cores.
        return chunks.mapIndexed { k, c ->
            val cs = if (k == 0) 0L else if (chunks[k - 1].coreEndMs <= c.coreStartMs) (chunks[k - 1].coreEndMs + c.coreStartMs) / 2 else c.coreStartMs
            val ce = if (k == chunks.size - 1) durationMs else if (c.coreEndMs <= chunks[k + 1].coreStartMs) (c.coreEndMs + chunks[k + 1].coreStartMs) / 2 else c.coreEndMs
            c.copy(coreStartMs = cs, coreEndMs = ce)
        }
    }

    /** Fixed-size overlapping chunks over the whole file, used if speech detection is unavailable. */
    fun planFixed(durationMs: Long, env: Envelope): List<Chunk> {
        if (durationMs <= 0) return emptyList()
        return plan(listOf(SpeechSegment(0, durationMs)), durationMs, env)
    }

    fun quietest(env: Envelope, fromMs: Long, toMs: Long): Long {
        if (env.db.isEmpty() || toMs <= fromMs) return (fromMs + toMs) / 2
        var best = fromMs; var bestDb = Float.MAX_VALUE
        var t = fromMs
        while (t <= toMs) {
            // Average over 50 ms so a single quiet frame inside a word does not win.
            var sum = 0f; var n = 0
            var u = t - 20
            while (u <= t + 20) { sum += env.dbAt(max(0, u)); n++; u += env.frameMs }
            val d = sum / n
            if (d < bestDb) { bestDb = d; best = t }
            t += env.frameMs
        }
        return best
    }

    /** Merges per-chunk words onto the global timeline, dropping overlap duplicates. */
    fun merge(chunks: List<Pair<Chunk, List<Word>>>): List<Word> {
        val out = ArrayList<Word>()
        for ((c, words) in chunks.sortedBy { it.first.startMs }) {
            for (w in words) {
                val mid = (w.startMs + w.endMs) / 2
                if (mid >= c.coreStartMs && mid < c.coreEndMs) out.add(w)
            }
        }
        out.sortBy { it.startMs }
        // Enforce monotonic, non-overlapping timing.
        for (i in out.indices) {
            var w = out[i]
            if (i > 0 && w.startMs < out[i - 1].endMs) {
                val prev = out[i - 1]
                val mid = max(prev.startMs + 10, (prev.endMs + w.startMs) / 2)
                out[i - 1] = prev.copy(endMs = mid)
                w = w.copy(startMs = mid)
            }
            if (w.endMs <= w.startMs) w = w.copy(endMs = w.startMs + 10)
            out[i] = w
        }
        return out
    }
}

object Segmenter {
    const val BREAK_GAP_MS = 900L
    private const val MAX_WORDS = 45

    /** Splits words into sentence-like utterances using punctuation and pauses. */
    fun utterances(words: List<Word>): List<Utterance> {
        val out = ArrayList<Utterance>()
        var start = 0
        fun emit(endExclusive: Int) {
            if (endExclusive <= start) return
            val text = words.subList(start, endExclusive).joinToString(" ") { it.text.trim() }.replace(Regex("\\s+"), " ").trim()
            out.add(Utterance(out.size, start, endExclusive, words[start].startMs, words[endExclusive - 1].endMs, text, TextNorm.endsSentence(words[endExclusive - 1].text)))
            start = endExclusive
        }
        for (i in words.indices) {
            val w = words[i]
            val next = words.getOrNull(i + 1)
            val gap = if (next == null) 0 else next.startMs - w.endMs
            when {
                next == null -> emit(i + 1)
                TextNorm.endsSentence(w.text) -> emit(i + 1)
                gap >= BREAK_GAP_MS -> emit(i + 1)
                i + 1 - start >= MAX_WORDS -> {
                    // Over-long run without punctuation: break at the largest gap in its second half.
                    var best = i; var bestGap = -1L
                    for (k in (start + (i - start) / 2)..i) {
                        val g = words[k + 1].startMs - words[k].endMs
                        if (g > bestGap) { bestGap = g; best = k }
                    }
                    emit(best + 1)
                }
            }
        }
        return out
    }
}
