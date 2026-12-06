package com.rithik.englishmastery.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.rithik.englishmastery.ui.theme.Palette
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

// ------------------------------------------------------------------------------------------------
// Hero header: the single most important block at the top of a screen.

@Composable
fun HeroHeader(
    eyebrow: String?,
    title: String,
    subtitle: String? = null,
    accent: Color = Palette.Green,
    trailing: (@Composable () -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit = {},
) {
    val shape = RoundedCornerShape(26.dp)
    Column(
        Modifier.fillMaxWidth().clip(shape)
            .background(Brush.linearGradient(listOf(accent.copy(alpha = 0.20f), Palette.Surface, Palette.Surface)))
            .border(1.dp, accent.copy(alpha = 0.22f), shape)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                if (eyebrow != null) Text(eyebrow.uppercase(), style = MaterialTheme.typography.labelSmall, color = accent)
                Text(title, style = MaterialTheme.typography.headlineSmall)
                if (subtitle != null) Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = Palette.TextMuted)
            }
            if (trailing != null) { Spacer(Modifier.width(14.dp)); trailing() }
        }
        content()
    }
}

// ------------------------------------------------------------------------------------------------
// Empty state with a calm, layered illustration.

@Composable
fun EmptyState(icon: ImageVector, title: String, body: String, accent: Color = Palette.Green, action: (@Composable ColumnScope.() -> Unit)? = null) {
    val pulse = rememberInfiniteTransition(label = "empty")
    val glow by pulse.animateFloat(0.55f, 1f, infiniteRepeatable(tween(2200, easing = FastOutSlowInEasing), RepeatMode.Reverse), label = "glow")
    Panel(padding = 24.dp, spacing = 12.dp) {
        Box(Modifier.fillMaxWidth().height(132.dp), contentAlignment = Alignment.Center) {
            Canvas(Modifier.size(132.dp)) {
                val c = center
                drawCircle(accent.copy(alpha = 0.05f * glow), radius = size.minDimension / 2, center = c)
                drawCircle(accent.copy(alpha = 0.09f * glow), radius = size.minDimension / 2.7f, center = c)
                drawCircle(accent.copy(alpha = 0.18f), radius = size.minDimension / 2.7f, center = c, style = Stroke(1.dp.toPx()))
                // A few orbiting dots for a sense of life.
                for (i in 0 until 6) {
                    val a = (i / 6f) * 2 * PI.toFloat() + glow
                    val r = size.minDimension / 2.25f
                    drawCircle(accent.copy(alpha = 0.35f), radius = 2.5.dp.toPx(), center = Offset(c.x + r * cos(a), c.y + r * sin(a)))
                }
            }
            IconBadge(accent, size = 56.dp) { Icon(icon, contentDescription = null, tint = accent, modifier = Modifier.size(26.dp)) }
        }
        Text(title, style = MaterialTheme.typography.titleLarge, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
        Text(body, style = MaterialTheme.typography.bodyMedium, color = Palette.TextMuted, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
        action?.invoke(this)
    }
}

// ------------------------------------------------------------------------------------------------
// Grouped list rows (one card, many rows) — fewer boxes, clearer hierarchy.

@Composable
fun ListRow(
    title: String,
    subtitle: String? = null,
    divider: Boolean = false,
    titleColor: Color = Palette.Text,
    onClick: (() -> Unit)? = null,
    leading: (@Composable () -> Unit)? = null,
    trailing: (@Composable RowScope.() -> Unit)? = null,
) {
    Column {
        if (divider) HorizontalDivider(color = Palette.Border, thickness = 1.dp)
        Row(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp))
                .let { if (onClick != null) it.clickable(onClick = onClick) else it }
                .heightIn(min = 52.dp).padding(vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (leading != null) { leading(); Spacer(Modifier.width(14.dp)) }
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(title, style = MaterialTheme.typography.titleSmall, color = titleColor)
                if (subtitle != null) Text(subtitle, style = MaterialTheme.typography.bodySmall, color = Palette.TextMuted)
            }
            if (trailing != null) { Spacer(Modifier.width(10.dp)); trailing() }
        }
    }
}

/** A numbered or icon status circle used in lists and timelines. */
@Composable
fun StatusCircle(state: StepState, label: String, size: Dp = 34.dp, accent: Color = Palette.Green) {
    val bg = when (state) {
        StepState.DONE -> accent
        StepState.CURRENT -> accent.copy(alpha = 0.16f)
        StepState.OPEN -> Palette.SurfaceHighest
        StepState.LOCKED -> Palette.SurfaceHigh
    }
    Box(
        Modifier.size(size).clip(CircleShape).background(bg)
            .let { if (state == StepState.CURRENT) it.border(1.5.dp, accent, CircleShape) else it },
        contentAlignment = Alignment.Center,
    ) {
        Text(
            if (state == StepState.DONE) "✓" else label,
            style = MaterialTheme.typography.labelLarge,
            color = when (state) { StepState.DONE -> Palette.Charcoal; StepState.CURRENT -> accent; StepState.OPEN -> Palette.Text; StepState.LOCKED -> Palette.TextFaint },
        )
    }
}

enum class StepState { DONE, CURRENT, OPEN, LOCKED }

/** One stop on a vertical learning path: a status circle joined to its neighbours by a line. */
@Composable
fun TimelineStep(
    state: StepState,
    label: String,
    isFirst: Boolean,
    isLast: Boolean,
    accent: Color = Palette.Green,
    content: @Composable ColumnScope.() -> Unit,
) {
    val lineColor = Palette.Border
    val doneColor = accent.copy(alpha = 0.55f)
    Row(Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
        Box(
            Modifier.width(40.dp).fillMaxHeight().drawBehind {
                val x = size.width / 2
                val w = 2.dp.toPx()
                val mid = 30.dp.toPx()
                if (!isFirst) drawLine(if (state == StepState.DONE) doneColor else lineColor, Offset(x, 0f), Offset(x, mid), w)
                if (!isLast) drawLine(if (state == StepState.DONE) doneColor else lineColor, Offset(x, mid), Offset(x, size.height), w)
            },
            contentAlignment = Alignment.TopCenter,
        ) { Box(Modifier.padding(top = 13.dp)) { StatusCircle(state, label, accent = accent) } }
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f).padding(vertical = 6.dp), content = content)
    }
}

// ------------------------------------------------------------------------------------------------
// Corrections: wrong → right, as two chips.

@Composable
fun DiffLine(wrong: String, right: String) {
    androidx.compose.foundation.layout.FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Text(
            wrong, style = MaterialTheme.typography.bodyMedium.copy(textDecoration = TextDecoration.LineThrough),
            color = Palette.Rose,
            modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(Palette.Rose.copy(alpha = 0.12f)).padding(horizontal = 8.dp, vertical = 3.dp),
        )
        Text("→", color = Palette.TextFaint, style = MaterialTheme.typography.bodyMedium)
        Text(
            right, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
            color = Palette.GreenSoft,
            modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(Palette.Green.copy(alpha = 0.12f)).padding(horizontal = 8.dp, vertical = 3.dp),
        )
    }
}

// ------------------------------------------------------------------------------------------------
// Data visualisation

/** A small row of labelled metrics separated by thin dividers. */
@Composable
fun MetricStrip(items: List<Pair<String, String>>, accent: Color = Palette.Text) {
    Row(Modifier.fillMaxWidth().height(IntrinsicSize.Min), verticalAlignment = Alignment.CenterVertically) {
        items.forEachIndexed { i, (value, label) ->
            if (i > 0) Box(Modifier.width(1.dp).fillMaxHeight().padding(vertical = 4.dp).background(Palette.Border))
            Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(value, style = MaterialTheme.typography.titleLarge, color = accent, maxLines = 1)
                Text(label, style = MaterialTheme.typography.bodySmall, color = Palette.TextMuted, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}

/** A radar ("spider") chart of skill mastery, with the mastery threshold drawn as a dashed-looking inner ring. */
@Composable
fun RadarChart(
    labels: List<String>,
    values: List<Float>,
    threshold: Float? = null,
    modifier: Modifier = Modifier,
    accent: Color = Palette.Green,
) {
    val grow = remember { Animatable(0f) }
    LaunchedEffect(values) { grow.snapTo(0f); grow.animateTo(1f, tween(900, easing = FastOutSlowInEasing)) }
    val n = labels.size.coerceAtLeast(3)
    Box(modifier.fillMaxWidth().aspectRatio(1.25f)) {
        Canvas(Modifier.fillMaxSize().padding(horizontal = 56.dp, vertical = 28.dp)) {
            val c = center
            val r = size.minDimension / 2
            fun pt(i: Int, f: Float): Offset {
                val a = -PI.toFloat() / 2 + i * 2 * PI.toFloat() / n
                return Offset(c.x + r * f * cos(a), c.y + r * f * sin(a))
            }
            // Grid rings
            for (ring in 1..4) {
                val p = Path()
                for (i in 0 until n) { val q = pt(i, ring / 4f); if (i == 0) p.moveTo(q.x, q.y) else p.lineTo(q.x, q.y) }
                p.close()
                drawPath(p, Palette.Border, style = Stroke(1.dp.toPx()))
            }
            for (i in 0 until n) drawLine(Palette.Border, c, pt(i, 1f), 1.dp.toPx())
            if (threshold != null) {
                val p = Path()
                for (i in 0 until n) { val q = pt(i, threshold); if (i == 0) p.moveTo(q.x, q.y) else p.lineTo(q.x, q.y) }
                p.close()
                drawPath(p, Palette.Text.copy(alpha = 0.35f), style = Stroke(1.5.dp.toPx()))
            }
            // Values
            val v = Path()
            for (i in 0 until n) {
                val q = pt(i, (values.getOrElse(i) { 0f }.coerceIn(0.03f, 1f)) * grow.value)
                if (i == 0) v.moveTo(q.x, q.y) else v.lineTo(q.x, q.y)
            }
            v.close()
            drawPath(v, accent.copy(alpha = 0.22f))
            drawPath(v, accent, style = Stroke(2.dp.toPx(), cap = StrokeCap.Round))
            for (i in 0 until n) drawCircle(accent, 3.5.dp.toPx(), pt(i, (values.getOrElse(i) { 0f }.coerceIn(0.03f, 1f)) * grow.value))
        }
        // Labels around the chart
        labels.forEachIndexed { i, label ->
            val a = -PI / 2 + i * 2 * PI / n
            val x = cos(a).toFloat()
            val y = sin(a).toFloat()
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(
                    Modifier.align(androidx.compose.ui.BiasAlignment(x * 0.98f, y * 0.96f)),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(label, style = MaterialTheme.typography.labelMedium, color = Palette.Text)
                    Text("${(values.getOrElse(i) { 0f } * 100).toInt()}%", style = MaterialTheme.typography.bodySmall, color = Palette.TextMuted)
                }
            }
        }
    }
}

/** A calendar heatmap of study minutes: one column per week, one cell per day. */
@Composable
fun ActivityHeatmap(minutesByDay: Map<Long, Double>, today: Long, goalMinutes: Int, weeks: Int = 8, accent: Color = Palette.Green) {
    // Align columns to weeks ending today.
    val start = today - (weeks * 7 - 1)
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(5.dp)) {
            for (w in 0 until weeks) {
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    for (d in 0 until 7) {
                        val day = start + w * 7 + d
                        val m = minutesByDay[day] ?: 0.0
                        val f = (m / goalMinutes.coerceAtLeast(1)).coerceIn(0.0, 1.0).toFloat()
                        val color = when {
                            day > today -> Color.Transparent
                            m <= 0.0 -> Palette.SurfaceHighest.copy(alpha = 0.55f)
                            else -> accent.copy(alpha = 0.25f + 0.75f * f)
                        }
                        Box(
                            Modifier.fillMaxWidth().aspectRatio(1f).clip(RoundedCornerShape(4.dp)).background(color)
                                .let { if (day == today) it.border(1.dp, Palette.Text.copy(alpha = 0.7f), RoundedCornerShape(4.dp)) else it },
                        )
                    }
                }
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Less", style = MaterialTheme.typography.bodySmall, color = Palette.TextFaint)
            Spacer(Modifier.width(6.dp))
            listOf(0f, 0.25f, 0.5f, 0.75f, 1f).forEach { f ->
                Box(Modifier.padding(horizontal = 2.dp).size(10.dp).clip(RoundedCornerShape(3.dp))
                    .background(if (f == 0f) Palette.SurfaceHighest.copy(alpha = 0.55f) else accent.copy(alpha = 0.25f + 0.75f * f)))
            }
            Spacer(Modifier.width(6.dp))
            Text("More", style = MaterialTheme.typography.bodySmall, color = Palette.TextFaint)
        }
    }
}

/** Rounded vertical bars with labels underneath. */
@Composable
fun BarChart(values: List<Double>, labels: List<String>, height: Dp = 96.dp, accent: Color = Palette.Green, highlightLast: Boolean = true) {
    val max = (values.maxOrNull() ?: 0.0).coerceAtLeast(1.0)
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.Bottom) {
        values.forEachIndexed { i, v ->
            val target = (v / max).coerceIn(0.04, 1.0).toFloat()
            val h by animateFloatAsState(target, tween(800, delayMillis = i * 40, easing = FastOutSlowInEasing), label = "bar$i")
            Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Box(Modifier.fillMaxWidth().height(height).clip(RoundedCornerShape(8.dp)).background(Palette.SurfaceHighest.copy(alpha = 0.35f)), contentAlignment = Alignment.BottomCenter) {
                    Box(
                        Modifier.fillMaxWidth().fillMaxHeight(h).clip(RoundedCornerShape(8.dp))
                            .background(
                                if (v <= 0.0) Brush.verticalGradient(listOf(Palette.SurfaceHighest, Palette.SurfaceHighest))
                                else if (highlightLast && i == values.lastIndex) Brush.verticalGradient(listOf(Palette.GreenBright, accent))
                                else Brush.verticalGradient(listOf(accent.copy(alpha = 0.75f), accent.copy(alpha = 0.45f))),
                            ),
                    )
                }
                Text(labels.getOrElse(i) { "" }, style = MaterialTheme.typography.bodySmall, color = Palette.TextFaint, maxLines = 1)
            }
        }
    }
}

// ------------------------------------------------------------------------------------------------
// Loading skeleton

@Composable
fun SkeletonBlock(modifier: Modifier = Modifier, height: Dp = 18.dp) {
    val t = rememberInfiniteTransition(label = "skeleton")
    val a by t.animateFloat(0.35f, 0.75f, infiniteRepeatable(tween(900, easing = LinearEasing), RepeatMode.Reverse), label = "a")
    Box(modifier.fillMaxWidth().height(height).clip(RoundedCornerShape(10.dp)).background(Palette.SurfaceHighest.copy(alpha = a)))
}

@Composable
fun SkeletonCard(caption: String) {
    Panel(spacing = 12.dp) {
        SkeletonBlock(Modifier.fillMaxWidth(0.4f), 12.dp)
        SkeletonBlock(height = 26.dp)
        SkeletonBlock(Modifier.fillMaxWidth(0.8f))
        SkeletonBlock(height = 54.dp)
        SkeletonBlock(height = 54.dp)
        Text(caption, style = MaterialTheme.typography.bodySmall, color = Palette.TextMuted)
    }
}

// ------------------------------------------------------------------------------------------------
// Celebration: a short, light confetti burst drawn on a single canvas (no allocations per frame).

private data class Particle(val angle: Float, val speed: Float, val size: Float, val color: Color, val spin: Float, val drift: Float)

@Composable
fun ConfettiBurst(modifier: Modifier = Modifier, count: Int = 46) {
    val particles = remember {
        val colors = listOf(Palette.Green, Palette.GreenBright, Palette.Amber, Palette.Sky, Palette.Violet, Palette.Rose)
        val rnd = Random(7)
        List(count) {
            Particle(
                angle = (-PI / 2 + (rnd.nextFloat() - 0.5f) * 2.2f).toFloat(),
                speed = 0.55f + rnd.nextFloat() * 0.6f,
                size = 4f + rnd.nextFloat() * 5f,
                color = colors[it % colors.size],
                spin = rnd.nextFloat() * 720f - 360f,
                drift = (rnd.nextFloat() - 0.5f) * 0.4f,
            )
        }
    }
    val t = remember { Animatable(0f) }
    LaunchedEffect(Unit) { t.animateTo(1f, tween(1800, easing = LinearEasing)) }
    if (t.value >= 1f) return
    Canvas(modifier.fillMaxWidth().height(220.dp)) {
        val p = t.value
        val origin = Offset(size.width / 2, size.height * 0.55f)
        val fade = (1f - p).coerceIn(0f, 1f)
        particles.forEach { q ->
            val dist = q.speed * size.height * 0.9f * p
            val x = origin.x + cos(q.angle) * dist + q.drift * size.width * p
            val y = origin.y + sin(q.angle) * dist + 0.9f * size.height * p * p // gravity
            rotate(q.spin * p, Offset(x, y)) {
                drawRect(q.color.copy(alpha = fade), topLeft = Offset(x - q.size, y - q.size / 2), size = androidx.compose.ui.geometry.Size(q.size * 2, q.size))
            }
        }
    }
}

/** Places a confetti burst over the top of a block. */
@Composable
fun Celebrate(enabled: Boolean, content: @Composable BoxScope.() -> Unit) {
    Box(Modifier.fillMaxWidth()) {
        content()
        if (enabled) ConfettiBurst(Modifier.align(Alignment.TopCenter))
    }
}
