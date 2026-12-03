package com.rithik.productivity.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.rithik.productivity.ui.theme.Tokens
import java.time.LocalDate
import java.time.YearMonth

/**
 * Bar chart of percentages (0..100). A null value means "no tasks in that period" and is drawn as a
 * faint dashed stub – never as 0% or 100%.
 */
@Composable
fun BarChart(
    values: List<Double?>,
    labels: List<String>,
    modifier: Modifier = Modifier,
    highlightIndex: Int = -1,
    height: Int = 140,
) {
    val anim = remember { Animatable(0f) }
    LaunchedEffect(values) { anim.snapTo(0f); anim.animateTo(1f, tween(600)) }
    val c = Tokens.colors
    val desc = labels.zip(values).joinToString { (l, v) -> "$l ${Format.pct(v)}" }
    Column(modifier.semantics { contentDescription = "Bar chart: $desc" }) {
        Canvas(Modifier.fillMaxWidth().height(height.dp)) {
            val n = values.size.coerceAtLeast(1)
            val slot = size.width / n
            val barW = (slot * 0.56f).coerceAtMost(34.dp.toPx())
            // grid lines at 50% and 100%
            listOf(0.5f, 1f).forEach { g ->
                val y = size.height * (1 - g)
                drawLine(c.divider, Offset(0f, y), Offset(size.width, y), 1.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 8f)))
            }
            values.forEachIndexed { i, v ->
                val x = slot * i + (slot - barW) / 2
                if (v == null) {
                    drawLine(c.divider, Offset(x + barW / 2, size.height - 2), Offset(x + barW / 2, size.height - 10.dp.toPx()), 3.dp.toPx(), cap = StrokeCap.Round)
                } else {
                    val h = (size.height * (v / 100.0).toFloat().coerceIn(0f, 1f) * anim.value).coerceAtLeast(3.dp.toPx())
                    val color = when {
                        v >= 100.0 -> c.success
                        i == highlightIndex -> c.accent
                        else -> c.accent.copy(alpha = 0.55f)
                    }
                    drawRoundRect(color, Offset(x, size.height - h), Size(barW, h), CornerRadius(8.dp.toPx(), 8.dp.toPx()))
                }
            }
        }
        Spacer(Modifier.height(6.dp))
        Row(Modifier.fillMaxWidth()) {
            labels.forEachIndexed { i, l ->
                Text(
                    l, Modifier.weight(1f), textAlign = TextAlign.Center, maxLines = 1,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (i == highlightIndex) c.textPrimary else c.textSecondary,
                )
            }
        }
    }
}

/** Trend line of percentages; gaps (null) break the line. */
@Composable
fun LineChart(values: List<Double?>, labels: List<String>, modifier: Modifier = Modifier, height: Int = 140) {
    val anim = remember { Animatable(0f) }
    LaunchedEffect(values) { anim.snapTo(0f); anim.animateTo(1f, tween(700)) }
    val c = Tokens.colors
    val desc = labels.zip(values).joinToString { (l, v) -> "$l ${Format.pct(v)}" }
    Column(modifier.semantics { contentDescription = "Trend chart: $desc" }) {
        Canvas(Modifier.fillMaxWidth().height(height.dp).padding(horizontal = 8.dp, vertical = 8.dp)) {
            val n = values.size
            if (n == 0) return@Canvas
            val step = if (n == 1) 0f else size.width / (n - 1)
            fun pt(i: Int, v: Double) = Offset(if (n == 1) size.width / 2 else step * i, size.height * (1 - (v / 100.0).toFloat().coerceIn(0f, 1f) * anim.value))
            listOf(0f, 0.5f, 1f).forEach { g ->
                val y = size.height * (1 - g)
                drawLine(c.divider, Offset(0f, y), Offset(size.width, y), 1.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 8f)))
            }
            var path: Path? = null
            values.forEachIndexed { i, v ->
                if (v == null) { path?.let { drawPath(it, c.accent, style = Stroke(3.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)) }; path = null }
                else {
                    val p = pt(i, v)
                    path = (path ?: Path().apply { moveTo(p.x, p.y) }).apply { lineTo(p.x, p.y) }
                }
            }
            path?.let { drawPath(it, c.accent, style = Stroke(3.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)) }
            values.forEachIndexed { i, v ->
                if (v != null) {
                    val p = pt(i, v)
                    drawCircle(c.card, 6.dp.toPx(), p)
                    drawCircle(if (v >= 100) c.success else c.accent, 4.dp.toPx(), p)
                }
            }
        }
        Row(Modifier.fillMaxWidth()) {
            labels.forEach { l ->
                Text(l, Modifier.weight(1f), textAlign = TextAlign.Center, maxLines = 1, style = MaterialTheme.typography.labelSmall, color = c.textSecondary)
            }
        }
    }
}

/**
 * Month grid (Mon..Sun) coloured by completion. Days without any recorded task are left blank,
 * so a missed or empty day is never shown as complete.
 */
@Composable
fun CompletionCalendar(
    month: YearMonth,
    completion: Map<LocalDate, Double?>,
    selected: LocalDate?,
    today: LocalDate,
    onSelect: (LocalDate) -> Unit,
    modifier: Modifier = Modifier,
) {
    val c = Tokens.colors
    val first = month.atDay(1)
    val lead = first.dayOfWeek.value - 1 // Monday = 0
    val days = month.lengthOfMonth()
    val cells = ((lead + days + 6) / 7) * 7
    Column(modifier.testTag("calendar"), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Row(Modifier.fillMaxWidth()) {
            (0 until 7).forEach { i ->
                Text(Format.weekdayLetter(first.plusDays((i - lead).toLong())), Modifier.weight(1f), textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.labelSmall, color = c.textSecondary)
            }
        }
        (0 until cells / 7).forEach { w ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                (0 until 7).forEach { d ->
                    val idx = w * 7 + d
                    val dayNum = idx - lead + 1
                    Box(Modifier.weight(1f).aspectRatio(1f)) {
                        if (dayNum in 1..days) {
                            val date = month.atDay(dayNum)
                            val pct = completion[date]
                            val future = date.isAfter(today)
                            val bg = when {
                                pct == null -> c.surface
                                pct >= 100.0 -> c.success.copy(alpha = 0.85f)
                                pct > 0.0 -> c.accent.copy(alpha = (0.25f + 0.5f * (pct / 100.0).toFloat()))
                                else -> c.danger.copy(alpha = 0.18f)
                            }
                            val isSel = date == selected
                            Box(
                                Modifier.matchParentSizeSafe()
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(bg)
                                    .then(if (isSel) Modifier.border(2.dp, c.textPrimary, RoundedCornerShape(10.dp)) else if (date == today) Modifier.border(1.dp, c.accent, RoundedCornerShape(10.dp)) else Modifier)
                                    .clickable(enabled = !future) { onSelect(date) }
                                    .testTag("cal-$date"),
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(
                                    "$dayNum", style = MaterialTheme.typography.labelMedium,
                                    fontWeight = if (isSel || date == today) FontWeight.Bold else FontWeight.Normal,
                                    color = if (future) c.textSecondary.copy(alpha = 0.4f) else c.textPrimary,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun Modifier.matchParentSizeSafe(): Modifier = this.then(Modifier.fillMaxWidth().aspectRatio(1f))
