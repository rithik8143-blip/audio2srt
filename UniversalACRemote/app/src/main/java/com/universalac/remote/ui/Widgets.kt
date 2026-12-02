package com.universalac.remote.ui

import android.animation.ValueAnimator
import android.content.Context
import android.graphics.BlurMaskFilter
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.RadialGradient
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.SweepGradient
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.animation.DecelerateInterpolator
import android.view.animation.OvershootInterpolator
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import com.universalac.remote.core.AcMode
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

/**
 * Circular temperature dial: 270° gradient arc, draggable knob, animated
 * value and accent colour. [onCommit] fires once when the finger lifts.
 */
class TempDialView(ctx: Context) : View(ctx) {
    var minTemp = 16; private set
    var maxTemp = 30; private set
    var value = 24; private set
    var powered = true
        set(v) { field = v; animatePower(); invalidate() }
    var modeLabel = "Cool"
        set(v) { field = v; invalidate() }
    var subLabel = "Set temperature"
        set(v) { field = v; invalidate() }
    var onPreview: ((Int) -> Unit)? = null
    var onCommit: ((Int) -> Unit)? = null

    private var shown = 24f
    private var powerFade = 1f
    private var colors = Palette.accent(AcMode.COOL)
    private var dragging = false

    private val startAngle = 135f
    private val sweep = 270f
    private val track = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE; strokeCap = Paint.Cap.ROUND; color = 0xFF1B2446.toInt() }
    private val arc = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE; strokeCap = Paint.Cap.ROUND }
    private val arcGlow = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE; strokeCap = Paint.Cap.ROUND }
    private val tick = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = 0xFF2A3663.toInt() }
    private val knob = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.WHITE }
    private val knobRing = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE }
    private val halo = Paint(Paint.ANTI_ALIAS_FLAG)
    private val inner = Paint(Paint.ANTI_ALIAS_FLAG)
    private val big = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Palette.TEXT; textAlign = Paint.Align.CENTER; typeface = Typeface.create("sans-serif-thin", Typeface.NORMAL) }
    private val unit = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Palette.TEXT_DIM; typeface = Typeface.create("sans-serif-light", Typeface.NORMAL) }
    private val small = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Palette.TEXT_DIM; textAlign = Paint.Align.CENTER; letterSpacing = 0.12f; typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL) }
    private val oval = RectF()

    init { setLayerType(LAYER_TYPE_SOFTWARE, null) } // needed for blur glow

    fun setRange(range: IntRange) {
        minTemp = range.first; maxTemp = range.last
        if (value !in range) value = value.coerceIn(range)
        invalidate()
    }

    fun setValue(v: Int, animate: Boolean = true) {
        val nv = v.coerceIn(minTemp, maxTemp)
        value = nv
        if (!animate) { shown = nv.toFloat(); invalidate(); return }
        ValueAnimator.ofFloat(shown, nv.toFloat()).apply {
            duration = 260; interpolator = DecelerateInterpolator()
            addUpdateListener { shown = it.animatedValue as Float; invalidate() }
            start()
        }
    }

    fun setMode(mode: AcMode) {
        val target = Palette.accent(mode)
        val from = colors.copyOf()
        ValueAnimator.ofFloat(0f, 1f).apply {
            duration = 420
            addUpdateListener {
                val f = it.animatedFraction
                colors = intArrayOf(blend(from[0], target[0], f), blend(from[1], target[1], f)); invalidate()
            }
            start()
        }
    }

    private fun animatePower() {
        ValueAnimator.ofFloat(powerFade, if (powered) 1f else 0f).apply {
            duration = 380; addUpdateListener { powerFade = it.animatedValue as Float; invalidate() }; start()
        }
    }

    override fun onMeasure(w: Int, h: Int) {
        val size = min(MeasureSpec.getSize(w), dp(340))
        setMeasuredDimension(size, (size * 0.92f).toInt())
    }

    override fun onDraw(c: Canvas) {
        if (width < dp(40)) return
        val w = width.toFloat()
        val cx = w / 2; val cy = w / 2
        val stroke = w * 0.055f
        val r = w / 2 - stroke * 1.6f
        oval.set(cx - r, cy - r, cx + r, cy + r)
        val c0 = blend(Palette.OFF_A, colors[0], powerFade)
        val c1 = blend(Palette.OFF_B, colors[1], powerFade)

        // Soft halo + inner disc.
        halo.shader = RadialGradient(cx, cy, r * 1.15f, intArrayOf(withAlpha(c1, (70 * powerFade).toInt() + 10), 0x00000000), null, Shader.TileMode.CLAMP)
        c.drawCircle(cx, cy, r * 1.15f, halo)
        inner.shader = LinearGradient(0f, cy - r, 0f, cy + r, intArrayOf(0xFF18213F.toInt(), 0xFF0C1226.toInt()), null, Shader.TileMode.CLAMP)
        c.drawCircle(cx, cy, r - stroke * 1.4f, inner)

        // Ticks.
        val steps = maxTemp - minTemp
        for (i in 0..steps * 2) {
            val a = Math.toRadians((startAngle + sweep * i / (steps * 2f)).toDouble())
            val r1 = r + stroke * 1.05f; val r2 = r1 + if (i % 2 == 0) stroke * 0.45f else stroke * 0.25f
            tick.strokeWidth = if (i % 2 == 0) dp(2).toFloat() else dp(1).toFloat()
            c.drawLine(cx + r1 * cos(a).toFloat(), cy + r1 * sin(a).toFloat(), cx + r2 * cos(a).toFloat(), cy + r2 * sin(a).toFloat(), tick)
        }

        // Track + value arc.
        track.strokeWidth = stroke
        c.drawArc(oval, startAngle, sweep, false, track)
        val frac = if (steps == 0) 1f else ((shown - minTemp) / steps).coerceIn(0f, 1f)
        val valueSweep = sweep * frac
        val sg = SweepGradient(cx, cy, intArrayOf(c0, c1, c1), floatArrayOf(0f, 0.75f, 1f))
        sg.setLocalMatrix(Matrix().apply { setRotate(startAngle - 4f, cx, cy) })
        arc.shader = sg; arc.strokeWidth = stroke
        arcGlow.shader = sg; arcGlow.strokeWidth = stroke * 1.6f
        arcGlow.maskFilter = BlurMaskFilter(stroke, BlurMaskFilter.Blur.NORMAL)
        arcGlow.alpha = (120 * powerFade).toInt()
        if (valueSweep > 0.5f) {
            c.drawArc(oval, startAngle, valueSweep, false, arcGlow)
            c.drawArc(oval, startAngle, valueSweep, false, arc)
        }

        // Knob.
        val ka = Math.toRadians((startAngle + valueSweep).toDouble())
        val kx = cx + r * cos(ka).toFloat(); val ky = cy + r * sin(ka).toFloat()
        knob.setShadowLayer(stroke * 0.7f, 0f, 0f, withAlpha(c1, 200))
        c.drawCircle(kx, ky, stroke * (if (dragging) 0.95f else 0.78f), knob)
        knobRing.color = c1; knobRing.strokeWidth = stroke * 0.22f
        c.drawCircle(kx, ky, stroke * 0.42f, knobRing)

        // Centre text.
        small.textSize = w * 0.042f
        small.color = blend(Palette.TEXT_FAINT, c0, powerFade)
        c.drawText((if (powered) modeLabel else "POWER OFF").uppercase(), cx, cy - r * 0.42f, small)
        big.textSize = w * 0.27f
        big.alpha = (110 + 145 * powerFade).toInt()
        val tStr = Math.round(shown).toString()
        val ty = cy + big.textSize * 0.33f
        c.drawText(tStr, cx, ty, big)
        unit.textSize = w * 0.075f
        c.drawText("°C", cx + big.measureText(tStr) / 2 + dp(2), ty - big.textSize * 0.5f, unit)
        small.color = Palette.TEXT_DIM
        small.textSize = w * 0.036f
        c.drawText(subLabel.uppercase(), cx, cy + r * 0.52f, small)
    }

    override fun onTouchEvent(e: MotionEvent): Boolean {
        val w = width.toFloat(); val cx = w / 2; val cy = w / 2
        when (e.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                val d = Math.hypot((e.x - cx).toDouble(), (e.y - cy).toDouble())
                if (d < w * 0.28) return false // centre is not a drag handle
                dragging = true; parent.requestDisallowInterceptTouchEvent(true)
                updateFromTouch(e.x - cx, e.y - cy); return true
            }
            MotionEvent.ACTION_MOVE -> if (dragging) { updateFromTouch(e.x - cx, e.y - cy); return true }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> if (dragging) {
                dragging = false; invalidate(); onCommit?.invoke(value); return true
            }
        }
        return super.onTouchEvent(e)
    }

    private fun updateFromTouch(dx: Float, dy: Float) {
        var a = Math.toDegrees(atan2(dy.toDouble(), dx.toDouble())).toFloat()
        a = (a - startAngle + 720f) % 360f
        if (a > sweep) a = if (a > sweep + (360f - sweep) / 2) 0f else sweep
        val t = minTemp + Math.round(a / sweep * (maxTemp - minTemp))
        if (t != value) {
            value = t; shown = t.toFloat()
            performHapticFeedback(android.view.HapticFeedbackConstants.CLOCK_TICK)
            onPreview?.invoke(t)
        }
        invalidate()
    }

    companion object {
        fun blend(a: Int, b: Int, f: Float): Int {
            val ff = f.coerceIn(0f, 1f)
            fun ch(s: Int) = ((a shr s and 0xFF) + ((b shr s and 0xFF) - (a shr s and 0xFF)) * ff).toInt() shl s
            return ch(24) or ch(16) or ch(8) or ch(0)
        }
        fun withAlpha(c: Int, a: Int) = (c and 0x00FFFFFF) or (a.coerceIn(0, 255) shl 24)
    }
}

/** Big round power button with gradient + glow when on. */
class PowerButton(ctx: Context) : View(ctx) {
    var on = false
        set(v) { field = v; ValueAnimator.ofFloat(fade, if (v) 1f else 0f).apply { duration = 300; addUpdateListener { fade = it.animatedValue as Float; invalidate() }; start() } }
    var colors = Palette.accent(AcMode.COOL)
        set(v) { field = v; invalidate() }
    private var fade = 0f
    private val fill = Paint(Paint.ANTI_ALIAS_FLAG)
    private val glow = Paint(Paint.ANTI_ALIAS_FLAG)
    private val ring = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE }
    private val icon = GlyphDrawable(Glyph.POWER, Color.WHITE, 2.4f)

    init { setLayerType(LAYER_TYPE_SOFTWARE, null); isClickable = true; pressAnim(this) }

    override fun onDraw(c: Canvas) {
        if (width < dp(8) || height < dp(8)) return
        val s = min(width, height).toFloat(); val cx = width / 2f; val cy = height / 2f
        val r = s * 0.36f
        if (fade > 0f) {
            glow.color = TempDialView.withAlpha(colors[1], (150 * fade).toInt())
            glow.maskFilter = BlurMaskFilter(s * 0.14f, BlurMaskFilter.Blur.NORMAL)
            c.drawCircle(cx, cy + s * 0.03f, r, glow)
        }
        val a = TempDialView.blend(Palette.SURFACE_HI, colors[0], fade)
        val b = TempDialView.blend(Palette.SURFACE, colors[1], fade)
        fill.shader = LinearGradient(cx - r, cy - r, cx + r, cy + r, a, b, Shader.TileMode.CLAMP)
        c.drawCircle(cx, cy, r, fill)
        ring.color = TempDialView.blend(Palette.STROKE, 0x55FFFFFF, fade); ring.strokeWidth = dp(1).toFloat()
        c.drawCircle(cx, cy, r, ring)
        icon.setColor(TempDialView.blend(Palette.TEXT_DIM, Color.WHITE, fade))
        val ir = (r * 0.46f).toInt()
        icon.setBounds((cx - ir).toInt(), (cy - ir).toInt(), (cx + ir).toInt(), (cy + ir).toInt())
        icon.draw(c)
    }
}

/** Selectable tile with a glyph + label (used for modes, fan speeds and feature toggles). */
class Tile(ctx: Context, glyph: Glyph?, label: String, private val glyphText: String? = null) : LinearLayout(ctx) {
    private val iconView = ImageView(ctx)
    private val glyphTextView = TextView(ctx)
    private val labelView = ctx.text(label, 12f, Palette.TEXT_DIM, bold = true).apply { gravity = Gravity.CENTER }
    private val gd = GlyphDrawable(glyph ?: Glyph.AUTO, Palette.TEXT_DIM)
    var accent = Palette.accent(AcMode.COOL)
    var selectedState = false
        private set
    var enabledState = true
        private set

    init {
        orientation = VERTICAL; setGravity(Gravity.CENTER)
        setPadding(dp(4), dp(12), dp(4), dp(10))
        if (glyph != null) { iconView.setImageDrawable(gd); addView(iconView, LayoutParams(dp(26), dp(26))) }
        if (glyphText != null) {
            glyphTextView.text = glyphText; glyphTextView.textSize = 16f; glyphTextView.gravity = Gravity.CENTER
            glyphTextView.setTextColor(Palette.TEXT_DIM); glyphTextView.typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
            addView(glyphTextView, LayoutParams(-2, dp(26)))
        }
        addView(labelView, LayoutParams(-1, -2).apply { topMargin = dp(5) })
        refresh(); pressAnim(this)
    }

    fun setSelectedState(sel: Boolean) { selectedState = sel; refresh() }
    fun setEnabledState(en: Boolean) { enabledState = en; isEnabled = en; refresh() }
    fun setLabel(s: String) { labelView.text = s }

    private fun refresh() {
        val r = dp(18).toFloat()
        background = when {
            !enabledState -> rounded(0x80141C36.toInt(), r, 0xFF1C2647.toInt(), dp(1))
            selectedState -> ripple(GradientDrawable(GradientDrawable.Orientation.TL_BR,
                intArrayOf(TempDialView.withAlpha(accent[0], 0x40), TempDialView.withAlpha(accent[1], 0x55))).apply {
                setCornerRadius(r); setStroke(dp(1), TempDialView.withAlpha(accent[0], 0xCC)) }, r)
            else -> ripple(rounded(Palette.SURFACE, r, Palette.STROKE, dp(1)), r)
        }
        val fg = when { !enabledState -> Palette.TEXT_FAINT; selectedState -> Color.WHITE; else -> Palette.TEXT_DIM }
        gd.setColor(if (selectedState && enabledState) accent[0] else fg)
        glyphTextView.setTextColor(if (selectedState && enabledState) accent[0] else fg)
        labelView.setTextColor(fg)
        alpha = if (enabledState) 1f else 0.55f
    }

    fun pop() {
        animate().scaleX(1.06f).scaleY(1.06f).setDuration(110).withEndAction {
            animate().scaleX(1f).scaleY(1f).setInterpolator(OvershootInterpolator()).setDuration(220).start()
        }.start()
    }
}
