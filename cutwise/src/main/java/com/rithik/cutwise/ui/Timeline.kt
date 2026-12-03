package com.rithik.cutwise.ui

import android.graphics.Paint
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.dp
import com.rithik.cutwise.engine.EditDecision
import com.rithik.cutwise.engine.Envelope
import com.rithik.cutwise.engine.Reason
import com.rithik.cutwise.engine.ReviewNote
import com.rithik.cutwise.engine.RetakeGroup
import com.rithik.cutwise.engine.Utterance
import kotlin.math.ln
import kotlin.math.exp
import kotlin.math.max
import kotlin.math.min

/**
 * Editing timeline: cut markers, waveform, transcript blocks and warning markers over the ORIGINAL
 * time axis. Pinch to zoom, drag to pan, tap to seek and select the decision under the finger.
 * Only the visible window is drawn, so a 60-minute project stays smooth.
 */
@Composable
fun Timeline(
    durationMs: Long,
    edl: List<EditDecision>,
    envelope: Envelope,
    utterances: List<Utterance>,
    groups: List<RetakeGroup>,
    notes: List<ReviewNote>,
    playheadMs: Long,
    selectedId: Int?,
    followPlayhead: Boolean,
    onTap: (Long) -> Unit,
) {
    // msPerPx: zoom. 5 = very close (≈ 1 s per 200 px), up to whole video on screen.
    var msPerPx by remember { mutableFloatStateOf(25f) }
    var viewStart by remember { mutableFloatStateOf(0f) }
    var widthPx by remember { mutableFloatStateOf(1f) }
    val maxMsPerPx = max(10f, durationMs / max(1f, widthPx))
    val tap by rememberUpdatedState(onTap)

    LaunchedEffect(playheadMs, followPlayhead) {
        if (!followPlayhead) return@LaunchedEffect
        val viewMs = widthPx * msPerPx
        if (playheadMs < viewStart || playheadMs > viewStart + viewMs * 0.9f) viewStart = (playheadMs - viewMs * 0.2f).coerceIn(0f, max(0f, durationMs - viewMs))
    }

    val selectedGroupTakes = remember(selectedId, edl, groups) {
        val g = edl.firstOrNull { it.id == selectedId }?.groupId
        groups.firstOrNull { it.id == g }?.takes?.toSet() ?: emptySet()
    }
    val takeOwner = remember(groups) { groups.flatMap { g -> g.takes.map { it to g } }.toMap() }
    val textPaint = remember { Paint().apply { color = CW.muted.toArgb(); textSize = 26f; isAntiAlias = true } }

    Column {
        Canvas(
            Modifier.fillMaxWidth().height(150.dp).background(CW.surface, RoundedCornerShape(10.dp))
                .onSizeChanged { widthPx = it.width.toFloat().coerceAtLeast(1f) }
                .pointerInput(durationMs) {
                    detectTransformGestures { centroid, pan, zoom, _ ->
                        val anchor = viewStart + centroid.x * msPerPx
                        msPerPx = (msPerPx / zoom).coerceIn(2f, max(10f, durationMs / size.width.toFloat()))
                        viewStart = (anchor - centroid.x * msPerPx - pan.x * msPerPx).coerceIn(0f, max(0f, durationMs - size.width * msPerPx))
                    }
                }
                .pointerInput(durationMs) { detectTapGestures { o -> tap((viewStart + o.x * msPerPx).toLong().coerceIn(0, durationMs)) } }
        ) {
            val w = size.width; val h = size.height
            val v0 = viewStart; val v1 = viewStart + w * msPerPx
            fun x(ms: Long) = (ms - v0) / msPerPx
            val decisionH = h * 0.16f
            val waveTop = decisionH + 6f
            val waveH = h * 0.44f
            val textTop = waveTop + waveH + 6f
            val textH = h * 0.2f

            // Decisions: kept = green, removed = red, shortened pause = blue, review = amber outline.
            for (d in edl) {
                if (d.endMs < v0 || d.startMs > v1) continue
                val left = max(0f, x(d.startMs)); val right = min(w, x(d.endMs))
                val c = when {
                    d.keep -> CW.keep
                    d.reason == Reason.PAUSE || d.reason == Reason.LEADING_SILENCE || d.reason == Reason.TRAILING_SILENCE -> CW.pause
                    else -> CW.cut
                }
                drawRect(c.copy(alpha = if (d.keep) 0.55f else 0.75f), Offset(left, 0f), Size(max(1f, right - left), decisionH))
                if (!d.keep) drawRect(c.copy(alpha = 0.12f), Offset(left, decisionH), Size(max(1f, right - left), h - decisionH))
                if (d.needsReview) drawRect(CW.review, Offset(left, 0f), Size(max(1f, right - left), 4f))
                if (d.id == selectedId) drawRect(Color.White, Offset(left, 0f), Size(max(2f, right - left), h), style = Stroke(3f))
            }
            // Cut points.
            for (i in 1 until edl.size) {
                if (edl[i].keep != edl[i - 1].keep) {
                    val cx = x(edl[i].startMs)
                    if (cx in 0f..w) drawLine(Color.White.copy(alpha = 0.35f), Offset(cx, 0f), Offset(cx, h), 1.5f)
                }
            }
            // Waveform from the 10 ms loudness envelope.
            if (envelope.db.isNotEmpty()) {
                val mid = waveTop + waveH / 2
                var px = 0f
                while (px < w) {
                    val a = (v0 + px * msPerPx).toLong(); val b = (v0 + (px + 2f) * msPerPx).toLong()
                    if (a > durationMs) break
                    var mx = -100f
                    var f = envelope.frameAt(a)
                    val fe = envelope.frameAt(b)
                    while (f <= fe) { if (envelope.db[f] > mx) mx = envelope.db[f]; f++ }
                    val amp = ((mx + 60f) / 60f).coerceIn(0.02f, 1f) * waveH / 2
                    val clipped = envelope.clipped.getOrNull(envelope.frameAt(a)) ?: 0
                    drawLine(if (clipped > 2) CW.cut else CW.wave.copy(alpha = 0.85f), Offset(px, mid - amp), Offset(px, mid + amp), 1.6f)
                    px += 2f
                }
            }
            // Transcript blocks: takes of a retake group are tinted (selected group highlighted).
            for (u in utterances) {
                if (u.endMs < v0 || u.startMs > v1) continue
                val left = max(0f, x(u.startMs)); val right = min(w, x(u.endMs))
                val g = takeOwner[u.id]
                val c = when {
                    g == null -> CW.surface2
                    u.id == g.selected -> CW.accent.copy(alpha = if (u.id in selectedGroupTakes) 0.8f else 0.45f)
                    else -> CW.cut.copy(alpha = if (u.id in selectedGroupTakes) 0.7f else 0.35f)
                }
                drawRect(c, Offset(left, textTop), Size(max(1f, right - left - 1f), textH))
                if (right - left > 60f) drawIntoCanvas { cv ->
                    val label = u.text.take(((right - left) / 13f).toInt().coerceAtLeast(1))
                    textPaint.color = CW.text.toArgb()
                    cv.nativeCanvas.drawText(label, left + 4f, textTop + textH * 0.7f, textPaint)
                }
            }
            // Warning markers.
            for (n in notes) {
                val nx = x(n.startMs)
                if (nx < -10 || nx > w + 10) continue
                drawCircle(CW.review, 5f, Offset(nx, h - 8f))
            }
            // Time ruler.
            val step = listOf(1000L, 2000L, 5000L, 10000L, 30000L, 60000L, 120000L, 300000L, 600000L, 1800000L).firstOrNull { it / msPerPx >= 110f } ?: 3600000L
            var t = (v0.toLong() / step) * step
            textPaint.color = CW.muted.toArgb()
            while (t <= v1) {
                val tx = x(t)
                if (tx >= 0) drawIntoCanvas { it.nativeCanvas.drawText(fmtTime(t), tx + 3f, h - 4f, textPaint) }
                t += step
            }
            // Playhead.
            val ph = x(playheadMs)
            if (ph in 0f..w) {
                drawLine(Color.White, Offset(ph, 0f), Offset(ph, h), 2.5f)
                drawCircle(Color.White, 6f, Offset(ph, 4f))
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 2.dp)) {
            Text("Zoom", color = CW.muted, style = Mono)
            Spacer(Modifier.width(8.dp))
            // Log scale slider: right = closer.
            val lo = ln(2f); val hi = ln(maxMsPerPx)
            Slider(
                value = if (hi > lo) 1f - (ln(msPerPx.coerceIn(2f, maxMsPerPx)) - lo) / (hi - lo) else 0f,
                onValueChange = { s ->
                    val centre = viewStart + widthPx * msPerPx / 2
                    msPerPx = exp(lo + (1f - s) * (hi - lo))
                    viewStart = (centre - widthPx * msPerPx / 2).coerceIn(0f, max(0f, durationMs - widthPx * msPerPx))
                },
                modifier = Modifier.weight(1f).height(28.dp),
                colors = SliderDefaults.colors(thumbColor = CW.accent, activeTrackColor = CW.accent),
            )
        }
    }
}
