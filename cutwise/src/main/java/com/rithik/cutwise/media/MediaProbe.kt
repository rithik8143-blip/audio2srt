package com.rithik.cutwise.media

import android.content.Context
import android.media.MediaExtractor
import android.media.MediaFormat
import android.media.MediaMetadataRetriever
import android.net.Uri
import android.provider.OpenableColumns

data class MediaInfo(
    val displayName: String,
    val sizeBytes: Long,
    val durationMs: Long,
    val width: Int,
    val height: Int,
    val rotation: Int,
    val frameRate: Float,
    val hasVideo: Boolean,
    val hasAudio: Boolean,
    val videoMime: String?,
    val audioMime: String?,
    val audioSampleRate: Int,
    val audioChannels: Int,
) {
    /** Size as shown on screen (rotation applied). */
    val displayWidth get() = if (rotation % 180 != 0) height else width
    val displayHeight get() = if (rotation % 180 != 0) width else height
    val shortSide get() = minOf(width, height)
}

class MediaProbeException(message: String) : Exception(message)

object MediaProbe {
    fun probe(context: Context, uri: Uri): MediaInfo {
        var name = uri.lastPathSegment ?: "video"
        var size = -1L
        try {
            context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME, OpenableColumns.SIZE), null, null, null)?.use { c ->
                if (c.moveToFirst()) {
                    c.getString(0)?.let { name = it }
                    if (!c.isNull(1)) size = c.getLong(1)
                }
            }
        } catch (e: SecurityException) {
            throw MediaProbeException("CUTWISE no longer has permission to read this file. Please import it again.")
        }

        val ex = MediaExtractor()
        try {
            context.contentResolver.openFileDescriptor(uri, "r").use { pfd ->
                if (pfd == null) throw MediaProbeException("The file could not be opened.")
                ex.setDataSource(pfd.fileDescriptor)
            }
        } catch (e: MediaProbeException) {
            ex.release(); throw e
        } catch (e: Exception) {
            ex.release()
            throw MediaProbeException("This file can't be read. It may be corrupted or in a format Android does not support.")
        }
        var hasV = false; var hasA = false
        var vMime: String? = null; var aMime: String? = null
        var w = 0; var h = 0; var fps = 0f; var dur = 0L; var sr = 0; var ch = 0
        try {
            for (i in 0 until ex.trackCount) {
                val f = ex.getTrackFormat(i)
                val mime = f.getString(MediaFormat.KEY_MIME) ?: continue
                if (f.containsKey(MediaFormat.KEY_DURATION)) dur = maxOf(dur, f.getLong(MediaFormat.KEY_DURATION) / 1000)
                if (mime.startsWith("video/") && !hasV) {
                    hasV = true; vMime = mime
                    w = f.getInteger(MediaFormat.KEY_WIDTH); h = f.getInteger(MediaFormat.KEY_HEIGHT)
                    if (f.containsKey(MediaFormat.KEY_FRAME_RATE)) fps = try { f.getInteger(MediaFormat.KEY_FRAME_RATE).toFloat() } catch (e: Exception) { f.getFloat(MediaFormat.KEY_FRAME_RATE) }
                } else if (mime.startsWith("audio/") && !hasA) {
                    hasA = true; aMime = mime
                    sr = if (f.containsKey(MediaFormat.KEY_SAMPLE_RATE)) f.getInteger(MediaFormat.KEY_SAMPLE_RATE) else 0
                    ch = if (f.containsKey(MediaFormat.KEY_CHANNEL_COUNT)) f.getInteger(MediaFormat.KEY_CHANNEL_COUNT) else 0
                }
            }
        } finally {
            ex.release()
        }
        var rotation = 0
        val r = MediaMetadataRetriever()
        try {
            context.contentResolver.openFileDescriptor(uri, "r")?.use { pfd ->
                r.setDataSource(pfd.fileDescriptor)
                rotation = r.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_ROTATION)?.toIntOrNull() ?: 0
                if (dur <= 0) dur = r.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION)?.toLongOrNull() ?: 0
                if (w == 0) {
                    w = r.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_WIDTH)?.toIntOrNull() ?: 0
                    h = r.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_HEIGHT)?.toIntOrNull() ?: 0
                }
            }
        } catch (e: Exception) {
            // Rotation is optional metadata.
        } finally {
            try { r.release() } catch (ignored: Exception) {}
        }
        if (!hasV && !hasA) throw MediaProbeException("No video or audio tracks were found in this file.")
        if (dur <= 0) throw MediaProbeException("The duration of this file could not be read. It may be corrupted or still being written.")
        return MediaInfo(name, size, dur, w, h, rotation, fps, hasV, hasA, vMime, aMime, sr, ch)
    }
}
