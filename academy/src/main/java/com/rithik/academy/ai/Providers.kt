package com.rithik.academy.ai

import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.SocketTimeoutException
import java.net.URL
import java.net.URLEncoder
import java.net.UnknownHostException

interface AiProvider {
    val id: ProviderId
    /** Blocking call; run on Dispatchers.IO. */
    fun complete(model: String, req: AiRequest, apiKey: String): AiResult
    /** Model ids this key can use, for the availability check in Settings. */
    fun listModels(apiKey: String): List<String>
    val supportsWebSearch: Boolean
}

internal object Http {
    fun call(url: String, method: String, headers: Map<String, String>, body: String?, readTimeoutMs: Int = 180_000): String {
        val conn = try {
            (URL(url).openConnection() as HttpURLConnection).apply {
                requestMethod = method
                connectTimeout = 20_000
                readTimeout = readTimeoutMs
                headers.forEach { (k, v) -> setRequestProperty(k, v) }
                if (body != null) {
                    doOutput = true
                    setRequestProperty("Content-Type", "application/json; charset=utf-8")
                    outputStream.use { it.write(body.toByteArray()) }
                }
            }
        } catch (e: UnknownHostException) {
            throw AiException("No internet connection.", retryable = false)
        }
        try {
            val code = try { conn.responseCode } catch (e: SocketTimeoutException) {
                throw AiException("The AI provider took too long to answer.", retryable = true)
            }
            val text = (if (code in 200..299) conn.inputStream else conn.errorStream)?.bufferedReader()?.use { it.readText() } ?: ""
            if (code !in 200..299) throw AiException(describe(code, text), retryable = code == 429 || code >= 500)
            return text
        } finally {
            conn.disconnect()
        }
    }

    fun describe(code: Int, body: String): String {
        val msg = runCatching {
            val o = JSONObject(body)
            o.optJSONObject("error")?.optString("message")?.takeIf { it.isNotBlank() } ?: o.optString("message")
        }.getOrNull().orEmpty().take(300)
        val hint = when (code) {
            400 -> "Request rejected"
            401, 403 -> "API key not accepted — check it in Settings"
            404 -> "Model not found — pick another model in Settings"
            429 -> "Rate limit or quota reached at the provider"
            in 500..599 -> "Provider is having problems"
            else -> "HTTP $code"
        }
        return if (msg.isBlank()) "$hint." else "$hint: $msg"
    }
}

class GeminiProvider : AiProvider {
    override val id = ProviderId.GEMINI
    override val supportsWebSearch = true
    private val base = "https://generativelanguage.googleapis.com/v1beta"

    override fun complete(model: String, req: AiRequest, apiKey: String): AiResult {
        val contents = JSONArray()
        Messages.normalize(req.messages).forEach { m ->
            contents.put(JSONObject()
                .put("role", if (m.role == "assistant") "model" else "user")
                .put("parts", JSONArray().put(JSONObject().put("text", m.text))))
        }
        val body = JSONObject()
            .put("systemInstruction", JSONObject().put("parts", JSONArray().put(JSONObject().put("text", req.system))))
            .put("contents", contents)
            .put("generationConfig", JSONObject()
                // Thinking models spend output tokens on thoughts too, so leave generous headroom.
                .put("maxOutputTokens", req.maxOutputTokens + 4096)
                .put("temperature", req.temperature))
        if (req.webSearch) body.put("tools", JSONArray().put(JSONObject().put("google_search", JSONObject())))

        val raw = Http.call("$base/models/${URLEncoder.encode(model, "UTF-8")}:generateContent", "POST",
            mapOf("x-goog-api-key" to apiKey), body.toString())
        return parse(raw, model)
    }

    internal fun parse(raw: String, model: String): AiResult {
        val o = JSONObject(raw)
        val cand = o.optJSONArray("candidates")?.optJSONObject(0)
            ?: throw AiException(o.optJSONObject("promptFeedback")?.optString("blockReason")?.let { "Blocked by provider: $it" } ?: "Empty answer from Gemini.")
        val parts = cand.optJSONObject("content")?.optJSONArray("parts") ?: JSONArray()
        val text = buildString {
            for (i in 0 until parts.length()) {
                val p = parts.getJSONObject(i)
                if (!p.optBoolean("thought", false)) append(p.optString("text"))
            }
        }.trim()
        if (text.isEmpty()) throw AiException("Gemini returned no text (finish reason: ${cand.optString("finishReason")}).", retryable = true)
        val cites = ArrayList<Citation>()
        val gm = cand.optJSONObject("groundingMetadata")
        gm?.optJSONArray("groundingChunks")?.let { arr ->
            for (i in 0 until arr.length()) arr.getJSONObject(i).optJSONObject("web")?.let {
                cites += Citation(it.optString("title").ifBlank { it.optString("uri") }, it.optString("uri"))
            }
        }
        val u = o.optJSONObject("usageMetadata")
        return AiResult(
            text = text, provider = id, model = model,
            inputTokens = u?.optInt("promptTokenCount") ?: 0,
            outputTokens = (u?.optInt("candidatesTokenCount") ?: 0) + (u?.optInt("thoughtsTokenCount") ?: 0),
            citations = cites.distinctBy { it.url },
            searched = gm != null && (gm.optJSONArray("webSearchQueries")?.length() ?: 0) > 0,
        )
    }

    override fun listModels(apiKey: String): List<String> {
        val raw = Http.call("$base/models?pageSize=200", "GET", mapOf("x-goog-api-key" to apiKey), null, 30_000)
        val arr = JSONObject(raw).optJSONArray("models") ?: return emptyList()
        return (0 until arr.length()).map { arr.getJSONObject(it) }
            .filter { m -> m.optJSONArray("supportedGenerationMethods")?.toString()?.contains("generateContent") == true }
            .map { it.optString("name").removePrefix("models/") }
            .filter { it.startsWith("gemini") }
    }
}

class AnthropicProvider : AiProvider {
    override val id = ProviderId.ANTHROPIC
    override val supportsWebSearch = true
    private val headersFor = { key: String -> mapOf("x-api-key" to key, "anthropic-version" to "2023-06-01") }

    override fun complete(model: String, req: AiRequest, apiKey: String): AiResult {
        val msgs = JSONArray()
        Messages.normalize(req.messages).forEach { msgs.put(JSONObject().put("role", it.role).put("content", it.text)) }
        val body = JSONObject()
            .put("model", model)
            .put("max_tokens", req.maxOutputTokens)
            .put("system", req.system)
            .put("messages", msgs)
        if (req.webSearch) body.put("tools", JSONArray().put(JSONObject()
            .put("type", "web_search_20250305").put("name", "web_search").put("max_uses", 5)))
        val raw = Http.call("https://api.anthropic.com/v1/messages", "POST", headersFor(apiKey), body.toString())
        return parse(raw, model)
    }

    internal fun parse(raw: String, model: String): AiResult {
        val o = JSONObject(raw)
        val content = o.optJSONArray("content") ?: JSONArray()
        val cites = ArrayList<Citation>()
        var searched = false
        val text = buildString {
            for (i in 0 until content.length()) {
                val b = content.getJSONObject(i)
                when (b.optString("type")) {
                    "text" -> {
                        append(b.optString("text"))
                        b.optJSONArray("citations")?.let { c ->
                            for (j in 0 until c.length()) c.getJSONObject(j).let {
                                if (it.has("url")) cites += Citation(it.optString("title").ifBlank { it.optString("url") }, it.optString("url"))
                            }
                        }
                    }
                    "server_tool_use" -> searched = true
                }
            }
        }.trim()
        if (text.isEmpty()) throw AiException("Claude returned no text.", retryable = true)
        val u = o.optJSONObject("usage")
        return AiResult(text, id, model, u?.optInt("input_tokens") ?: 0, u?.optInt("output_tokens") ?: 0,
            cites.distinctBy { it.url }, searched)
    }

    override fun listModels(apiKey: String): List<String> {
        val raw = Http.call("https://api.anthropic.com/v1/models?limit=100", "GET", headersFor(apiKey), null, 30_000)
        val arr = JSONObject(raw).optJSONArray("data") ?: return emptyList()
        return (0 until arr.length()).map { arr.getJSONObject(it).optString("id") }
    }
}

class OpenAiProvider : AiProvider {
    override val id = ProviderId.OPENAI
    /** Web search needs OpenAI's Responses API; not wired up yet, so research falls back to other providers. */
    override val supportsWebSearch = false

    override fun complete(model: String, req: AiRequest, apiKey: String): AiResult {
        val msgs = JSONArray().put(JSONObject().put("role", "system").put("content", req.system))
        Messages.normalize(req.messages).forEach { msgs.put(JSONObject().put("role", it.role).put("content", it.text)) }
        val body = JSONObject()
            .put("model", model)
            .put("messages", msgs)
            .put("max_completion_tokens", req.maxOutputTokens + 4096)
        val raw = Http.call("https://api.openai.com/v1/chat/completions", "POST",
            mapOf("Authorization" to "Bearer $apiKey"), body.toString())
        return parse(raw, model)
    }

    internal fun parse(raw: String, model: String): AiResult {
        val o = JSONObject(raw)
        val text = o.optJSONArray("choices")?.optJSONObject(0)?.optJSONObject("message")?.optString("content").orEmpty().trim()
        if (text.isEmpty()) throw AiException("OpenAI returned no text.", retryable = true)
        val u = o.optJSONObject("usage")
        return AiResult(text, id, model, u?.optInt("prompt_tokens") ?: 0, u?.optInt("completion_tokens") ?: 0)
    }

    override fun listModels(apiKey: String): List<String> {
        val raw = Http.call("https://api.openai.com/v1/models", "GET", mapOf("Authorization" to "Bearer $apiKey"), null, 30_000)
        val arr = JSONObject(raw).optJSONArray("data") ?: return emptyList()
        return (0 until arr.length()).map { arr.getJSONObject(it).optString("id") }
            .filter { it.startsWith("gpt") || it.startsWith("o") }.sorted()
    }
}
