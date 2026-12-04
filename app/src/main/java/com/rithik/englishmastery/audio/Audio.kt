package com.rithik.englishmastery.audio

import android.content.Context
import android.media.MediaPlayer
import android.net.Uri
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

/** Small MediaPlayer wrapper with observable position, used to play imported listening audio. */
class AudioPlayer(private val context: Context) {
    private var player: MediaPlayer? = null
    private var ticker: Job? = null
    private val _playing = MutableStateFlow(false)
    val playing: StateFlow<Boolean> = _playing
    private val _position = MutableStateFlow(0)
    val position: StateFlow<Int> = _position
    private val _duration = MutableStateFlow(0)
    val duration: StateFlow<Int> = _duration
    private var loaded: String? = null

    fun load(uri: Uri) {
        if (loaded == uri.toString() && player != null) return
        release()
        val p = MediaPlayer()
        p.setDataSource(context, uri)
        p.prepare()
        p.setOnCompletionListener { _playing.value = false; _position.value = _duration.value }
        player = p
        loaded = uri.toString()
        _duration.value = p.duration.coerceAtLeast(0)
        _position.value = 0
    }

    fun toggle(scope: CoroutineScope) {
        val p = player ?: return
        if (p.isPlaying) { p.pause(); _playing.value = false }
        else {
            if (_position.value >= _duration.value - 200) p.seekTo(0)
            p.start(); _playing.value = true
            ticker?.cancel()
            ticker = scope.launch {
                while (isActive && player != null) {
                    _position.value = player?.currentPosition ?: 0
                    delay(200)
                }
            }
        }
    }

    fun seekTo(ms: Int) {
        val p = player ?: return
        val target = ms.coerceIn(0, _duration.value)
        p.seekTo(target); _position.value = target
    }

    fun skip(deltaMs: Int) = seekTo(_position.value + deltaMs)

    fun pause() { player?.takeIf { it.isPlaying }?.pause(); _playing.value = false }

    fun release() {
        ticker?.cancel(); ticker = null
        runCatching { player?.release() }
        player = null; loaded = null
        _playing.value = false; _position.value = 0; _duration.value = 0
    }
}

fun formatMs(ms: Long): String {
    val s = ms / 1000
    return "%d:%02d".format(s / 60, s % 60)
}
