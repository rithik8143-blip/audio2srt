package com.rithik.cutwise.engine

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class EngineUnitsTest {

    @Test
    fun normalisationKeepsAnyScript() {
        assertEquals("lets", TextNorm.norm("Let's"))
        assertEquals("information", TextNorm.norm("information..."))
        assertEquals("నమస్కారం", TextNorm.norm("నమస్కారం,"))
        assertTrue(TextNorm.isFiller("Um,"))
        assertTrue(TextNorm.endsSentence("done."))
        assertFalse(TextNorm.endsSentence("Dr."))
        assertTrue(TextNorm.trailsOff("analysing..."))
    }

    @Test
    fun similarityMeasures() {
        val a = "critical thinking means analysing".split(" ")
        val b = "critical thinking means analysing information objectively".split(" ")
        assertEquals(4, Similarity.commonPrefix(a, b))
        assertEquals(1f, Similarity.prefix(a, b), 0.001f)
        assertTrue(Similarity.full(a, b) < 0.7f)
        assertTrue(Similarity.wordEq("analysing", "analyzing"))
        assertFalse(Similarity.wordEq("cat", "car"))
        assertTrue(Similarity.trigramCosine("analysing information", "analyzing information") > 0.7f)
    }

    @Test
    fun segmentationUsesPunctuationAndPauses() {
        val w = script("Hello there. How are you |1200| I am fine")
        val u = Segmenter.utterances(w)
        assertEquals(3, u.size)
        assertTrue(u[0].terminal)
        assertFalse(u[1].terminal)
        assertEquals("I am fine", u[2].text)
    }

    @Test
    fun vadHysteresis() {
        // 32 ms frames: 10 silent, 20 speech, 3 dips (too short to split), 20 speech, 20 silent.
        val probs = FloatArray(10) { 0.1f } + FloatArray(20) { 0.9f } + FloatArray(3) { 0.2f } + FloatArray(20) { 0.8f } + FloatArray(20) { 0.05f }
        val segs = VadSegmenter.segments(probs, 32.0, 73 * 32L)
        assertEquals(1, segs.size)
        assertTrue(segs[0].startMs in 250..330)
    }

    @Test
    fun chunkPlanSplitsAtSilenceAndCoversEverything() {
        // 10 minutes of 6 s speech / 1 s silence.
        val speech = (0 until 85).map { SpeechSegment(it * 7000L, it * 7000L + 6000) }
        val duration = 600_000L
        val env = Envelope(10, FloatArray(60001) { f -> if (speech.any { s -> f * 10L in s.startMs until s.endMs }) -20f else -60f })
        val chunks = ChunkPlanner.plan(speech, duration, env)
        assertTrue(chunks.all { it.endMs - it.startMs <= ChunkPlanner.MAX_CHUNK_MS })
        // Cores tile the timeline without holes.
        assertEquals(0L, chunks.first().coreStartMs)
        assertEquals(duration, chunks.last().coreEndMs)
        for (i in 1 until chunks.size) assertEquals(chunks[i - 1].coreEndMs, chunks[i].coreStartMs)
        for (s in speech) assertTrue(chunks.any { it.startMs <= s.startMs && it.endMs >= s.endMs })
    }

    @Test
    fun longSpeechRegionIsSplitWithOverlapAndMergedWithoutDuplicates() {
        val speech = listOf(SpeechSegment(0, 70_000))
        val env = Envelope(10, FloatArray(7001) { -20f }.also { it[2500] = -70f; it[5000] = -70f })
        val chunks = ChunkPlanner.plan(speech, 70_000, env)
        assertTrue(chunks.size >= 3)
        // Every word appears in two overlapping chunks; merge must keep exactly one copy.
        val allWords = (0 until 140).map { Word("w$it", it * 500L, it * 500L + 300) }
        val perChunk = chunks.map { c -> c to allWords.filter { it.startMs >= c.startMs && it.endMs <= c.endMs } }
        val merged = ChunkPlanner.merge(perChunk)
        assertEquals(allWords.map { it.text }, merged.map { it.text })
    }

    @Test
    fun edlOperationsKeepAValidPartition() {
        val r = run("Today I want to show you three ways to |1600| Today I want to show you three simple ways to focus. |3000| Done.")
        var edl = r.edl
        assertTrue(Edl.isValidPartition(edl, r.duration))
        val removed = edl.first { !it.keep }
        edl = Edl.toggle(edl, removed.id)
        assertTrue(edl.all { it.keep || it.reason == Reason.PAUSE || it.reason == Reason.LEADING_SILENCE || it.reason == Reason.TRAILING_SILENCE })
        edl = Edl.setRange(edl, 1000, 2000, false)
        assertTrue(Edl.isValidPartition(edl, r.duration))
        assertFalse(edl.single { it.startMs == 1000L }.keep)
        val mid = edl.first { it.startMs == 1000L }
        edl = Edl.moveEdge(edl, mid.id, start = true, newMs = 900)
        assertTrue(Edl.isValidPartition(edl, r.duration))
        assertEquals(900L, edl.first { !it.keep && it.userModified }.startMs)
    }

    @Test
    fun chooseAlternativeTake() {
        val r = run("Focus is a skill you can train. |1500| Focus is a skill you can train well.")
        val g = r.analysis.groups.single()
        val other = g.takes.first { it != g.selected }
        val edl = Edl.chooseTake(r.edl, r.analysis.utterances, g.takes, other)
        val rr = Run(r.words, r.analysis, edl, r.duration)
        assertEquals(r.analysis.utterances[other].text, rr.editedText())
    }

    @Test
    fun undoRedo() {
        val a = listOf(EditDecision(0, 0, 100, true, Reason.KEPT, "", 1f))
        val h = EditHistory(a)
        val b = Edl.toggle(a, 0)
        h.apply(b)
        assertTrue(h.canUndo)
        h.undo(); assertEquals(a, h.current)
        h.redo(); assertEquals(b, h.current)
    }

    @Test
    fun timelineConversion() {
        val edl = listOf(
            EditDecision(0, 0, 1000, true, Reason.KEPT, "", 1f),
            EditDecision(1, 1000, 3000, false, Reason.PAUSE, "", 1f),
            EditDecision(2, 3000, 5000, true, Reason.KEPT, "", 1f),
        )
        assertEquals(3000L, Edl.editedDuration(edl))
        assertEquals(1500L, Edl.toEdited(edl, 3500))
        assertEquals(1000L, Edl.toEdited(edl, 2000))
        assertEquals(3500L, Edl.toSource(edl, 1500))
        assertEquals(listOf(Clip(0, 1000), Clip(3000, 5000)), Edl.keptClips(edl))
    }

    @Test
    fun scenarioF_fortyFiveMinutesWithRetakesStaysCoherent() {
        val rnd = Random(7)
        val vocab = ("memory attention habit brain focus stress sleep learning practice reward signal " +
            "neuron pattern skill emotion choice reason evidence question answer story method science " +
            "theory model system change growth effort time energy mind body daily simple hard clear " +
            "strong quiet deep slow fast early late better worse every often rarely always never " +
            "builds shapes drives blocks trains guides tests improves reduces creates explains shows").split(" ")
        val sentences = (0 until 420).map {
            val n = 7 + rnd.nextInt(6)
            (0 until n).joinToString(" ") { vocab[rnd.nextInt(vocab.size)] }.replaceFirstChar { c -> c.uppercase() } + "."
        }
        val sb = StringBuilder()
        var expectedRetakes = 0
        for (s in sentences) {
            if (rnd.nextInt(6) == 0) {
                val w = s.split(" ")
                sb.append(w.take(4).joinToString(" ")).append(" |1500| ")
                expectedRetakes++
            }
            sb.append(s).append(" |").append(400 + rnd.nextInt(2500)).append("| ")
        }
        val t0 = System.nanoTime()
        val r = run(sb.toString())
        val ms = (System.nanoTime() - t0) / 1_000_000
        assertTrue("analysis took $ms ms", ms < 20_000)
        assertTrue("recording ${r.duration / 60000} min", r.duration > 30 * 60_000)
        assertTrue(Edl.isValidPartition(r.edl, r.duration))
        assertEquals(expectedRetakes, r.analysis.groups.size)
        assertEquals(sentences.joinToString(" "), r.editedText())
    }
}
