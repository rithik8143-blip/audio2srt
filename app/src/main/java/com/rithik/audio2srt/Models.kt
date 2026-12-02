package com.rithik.audio2srt

import android.content.Context
import java.io.File
import java.net.HttpURLConnection
import java.net.URL

data class WhisperModel(val label: String, val file: String, val sizeMb: Int)

object Models {
    private const val BASE = "https://huggingface.co/ggerganov/whisper.cpp/resolve/main/"

    val all = listOf(
        WhisperModel("Fast – base (57 MB)", "ggml-base-q5_1.bin", 57),
        WhisperModel("Accurate – small (181 MB)", "ggml-small-q5_1.bin", 181),
        WhisperModel("Very accurate – medium (514 MB, slow)", "ggml-medium-q5_0.bin", 514),
        WhisperModel("Best – large-v3-turbo (547 MB, slow)", "ggml-large-v3-turbo-q5_0.bin", 547),
    )

    fun dir(ctx: Context): File = File(ctx.getExternalFilesDir(null) ?: ctx.filesDir, "models").apply { mkdirs() }

    fun fileFor(ctx: Context, m: WhisperModel) = File(dir(ctx), m.file)

    fun isDownloaded(ctx: Context, m: WhisperModel): Boolean {
        val f = fileFor(ctx, m)
        return f.exists() && f.length() > 1_000_000
    }

    /** Downloads with resume support. onProgress(bytesDone, bytesTotal). */
    fun download(ctx: Context, m: WhisperModel, onProgress: (Long, Long) -> Unit, isCancelled: () -> Boolean) {
        val target = fileFor(ctx, m)
        val part = File(target.path + ".part")
        var url = URL(BASE + m.file + "?download=true")
        lateinit var conn: HttpURLConnection
        var redirects = 0
        val existing = if (part.exists()) part.length() else 0L
        while (true) {
            conn = url.openConnection() as HttpURLConnection
            conn.instanceFollowRedirects = false
            conn.connectTimeout = 20000
            conn.readTimeout = 30000
            conn.setRequestProperty("User-Agent", "Audio2SRT-Android")
            if (existing > 0) conn.setRequestProperty("Range", "bytes=$existing-")
            val code = conn.responseCode
            if (code == 416 && existing > 0) {
                conn.disconnect()
                if (!part.renameTo(target)) throw RuntimeException("Could not save model")
                onProgress(existing, existing)
                return
            }
            if (code in 300..399) {
                val loc = conn.getHeaderField("Location") ?: throw RuntimeException("Bad redirect")
                url = URL(url, loc)
                conn.disconnect()
                if (++redirects > 8) throw RuntimeException("Too many redirects")
                continue
            }
            if (code != 200 && code != 206) throw RuntimeException("Download failed: HTTP $code")
            break
        }
        val append = conn.responseCode == 206
        val start = if (append) existing else 0L
        val total = start + conn.contentLengthLong.coerceAtLeast(0)
        var done = start
        conn.inputStream.use { input ->
            java.io.FileOutputStream(part, append).use { output ->
                val buf = ByteArray(1 shl 16)
                var last = 0L
                while (true) {
                    if (isCancelled()) throw InterruptedException("Cancelled")
                    val n = input.read(buf)
                    if (n < 0) break
                    output.write(buf, 0, n)
                    done += n
                    val now = System.currentTimeMillis()
                    if (now - last > 250) { last = now; onProgress(done, total) }
                }
            }
        }
        conn.disconnect()
        if (total > 0 && done < total) throw RuntimeException("Download incomplete, tap again to resume")
        if (!part.renameTo(target)) throw RuntimeException("Could not save model")
        onProgress(done, total)
    }
}

object Srt {
    data class Seg(val t0: Long, val t1: Long, val text: String)

    // whisper timestamps are in 10 ms units
    fun ts(t: Long): String {
        var ms = t * 10
        val h = ms / 3_600_000; ms -= h * 3_600_000
        val m = ms / 60_000; ms -= m * 60_000
        val s = ms / 1000; ms -= s * 1000
        return String.format(java.util.Locale.US, "%02d:%02d:%02d,%03d", h, m, s, ms)
    }

    fun build(segs: List<Seg>): String = buildString {
        var n = 1
        for (s in segs) {
            val text = s.text.trim()
            if (text.isEmpty()) continue
            val end = if (s.t1 <= s.t0) s.t0 + 50 else s.t1
            append(n++).append('\n')
            append(ts(s.t0)).append(" --> ").append(ts(end)).append('\n')
            append(text).append("\n\n")
        }
    }
}
