package com.rithik.ironpath.ui.illustration

import androidx.compose.ui.geometry.Offset
import com.rithik.ironpath.domain.model.PoseTemplate
import kotlin.math.cos
import kotlin.math.sin

/*
 * 2D instructional figure engine. Angles are absolute, in degrees: 0 = pointing down, 90 = forward (right),
 * 180 = up, -90 = backwards (left). The forward kinematics here mirror tools/poses/rig.py exactly; the pose data
 * itself is generated from that authoring source so drawings stay consistent and anatomically checked.
 */

/** Joints that props, arrows and guides can attach to. Names match the authoring source. */
@Suppress("EnumEntryName")
enum class J { hip, shoulder, neck, head, shoulderN, shoulderF, hipN, hipF, elbowN, wristN, elbowF, wristF, handN, handF, gripN, gripF, kneeN, ankleN, kneeF, ankleF, toeN, toeF, midfoot }

data class Pose(
    val front: Boolean,
    val hipX: Float, val hipY: Float,
    val trunk: Float, val head: Float,
    val ua: Float, val fa: Float, val uaF: Float, val faF: Float,
    val th: Float, val sh: Float, val thF: Float, val shF: Float,
    val ft: Float, val ftF: Float, val hand: Float, val handF: Float,
    val curve: Float, val shrug: Float, val thighScale: Float
) {
    /** Linear blend used by the animated movement diagram. */
    fun lerp(o: Pose, t: Float): Pose {
        fun m(a: Float, b: Float) = a + (b - a) * t
        return Pose(front, m(hipX, o.hipX), m(hipY, o.hipY), m(trunk, o.trunk), m(head, o.head), m(ua, o.ua), m(fa, o.fa),
            m(uaF, o.uaF), m(faF, o.faF), m(th, o.th), m(sh, o.sh), m(thF, o.thF), m(shF, o.shF), m(ft, o.ft), m(ftF, o.ftF),
            m(hand, o.hand), m(handF, o.handF), m(curve, o.curve), m(shrug, o.shrug), m(thighScale, o.thighScale))
    }
}

sealed interface Prop {
    data class Rect(val x: Float, val y: Float, val w: Float, val h: Float) : Prop
    data class Line(val x1: Float, val y1: Float, val x2: Float, val y2: Float) : Prop
    data class HBar(val x1: Float, val x2: Float, val y: Float) : Prop
    data class PullBar(val x: Float, val y: Float) : Prop
    data class Barbell(val at: J, val dx: Float, val dy: Float) : Prop
    data class Dumbbell(val at: J) : Prop
    data object DumbbellFront : Prop
    data class Kettlebell(val at: J) : Prop
    data class Wheel(val at: J) : Prop
    data class Pad(val at: J, val dx: Float, val dy: Float) : Prop
    data class Sled(val at: J) : Prop
    data class Cable(val ax: Float, val ay: Float, val to: J) : Prop
}

sealed interface Guide {
    val label: String
    data class Vertical(val at: J, override val label: String) : Guide
    data class Segment(val a: J, val b: J, override val label: String) : Guide
}

data class Fault(val pose: Pose, val caption: String)
data class Fit(val cx: Float, val cy: Float, val scale: Float)

data class PoseSpec(
    val start: Pose,
    val finish: Pose,
    val props: List<Prop>,
    val track: J?,
    val guides: List<Guide>,
    val fault: Fault?,
    val viewLabel: String?,
    val floor: Boolean,
    val fit: Fit
) {
    val isStatic: Boolean get() = start == finish
}

object PoseLibrary {
    fun spec(t: PoseTemplate): PoseSpec? = PoseData.specs[t]
    /** Caption of the drawn incorrect-technique pose, or null when no such drawing exists. */
    fun faultCaption(t: PoseTemplate): String? = PoseData.specs[t]?.fault?.caption
    val templatesWithFault: Set<PoseTemplate> get() = PoseData.specs.filterValues { it.fault != null }.keys
}

object Rig {
    const val L_SHIN = 0.2f; const val L_THIGH = 0.2f; const val L_TRUNK = 0.25f; const val L_UA = 0.15f; const val L_FA = 0.125f
    const val L_NECK = 0.035f; const val HEAD_R = 0.045f; const val L_FOOT = 0.065f; const val L_HAND = 0.05f
    const val SH_HALF = 0.075f; const val HIP_HALF = 0.05f; const val GROUND = 0.9f

    fun dir(deg: Float): Offset {
        val r = Math.toRadians(deg.toDouble())
        return Offset(sin(r).toFloat(), cos(r).toFloat())
    }

    /** Forward kinematics (anchor = hip). */
    fun solve(p: Pose): Map<J, Offset> {
        val perp = dir(p.trunk - 90f)
        val hoN = if (p.front) perp * HIP_HALF else Offset.Zero
        val soN = if (p.front) perp * SH_HALF else Offset.Zero
        val hip = Offset(p.hipX, p.hipY)
        val base = hip + dir(p.trunk) * L_TRUNK
        val sc = Offset(base.x, base.y - p.shrug * 0.03f)
        val neck = base + dir(p.head) * L_NECK
        val m = HashMap<J, Offset>(32)
        m[J.hip] = hip; m[J.shoulder] = sc; m[J.neck] = neck; m[J.head] = neck + dir(p.head) * HEAD_R
        m[J.shoulderN] = sc + soN; m[J.shoulderF] = sc - soN
        m[J.hipN] = hip + hoN; m[J.hipF] = hip - hoN
        m[J.elbowN] = m[J.shoulderN]!! + dir(p.ua) * L_UA; m[J.wristN] = m[J.elbowN]!! + dir(p.fa) * L_FA
        m[J.elbowF] = m[J.shoulderF]!! + dir(p.uaF) * L_UA; m[J.wristF] = m[J.elbowF]!! + dir(p.faF) * L_FA
        m[J.handN] = m[J.wristN]!! + dir(p.hand) * L_HAND; m[J.handF] = m[J.wristF]!! + dir(p.handF) * L_HAND
        m[J.gripN] = m[J.wristN]!! + dir(p.hand) * (L_HAND * 0.5f); m[J.gripF] = m[J.wristF]!! + dir(p.handF) * (L_HAND * 0.5f)
        m[J.kneeN] = m[J.hipN]!! + dir(p.th) * (L_THIGH * p.thighScale); m[J.ankleN] = m[J.kneeN]!! + dir(p.sh) * L_SHIN
        m[J.kneeF] = m[J.hipF]!! + dir(p.thF) * (L_THIGH * p.thighScale); m[J.ankleF] = m[J.kneeF]!! + dir(p.shF) * L_SHIN
        m[J.toeN] = m[J.ankleN]!! + dir(p.ft) * L_FOOT; m[J.toeF] = m[J.ankleF]!! + dir(p.ftF) * L_FOOT
        m[J.midfoot] = (m[J.ankleN]!! + m[J.toeN]!!) / 2f
        return m
    }
}
