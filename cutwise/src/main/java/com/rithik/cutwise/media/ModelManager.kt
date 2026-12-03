package com.rithik.cutwise.media

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import com.rithik.cutwise.nativebridge.WhisperNative
import java.io.File

data class ModelFile(val name: String, val file: File, val bundled: Boolean) {
    val sizeMb get() = file.length() / (1024 * 1024)
}

/**
 * Speech models live in app storage. The default multilingual Whisper "base" model and the Silero
 * VAD model are packaged inside the APK and copied out on first use. Larger models are imported
 * from a local file by the user. Nothing is ever downloaded — the app has no INTERNET permission.
 */
object ModelManager {
    const val BUNDLED_ASR = "ggml-base-q5_1.bin"
    const val BUNDLED_VAD = "ggml-silero-v5.1.2.bin"

    fun dir(ctx: Context) = File(ctx.filesDir, "models").apply { mkdirs() }

    private fun bundledAssets(ctx: Context): Set<String> = try { ctx.assets.list("models")?.toSet() ?: emptySet() } catch (e: Exception) { emptySet() }

    /** Copies a packaged model out of the APK if it isn't there yet (once, ~60 MB). */
    @Synchronized
    fun ensureBundled(ctx: Context, name: String): File? {
        if (name !in bundledAssets(ctx)) return null
        val target = File(dir(ctx), name)
        val expected = try { ctx.assets.openFd("models/$name").use { it.length } } catch (e: Exception) { -1L }
        if (target.exists() && (expected < 0 || target.length() == expected)) return target
        val tmp = File(target.path + ".tmp")
        ctx.assets.open("models/$name").use { input -> tmp.outputStream().use { input.copyTo(it, 1 shl 16) } }
        if (!tmp.renameTo(target)) throw IllegalStateException("Could not install model $name")
        return target
    }

    fun asrModels(ctx: Context): List<ModelFile> {
        val bundled = bundledAssets(ctx)
        val list = ArrayList<ModelFile>()
        if (BUNDLED_ASR in bundled) list.add(ModelFile(BUNDLED_ASR, File(dir(ctx), BUNDLED_ASR), true))
        dir(ctx).listFiles()?.filter { it.name.endsWith(".bin") && it.name != BUNDLED_ASR && it.name != BUNDLED_VAD && !it.name.contains("silero") }
            ?.sortedBy { it.length() }?.forEach { list.add(ModelFile(it.name, it, false)) }
        return list
    }

    fun asrFile(ctx: Context, name: String?): File? {
        val models = asrModels(ctx)
        val m = models.firstOrNull { it.name == name } ?: models.firstOrNull() ?: return null
        return if (m.bundled) ensureBundled(ctx, m.name) else m.file.takeIf { it.exists() }
    }

    fun vadFile(ctx: Context): File? {
        ensureBundled(ctx, BUNDLED_VAD)?.let { return it }
        return dir(ctx).listFiles()?.firstOrNull { it.name.contains("silero") && it.name.endsWith(".bin") }
    }

    /** Imports a Whisper ggml model (or a Silero VAD ggml model) from a local file the user picked. */
    fun import(ctx: Context, uri: Uri, onProgress: (Float) -> Unit): ModelFile {
        var name = "imported-model.bin"; var size = -1L
        ctx.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME, OpenableColumns.SIZE), null, null, null)?.use { c ->
            if (c.moveToFirst()) { c.getString(0)?.let { name = it }; if (!c.isNull(1)) size = c.getLong(1) }
        }
        name = name.replace(Regex("[^A-Za-z0-9._-]"), "_")
        if (!name.endsWith(".bin")) throw IllegalArgumentException("Pick a whisper.cpp model file (ggml-*.bin).")
        if (size in 1 until 1_000_000) throw IllegalArgumentException("That file is too small to be a speech model.")
        val free = ctx.filesDir.usableSpace
        if (size > 0 && free < size + 50_000_000) throw IllegalStateException("Not enough free storage to import this model.")
        val target = File(dir(ctx), name)
        val tmp = File(target.path + ".tmp")
        ctx.contentResolver.openInputStream(uri).use { input ->
            requireNotNull(input) { "Cannot open the file" }
            tmp.outputStream().use { out ->
                val buf = ByteArray(1 shl 16); var done = 0L
                while (true) {
                    val n = input.read(buf); if (n < 0) break
                    out.write(buf, 0, n); done += n
                    if (size > 0) onProgress(done.toFloat() / size)
                }
            }
        }
        // Validate by actually loading it.
        val isVad = name.contains("silero")
        val ok = if (isVad) WhisperNative.vadInit(tmp.path, 1).also { if (it != 0L) WhisperNative.vadFree(it) } != 0L
        else WhisperNative.initContext(tmp.path).also { if (it != 0L) WhisperNative.freeContext(it) } != 0L
        if (!ok) { tmp.delete(); throw IllegalArgumentException("This file is not a valid whisper.cpp model.") }
        target.delete()
        if (!tmp.renameTo(target)) throw IllegalStateException("Could not save the model.")
        return ModelFile(name, target, false)
    }

    fun delete(ctx: Context, m: ModelFile): Boolean = !m.bundled && m.file.delete()
}
