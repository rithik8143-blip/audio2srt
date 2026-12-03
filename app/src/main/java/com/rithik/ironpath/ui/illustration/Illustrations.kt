package com.rithik.ironpath.ui.illustration

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.rithik.ironpath.domain.model.Muscle
import com.rithik.ironpath.domain.model.PoseTemplate
import com.rithik.ironpath.ui.theme.Ip
import com.rithik.ironpath.ui.theme.IpColors
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin

enum class IllustrationMode { START, FINISH, MOVEMENT, FAULT }

/** Draws one exercise frame. Falls back to a labelled placeholder when no drawing exists. */
@Composable
fun ExerciseFigure(
    template: PoseTemplate,
    mode: IllustrationMode,
    modifier: Modifier = Modifier,
    description: String
) {
    val spec = PoseLibrary.spec(template)
    if (spec == null || (mode == IllustrationMode.FAULT && spec.fault == null)) {
        IllustrationPlaceholder(
            if (mode == IllustrationMode.FAULT) "Incorrect-technique drawing not available for this exercise yet."
            else "Illustration not available for this exercise yet.",
            modifier
        )
        return
    }
    val c = Ip.colors
    val t = if (mode == IllustrationMode.MOVEMENT && !spec.isStatic) {
        val transition = rememberInfiniteTransition(label = "movement")
        val v by transition.animateFloat(
            0f, 1f, infiniteRepeatable(tween(1500, easing = FastOutSlowInEasing), RepeatMode.Reverse), label = "t"
        )
        v
    } else 0f
    Canvas(modifier.semantics { contentDescription = description }) {
        val pose = when (mode) {
            IllustrationMode.START -> spec.start
            IllustrationMode.FINISH -> spec.finish
            IllustrationMode.MOVEMENT -> spec.start.lerp(spec.finish, t)
            IllustrationMode.FAULT -> spec.fault!!.pose
        }
        drawSpec(
            spec, pose, c,
            ghost = when (mode) { IllustrationMode.FINISH -> spec.start; IllustrationMode.MOVEMENT -> spec.finish; else -> null },
            arrow = mode == IllustrationMode.START || mode == IllustrationMode.MOVEMENT,
            guides = mode != IllustrationMode.FAULT,
            fault = mode == IllustrationMode.FAULT
        )
    }
}

@Composable
fun IllustrationPlaceholder(text: String, modifier: Modifier = Modifier) {
    val c = Ip.colors
    Box(
        modifier
            .clip(RoundedCornerShape(14.dp))
            .background(c.surfaceRaised)
            .border(1.dp, c.outline, RoundedCornerShape(14.dp))
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("PLACEHOLDER", style = MaterialTheme.typography.labelMedium, color = c.warning)
            Spacer(Modifier.height(6.dp))
            Text(text, style = MaterialTheme.typography.bodyMedium, color = c.textMuted, textAlign = TextAlign.Center)
        }
    }
}

private class Mapper(val spec: PoseSpec, w: Float, h: Float) {
    val size = minOf(w, h)
    val ox = (w - size) / 2f
    val oy = (h - size) / 2f
    val s = spec.fit.scale
    fun p(o: Offset) = Offset(ox + ((o.x - spec.fit.cx) * s + 0.5f) * size, oy + ((o.y - spec.fit.cy) * s + 0.5f) * size)
    fun len(v: Float) = v * size * s
}

private fun DrawScope.drawSpec(spec: PoseSpec, pose: Pose, c: IpColors, ghost: Pose?, arrow: Boolean, guides: Boolean, fault: Boolean) {
    val m = Mapper(spec, size.width, size.height)
    val j = Rig.solve(pose)
    val propFill = c.prop.copy(alpha = 0.55f)
    val equipment = c.outline
    if (spec.floor) {
        val y = m.p(Offset(0f, Rig.GROUND)).y
        drawLine(c.outline, Offset(0f, y), Offset(size.width, y), strokeWidth = m.len(0.008f))
    }
    // Static equipment.
    for (pr in spec.props) when (pr) {
        is Prop.Rect -> drawRoundRect(equipment, m.p(Offset(pr.x, pr.y)), Size(m.len(pr.w), m.len(pr.h)), CornerRadius(m.len(0.01f)))
        is Prop.Line -> drawLine(equipment, m.p(Offset(pr.x1, pr.y1)), m.p(Offset(pr.x2, pr.y2)), m.len(0.022f), StrokeCap.Round)
        is Prop.HBar -> drawLine(c.prop, m.p(Offset(pr.x1, pr.y)), m.p(Offset(pr.x2, pr.y)), m.len(0.012f), StrokeCap.Round)
        is Prop.PullBar -> drawCircle(c.prop, m.len(0.014f), m.p(Offset(pr.x, pr.y)))
        else -> Unit
    }
    // Ghost of the other end position.
    if (ghost != null) {
        val g = Rig.solve(ghost)
        val gc = c.textMuted.copy(alpha = 0.35f)
        listOf(J.hip to J.shoulder, J.shoulderN to J.elbowN, J.elbowN to J.wristN, J.hipN to J.kneeN, J.kneeN to J.ankleN)
            .forEach { (a, b) -> drawLine(gc, m.p(g[a]!!), m.p(g[b]!!), m.len(0.012f), StrokeCap.Round) }
        drawCircle(gc, m.len(Rig.HEAD_R), m.p(g[J.head]!!), style = Stroke(m.len(0.008f)))
    }
    val w = 0.032f
    fun limb(a: J, b: J, width: Float, color: Color) = drawLine(color, m.p(j[a]!!), m.p(j[b]!!), m.len(width), StrokeCap.Round)
    // Far side limbs first.
    limb(J.hipF, J.kneeF, w, c.figureFar); limb(J.kneeF, J.ankleF, w, c.figureFar); limb(J.ankleF, J.toeF, w * 0.8f, c.figureFar)
    limb(J.shoulderF, J.elbowF, w * 0.9f, c.figureFar); limb(J.elbowF, J.wristF, w * 0.8f, c.figureFar); limb(J.wristF, J.handF, w * 0.7f, c.figureFar)
    // Torso.
    val body = if (fault) c.danger else c.figure
    if (!pose.front) {
        val hip = j[J.hip]!!; val sh = j[J.shoulder]!!
        val mid = (hip + sh) / 2f
        val ctrl = mid + Rig.dir(pose.trunk + 90f) * (pose.curve * 0.07f)
        val path = Path().apply {
            val a = m.p(hip); moveTo(a.x, a.y)
            val cc = m.p(ctrl); val b = m.p(sh); quadraticBezierTo(cc.x, cc.y, b.x, b.y)
        }
        drawPath(path, body, style = Stroke(m.len(0.06f), cap = StrokeCap.Round))
    } else {
        val path = Path().apply {
            listOf(J.shoulderN, J.shoulderF, J.hipF, J.hipN).map { m.p(j[it]!!) }.forEachIndexed { i, o -> if (i == 0) moveTo(o.x, o.y) else lineTo(o.x, o.y) }
            close()
        }
        drawPath(path, body)
        limb(J.shoulderN, J.shoulderF, 0.03f, body); limb(J.hipN, J.hipF, 0.03f, body)
    }
    drawLine(c.figure, m.p(j[J.shoulder]!!), m.p(j[J.neck]!!), m.len(0.025f), StrokeCap.Round)
    drawCircle(c.figure, m.len(Rig.HEAD_R), m.p(j[J.head]!!))
    // Near side limbs.
    limb(J.hipN, J.kneeN, w * 1.1f, c.figure); limb(J.kneeN, J.ankleN, w, c.figure); limb(J.ankleN, J.toeN, w * 0.8f, c.figure)
    limb(J.shoulderN, J.elbowN, w, c.figure); limb(J.elbowN, J.wristN, w * 0.85f, c.figure); limb(J.wristN, J.handN, w * 0.75f, c.figure)
    // Equipment attached to the body.
    for (pr in spec.props) when (pr) {
        is Prop.Barbell -> {
            val o = m.p(j[pr.at]!! + Offset(pr.dx, pr.dy))
            drawCircle(propFill, m.len(0.085f), o); drawCircle(c.prop, m.len(0.085f), o, style = Stroke(m.len(0.008f))); drawCircle(c.prop, m.len(0.015f), o)
        }
        is Prop.Dumbbell -> {
            drawCircle(c.prop, m.len(0.03f), m.p(j[pr.at]!!))
            if (!pose.front && pr.at == J.gripN) drawCircle(c.figureFar, m.len(0.026f), m.p(j[J.gripF]!!))
        }
        Prop.DumbbellFront -> listOf(J.gripN, J.gripF).forEach { k ->
            val o = m.p(j[k]!!); drawRect(c.prop, Offset(o.x - m.len(0.04f), o.y - m.len(0.012f)), Size(m.len(0.08f), m.len(0.024f)))
        }
        is Prop.Kettlebell -> {
            val o = m.p(j[pr.at]!! + Offset(0f, 0.045f)); drawCircle(c.prop, m.len(0.04f), o)
        }
        is Prop.Wheel -> {
            val o = m.p(j[pr.at]!! + Offset(0f, 0.02f)); drawCircle(propFill, m.len(0.04f), o); drawCircle(c.prop, m.len(0.04f), o, style = Stroke(m.len(0.008f)))
        }
        is Prop.Pad -> drawCircle(equipment, m.len(0.025f), m.p(j[pr.at]!! + Offset(pr.dx, pr.dy)))
        is Prop.Sled -> {
            val a = j[pr.at]!!; drawLine(c.prop, m.p(a + Offset(-0.06f, -0.06f)), m.p(a + Offset(0.06f, 0.06f)), m.len(0.02f), StrokeCap.Round)
        }
        is Prop.Cable -> {
            val a = m.p(Offset(pr.ax, pr.ay)); drawCircle(c.prop, m.len(0.018f), a); drawLine(c.prop, a, m.p(j[pr.to]!!), m.len(0.005f))
        }
        else -> Unit
    }
    if (guides) {
        val dash = PathEffect.dashPathEffect(floatArrayOf(m.len(0.03f), m.len(0.02f)))
        for (g in spec.guides) when (g) {
            is Guide.Vertical -> {
                val x = m.p(j[g.at]!!).x
                drawLine(c.steel, Offset(x, 0f), Offset(x, size.height), m.len(0.006f), pathEffect = dash)
            }
            is Guide.Segment -> drawLine(c.steel, m.p(j[g.a]!!), m.p(j[g.b]!!), m.len(0.006f), pathEffect = dash)
        }
    }
    if (arrow && spec.track != null && !spec.isStatic) {
        val a = m.p(Rig.solve(spec.start)[spec.track]!!)
        val b = m.p(Rig.solve(spec.finish)[spec.track]!!)
        drawArrow(a, b, c.accent, m.len(0.012f), m.len(0.04f))
    }
}

private fun DrawScope.drawArrow(a: Offset, b: Offset, color: Color, width: Float, head: Float) {
    if ((b - a).getDistance() < 2f) return
    // Offset the arrow slightly to the side so it does not hide the limb it describes.
    val ang = atan2(b.y - a.y, b.x - a.x)
    val side = Offset(-sin(ang), cos(ang)) * (head * 0.8f)
    val s = a + side; val e = b + side
    drawLine(color, s, e, width, StrokeCap.Round)
    for (d in listOf(2.6f, -2.6f)) {
        drawLine(color, e, Offset(e.x + head * cos(ang + d), e.y + head * sin(ang + d)), width, StrokeCap.Round)
    }
}

/* ------------------------------------------------------------------ muscle map */

private data class Region(val muscle: Muscle, val back: Boolean, val dx: Float, val y: Float, val rx: Float, val ry: Float, val mirrored: Boolean = true)

private val regions = listOf(
    Region(Muscle.CHEST, false, 0.055f, 0.25f, 0.05f, 0.035f),
    Region(Muscle.FRONT_DELTS, false, 0.112f, 0.215f, 0.028f, 0.03f),
    Region(Muscle.SIDE_DELTS, false, 0.138f, 0.225f, 0.018f, 0.03f),
    Region(Muscle.SIDE_DELTS, true, 0.138f, 0.225f, 0.018f, 0.03f),
    Region(Muscle.BICEPS, false, 0.142f, 0.32f, 0.022f, 0.05f),
    Region(Muscle.FOREARMS, false, 0.155f, 0.45f, 0.02f, 0.055f),
    Region(Muscle.FOREARMS, true, 0.155f, 0.45f, 0.02f, 0.055f),
    Region(Muscle.ABS, false, 0f, 0.38f, 0.04f, 0.085f, mirrored = false),
    Region(Muscle.OBLIQUES, false, 0.072f, 0.4f, 0.02f, 0.06f),
    Region(Muscle.QUADS, false, 0.058f, 0.67f, 0.035f, 0.09f),
    Region(Muscle.ADDUCTORS, false, 0.02f, 0.63f, 0.014f, 0.06f),
    Region(Muscle.TRAPS, true, 0f, 0.2f, 0.075f, 0.03f, mirrored = false),
    Region(Muscle.REAR_DELTS, true, 0.112f, 0.22f, 0.028f, 0.03f),
    Region(Muscle.UPPER_BACK, true, 0f, 0.27f, 0.055f, 0.04f, mirrored = false),
    Region(Muscle.LATS, true, 0.07f, 0.34f, 0.035f, 0.07f),
    Region(Muscle.TRICEPS, true, 0.142f, 0.32f, 0.022f, 0.05f),
    Region(Muscle.LOWER_BACK, true, 0f, 0.44f, 0.035f, 0.05f, mirrored = false),
    Region(Muscle.GLUTES, true, 0.045f, 0.56f, 0.045f, 0.045f),
    Region(Muscle.ABDUCTORS, true, 0.092f, 0.53f, 0.02f, 0.035f),
    Region(Muscle.HAMSTRINGS, true, 0.055f, 0.69f, 0.033f, 0.09f),
    Region(Muscle.CALVES, true, 0.055f, 0.86f, 0.028f, 0.06f)
)

/** Front and back body map: primary muscle in the accent colour, secondary muscles in a lighter tint. */
@Composable
fun MuscleMap(primary: Muscle, secondary: List<Muscle>, modifier: Modifier = Modifier) {
    val c = Ip.colors
    val desc = "Muscle map. Primary: ${primary.label}. Secondary: ${secondary.joinToString { it.label }.ifEmpty { "none" }}."
    Canvas(modifier.semantics { contentDescription = desc }) {
        val h = size.height
        val w = size.width
        val unit = minOf(h, w / 1.1f)
        val left = (w - unit * 1.1f) / 2f
        fun pt(x: Float, y: Float) = Offset(left + x * unit, y * unit + (h - unit) / 2f)
        val silhouette = c.surfaceRaised
        for ((i, cx) in listOf(0.3f, 0.8f).withIndex()) {
            val back = i == 1
            // Body silhouette.
            drawCircle(silhouette, 0.05f * unit, pt(cx, 0.09f))
            drawLine(silhouette, pt(cx, 0.12f), pt(cx, 0.17f), 0.05f * unit)
            val torso = Path().apply {
                val p = listOf(pt(cx - 0.125f, 0.19f), pt(cx + 0.125f, 0.19f), pt(cx + 0.088f, 0.47f), pt(cx + 0.1f, 0.57f), pt(cx - 0.1f, 0.57f), pt(cx - 0.088f, 0.47f))
                moveTo(p[0].x, p[0].y); p.drop(1).forEach { lineTo(it.x, it.y) }; close()
            }
            drawPath(torso, silhouette)
            for (s in listOf(-1f, 1f)) {
                drawLine(silhouette, pt(cx + s * 0.135f, 0.22f), pt(cx + s * 0.16f, 0.55f), 0.05f * unit, StrokeCap.Round)
                drawLine(silhouette, pt(cx + s * 0.055f, 0.58f), pt(cx + s * 0.06f, 0.95f), 0.075f * unit, StrokeCap.Round)
            }
            for (r in regions.filter { it.back == back }) {
                val color = when (r.muscle) {
                    primary -> c.accent
                    in secondary -> c.accent.copy(alpha = 0.4f)
                    else -> c.outline
                }
                val sides = if (r.mirrored) listOf(-1f, 1f) else listOf(0f)
                for (s in sides) {
                    val center = pt(cx + s * r.dx, r.y)
                    drawOval(color, Offset(center.x - r.rx * unit, center.y - r.ry * unit), Size(2 * r.rx * unit, 2 * r.ry * unit))
                }
            }
        }
    }
}
