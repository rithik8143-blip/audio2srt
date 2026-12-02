package com.universalac.remote.ui

import android.animation.ValueAnimator
import android.app.Activity
import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.ColorFilter
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PixelFormat
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.drawable.Drawable
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.RippleDrawable
import android.text.TextUtils
import android.util.TypedValue
import android.view.Gravity
import android.view.HapticFeedbackConstants
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import com.universalac.remote.core.AcMode

/** Design tokens + tiny view helpers (the app uses the plain Android framework, no AndroidX). */
object Palette {
    const val BG_TOP = 0xFF070B18.toInt()
    const val BG_BOTTOM = 0xFF111833.toInt()
    const val SURFACE = 0xFF141C36.toInt()
    const val SURFACE_HI = 0xFF1C2647.toInt()
    const val STROKE = 0xFF26325C.toInt()
    const val TEXT = 0xFFF1F5F9.toInt()
    const val TEXT_DIM = 0xFF94A3B8.toInt()
    const val TEXT_FAINT = 0xFF5B6788.toInt()
    const val OK = 0xFF34D399.toInt()
    const val WARN = 0xFFFBBF24.toInt()
    const val ERROR = 0xFFF87171.toInt()
    const val OFF_A = 0xFF475569.toInt()
    const val OFF_B = 0xFF334155.toInt()

    fun accent(mode: AcMode): IntArray = when (mode) {
        AcMode.COOL -> intArrayOf(0xFF38BDF8.toInt(), 0xFF6366F1.toInt())
        AcMode.HEAT -> intArrayOf(0xFFFDBA74.toInt(), 0xFFEF4444.toInt())
        AcMode.DRY -> intArrayOf(0xFF5EEAD4.toInt(), 0xFF0EA5E9.toInt())
        AcMode.FAN -> intArrayOf(0xFFBEF264.toInt(), 0xFF10B981.toInt())
        AcMode.AUTO -> intArrayOf(0xFFE879F9.toInt(), 0xFF8B5CF6.toInt())
    }
}

fun Context.dp(v: Float): Int = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, v, resources.displayMetrics).toInt()
fun Context.dp(v: Int): Int = dp(v.toFloat())
fun View.dp(v: Int): Int = context.dp(v)

fun rounded(color: Int, radius: Float, stroke: Int = 0, strokeWidth: Int = 0) = GradientDrawable().apply {
    setColor(color); setCornerRadius(radius)
    if (strokeWidth > 0) setStroke(strokeWidth, stroke)
}

fun gradient(colors: IntArray, radius: Float, orientation: GradientDrawable.Orientation = GradientDrawable.Orientation.TL_BR) =
    GradientDrawable(orientation, colors).apply { setCornerRadius(radius) }

fun ripple(content: Drawable, radius: Float): Drawable =
    RippleDrawable(ColorStateList.valueOf(0x33FFFFFF), content, rounded(Color.WHITE, radius))

fun Activity.setupWindow() {
    window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)
    window.statusBarColor = Palette.BG_TOP
    window.navigationBarColor = Palette.BG_BOTTOM
    window.setBackgroundDrawable(GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, intArrayOf(Palette.BG_TOP, Palette.BG_BOTTOM)))
}

fun Context.text(s: CharSequence, size: Float = 15f, color: Int = Palette.TEXT, bold: Boolean = false, light: Boolean = false) =
    TextView(this).apply {
        text = s; setTextColor(color); setTextSize(TypedValue.COMPLEX_UNIT_SP, size)
        typeface = when {
            bold -> Typeface.create("sans-serif-medium", Typeface.NORMAL)
            light -> Typeface.create("sans-serif-light", Typeface.NORMAL)
            else -> Typeface.create("sans-serif", Typeface.NORMAL)
        }
        ellipsize = TextUtils.TruncateAt.END
    }

fun Context.vbox(padding: Int = 0) = LinearLayout(this).apply {
    orientation = LinearLayout.VERTICAL; setPadding(padding, padding, padding, padding)
}

fun Context.hbox() = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; setGravity(Gravity.CENTER_VERTICAL) }

fun lp(w: Int = ViewGroup.LayoutParams.MATCH_PARENT, h: Int = ViewGroup.LayoutParams.WRAP_CONTENT, weight: Float = 0f) =
    LinearLayout.LayoutParams(w, h, weight)

fun LinearLayout.LayoutParams.margins(l: Int = 0, t: Int = 0, r: Int = 0, b: Int = 0) = apply { setMargins(l, t, r, b) }

/** Card surface with rounded corners and hairline border. */
fun Context.card(padding: Int = dp(18)) = vbox(padding).apply {
    background = rounded(Palette.SURFACE, dp(22).toFloat(), Palette.STROKE, dp(1))
}

/** Primary gradient button. */
fun Context.primaryButton(label: String, colors: IntArray = Palette.accent(AcMode.COOL), onClick: () -> Unit) =
    text(label, 16f, Color.WHITE, bold = true).apply {
        gravity = Gravity.CENTER
        setPadding(dp(20), dp(15), dp(20), dp(15))
        background = ripple(gradient(colors, dp(18).toFloat(), GradientDrawable.Orientation.LEFT_RIGHT), dp(18).toFloat())
        setOnClickListener { haptic(this); onClick() }
        pressAnim(this)
    }

fun Context.secondaryButton(label: String, onClick: () -> Unit) =
    text(label, 15f, Palette.TEXT, bold = true).apply {
        gravity = Gravity.CENTER
        setPadding(dp(18), dp(13), dp(18), dp(13))
        background = ripple(rounded(Palette.SURFACE_HI, dp(16).toFloat(), Palette.STROKE, dp(1)), dp(16).toFloat())
        setOnClickListener { haptic(this); onClick() }
        pressAnim(this)
    }

/** Full-screen scaffold: title bar + scrolling, width-limited content column. */
fun Activity.scaffold(title: String, showBack: Boolean = true, action: View? = null): LinearLayout {
    setupWindow()
    val root = vbox()
    val bar = hbox().apply { setPadding(dp(12), dp(14), dp(12), dp(6)) }
    if (showBack) bar.addView(iconButton(Glyph.BACK) { finish() }, lp(dp(44), dp(44)))
    bar.addView(text(title, 22f, bold = true).apply { setPadding(dp(if (showBack) 6 else 10), 0, 0, 0) }, lp(0, -2, 1f))
    action?.let { bar.addView(it) }
    root.addView(bar)
    val scroll = ScrollView(this).apply { isFillViewport = true; overScrollMode = View.OVER_SCROLL_NEVER }
    val holder = FrameLayout(this)
    val content = vbox(dp(18))
    holder.addView(content, FrameLayout.LayoutParams(-1, -2).apply { gravity = Gravity.CENTER_HORIZONTAL })
    content.layoutParams = FrameLayout.LayoutParams(minOf(resources.displayMetrics.widthPixels, dp(560)), -2, Gravity.CENTER_HORIZONTAL)
    scroll.addView(holder)
    root.addView(scroll, lp(-1, 0, 1f))
    setContentView(root)
    return content
}

fun Context.iconButton(g: Glyph, size: Int = 44, tint: Int = Palette.TEXT, onClick: () -> Unit) = ImageView(this).apply {
    setImageDrawable(GlyphDrawable(g, tint))
    val pad = dp(size) / 4
    setPadding(pad, pad, pad, pad)
    background = ripple(rounded(0x00000000, dp(size).toFloat()), dp(size).toFloat())
    setOnClickListener { haptic(this); onClick() }
}

fun haptic(v: View) {
    if (com.universalac.remote.data.ProfileStore(v.context).haptics)
        v.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
}

/** Subtle press-scale animation. */
fun pressAnim(v: View) {
    v.setOnTouchListener { view, e ->
        when (e.actionMasked) {
            MotionEvent.ACTION_DOWN -> view.animate().scaleX(0.95f).scaleY(0.95f).setDuration(90).start()
            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> view.animate().scaleX(1f).scaleY(1f).setDuration(160).start()
        }
        false
    }
}

fun animateColor(from: Int, to: Int, duration: Long = 350, update: (Int) -> Unit) {
    ValueAnimator.ofArgb(from, to).apply {
        this.duration = duration
        addUpdateListener { update(it.animatedValue as Int) }
        start()
    }
}

/** Simple vector glyphs drawn with Canvas (no image assets needed). */
enum class Glyph { POWER, SNOW, SUN, DROP, FAN, AUTO, SWING, TURBO, SLEEP, TIMER, STAR, PLUS, MINUS, BACK, GEAR, CHEVRON, CHECK, WIFI, IR, TRASH }

class GlyphDrawable(private val g: Glyph, color: Int, private val strokeDp: Float = 2.2f) : Drawable() {
    private val p = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        this.color = color; style = Paint.Style.STROKE; strokeCap = Paint.Cap.ROUND; strokeJoin = Paint.Join.ROUND
    }
    private val path = Path()
    fun setColor(c: Int) { p.color = c; invalidateSelf() }
    override fun getIntrinsicWidth() = 72
    override fun getIntrinsicHeight() = 72

    override fun draw(c: Canvas) {
        val b = bounds
        val s = minOf(b.width(), b.height()).toFloat()
        val cx = b.exactCenterX(); val cy = b.exactCenterY()
        val u = s / 24f // 24-unit design grid
        p.strokeWidth = maxOf(1.5f, strokeDp * s / 24f)
        p.style = Paint.Style.STROKE
        fun x(v: Float) = cx + (v - 12f) * u
        fun y(v: Float) = cy + (v - 12f) * u
        fun line(x1: Float, y1: Float, x2: Float, y2: Float) = c.drawLine(x(x1), y(y1), x(x2), y(y2), p)
        path.reset()
        when (g) {
            Glyph.POWER -> {
                c.drawArc(RectF(x(5f), y(5f), x(19f), y(19f)), -60f, 300f, false, p); line(12f, 3f, 12f, 11f)
            }
            Glyph.SNOW -> for (i in 0 until 3) {
                c.save(); c.rotate(i * 60f, cx, cy)
                line(12f, 3f, 12f, 21f); line(9.5f, 4.5f, 12f, 7f); line(14.5f, 4.5f, 12f, 7f)
                line(9.5f, 19.5f, 12f, 17f); line(14.5f, 19.5f, 12f, 17f); c.restore()
            }
            Glyph.SUN -> {
                c.drawCircle(cx, cy, 4.2f * u, p)
                for (i in 0 until 8) { c.save(); c.rotate(i * 45f, cx, cy); line(12f, 2.5f, 12f, 5f); c.restore() }
            }
            Glyph.DROP -> {
                path.moveTo(x(12f), y(3f)); path.cubicTo(x(12f), y(3f), x(5.5f), y(10.5f), x(5.5f), y(14.5f))
                path.cubicTo(x(5.5f), y(18.5f), x(8.5f), y(21f), x(12f), y(21f))
                path.cubicTo(x(15.5f), y(21f), x(18.5f), y(18.5f), x(18.5f), y(14.5f))
                path.cubicTo(x(18.5f), y(10.5f), x(12f), y(3f), x(12f), y(3f)); c.drawPath(path, p)
            }
            Glyph.FAN -> {
                c.drawCircle(cx, cy, 1.6f * u, p)
                for (i in 0 until 3) {
                    c.save(); c.rotate(i * 120f, cx, cy); path.reset()
                    path.moveTo(x(12f), y(10.4f)); path.cubicTo(x(9f), y(7f), x(10f), y(2.5f), x(13f), y(3f))
                    path.cubicTo(x(16f), y(3.5f), x(15.5f), y(8f), x(12f), y(10.4f)); c.drawPath(path, p); c.restore()
                }
            }
            Glyph.AUTO -> {
                line(6f, 19f, 12f, 5f); line(12f, 5f, 18f, 19f); line(8.5f, 14f, 15.5f, 14f)
            }
            Glyph.SWING -> {
                path.moveTo(x(4f), y(9f)); path.quadTo(x(8f), y(5f), x(12f), y(9f)); path.quadTo(x(16f), y(13f), x(20f), y(9f))
                path.moveTo(x(4f), y(15f)); path.quadTo(x(8f), y(11f), x(12f), y(15f)); path.quadTo(x(16f), y(19f), x(20f), y(15f))
                c.drawPath(path, p)
            }
            Glyph.TURBO -> {
                path.moveTo(x(13.5f), y(2.5f)); path.lineTo(x(6f), y(13.5f)); path.lineTo(x(11.5f), y(13.5f))
                path.lineTo(x(10.5f), y(21.5f)); path.lineTo(x(18f), y(10.5f)); path.lineTo(x(12.5f), y(10.5f)); path.close()
                c.drawPath(path, p)
            }
            Glyph.SLEEP -> {
                path.moveTo(x(19f), y(14.5f)); path.cubicTo(x(17f), y(19.5f), x(10.5f), y(21f), x(6.5f), y(17.5f))
                path.cubicTo(x(2.5f), y(13.5f), x(4f), y(6.5f), x(9.5f), y(4f))
                path.cubicTo(x(7.5f), y(9.5f), x(12f), y(16f), x(19f), y(14.5f)); c.drawPath(path, p)
            }
            Glyph.TIMER -> {
                c.drawCircle(cx, y(13f), 7.8f * u, p); line(12f, 13f, 12f, 8.5f); line(12f, 13f, 15f, 15f); line(10f, 2.5f, 14f, 2.5f)
            }
            Glyph.STAR -> {
                for (i in 0 until 10) {
                    val r = if (i % 2 == 0) 9.5f else 4f
                    val a = Math.toRadians((-90 + i * 36).toDouble())
                    val px = 12f + r * Math.cos(a).toFloat(); val py = 12.8f + r * Math.sin(a).toFloat()
                    if (i == 0) path.moveTo(x(px), y(py)) else path.lineTo(x(px), y(py))
                }
                path.close(); c.drawPath(path, p)
            }
            Glyph.PLUS -> { line(12f, 5f, 12f, 19f); line(5f, 12f, 19f, 12f) }
            Glyph.MINUS -> line(5f, 12f, 19f, 12f)
            Glyph.BACK -> { line(15f, 5f, 8f, 12f); line(8f, 12f, 15f, 19f) }
            Glyph.CHEVRON -> { line(7f, 10f, 12f, 15f); line(12f, 15f, 17f, 10f) }
            Glyph.CHECK -> { line(5f, 12.5f, 10f, 17.5f); line(10f, 17.5f, 19f, 7f) }
            Glyph.GEAR -> {
                c.drawCircle(cx, cy, 3f * u, p)
                c.drawCircle(cx, cy, 7f * u, p)
                for (i in 0 until 8) { c.save(); c.rotate(i * 45f, cx, cy); line(12f, 2.5f, 12f, 5f); c.restore() }
            }
            Glyph.WIFI -> {
                c.drawArc(RectF(x(2f), y(6f), x(22f), y(26f)), 225f, 90f, false, p)
                c.drawArc(RectF(x(6f), y(10f), x(18f), y(22f)), 225f, 90f, false, p)
                p.style = Paint.Style.FILL; c.drawCircle(cx, y(18.5f), 1.4f * u, p)
            }
            Glyph.IR -> {
                c.drawRoundRect(RectF(x(8f), y(9f), x(16f), y(21f)), 2f * u, 2f * u, p)
                c.drawArc(RectF(x(6f), y(1.5f), x(18f), y(13.5f)), 235f, 70f, false, p)
                c.drawArc(RectF(x(9f), y(4.5f), x(15f), y(10.5f)), 235f, 70f, false, p)
            }
            Glyph.TRASH -> {
                line(4f, 6.5f, 20f, 6.5f); line(9.5f, 6.5f, 10f, 3.5f); line(10f, 3.5f, 14f, 3.5f); line(14f, 3.5f, 14.5f, 6.5f)
                path.moveTo(x(6f), y(6.5f)); path.lineTo(x(7f), y(20.5f)); path.lineTo(x(17f), y(20.5f)); path.lineTo(x(18f), y(6.5f))
                c.drawPath(path, p)
            }
        }
    }

    override fun setAlpha(alpha: Int) { p.alpha = alpha; invalidateSelf() }
    override fun setColorFilter(cf: ColorFilter?) { p.colorFilter = cf; invalidateSelf() }
    @Deprecated("Deprecated in Java")
    override fun getOpacity() = PixelFormat.TRANSLUCENT
}

fun glyphFor(m: AcMode) = when (m) {
    AcMode.AUTO -> Glyph.AUTO; AcMode.COOL -> Glyph.SNOW; AcMode.HEAT -> Glyph.SUN; AcMode.DRY -> Glyph.DROP; AcMode.FAN -> Glyph.FAN
}
