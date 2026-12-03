package com.rithik.cutwise.engine

import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min

/** Recording-level audio checks and the safe loudness gain used at export. */
object AudioQualityAnalyzer {

    data class Summary(
        val noiseFloorDb: Float,
        val speechLevelDb: Float,
        val peakDb: Float,
        val clippedFrames: Int,
        /** Static gain (dB) that brings speech to ~-20 dBFS RMS without pushing peaks over -1 dBFS. */
        val normalizeGainDb: Float,
        val notes: List<ReviewNote>,
    )

    fun analyze(env: Envelope, speech: List<SpeechSegment>, utterances: List<Utterance>, peak: Float): Summary {
        if (env.db.isEmpty()) return Summary(-60f, -20f, 0f, 0, 0f, emptyList())
        val notes = ArrayList<ReviewNote>()
        val inSpeech = BooleanArray(env.db.size)
        for (s in speech) for (f in env.frameAt(s.startMs)..env.frameAt(s.endMs)) inSpeech[f] = true
        val all = env.db.copyOf().also { it.sort() }
        val floor = all[(all.size * 0.1).toInt().coerceAtMost(all.size - 1)]
        val speechFrames = env.db.filterIndexed { i, _ -> inSpeech[i] }.sorted()
        val speechDb = if (speechFrames.isEmpty()) -30f else speechFrames[(speechFrames.size * 0.7).toInt().coerceAtMost(speechFrames.size - 1)]
        val peakDb = if (peak <= 0f) -100f else (20 * kotlin.math.log10(peak.toDouble())).toFloat()

        // Clipping: frames with clipped samples, merged within 500 ms.
        var clipped = 0
        var runStart = -1; var runEnd = -1
        fun flushClip() { if (runStart >= 0) notes.add(ReviewNote(runStart.toLong() * env.frameMs, (runEnd + 1L) * env.frameMs, "Clipping — audio is distorted here")); runStart = -1 }
        for (f in env.db.indices) {
            if (env.clipped[f] <= 2) continue
            clipped++
            if (runStart >= 0 && f - runEnd <= 50) runEnd = f else { flushClip(); runStart = f; runEnd = f }
        }
        flushClip()

        // Dropouts: digital silence inside speech.
        var d0 = -1
        for (f in env.db.indices) {
            val drop = inSpeech[f] && env.db[f] <= -90f
            if (drop && d0 < 0) d0 = f
            if (!drop && d0 >= 0) {
                if (f - d0 >= 5) notes.add(ReviewNote(d0.toLong() * env.frameMs, f.toLong() * env.frameMs, "Audio dropout"))
                d0 = -1
            }
        }

        // Sudden level changes between sentences.
        for (u in utterances) {
            val a = env.frameAt(u.startMs); val b = env.frameAt(u.endMs)
            if (b - a < 30) continue
            val fr = env.db.copyOfRange(a, b + 1).also { it.sort() }
            val lvl = fr[(fr.size * 0.7).toInt().coerceAtMost(fr.size - 1)]
            if (abs(lvl - speechDb) > 9f) notes.add(ReviewNote(u.startMs, u.endMs, if (lvl > speechDb) "Much louder than the rest of the recording" else "Much quieter than the rest of the recording"))
        }

        val gain = min(max(-20f - speechDb, -6f), 12f).let { g -> min(g, -1f - peakDb) }.coerceAtLeast(-6f)
        return Summary(floor, speechDb, peakDb, clipped, gain, notes)
    }
}
