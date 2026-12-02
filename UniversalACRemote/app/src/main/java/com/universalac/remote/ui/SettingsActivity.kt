package com.universalac.remote.ui

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.InputType
import android.view.View
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Switch
import com.universalac.remote.BuildInfo
import com.universalac.remote.data.CodeRepository
import com.universalac.remote.data.ProfileStore
import com.universalac.remote.data.RemoteController
import com.universalac.remote.ir.IrTransmitter
import com.universalac.remote.net.SmartThings

class SettingsActivity : Activity() {
    private lateinit var store: ProfileStore
    private lateinit var importedBox: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        store = ProfileStore(this)
        val content = scaffold("Settings")

        // IR hardware.
        val ir = IrTransmitter(this)
        content.addView(card().apply {
            addView(text("Infrared hardware", 16f, bold = true))
            addView(text(ir.describe(), 14f, if (ir.hasEmitter) Palette.OK else Palette.WARN), lp().margins(t = dp(6)))
            addView(text("System feature android.hardware.consumerir: ${if (ir.featureDeclared) "yes" else "no"}", 12f, Palette.TEXT_DIM), lp().margins(t = dp(4)))
            if (!ir.hasEmitter) addView(text("Without an IR LED this phone cannot control IR ACs. Use SmartThings (Samsung Wi-Fi ACs) below, " +
                "or a phone with an IR blaster.", 12f, Palette.TEXT_DIM).apply { maxLines = 5 }, lp().margins(t = dp(6)))
        })

        // Sending.
        content.addView(card().apply {
            addView(text("Sending", 16f, bold = true))
            addView(toggle("Haptic feedback", store.haptics) { store.haptics = it })
            addView(toggle("Send every command twice (weak emitter / far away)", store.doubleSend) { store.doubleSend = it })
        }, lp().margins(t = dp(12)))

        // SmartThings.
        content.addView(card().apply {
            addView(text("Samsung SmartThings (Wi-Fi)", 16f, bold = true))
            addView(text("For Wi-Fi Samsung ACs – works without an IR blaster. Create a Personal Access Token at " +
                "account.smartthings.com/tokens with Devices permissions. SmartThings tokens expire after 24 hours.",
                12f, Palette.TEXT_DIM).apply { maxLines = 6 }, lp().margins(t = dp(4)))
            val input = EditText(context).apply {
                hint = "Paste token"; setHintTextColor(Palette.TEXT_FAINT); setTextColor(Palette.TEXT); textSize = 14f
                inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                setText(store.smartThingsToken ?: ""); setSingleLine()
            }
            addView(input, lp().margins(t = dp(6)))
            val result = text("", 12f, Palette.TEXT_DIM)
            val row = hbox()
            row.addView(secondaryButton("Open token page") {
                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://account.smartthings.com/tokens")))
            }, lp(0, -2, 1f).margins(r = dp(6)))
            row.addView(primaryButton("Save & test") {
                val tok = input.text.toString().trim()
                store.smartThingsToken = tok.ifEmpty { null }
                if (tok.isEmpty()) { result.text = "Token removed."; return@primaryButton }
                result.text = "Testing…"
                RemoteController.worker.execute {
                    val r = runCatching { SmartThings(tok).listDevices() }
                    runOnUiThread {
                        r.onSuccess { d -> result.setTextColor(Palette.OK); result.text = "Connected · ${d.size} devices (${d.count { it.isAc }} ACs)" }
                        r.onFailure { e -> result.setTextColor(Palette.ERROR); result.text = e.message }
                    }
                }
            }, lp(0, -2, 1f))
            addView(row, lp().margins(t = dp(8)))
            addView(result, lp().margins(t = dp(6)))
        }, lp().margins(t = dp(12)))

        // Code database.
        val repo = CodeRepository.get(this)
        content.addView(card().apply {
            addView(text("IR code database", 16f, bold = true))
            addView(text("${repo.packIds().size} code sets · ${BuildInfo.CODE_DB_SOURCE}\n${BuildInfo.CODE_DB_CHECK}",
                12f, Palette.TEXT_DIM).apply { maxLines = 8 }, lp().margins(t = dp(4)))
            addView(text("Import codes for an unlisted AC: an acremote-codes-v1 .json file (Pronto hex or µs timings) or a Flipper Zero .ir file.",
                12f, Palette.TEXT_DIM).apply { maxLines = 5 }, lp().margins(t = dp(8)))
            addView(primaryButton("Import code file") {
                startActivityForResult(Intent(Intent.ACTION_OPEN_DOCUMENT).addCategory(Intent.CATEGORY_OPENABLE).setType("*/*"), REQ_IMPORT)
            }, lp().margins(t = dp(10)))
            importedBox = vbox()
            addView(importedBox, lp().margins(t = dp(8)))
        }, lp().margins(t = dp(12)))
        fillImported()

        content.addView(text("Universal AC Remote ${BuildInfo.VERSION}\nIR timings are generated from the open-source IRremoteESP8266 library " +
            "(LGPL-2.1). A brand/model counts as working only after you confirm it in the setup test.",
            11f, Palette.TEXT_FAINT).apply { maxLines = 8 }, lp().margins(t = dp(16)))
    }

    private fun toggle(label: String, on: Boolean, set: (Boolean) -> Unit) = hbox().apply {
        setPadding(0, dp(10), 0, 0)
        addView(text(label, 14f).apply { maxLines = 2 }, lp(0, -2, 1f))
        addView(Switch(context).apply { isChecked = on; setOnCheckedChangeListener { _, v -> set(v) } })
    }

    private fun fillImported() {
        importedBox.removeAllViews()
        val repo = CodeRepository.get(this)
        repo.customSets().forEach { s ->
            importedBox.addView(hbox().apply {
                setPadding(0, dp(6), 0, dp(6))
                addView(text("${s.name} · ${s.codes.size} codes", 13f), lp(0, -2, 1f))
                addView(iconButton(Glyph.TRASH, 38, Palette.TEXT_DIM) {
                    AlertDialog.Builder(this@SettingsActivity, android.R.style.Theme_Material_Dialog_Alert)
                        .setTitle("Delete ${s.name}?").setPositiveButton("Delete") { _, _ -> repo.deleteCustom(s.id); fillImported() }
                        .setNegativeButton("Cancel", null).show()
                })
            })
        }
        importedBox.visibility = if (importedBox.childCount == 0) View.GONE else View.VISIBLE
    }

    @Deprecated("Deprecated in Java")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode != REQ_IMPORT || resultCode != RESULT_OK) return
        val uri = data?.data ?: return
        val name = uri.lastPathSegment?.substringAfterLast('/') ?: "codes"
        val msg = runCatching {
            val text = contentResolver.openInputStream(uri)!!.bufferedReader().use { it.readText() }
            val set = CodeRepository.get(this).importCodes(name, text)
            "Imported \"${set.name}\" with ${set.codes.size} codes. Add it via Add AC → \"Use my imported codes\"."
        }.getOrElse { "Import failed: ${it.message}" }
        AlertDialog.Builder(this, android.R.style.Theme_Material_Dialog_Alert).setMessage(msg).setPositiveButton("OK", null).show()
        fillImported()
    }

    companion object { private const val REQ_IMPORT = 42 }
}
