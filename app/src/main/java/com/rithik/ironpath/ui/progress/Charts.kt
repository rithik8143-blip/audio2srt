package com.rithik.ironpath.ui.progress

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.rithik.ironpath.ui.components.fmtKg
import com.rithik.ironpath.ui.theme.Ip
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import kotlin.math.max
import kotlin.math.min

private val dayFmt = DateTimeFormatter.ofPattern("d MMM")

/** Simple date line chart. Only real points are drawn – gaps are not interpolated into fake values. */
@Composable
fun LineChart(points: List<Pair<LocalDate, Double>>, modifier: Modifier = Modifier, unit: String = "kg", minY: Double? = null, maxY: Double? = null) {
    val c = Ip.colors
    if (points.isEmpty()) return
    val sorted = points.sortedBy { it.first }
    val lo = minY ?: sorted.minOf { it.second }.let { it - max(1.0, it * 0.05) }
    val hi = maxY ?: sorted.maxOf { it.second }.let { it + max(1.0, it * 0.05) }
    val first = sorted.first().first.toEpochDay(); val last = sorted.last().first.toEpochDay()
    val span = max(1L, last - first).toFloat()
    val desc = "Chart from ${sorted.first().first.format(dayFmt)} to ${sorted.last().first.format(dayFmt)}: " +
        "${fmtKg(sorted.first().second)} to ${fmtKg(sorted.last().second)} $unit"
    Column(modifier) {
        Row {
            Text("${fmtKg(hi)} $unit", style = MaterialTheme.typography.bodySmall, color = c.textMuted, modifier = Modifier.weight(1f))
        }
        Canvas(Modifier.fillMaxWidth().weight(1f).semantics { contentDescription = desc }) {
            val w = size.width; val h = size.height
            fun x(d: LocalDate) = (d.toEpochDay() - first) / span * w
            fun y(v: Double) = (h - ((v - lo) / (hi - lo)).toFloat() * h)
            for (i in 0..3) {
                val gy = h * i / 3f
                drawLine(c.outline, Offset(0f, gy), Offset(w, gy), 1f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 8f)))
            }
            if (sorted.size >= 2) {
                val path = Path()
                sorted.forEachIndexed { i, (d, v) -> if (i == 0) path.moveTo(x(d), y(v)) else path.lineTo(x(d), y(v)) }
                drawPath(path, c.accent, style = Stroke(5f, cap = StrokeCap.Round))
            }
            sorted.forEach { (d, v) -> drawCircle(c.accent, 7f, Offset(x(d), y(v))); drawCircle(c.background, 3f, Offset(x(d), y(v))) }
        }
        Row(Modifier.fillMaxWidth()) {
            Text(sorted.first().first.format(dayFmt), style = MaterialTheme.typography.bodySmall, color = c.textMuted, modifier = Modifier.weight(1f))
            Text("${fmtKg(lo)} $unit", style = MaterialTheme.typography.bodySmall, color = c.textMuted, modifier = Modifier.weight(1f))
            Text(sorted.last().first.format(dayFmt), style = MaterialTheme.typography.bodySmall, color = c.textMuted)
        }
    }
}

/** Vertical bar chart with optional target line. */
@Composable
fun BarChart(bars: List<Pair<String, Double>>, modifier: Modifier = Modifier, target: Double? = null, highlightLast: Boolean = true) {
    val c = Ip.colors
    if (bars.isEmpty()) return
    val top = max(bars.maxOf { it.second }, target ?: 0.0).let { if (it <= 0) 1.0 else it * 1.1 }
    Column(modifier) {
        Canvas(Modifier.fillMaxWidth().weight(1f).semantics { contentDescription = bars.joinToString { "${it.first}: ${fmtKg(it.second)}" } }) {
            val n = bars.size
            val slot = size.width / n
            val bw = min(slot * 0.62f, 48f)
            bars.forEachIndexed { i, (_, v) ->
                val bh = (v / top).toFloat() * size.height
                val left = i * slot + (slot - bw) / 2
                val color = if (highlightLast && i == n - 1) c.accent else c.accent.copy(alpha = 0.55f)
                drawRoundRect(c.surfaceRaised, Offset(left, 0f), Size(bw, size.height), CornerRadius(8f))
                if (bh > 0) drawRoundRect(color, Offset(left, size.height - bh), Size(bw, bh), CornerRadius(8f))
            }
            if (target != null && target > 0) {
                val ty = size.height - (target / top).toFloat() * size.height
                drawLine(c.steel, Offset(0f, ty), Offset(size.width, ty), 3f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f)))
            }
        }
        Row(Modifier.fillMaxWidth().padding(top = 4.dp)) {
            bars.forEach { (label, _) ->
                Text(label, style = MaterialTheme.typography.labelSmall, color = c.textMuted, modifier = Modifier.weight(1f), maxLines = 1)
            }
        }
    }
}

/** Horizontal bars, e.g. weekly sets per muscle group. */
@Composable
fun HorizontalBars(rows: List<Pair<String, Double>>, modifier: Modifier = Modifier, suffix: String = "") {
    val c = Ip.colors
    val top = max(1.0, rows.maxOfOrNull { it.second } ?: 1.0)
    Column(modifier, verticalArrangement = Arrangement.spacedBy(6.dp)) {
        rows.forEach { (label, v) ->
            Row {
                Text(label, style = MaterialTheme.typography.bodySmall, color = c.text, modifier = Modifier.width(120.dp), maxLines = 1)
                Canvas(Modifier.weight(1f).height(14.dp).align(androidx.compose.ui.Alignment.CenterVertically)) {
                    drawRoundRect(c.surfaceRaised, Offset.Zero, size, CornerRadius(7f))
                    drawRoundRect(c.accent, Offset.Zero, Size((v / top).toFloat() * size.width, size.height), CornerRadius(7f))
                }
                Text(" ${fmtKg(v)}$suffix", style = MaterialTheme.typography.bodySmall, color = c.textMuted, modifier = Modifier.width(56.dp))
            }
        }
    }
}
