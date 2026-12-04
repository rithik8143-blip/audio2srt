package com.rithik.academy.mentor

import org.json.JSONArray
import org.json.JSONObject

data class OutlineItem(val title: String, val focus: String)
data class ProposalItem(val title: String, val detail: String, val rationale: String)
data class MemoryCandidate(val kind: String, val text: String, val topic: String)
data class ScoreBlock(val score: Int, val max: Int, val passed: Boolean?, val weak: List<String>)

/** Pure parsing helpers for structured blocks the mentor emits. Unit-tested. */
object Parsing {
    private val fence = Regex("```(\\w+)\\s*\\n([\\s\\S]*?)```")

    fun block(text: String, tag: String): String? =
        fence.findAll(text).firstOrNull { it.groupValues[1].equals(tag, ignoreCase = true) }?.groupValues?.get(2)?.trim()

    /** Message text as shown to the user: machine blocks removed. */
    fun display(text: String): String =
        fence.replace(text) { m -> if (m.groupValues[1].lowercase() in setOf("roadmap", "score", "result")) "" else m.value }.trim()

    /** Finds the first JSON array in a reply, tolerating code fences and stray prose. */
    fun jsonArray(text: String): JSONArray? {
        val start = text.indexOf('[')
        val end = text.lastIndexOf(']')
        if (start < 0 || end <= start) return null
        return runCatching { JSONArray(text.substring(start, end + 1)) }.getOrNull()
    }

    fun outline(text: String): List<OutlineItem> {
        val arr = jsonArray(text) ?: return emptyList()
        return (0 until arr.length()).mapNotNull { arr.optJSONObject(it) }
            .map { OutlineItem(it.optString("title").trim(), it.optString("focus").trim()) }
            .filter { it.title.isNotEmpty() }
            .take(6)
    }

    fun proposals(text: String): List<ProposalItem> {
        val arr = block(text, "roadmap")?.let { jsonArray(it) } ?: return emptyList()
        return (0 until arr.length()).mapNotNull { arr.optJSONObject(it) }
            .map { ProposalItem(it.optString("title").trim(), it.optString("detail").trim(), it.optString("rationale").trim()) }
            .filter { it.title.isNotEmpty() }
    }

    fun memories(text: String, allowedKinds: Collection<String>): List<MemoryCandidate> {
        val arr = jsonArray(text) ?: return emptyList()
        return (0 until arr.length()).mapNotNull { arr.optJSONObject(it) }
            .map { MemoryCandidate(it.optString("kind").uppercase().trim(), it.optString("text").trim(), it.optString("topic").trim()) }
            .filter { it.text.isNotEmpty() && it.kind in allowedKinds }
    }

    /** Reads a ```score``` or ```result``` block. */
    fun score(text: String): ScoreBlock? {
        val raw = block(text, "result") ?: block(text, "score") ?: return null
        val o = runCatching { JSONObject(raw) }.getOrNull() ?: return null
        val max = o.optInt("max", 0)
        if (max <= 0) return null
        val score = o.optInt("score", 0).coerceIn(0, max)
        val weakArr = o.optJSONArray("weaknesses") ?: o.optJSONArray("weak_topics")
        val weak = weakArr?.let { a -> (0 until a.length()).map { a.optString(it) }.filter { it.isNotBlank() } } ?: emptyList()
        val passed = if (o.has("passed")) o.optBoolean("passed") else null
        return ScoreBlock(score, max, passed, weak)
    }

    /** Level exams pass at 70 % — computed from the numbers, not from the model's own "passed" flag. */
    fun examPassed(s: ScoreBlock): Boolean = s.score * 100 >= s.max * 70
}
