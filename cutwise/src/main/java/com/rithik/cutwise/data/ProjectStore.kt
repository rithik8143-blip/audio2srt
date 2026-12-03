package com.rithik.cutwise.data

import android.content.Context
import com.rithik.cutwise.engine.AnalysisResult
import com.rithik.cutwise.engine.Chunk
import com.rithik.cutwise.engine.EditDecision
import com.rithik.cutwise.engine.Reason
import com.rithik.cutwise.engine.RetakeGroup
import com.rithik.cutwise.engine.ReviewNote
import com.rithik.cutwise.engine.SpeechSegment
import com.rithik.cutwise.engine.TakeScore
import com.rithik.cutwise.engine.Utterance
import com.rithik.cutwise.engine.Word
import com.rithik.cutwise.engine.WordFlag
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

/**
 * Intermediate results of one project, stored as files in app storage so analysis can resume
 * after the app is killed without redoing finished stages. The source video is never copied.
 */
class ProjectStore(context: Context, val id: String) {
    val dir = File(context.filesDir, "projects/$id").apply { mkdirs() }
    val pcm = File(dir, "audio16k.pcm")
    val envelope = File(dir, "envelope.bin")
    private val audioDone = File(dir, "audio.done")
    private val vadFile = File(dir, "speech.json")
    private val chunksFile = File(dir, "chunks.json")
    private val chunkDir = File(dir, "chunks").apply { mkdirs() }
    private val transcriptAsr = File(dir, "transcript_asr.json")
    private val transcriptFile = File(dir, "transcript.json")
    private val analysisFile = File(dir, "analysis.json")
    private val edlAutoFile = File(dir, "edl_auto.json")
    private val edlFile = File(dir, "edl.json")

    var audioComplete: Boolean
        get() = audioDone.exists() && pcm.exists() && envelope.exists()
        set(v) { if (v) audioDone.writeText("ok") else audioDone.delete() }

    fun clearAudio() { audioDone.delete(); pcm.delete(); envelope.delete() }

    /** Frees the big intermediate audio once analysis is done (it can be regenerated). */
    fun dropAudioCache() { pcm.delete(); audioDone.delete() }

    // ---- speech segments ----
    fun saveSpeech(s: List<SpeechSegment>) = atomicWrite(vadFile, JSONArray().also { a -> s.forEach { a.put(JSONArray().put(it.startMs).put(it.endMs)) } }.toString())
    fun loadSpeech(): List<SpeechSegment>? = readJson(vadFile)?.let { t -> JSONArray(t).let { a -> (0 until a.length()).map { val x = a.getJSONArray(it); SpeechSegment(x.getLong(0), x.getLong(1)) } } }

    // ---- chunk plan + per-chunk transcripts ----
    fun saveChunks(c: List<Chunk>) = atomicWrite(chunksFile, JSONArray().also { a -> c.forEach { a.put(JSONArray().put(it.index).put(it.startMs).put(it.endMs).put(it.coreStartMs).put(it.coreEndMs)) } }.toString())
    fun loadChunks(): List<Chunk>? = readJson(chunksFile)?.let { t -> JSONArray(t).let { a -> (0 until a.length()).map { val x = a.getJSONArray(it); Chunk(x.getInt(0), x.getLong(1), x.getLong(2), x.getLong(3), x.getLong(4)) } } }
    private fun chunkFile(i: Int) = File(chunkDir, String.format(java.util.Locale.US, "%05d.json", i))
    fun hasChunk(i: Int) = chunkFile(i).exists()
    fun saveChunk(i: Int, words: List<Word>, lang: String) = atomicWrite(chunkFile(i), JSONObject().put("lang", lang).put("words", wordsJson(words)).toString())
    fun loadChunk(i: Int): Pair<List<Word>, String>? = readJson(chunkFile(i))?.let { val o = JSONObject(it); words(o.getJSONArray("words")) to o.optString("lang") }
    fun clearChunks() { chunksFile.delete(); chunkDir.listFiles()?.forEach { it.delete() } }

    // ---- transcript (original ASR + user-corrected) ----
    fun saveAsrTranscript(w: List<Word>, lang: String) {
        val j = JSONObject().put("lang", lang).put("words", wordsJson(w)).toString()
        atomicWrite(transcriptAsr, j); atomicWrite(transcriptFile, j)
    }
    fun saveTranscript(w: List<Word>, lang: String) = atomicWrite(transcriptFile, JSONObject().put("lang", lang).put("words", wordsJson(w)).toString())
    fun loadTranscript(): Pair<List<Word>, String>? = readJson(transcriptFile)?.let { val o = JSONObject(it); words(o.getJSONArray("words")) to o.optString("lang") }
    fun clearTranscript() { transcriptAsr.delete(); transcriptFile.delete() }
    fun loadAsrTranscript(): Pair<List<Word>, String>? = readJson(transcriptAsr)?.let { val o = JSONObject(it); words(o.getJSONArray("words")) to o.optString("lang") }

    // ---- analysis ----
    fun saveAnalysis(a: AnalysisResult) = atomicWrite(analysisFile, analysisJson(a).toString())
    fun loadAnalysis(): AnalysisResult? = readJson(analysisFile)?.let { analysis(JSONObject(it)) }

    // ---- EDL ----
    fun saveAutoEdl(e: List<EditDecision>) = atomicWrite(edlAutoFile, edlJson(e).toString())
    fun loadAutoEdl(): List<EditDecision>? = readJson(edlAutoFile)?.let { edl(JSONArray(it)) }
    fun saveEdl(e: List<EditDecision>) = atomicWrite(edlFile, edlJson(e).toString())
    fun loadEdl(): List<EditDecision>? = readJson(edlFile)?.let { edl(JSONArray(it)) } ?: loadAutoEdl()

    fun clearAnalysis() { analysisFile.delete(); edlAutoFile.delete(); edlFile.delete() }

    fun deleteAll() = dir.deleteRecursively()

    fun sizeBytes(): Long = dir.walkTopDown().filter { it.isFile }.sumOf { it.length() }

    // ------------------------------------------------------------------------------------------
    private fun atomicWrite(f: File, text: String) {
        val tmp = File(f.path + ".tmp")
        tmp.writeText(text)
        if (!tmp.renameTo(f)) { f.delete(); if (!tmp.renameTo(f)) throw java.io.IOException("Could not save ${f.name}") }
    }

    private fun readJson(f: File): String? = if (f.exists()) try { f.readText() } catch (e: Exception) { null } else null

    companion object {
        fun wordsJson(w: List<Word>) = JSONArray().also { a ->
            w.forEach { a.put(JSONArray().put(it.text).put(it.startMs).put(it.endMs).put(it.prob.toDouble()).put(it.minProb.toDouble())) }
        }

        fun words(a: JSONArray) = (0 until a.length()).map {
            val x = a.getJSONArray(it)
            Word(x.getString(0), x.getLong(1), x.getLong(2), x.getDouble(3).toFloat(), x.getDouble(4).toFloat())
        }

        fun analysisJson(r: AnalysisResult): JSONObject = JSONObject()
            .put("utts", JSONArray().also { a -> r.utterances.forEach { a.put(JSONArray().put(it.id).put(it.wordStart).put(it.wordEnd).put(it.startMs).put(it.endMs).put(it.text).put(it.terminal)) } })
            .put("flags", JSONArray().also { a -> r.flags.forEach { a.put(JSONArray().put(it.wordStart).put(it.wordEnd).put(it.reason.name).put(it.autoRemove).put(it.confidence.toDouble()).put(it.note)) } })
            .put("groups", JSONArray().also { a ->
                r.groups.forEach { g ->
                    a.put(JSONObject().put("id", g.id).put("takes", JSONArray(g.takes)).put("selected", g.selected)
                        .put("conf", g.confidence.toDouble()).put("review", g.needsReview).put("note", g.note)
                        .put("scores", JSONObject().also { s -> g.scores.forEach { (k, v) -> s.put(k.toString(), scoreJson(v)) } }))
                }
            })
            .put("notes", JSONArray().also { a -> r.notes.forEach { a.put(JSONArray().put(it.startMs).put(it.endMs).put(it.message)) } })

        private fun scoreJson(s: TakeScore) = JSONArray().put(s.completeness.toDouble()).put(s.clarity.toDouble()).put(s.fluency.toDouble())
            .put(s.pronunciation.toDouble()).put(s.audioQuality.toDouble()).put(s.naturalDelivery.toDouble()).put(s.total.toDouble()).put(s.complete)

        private fun score(a: JSONArray) = TakeScore(a.getDouble(0).toFloat(), a.getDouble(1).toFloat(), a.getDouble(2).toFloat(),
            a.getDouble(3).toFloat(), a.getDouble(4).toFloat(), a.getDouble(5).toFloat(), a.getDouble(6).toFloat(), a.getBoolean(7))

        fun analysis(o: JSONObject): AnalysisResult {
            val ua = o.getJSONArray("utts")
            val utts = (0 until ua.length()).map { val x = ua.getJSONArray(it); Utterance(x.getInt(0), x.getInt(1), x.getInt(2), x.getLong(3), x.getLong(4), x.getString(5), x.getBoolean(6)) }
            val fa = o.getJSONArray("flags")
            val flags = (0 until fa.length()).map { val x = fa.getJSONArray(it); WordFlag(x.getInt(0), x.getInt(1), Reason.valueOf(x.getString(2)), x.getBoolean(3), x.getDouble(4).toFloat(), x.getString(5)) }
            val ga = o.getJSONArray("groups")
            val groups = (0 until ga.length()).map {
                val g = ga.getJSONObject(it)
                val ta = g.getJSONArray("takes")
                val sc = g.getJSONObject("scores")
                RetakeGroup(g.getInt("id"), (0 until ta.length()).map { k -> ta.getInt(k) }, g.getInt("selected"),
                    sc.keys().asSequence().associate { k -> k.toInt() to score(sc.getJSONArray(k)) },
                    g.getDouble("conf").toFloat(), g.getBoolean("review"), g.getString("note"))
            }
            val na = o.getJSONArray("notes")
            val notes = (0 until na.length()).map { val x = na.getJSONArray(it); ReviewNote(x.getLong(0), x.getLong(1), x.getString(2)) }
            return AnalysisResult(utts, flags, groups, notes)
        }

        fun edlJson(e: List<EditDecision>) = JSONArray().also { a ->
            e.forEach { d ->
                a.put(JSONObject().put("id", d.id).put("s", d.startMs).put("e", d.endMs).put("keep", d.keep).put("r", d.reason.name)
                    .put("d", d.detail).put("c", d.confidence.toDouble()).put("u", JSONArray(d.utteranceIds)).put("g", d.groupId ?: -1)
                    .put("alt", JSONArray(d.alternativeUtteranceIds)).put("rv", d.needsReview).put("um", d.userModified))
            }
        }

        fun edl(a: JSONArray) = (0 until a.length()).map {
            val o = a.getJSONObject(it)
            val u = o.getJSONArray("u"); val alt = o.getJSONArray("alt")
            EditDecision(o.getInt("id"), o.getLong("s"), o.getLong("e"), o.getBoolean("keep"), Reason.valueOf(o.getString("r")), o.getString("d"),
                o.getDouble("c").toFloat(), (0 until u.length()).map { k -> u.getInt(k) }, o.getInt("g").takeIf { g -> g >= 0 },
                (0 until alt.length()).map { k -> alt.getInt(k) }, o.getBoolean("rv"), o.getBoolean("um"))
        }
    }
}
