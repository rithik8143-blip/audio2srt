package com.universalac.remote.ui

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import com.universalac.remote.data.Catalog
import com.universalac.remote.data.Connection
import com.universalac.remote.data.Profile
import com.universalac.remote.data.ProfileStore
import com.universalac.remote.data.TimerScheduler

/** Saved AC profiles: switch, rename, re-test, delete, add. */
class DevicesActivity : Activity() {
    private lateinit var store: ProfileStore
    private lateinit var list: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        store = ProfileStore(this)
        val content = scaffold("My ACs")
        list = vbox()
        content.addView(list)
        content.addView(primaryButton("Add another AC") { startActivity(Intent(this, BrandActivity::class.java)) }, lp().margins(t = dp(10)))
    }

    override fun onResume() { super.onResume(); fill() }

    private fun fill() {
        list.removeAllViews()
        val active = store.active()?.id
        val catalog = Catalog.get(this)
        store.all().forEach { p ->
            val accent = Palette.accent(p.state.mode)
            val row = hbox().apply {
                setPadding(dp(16), dp(16), dp(8), dp(16))
                background = ripple(rounded(if (p.id == active) Palette.SURFACE_HI else Palette.SURFACE, dp(20).toFloat(),
                    if (p.id == active) TempDialView.withAlpha(accent[0], 0xAA) else Palette.STROKE, dp(1)), dp(20).toFloat())
                val dot = ImageView(context).apply {
                    setImageDrawable(GlyphDrawable(if (p.connection == Connection.IR) Glyph.IR else Glyph.WIFI, if (p.state.power) accent[0] else Palette.TEXT_FAINT))
                }
                addView(dot, lp(dp(30), dp(30)))
                val col = vbox().apply { setPadding(dp(14), 0, 0, 0) }
                col.addView(text(p.name, 17f, bold = true))
                val how = if (p.connection == Connection.SMARTTHINGS) "SmartThings Wi-Fi" else catalog.codeset(p.codesetId)?.name ?: p.codesetId
                col.addView(text("${catalog.brand(p.brandId)?.name ?: "Custom"} · $how", 12f, Palette.TEXT_DIM))
                col.addView(text((if (p.verified) "✓ Tested on this AC" else "Not tested yet") + " · " + p.state.summary(), 12f,
                    if (p.verified) Palette.OK else Palette.WARN))
                addView(col, lp(0, -2, 1f))
                addView(iconButton(Glyph.GEAR, 42, Palette.TEXT_DIM) { manage(p) })
                setOnClickListener { haptic(this); store.setActive(p.id); finish() }
            }
            list.addView(row, lp().margins(b = dp(10)))
        }
        if (store.all().isEmpty()) list.addView(text("No ACs yet.", 15f, Palette.TEXT_DIM))
    }

    private fun manage(p: Profile) {
        val options = arrayOf("Rename", "Re-test / change code set", "Delete")
        AlertDialog.Builder(this, android.R.style.Theme_Material_Dialog_Alert)
            .setTitle(p.name)
            .setItems(options) { _, which ->
                when (which) {
                    0 -> rename(p)
                    1 -> startActivity(Intent(this, SetupActivity::class.java).putExtra("brand", p.brandId).putExtra("profile", p.id))
                    2 -> AlertDialog.Builder(this, android.R.style.Theme_Material_Dialog_Alert)
                        .setTitle("Delete ${p.name}?")
                        .setPositiveButton("Delete") { _, _ -> TimerScheduler.cancel(this, p); store.delete(p.id); fill() }
                        .setNegativeButton("Cancel", null).show()
                }
            }.show()
    }

    private fun rename(p: Profile) {
        val input = EditText(this).apply { setText(p.name); inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_CAP_WORDS }
        AlertDialog.Builder(this, android.R.style.Theme_Material_Dialog_Alert)
            .setTitle("Rename")
            .setView(FrameLayout(this).apply { setPadding(dp(22), dp(4), dp(22), 0); addView(input) })
            .setPositiveButton("Save") { _, _ -> store.save(p.copy(name = input.text.toString().trim().ifEmpty { p.name })); fill() }
            .setNegativeButton("Cancel", null).show()
    }
}
