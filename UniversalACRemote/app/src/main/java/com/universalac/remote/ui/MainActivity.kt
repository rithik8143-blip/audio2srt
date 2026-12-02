package com.universalac.remote.ui

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.InputType
import android.view.Gravity
import android.view.View
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.HorizontalScrollView
import android.widget.LinearLayout
import android.widget.NumberPicker
import android.widget.ScrollView
import android.widget.TextView
import com.universalac.remote.core.AcMode
import com.universalac.remote.core.AcState
import com.universalac.remote.core.FanSpeed
import com.universalac.remote.data.Capabilities
import com.universalac.remote.data.Catalog
import com.universalac.remote.data.CodeRepository
import com.universalac.remote.data.Connection
import com.universalac.remote.data.Favourite
import com.universalac.remote.data.Profile
import com.universalac.remote.data.ProfileStore
import com.universalac.remote.data.RemoteController
import com.universalac.remote.data.TimerScheduler
import com.universalac.remote.net.SmartThings

class MainActivity : Activity() {
    private lateinit var store: ProfileStore
    private lateinit var controller: RemoteController
    private var profile: Profile? = null
    private var caps = Capabilities.ALL
    private val handler = Handler(Looper.getMainLooper())

    private lateinit var root: FrameLayout
    private lateinit var content: LinearLayout
    private lateinit var status: TextView
    private lateinit var dial: TempDialView
    private lateinit var power: PowerButton
    private lateinit var title: TextView
    private lateinit var subtitle: TextView
    private lateinit var banner: LinearLayout
    private lateinit var roomTemp: TextView
    private val modeTiles = LinkedHashMap<AcMode, Tile>()
    private val fanTiles = LinkedHashMap<FanSpeed, Tile>()
    private lateinit var swingTile: Tile
    private lateinit var turboTile: Tile
    private lateinit var sleepTile: Tile
    private lateinit var timerTile: Tile
    private lateinit var favRow: LinearLayout
    private var pendingTemp: Runnable? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setupWindow()
        store = ProfileStore(this)
        controller = RemoteController(this)
        root = FrameLayout(this)
        setContentView(root)
    }

    override fun onResume() {
        super.onResume()
        profile = store.active()
        root.removeAllViews()
        if (profile == null) buildWelcome() else { buildRemote(); render(animate = false); refreshRoomTemp() }
    }

    // ---------------------------------------------------------------- welcome

    private fun buildWelcome() {
        val col = vbox(dp(28)).apply { setGravity(Gravity.CENTER) }
        val hero = PowerButton(this).apply { on = true; isClickable = false }
        col.addView(hero, lp(dp(150), dp(150)))
        col.addView(text("Universal AC Remote", 28f, bold = true).apply { gravity = Gravity.CENTER }, lp().margins(t = dp(18)))
        col.addView(text("Control Samsung, LG, Daikin, Voltas, Hitachi and 11 more brands with your phone's IR blaster.",
            15f, Palette.TEXT_DIM).apply { gravity = Gravity.CENTER; maxLines = 4 }, lp().margins(t = dp(10)))
        val irLine = text(controller.ir.describe(), 13f, if (controller.ir.hasEmitter) Palette.OK else Palette.WARN, bold = true)
            .apply { gravity = Gravity.CENTER }
        col.addView(irLine, lp().margins(t = dp(18)))
        if (!controller.ir.hasEmitter) col.addView(noIrExplainer(), lp().margins(t = dp(14)))
        col.addView(primaryButton("Add your AC") { startActivity(Intent(this, BrandActivity::class.java)) }, lp().margins(t = dp(26)))
        col.addView(secondaryButton("Settings") { startActivity(Intent(this, SettingsActivity::class.java)) }, lp().margins(t = dp(10)))
        val scroll = ScrollView(this).apply { isFillViewport = true }
        val holder = FrameLayout(this)
        holder.addView(col, FrameLayout.LayoutParams(minOf(resources.displayMetrics.widthPixels, dp(520)), -2, Gravity.CENTER))
        scroll.addView(holder)
        root.addView(scroll)
    }

    private fun noIrExplainer() = card().apply {
        addView(text("This phone has no IR blaster", 15f, Palette.WARN, bold = true))
        addView(text("Infrared needs a physical IR LED – no app can send IR without one. Phones from Xiaomi/Redmi/POCO and some " +
            "Vivo, Honor and Huawei models have one. Alternatives: Wi-Fi Samsung ACs via SmartThings (Settings), or a Wi-Fi IR hub.",
            13f, Palette.TEXT_DIM).apply { maxLines = 8 }, lp().margins(t = dp(6)))
    }

    // ----------------------------------------------------------------- remote

    private fun buildRemote() {
        val p = profile!!
        caps = runCatching {
            if (p.connection == Connection.SMARTTHINGS) Capabilities(true, true, false, 16..30) else CodeRepository.get(this).capabilities(p.codesetId)
        }.getOrDefault(Capabilities.ALL)

        val scroll = ScrollView(this).apply { isFillViewport = true; overScrollMode = View.OVER_SCROLL_NEVER }
        val holder = FrameLayout(this)
        content = vbox(dp(16))
        holder.addView(content, FrameLayout.LayoutParams(minOf(resources.displayMetrics.widthPixels, dp(520)), -2, Gravity.CENTER_HORIZONTAL))
        scroll.addView(holder)
        root.addView(scroll)

        // Top bar.
        val bar = hbox()
        val titleBox = vbox().apply {
            setPadding(dp(6), dp(4), dp(6), dp(4))
            background = ripple(rounded(0, dp(14).toFloat()), dp(14).toFloat())
            setOnClickListener { haptic(this); startActivity(Intent(this@MainActivity, DevicesActivity::class.java)) }
        }
        val titleRow = hbox()
        title = text(p.name, 22f, bold = true)
        titleRow.addView(title, lp(-2, -2))
        titleRow.addView(android.widget.ImageView(this).apply { setImageDrawable(GlyphDrawable(Glyph.CHEVRON, Palette.TEXT_DIM)) }, lp(dp(22), dp(22)).margins(l = dp(4)))
        titleBox.addView(titleRow)
        subtitle = text("", 12f, Palette.TEXT_DIM)
        titleBox.addView(subtitle)
        bar.addView(titleBox, lp(0, -2, 1f))
        bar.addView(iconButton(Glyph.GEAR, 46, Palette.TEXT_DIM) { startActivity(Intent(this, SettingsActivity::class.java)) })
        content.addView(bar)

        banner = vbox()
        content.addView(banner, lp().margins(t = dp(8)))

        // Dial.
        dial = TempDialView(this).apply {
            setRange(caps.temps)
            onPreview = { t -> roomTemp.text = "Release to send $t°C" }
            onCommit = { t -> change { it.copy(temp = t) } }
        }
        val dialWrap = FrameLayout(this)
        dialWrap.addView(dial, FrameLayout.LayoutParams(-1, -2, Gravity.CENTER_HORIZONTAL))
        content.addView(dialWrap, lp().margins(t = dp(4)))
        roomTemp = text("", 12f, Palette.TEXT_DIM).apply { gravity = Gravity.CENTER }
        content.addView(roomTemp, lp().margins(t = -dp(6)))

        // −  Power  +
        val row = hbox().apply { setGravity(Gravity.CENTER) }
        row.addView(roundStep(Glyph.MINUS) { stepTemp(-1) }, lp(dp(64), dp(64)))
        power = PowerButton(this).apply { setOnClickListener { haptic(this); togglePower() } }
        row.addView(power, lp(dp(112), dp(112)).margins(l = dp(22), r = dp(22)))
        row.addView(roundStep(Glyph.PLUS) { stepTemp(+1) }, lp(dp(64), dp(64)))
        content.addView(row, lp().margins(t = dp(6)))

        // Mode.
        content.addView(section("Mode"))
        val modes = hbox()
        AcMode.values().forEach { m ->
            val t = Tile(this, glyphFor(m), m.label).apply { setOnClickListener { haptic(this); pop(); change { s -> s.copy(mode = m) } } }
            modeTiles[m] = t
            modes.addView(t, lp(0, -2, 1f).margins(l = dp(3), r = dp(3)))
        }
        content.addView(modes)

        // Fan.
        content.addView(section("Fan speed"))
        val fans = hbox()
        val fanGlyph = mapOf(FanSpeed.AUTO to "A", FanSpeed.LOW to "•", FanSpeed.MEDIUM to "••", FanSpeed.HIGH to "•••")
        FanSpeed.values().forEach { f ->
            val t = Tile(this, null, if (f == FanSpeed.AUTO) "Auto" else f.label, fanGlyph[f]).apply {
                setOnClickListener { haptic(this); pop(); change { s -> s.copy(fan = f) } }
            }
            fanTiles[f] = t
            fans.addView(t, lp(0, -2, 1f).margins(l = dp(3), r = dp(3)))
        }
        content.addView(fans)

        // Features.
        content.addView(section("Features"))
        val feats = hbox()
        swingTile = Tile(this, Glyph.SWING, "Swing").apply { setOnClickListener { feature(caps.swing) { s -> s.copy(swing = !s.swing) } } }
        turboTile = Tile(this, Glyph.TURBO, "Turbo").apply { setOnClickListener { feature(caps.turbo) { s -> s.copy(turbo = !s.turbo) } } }
        sleepTile = Tile(this, Glyph.SLEEP, "Sleep").apply { setOnClickListener { feature(caps.sleep) { s -> s.copy(sleep = !s.sleep) } } }
        timerTile = Tile(this, Glyph.TIMER, "Timer").apply { setOnClickListener { haptic(this); showTimerDialog() } }
        listOf(swingTile, turboTile, sleepTile, timerTile).forEach { feats.addView(it, lp(0, -2, 1f).margins(l = dp(3), r = dp(3))) }
        content.addView(feats)

        // Favourites.
        content.addView(section("Favourites"))
        favRow = hbox()
        content.addView(HorizontalScrollView(this).apply {
            isHorizontalScrollBarEnabled = false; overScrollMode = View.OVER_SCROLL_NEVER; addView(favRow)
        })
        content.addView(View(this), lp(-1, dp(70)))

        status = text("", 13f, Color.WHITE, bold = true).apply {
            gravity = Gravity.CENTER; alpha = 0f
            setPadding(dp(18), dp(11), dp(18), dp(11))
            background = rounded(0xEE1C2647.toInt(), dp(22).toFloat(), Palette.STROKE, dp(1))
        }
        root.addView(status, FrameLayout.LayoutParams(-2, -2, Gravity.BOTTOM or Gravity.CENTER_HORIZONTAL).apply { bottomMargin = dp(22) })
    }

    private fun roundStep(g: Glyph, onClick: () -> Unit) = android.widget.ImageView(this).apply {
        setImageDrawable(GlyphDrawable(g, Palette.TEXT, 2.6f))
        setPadding(dp(20), dp(20), dp(20), dp(20))
        background = ripple(rounded(Palette.SURFACE_HI, dp(32).toFloat(), Palette.STROKE, dp(1)), dp(32).toFloat())
        setOnClickListener { haptic(this); onClick() }
        pressAnim(this)
    }

    private fun section(label: String) = text(label.uppercase(), 11f, Palette.TEXT_FAINT, bold = true).apply {
        letterSpacing = 0.14f; setPadding(dp(6), dp(20), 0, dp(8))
    }

    // ------------------------------------------------------------------ state

    private val state get() = profile!!.state

    private fun render(animate: Boolean = true) {
        val p = profile ?: return
        val s = p.state
        val catalog = Catalog.get(this)
        val brand = catalog.brand(p.brandId)?.name ?: p.brandId
        val how = when (p.connection) {
            Connection.IR -> catalog.codeset(p.codesetId)?.name ?: p.codesetId.removePrefix("custom:")
            Connection.SMARTTHINGS -> "SmartThings Wi-Fi"
        }
        title.text = p.name
        subtitle.text = "$brand · $how" + if (p.verified) "  ✓ tested" else "  · not tested yet"

        banner.removeAllViews()
        if (p.connection == Connection.IR && !controller.ir.hasEmitter) banner.addView(noIrExplainer())

        val accent = Palette.accent(s.mode)
        dial.setMode(s.mode)
        dial.modeLabel = s.mode.label
        dial.powered = s.power
        dial.subLabel = "Fan ${s.fan.label}" + (if (s.swing) " · Swing" else "") + (if (s.turbo) " · Turbo" else "") + (if (s.sleep) " · Sleep" else "")
        dial.setValue(s.temp, animate)
        power.colors = accent
        power.on = s.power

        modeTiles.forEach { (m, t) -> t.accent = Palette.accent(m); t.setSelectedState(m == s.mode) }
        fanTiles.forEach { (f, t) -> t.accent = accent; t.setSelectedState(f == s.fan) }
        listOf(swingTile to (caps.swing to s.swing), turboTile to (caps.turbo to s.turbo), sleepTile to (caps.sleep to s.sleep)).forEach { (t, v) ->
            t.accent = accent; t.setEnabledState(v.first); t.setSelectedState(v.second)
        }
        timerTile.accent = accent
        val timer = p.timer
        timerTile.setSelectedState(timer != null)
        timerTile.setLabel(if (timer == null) "Timer" else {
            val mins = ((timer.atMillis - System.currentTimeMillis()) / 60000).coerceAtLeast(0)
            (if (timer.turnOn) "On " else "Off ") + (if (mins >= 60) "${mins / 60}h${mins % 60}m" else "${mins}m")
        })
        renderFavourites()
    }

    private fun renderFavourites() {
        favRow.removeAllViews()
        val p = profile ?: return
        p.favourites.forEachIndexed { i, f ->
            val chip = vbox().apply {
                setPadding(dp(16), dp(10), dp(16), dp(10))
                val acc = Palette.accent(f.state.mode)
                background = ripple(rounded(Palette.SURFACE, dp(16).toFloat(), TempDialView.withAlpha(acc[0], 0x88), dp(1)), dp(16).toFloat())
                addView(text(f.name, 14f, bold = true))
                addView(text("${f.state.mode.label} ${f.state.temp}° · ${f.state.fan.label}", 11f, Palette.TEXT_DIM))
                setOnClickListener { haptic(this); change { f.state.copy(power = true) }; toast("★ ${f.name}") }
                setOnLongClickListener {
                    AlertDialog.Builder(this@MainActivity, android.R.style.Theme_Material_Dialog_Alert)
                        .setTitle("Delete \"${f.name}\"?")
                        .setPositiveButton("Delete") { _, _ -> save(p.copy(favourites = p.favourites.filterIndexed { j, _ -> j != i })) }
                        .setNegativeButton("Cancel", null).show(); true
                }
                pressAnim(this)
            }
            favRow.addView(chip, LinearLayout.LayoutParams(-2, -2).margins(r = dp(8)))
        }
        val add = hbox().apply {
            setPadding(dp(16), dp(14), dp(18), dp(14))
            background = ripple(rounded(Palette.SURFACE_HI, dp(16).toFloat(), Palette.STROKE, dp(1)), dp(16).toFloat())
            addView(android.widget.ImageView(context).apply { setImageDrawable(GlyphDrawable(Glyph.STAR, Palette.WARN)) }, lp(dp(20), dp(20)))
            addView(text("Save current", 14f, bold = true), lp(-2, -2).margins(l = dp(8)))
            setOnClickListener { haptic(this); saveFavouriteDialog() }
            pressAnim(this)
        }
        favRow.addView(add)
    }

    private fun save(p: Profile) { store.save(p); profile = p; render() }

    private fun change(transform: (AcState) -> AcState) {
        val p = profile ?: return
        var next = transform(p.state)
        if (next.temp !in caps.temps) next = next.copy(temp = next.temp.coerceIn(caps.temps))
        if (!caps.swing) next = next.copy(swing = false)
        if (!caps.turbo) next = next.copy(turbo = false)
        if (!caps.sleep) next = next.copy(sleep = false)
        if (next == p.state) { render(); return }
        val updated = p.copy(state = next)
        profile = updated
        render()
        if (!next.power && !p.state.power) {
            // Like a real remote, settings changed while OFF are stored and sent with the next power-on.
            store.save(updated); roomTemp.text = "Saved · sent when you power on"; return
        }
        roomTemp.text = ""
        controller.send(p, next) { err -> if (err == null) toast("Sent · ${next.summary()}") else toast(err, error = true) }
    }

    private fun togglePower() = change { it.copy(power = !it.power) }

    private fun stepTemp(d: Int) {
        val p = profile ?: return
        val t = ((pendingTempValue ?: p.state.temp) + d).coerceIn(caps.temps)
        pendingTempValue = t
        dial.setValue(t)
        // Debounce rapid taps into one IR transmission.
        pendingTemp?.let { handler.removeCallbacks(it) }
        pendingTemp = Runnable { pendingTempValue = null; change { it.copy(temp = t) } }.also { handler.postDelayed(it, 350) }
    }

    private var pendingTempValue: Int? = null

    private fun feature(supported: Boolean, t: (AcState) -> AcState) {
        if (!supported) { toast("Not available in this code set", error = true); return }
        change(t)
    }

    private fun toast(msg: String, error: Boolean = false) {
        if (!::status.isInitialized) return
        status.text = msg
        status.setTextColor(if (error) Palette.ERROR else Color.WHITE)
        status.animate().cancel()
        status.translationY = dp(10).toFloat()
        status.animate().alpha(1f).translationY(0f).setDuration(180).withEndAction {
            status.animate().alpha(0f).setStartDelay(if (error) 3200 else 1500).setDuration(300).start()
        }.start()
    }

    private fun refreshRoomTemp() {
        val p = profile ?: return
        if (p.connection != Connection.SMARTTHINGS) return
        val token = store.smartThingsToken ?: return
        val dev = p.smartThingsDeviceId ?: return
        RemoteController.worker.execute {
            val st = runCatching { SmartThings(token).status(dev) }.getOrNull()
            handler.post { st?.roomTemp?.let { roomTemp.text = "Room ${"%.1f".format(it)}°C" } }
        }
    }

    // ---------------------------------------------------------------- dialogs

    private fun saveFavouriteDialog() {
        val p = profile ?: return
        val input = EditText(this).apply {
            hint = "e.g. Night, Quick cool"; inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_CAP_SENTENCES
            setText("${state.mode.label} ${state.temp}°")
        }
        AlertDialog.Builder(this, android.R.style.Theme_Material_Dialog_Alert)
            .setTitle("Save favourite")
            .setMessage(state.copy(power = true).summary())
            .setView(FrameLayout(this).apply { setPadding(dp(22), dp(4), dp(22), 0); addView(input) })
            .setPositiveButton("Save") { _, _ ->
                val name = input.text.toString().trim().ifEmpty { "Favourite" }
                save(p.copy(favourites = p.favourites + Favourite(name, state.copy(power = true))))
                toast("★ Saved $name")
            }
            .setNegativeButton("Cancel", null).show()
    }

    private fun showTimerDialog() {
        val p = profile ?: return
        p.timer?.let { t ->
            AlertDialog.Builder(this, android.R.style.Theme_Material_Dialog_Alert)
                .setTitle("Timer active")
                .setMessage("AC will turn ${if (t.turnOn) "ON" else "OFF"} at ${java.text.DateFormat.getTimeInstance(java.text.DateFormat.SHORT).format(java.util.Date(t.atMillis))}.")
                .setPositiveButton("Cancel timer") { _, _ -> TimerScheduler.cancel(this, p); profile = store.get(p.id); render(); toast("Timer cancelled") }
                .setNegativeButton("Keep", null).show()
            return
        }
        val box = vbox(dp(18))
        val hours = NumberPicker(this).apply { minValue = 0; maxValue = 23; value = 1 }
        val mins = NumberPicker(this).apply { minValue = 0; maxValue = 11; displayedValues = Array(12) { "%02d".format(it * 5) }; value = 0 }
        val pickers = hbox().apply { setGravity(Gravity.CENTER) }
        pickers.addView(hours); pickers.addView(text("h", 16f, Palette.TEXT_DIM), lp(-2, -2).margins(l = dp(6), r = dp(18)))
        pickers.addView(mins); pickers.addView(text("min", 16f, Palette.TEXT_DIM), lp(-2, -2).margins(l = dp(6)))
        box.addView(pickers)
        box.addView(text("The phone sends the command at that time, so keep it in sight of the AC (IR) or online (Wi-Fi).",
            12f, Palette.TEXT_DIM).apply { maxLines = 4 }, lp().margins(t = dp(10)))
        val turnOn = !state.power
        AlertDialog.Builder(this, android.R.style.Theme_Material_Dialog_Alert)
            .setTitle(if (turnOn) "Turn ON after…" else "Turn OFF after…")
            .setView(box)
            .setPositiveButton("Start") { _, _ ->
                val total = hours.value * 60 + mins.value * 5
                if (total == 0) { toast("Pick a time first", true); return@setPositiveButton }
                TimerScheduler.schedule(this, store.get(p.id) ?: p, turnOn, System.currentTimeMillis() + total * 60_000L)
                profile = store.get(p.id); render()
                toast("Timer set · ${if (turnOn) "ON" else "OFF"} in ${total / 60}h ${total % 60}m")
            }
            .setNeutralButton(if (turnOn) "Use OFF timer" else "Use ON timer") { _, _ ->
                val total = hours.value * 60 + mins.value * 5
                if (total > 0) {
                    TimerScheduler.schedule(this, store.get(p.id) ?: p, !turnOn, System.currentTimeMillis() + total * 60_000L)
                    profile = store.get(p.id); render(); toast("Timer set")
                }
            }
            .setNegativeButton("Cancel", null).show()
    }
}
