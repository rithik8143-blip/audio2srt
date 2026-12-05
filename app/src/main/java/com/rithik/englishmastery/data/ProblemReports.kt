package com.rithik.englishmastery.data

import android.content.Context
import com.rithik.englishmastery.core.model.Exercise
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.io.File
import java.io.OutputStream

/** One learner report about an exercise that looks wrong. Stored only on the phone. */
@Serializable
data class ProblemReport(
    val exerciseId: String,
    val reason: String,
    val note: String,
    val instruction: String,
    val prompt: String,
    val acceptedAnswers: List<String>,
    val learnerAnswer: String,
    val createdAt: Long,
)

/**
 * "Report a problem" store. Reports are kept in a small file in the app's private storage and can be
 * exported as text from Settings, so they can be sent to whoever maintains the content.
 */
class ProblemReports(context: Context) {
    private val file = File(context.filesDir, "problem_reports.json")
    private val json = Json { ignoreUnknownKeys = true; prettyPrint = false }
    private val _reports = MutableStateFlow(load())
    val reports: StateFlow<List<ProblemReport>> = _reports

    private fun load(): List<ProblemReport> = runCatching {
        if (!file.exists()) emptyList() else json.decodeFromString<List<ProblemReport>>(file.readText())
    }.getOrDefault(emptyList())

    private suspend fun save(list: List<ProblemReport>) = withContext(Dispatchers.IO) {
        file.writeText(json.encodeToString(kotlinx.serialization.builtins.ListSerializer(ProblemReport.serializer()), list))
        _reports.value = list
    }

    suspend fun add(ex: Exercise, reason: String, note: String, learnerAnswer: String) {
        save(_reports.value + ProblemReport(ex.id, reason, note.trim(), ex.instruction, ex.prompt.ifBlank { ex.audio ?: "" },
            ex.answers, learnerAnswer, System.currentTimeMillis()))
    }

    suspend fun clear() = save(emptyList())

    suspend fun export(out: OutputStream) = withContext(Dispatchers.IO) {
        val fmt = java.text.SimpleDateFormat("yyyy-MM-dd HH:mm", java.util.Locale.US)
        out.bufferedWriter().use { w ->
            w.write("English Mastery — problem reports (${_reports.value.size})\n\n")
            _reports.value.forEachIndexed { i, r ->
                w.write("${i + 1}. [${r.exerciseId}] ${r.reason} — ${fmt.format(java.util.Date(r.createdAt))}\n")
                w.write("   Task: ${r.instruction}\n")
                if (r.prompt.isNotBlank()) w.write("   Prompt: ${r.prompt}\n")
                w.write("   Accepted: ${r.acceptedAnswers.joinToString(" | ")}\n")
                if (r.learnerAnswer.isNotBlank()) w.write("   My answer: ${r.learnerAnswer}\n")
                if (r.note.isNotBlank()) w.write("   Note: ${r.note}\n")
                w.write("\n")
            }
        }
    }

    companion object {
        val reasons = listOf(
            "My correct answer was marked wrong",
            "The given answer looks wrong",
            "The question is confusing",
            "Spelling or typing mistake",
            "Audio problem",
            "Something else",
        )
    }
}
