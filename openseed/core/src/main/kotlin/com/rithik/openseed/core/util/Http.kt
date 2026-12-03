package com.rithik.openseed.core.util

import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.longOrNull
import okhttp3.Cache
import okhttp3.Call
import okhttp3.Callback
import okhttp3.ConnectionSpec
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import java.io.File
import java.io.IOException
import java.util.concurrent.TimeUnit
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

class HttpException(val code: Int, message: String) : IOException(message)

/** Thin coroutine wrapper around OkHttp. HTTPS-only (modern TLS) for all source traffic. */
class Http(
    cacheDir: File? = null,
    val userAgent: String = DEFAULT_UA,
    client: OkHttpClient? = null,
) {
    val client: OkHttpClient = client ?: OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(25, TimeUnit.SECONDS)
        .callTimeout(40, TimeUnit.SECONDS)
        .connectionSpecs(listOf(ConnectionSpec.MODERN_TLS, ConnectionSpec.COMPATIBLE_TLS))
        .followRedirects(true)
        .followSslRedirects(false) // never downgrade https -> http
        .apply { if (cacheDir != null) cache(Cache(File(cacheDir, "http"), 30L * 1024 * 1024)) }
        .build()

    /** Network + body reading always on the IO dispatcher, whatever thread the caller is on. */
    suspend fun get(url: String, maxBytes: Long = 64L * 1024 * 1024): ByteArray = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
        require(url.startsWith("https://")) { "Only HTTPS sources are allowed: $url" }
        val req = Request.Builder().url(url).header("User-Agent", userAgent).build()
        client.newCall(req).await().use { resp ->
            if (!resp.isSuccessful) throw HttpException(resp.code, "HTTP ${resp.code} for $url")
            val body = resp.body ?: throw IOException("Empty body for $url")
            val len = body.contentLength()
            if (len > maxBytes) throw IOException("Response too large ($len bytes) for $url")
            body.byteStream().use { input ->
                val out = java.io.ByteArrayOutputStream(if (len in 1..maxBytes) len.toInt() else 64 * 1024)
                val buf = ByteArray(64 * 1024)
                var total = 0L
                while (true) {
                    val n = input.read(buf)
                    if (n < 0) break
                    total += n
                    if (total > maxBytes) throw IOException("Response too large for $url")
                    out.write(buf, 0, n)
                }
                out.toByteArray()
            }
        }
    }

    suspend fun getText(url: String, maxBytes: Long = 64L * 1024 * 1024): String = String(get(url, maxBytes), Charsets.UTF_8)

    suspend fun getJson(url: String): JsonElement {
        val text = getText(url, 16L * 1024 * 1024)
        return kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Default) { json.parseToJsonElement(text) }
    }

    companion object {
        const val DEFAULT_UA = "OpenSeed/1.0 (Android; open-content torrent client; https://github.com/rithik8143-blip/audio2srt)"
        val json = Json { ignoreUnknownKeys = true; isLenient = true }
    }
}

suspend fun Call.await(): Response = suspendCancellableCoroutine { cont ->
    enqueue(object : Callback {
        override fun onFailure(call: Call, e: IOException) {
            if (!cont.isCancelled) cont.resumeWithException(e)
        }

        override fun onResponse(call: Call, response: Response) {
            cont.resume(response)
        }
    })
    cont.invokeOnCancellation { runCatching { cancel() } }
}

fun String.urlEncode(): String = java.net.URLEncoder.encode(this, "UTF-8")

// ---- JSON helpers that tolerate the "string or array" style used by archive.org ----

fun JsonObject.str(key: String): String? = when (val e = this[key]) {
    null, is JsonNull -> null
    is JsonPrimitive -> e.content.takeIf { it.isNotBlank() }
    is JsonArray -> e.firstOrNull()?.let { (it as? JsonPrimitive)?.content }
    else -> null
}

fun JsonObject.strList(key: String): List<String> = when (val e = this[key]) {
    null, is JsonNull -> emptyList()
    is JsonPrimitive -> listOf(e.content).filter { it.isNotBlank() }
    is JsonArray -> e.mapNotNull { (it as? JsonPrimitive)?.content?.takeIf { s -> s.isNotBlank() } }
    else -> emptyList()
}

fun JsonObject.long(key: String): Long? = when (val e = this[key]) {
    is JsonPrimitive -> e.longOrNull ?: e.content.trim().toDoubleOrNull()?.toLong()
    is JsonArray -> (e.firstOrNull() as? JsonPrimitive)?.let { it.longOrNull ?: it.content.toDoubleOrNull()?.toLong() }
    else -> null
}

fun JsonObject.obj(key: String): JsonObject? = this[key] as? JsonObject
fun JsonObject.arr(key: String): JsonArray? = this[key] as? JsonArray

private val tagRe = Regex("<[^>]+>")
private val wsRe = Regex("[ \\t\\x0B\\f\\r]+")

fun String.stripHtml(): String = tagRe.replace(this.replace(Regex("(?i)<br\\s*/?>|</p>"), "\n"), "")
    .let { unescapeXml(it) }
    .replace(wsRe, " ")
    .replace(Regex("\\n\\s*\\n+"), "\n\n")
    .trim()

fun unescapeXml(s: String): String {
    if (!s.contains('&')) return s
    return s.replace(Regex("&(#x[0-9a-fA-F]+|#\\d+|amp|lt|gt|quot|apos|nbsp);")) { m ->
        when (val g = m.groupValues[1]) {
            "amp" -> "&"; "lt" -> "<"; "gt" -> ">"; "quot" -> "\""; "apos" -> "'"; "nbsp" -> " "
            else -> {
                val code = if (g.startsWith("#x")) g.substring(2).toInt(16) else g.substring(1).toInt()
                String(Character.toChars(code))
            }
        }
    }
}
