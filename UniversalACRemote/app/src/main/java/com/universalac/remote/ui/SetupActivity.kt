package com.universalac.remote.ui

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.text.InputType
import android.view.Gravity
import android.view.View
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import com.universalac.remote.core.AcMode
import com.universalac.remote.core.AcState
import com.universalac.remote.data.Brand
import com.universalac.remote.data.Candidate
import com.universalac.remote.data.Catalog
import com.universalac.remote.data.CodeRepository
import com.universalac.remote.data.CodesetInfo
import com.universalac.remote.data.Connection
import com.universalac.remote.data.CustomCodeSet
import com.universalac.remote.data.MatchLevel
import com.universalac.remote.data.Profile
import com.universalac.remote.data.ProfileStore
import com.universalac.remote.data.RemoteController
import com.universalac.remote.net.SmartThings

/**
 * Setup wizard: walks through candidate code sets for a brand, sending a
 * test command for each until the user confirms the AC responded.
 * Only a confirmed code set is marked "tested".
 */
class SetupActivity : Activity() {
    private lateinit var catalog: Catalog
    private lateinit var store: ProfileStore
    private lateinit var controller: RemoteController
    private lateinit var brand: Brand
    private var candidates: List<Candidate> = emptyList()
    private var index = 0
    private var showAll = false
    private var editingId: String? = null

    private lateinit var content: LinearLayout
    private lateinit var wizard: LinearLayout
    private lateinit var list: LinearLayout
    private lateinit var feedback: TextView

    private val testOn = AcState(power = true, mode = AcMode.COOL, temp = 24)
    private val testOff = testOn.copy(power = false)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        catalog = Catalog.get(this); store = ProfileStore(this); controller = RemoteController(this)
        editingId = intent.getStringExtra("profile")
        val brandId = intent.getStringExtra("brand") ?: "samsung"
        brand = if (brandId == CUSTOM_BRAND) Brand(CUSTOM_BRAND, "Imported codes", Color.GRAY, emptyList(), emptyList(), null)
        else catalog.brand(brandId) ?: catalog.brands.first()
        content = scaffold(brand.name)
        build()
    }

    private fun build() {
        content.removeAllViews()
        if (!controller.ir.hasEmitter) {
            content.addView(card().apply {
                addView(text("No IR blaster detected", 15f, Palette.WARN, bold = true))
                addView(text("You can still save a code set, but this phone cannot transmit infrared. " +
                    (if (brand.wifi != null) "Use the Wi-Fi option below for Samsung Wi-Fi ACs." else "Use a phone with an IR emitter."),
                    13f, Palette.TEXT_DIM).apply { maxLines = 5 }, lp().margins(t = dp(4)))
            }, lp().margins(b = dp(14)))
        }
        if (brand.wifi == "smartthings") {
            content.addView(secondaryButton("Wi-Fi model? Connect with SmartThings instead") { smartThingsFlow() }, lp().margins(b = dp(14)))
        }

        candidates = if (brand.id == CUSTOM_BRAND) {
            CodeRepository.get(this).customSets().map { Candidate(CodesetInfo(CustomCodeSet.PREFIX + it.id, it.name, "Imported from file · brand: ${it.brand}"), MatchLevel.CUSTOM) }
        } else catalog.candidates(brand, includeAll = showAll)
        if (index >= candidates.size) index = 0

        wizard = card()
        content.addView(wizard)
        renderWizard()

        content.addView(text("ALL CODE SETS FOR ${brand.name.uppercase()}", 11f, Palette.TEXT_FAINT, bold = true).apply {
            letterSpacing = 0.12f; setPadding(dp(6), dp(22), 0, dp(8))
        })
        list = vbox()
        content.addView(list)
        candidates.forEachIndexed { i, c -> list.addView(candidateRow(i, c), lp().margins(b = dp(8))) }
        if (brand.id != CUSTOM_BRAND && !showAll) {
            content.addView(secondaryButton("Try all ${CodeRepository.get(this).packIds().size} code sets") { showAll = true; build() }, lp().margins(t = dp(6)))
        }
        content.addView(text(catalog.sourceNote, 11f, Palette.TEXT_FAINT).apply { maxLines = 8 }, lp().margins(t = dp(16)))
    }

    private fun renderWizard() {
        wizard.removeAllViews()
        if (candidates.isEmpty()) { wizard.addView(text("No code sets available.", 15f)); return }
        val c = candidates[index]
        wizard.addView(text("STEP ${index + 1} OF ${candidates.size}", 11f, Palette.accent(AcMode.COOL)[0], bold = true).apply { letterSpacing = 0.14f })
        wizard.addView(text(c.codeset.name, 19f, bold = true).apply { maxLines = 2 }, lp().margins(t = dp(6)))
        wizard.addView(badge(c.level), lp(-2, -2).margins(t = dp(8)))
        if (c.codeset.reference.isNotEmpty())
            wizard.addView(text(c.codeset.reference, 12f, Palette.TEXT_DIM).apply { maxLines = 4 }, lp().margins(t = dp(8)))
        wizard.addView(text("Point the top of your phone at the AC (2–5 m), then send a test.", 14f, Palette.TEXT).apply { maxLines = 3 }, lp().margins(t = dp(14)))
        val row = hbox()
        row.addView(primaryButton("Test: ON · Cool 24°") { sendTest(c, testOn, testOff) }, lp(0, -2, 1.4f).margins(r = dp(6)))
        row.addView(secondaryButton("Test OFF") { sendTest(c, testOff, testOn) }, lp(0, -2, 1f))
        wizard.addView(row, lp().margins(t = dp(12)))
        feedback = text("", 13f, Palette.TEXT_DIM).apply { maxLines = 4 }
        wizard.addView(feedback, lp().margins(t = dp(10)))
        wizard.addView(text("Did the AC beep or change?", 14f, Palette.TEXT, bold = true), lp().margins(t = dp(10)))
        val row2 = hbox()
        row2.addView(primaryButton("Yes, it worked", intArrayOf(0xFF34D399.toInt(), 0xFF059669.toInt())) { confirm(c, verified = true) }, lp(0, -2, 1f).margins(r = dp(6)))
        row2.addView(secondaryButton("No – next") {
            index = (index + 1) % candidates.size; renderWizard()
            wizard.alpha = 0.3f; wizard.animate().alpha(1f).setDuration(250).start()
        }, lp(0, -2, 1f))
        wizard.addView(row2, lp().margins(t = dp(8)))
        wizard.addView(text("Tip: some ACs (e.g. Whirlpool, Kelon) use a power toggle – any reaction counts.",
            11f, Palette.TEXT_FAINT).apply { maxLines = 3 }, lp().margins(t = dp(10)))
    }

    private fun badge(level: MatchLevel) = text(level.label, 11f, Color.WHITE, bold = true).apply {
        setPadding(dp(10), dp(4), dp(10), dp(4))
        val col = when (level) {
            MatchLevel.DOCUMENTED -> 0xFF059669.toInt(); MatchLevel.RELATED -> 0xFF7C3AED.toInt()
            MatchLevel.GENERIC -> 0xFF475569.toInt(); MatchLevel.CUSTOM -> 0xFFB45309.toInt()
        }
        background = rounded(col, dp(10).toFloat())
    }

    private fun candidateRow(i: Int, c: Candidate) = hbox().apply {
        setPadding(dp(16), dp(12), dp(10), dp(12))
        background = ripple(rounded(if (i == index) Palette.SURFACE_HI else Palette.SURFACE, dp(16).toFloat(), Palette.STROKE, dp(1)), dp(16).toFloat())
        val col = vbox()
        col.addView(text(c.codeset.name, 14f, bold = true))
        col.addView(text(c.level.label, 11f, if (c.level == MatchLevel.DOCUMENTED) Palette.OK else Palette.TEXT_DIM))
        addView(col, lp(0, -2, 1f))
        addView(text("Use", 13f, Palette.accent(AcMode.COOL)[0], bold = true).apply {
            setPadding(dp(14), dp(8), dp(14), dp(8))
            background = ripple(rounded(0, dp(12).toFloat()), dp(12).toFloat())
            setOnClickListener { haptic(this); confirm(c, verified = false) }
        })
        setOnClickListener { haptic(this); index = i; renderWizard(); (content.parent?.parent as? android.widget.ScrollView)?.smoothScrollTo(0, 0) }
    }

    private fun sendTest(c: Candidate, state: AcState, prev: AcState) {
        feedback.setTextColor(Palette.TEXT_DIM); feedback.text = "Sending…"
        val temp = Profile(name = "test", brandId = brand.id, codesetId = c.codeset.id)
        controller.sendAsync(temp, state, prev) { err ->
            if (err == null) { feedback.setTextColor(Palette.OK); feedback.text = "Sent ${if (state.power) "ON · Cool 24°C" else "OFF"} using ${c.codeset.name}." }
            else { feedback.setTextColor(Palette.ERROR); feedback.text = err }
        }
    }

    private fun confirm(c: Candidate, verified: Boolean) {
        val existing = store.get(editingId)
        val input = EditText(this).apply {
            setText(existing?.name ?: "${brand.name} AC"); inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_CAP_WORDS
            setSelectAllOnFocus(true)
        }
        AlertDialog.Builder(this, android.R.style.Theme_Material_Dialog_Alert)
            .setTitle(if (verified) "It works! Name this AC" else "Save without testing?")
            .setMessage(if (verified) "${c.codeset.name} will be marked as tested on your AC." else
                "${c.codeset.name} has not been confirmed on your AC. You can test it later from the remote.")
            .setView(FrameLayout(this).apply { setPadding(dp(22), dp(4), dp(22), 0); addView(input) })
            .setPositiveButton("Save") { _, _ ->
                val name = input.text.toString().trim().ifEmpty { "${brand.name} AC" }
                val base = existing ?: Profile(name = name, brandId = brand.id, codesetId = c.codeset.id)
                val p = base.copy(name = name, brandId = brand.id, codesetId = c.codeset.id, connection = Connection.IR,
                    smartThingsDeviceId = null, verified = verified,
                    state = if (verified) testOn else base.state)
                store.save(p); store.setActive(p.id)
                startActivity(Intent(this, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)); finish()
            }
            .setNegativeButton("Cancel", null).show()
    }

    // ------------------------------------------------------------ SmartThings

    private fun smartThingsFlow() {
        val token = store.smartThingsToken
        if (token.isNullOrBlank()) {
            AlertDialog.Builder(this, android.R.style.Theme_Material_Dialog_Alert)
                .setTitle("SmartThings token needed")
                .setMessage("Add a Personal Access Token in Settings → SmartThings first (tokens last 24 hours).")
                .setPositiveButton("Open Settings") { _, _ -> startActivity(Intent(this, SettingsActivity::class.java)) }
                .setNegativeButton("Cancel", null).show()
            return
        }
        val progress = AlertDialog.Builder(this, android.R.style.Theme_Material_Dialog_Alert)
            .setTitle("SmartThings").setMessage("Loading your devices…").show()
        RemoteController.worker.execute {
            val result = runCatching { SmartThings(token).listDevices() }
            runOnUiThread {
                progress.dismiss()
                result.onFailure { e -> errorDialog(e.message ?: "Failed") }
                result.onSuccess { devices ->
                    if (devices.isEmpty()) { errorDialog("No devices in this SmartThings account."); return@onSuccess }
                    val labels = devices.map { (if (it.isAc) "❄ " else "") + it.label }.toTypedArray()
                    AlertDialog.Builder(this, android.R.style.Theme_Material_Dialog_Alert)
                        .setTitle("Choose your AC")
                        .setItems(labels) { _, i ->
                            val d = devices[i]
                            val existing = store.get(editingId)
                            val p = (existing ?: Profile(name = d.label, brandId = brand.id, codesetId = "samsung_ac"))
                                .copy(name = d.label, connection = Connection.SMARTTHINGS, smartThingsDeviceId = d.id, verified = true)
                            store.save(p); store.setActive(p.id)
                            startActivity(Intent(this, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)); finish()
                        }.show()
                }
            }
        }
    }

    private fun errorDialog(msg: String) {
        AlertDialog.Builder(this, android.R.style.Theme_Material_Dialog_Alert).setTitle("Problem").setMessage(msg)
            .setPositiveButton("OK", null).show()
    }

    companion object { const val CUSTOM_BRAND = "_custom" }
}
