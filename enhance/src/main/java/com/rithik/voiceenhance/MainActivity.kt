package com.rithik.voiceenhance

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.provider.OpenableColumns
import android.util.TypedValue
import android.view.View
import android.view.ViewGroup.LayoutParams.MATCH_PARENT
import android.view.ViewGroup.LayoutParams.WRAP_CONTENT
import android.view.WindowManager
import android.widget.Button
import android.widget.CheckBox
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.ScrollView
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.FileProvider
import java.io.File

class MainActivity : Activity() {

    private lateinit var fileText: TextView
    private lateinit var strengthLabel: TextView
    private lateinit var strengthBar: SeekBar
    private lateinit var polishBox: CheckBox
    private lateinit var goBtn: Button
    private lateinit var progress: ProgressBar
    private lateinit var status: TextView
    private lateinit var resultBox: LinearLayout
    private lateinit var playOrig: Button
    private lateinit var playEnh: Button

    private var inputUri: Uri? = null
    private var inputName = "audio"
    private var outFile: File? = null
    private var previewFile: File? = null
    private var player: MediaPlayer? = null
    @Volatile private var busy = false
    @Volatile private var cancelled = false

    private val prefs by lazy { getSharedPreferences("settings", Context.MODE_PRIVATE) }

    private val accent = Color.parseColor("#3DD6C4")
    private val bg = Color.parseColor("#12151A")
    private val card = Color.parseColor("#1D222A")
    private val ink = Color.parseColor("#F2F2F2")
    private val dim = Color.parseColor("#9AA3B2")
    private val btnBg = Color.parseColor("#2A313B")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        buildUi()
        handleIntent(intent)
    }

    override fun onNewIntent(intent: Intent?) {
        super.onNewIntent(intent)
        if (!busy) handleIntent(intent)
    }

    private fun handleIntent(i: Intent?) {
        if (i?.action == Intent.ACTION_SEND) {
            @Suppress("DEPRECATION")
            (i.getParcelableExtra<Uri>(Intent.EXTRA_STREAM))?.let { setInput(it) }
        }
    }

    override fun onDestroy() {
        stopPlayer()
        super.onDestroy()
    }

    // ---------- UI helpers ----------

    private fun dp(v: Int) = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, v.toFloat(), resources.displayMetrics).toInt()
    private fun round(color: Int, r: Int = 14) = GradientDrawable().apply { setColor(color); cornerRadius = dp(r).toFloat() }
    private fun label(t: String, size: Float = 15f, color: Int = ink, bold: Boolean = false) = TextView(this).apply {
        text = t; textSize = size; setTextColor(color); if (bold) typeface = Typeface.DEFAULT_BOLD
    }
    private fun button(t: String, primary: Boolean = false, onClick: () -> Unit) = Button(this).apply {
        text = t; isAllCaps = false; textSize = 16f
        setTextColor(if (primary) Color.parseColor("#0B1F1C") else ink)
        background = round(if (primary) accent else btnBg, 12)
        minHeight = dp(50)
        setOnClickListener { onClick() }
    }
    private fun lp(top: Int = 8) = LinearLayout.LayoutParams(MATCH_PARENT, WRAP_CONTENT).apply { topMargin = dp(top) }
    private fun section(parent: LinearLayout, title: String): LinearLayout {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            background = round(card)
            setPadding(dp(16), dp(14), dp(16), dp(16))
        }
        box.addView(label(title, 13f, dim, true))
        parent.addView(box, lp(12))
        return box
    }
    private fun row(vararg b: Button) = LinearLayout(this).apply {
        orientation = LinearLayout.HORIZONTAL
        for ((i, x) in b.withIndex()) addView(x, LinearLayout.LayoutParams(0, dp(50), 1f).apply { if (i > 0) leftMargin = dp(8) })
    }

    private fun buildUi() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(20), dp(16), dp(32))
        }
        root.addView(label("Voice Enhance", 28f, ink, true))
        root.addView(label("Remove noise & echo, make voice sound clean. Works offline.", 14f, dim))

        val s1 = section(root, "1 · AUDIO OR VIDEO")
        fileText = label("No file chosen", 15f, dim)
        s1.addView(fileText, lp(6))
        s1.addView(button("Choose file") { pick() }, lp(10))

        val s2 = section(root, "2 · SETTINGS")
        strengthLabel = label("", 15f, ink)
        s2.addView(strengthLabel, lp(6))
        strengthBar = SeekBar(this).apply {
            max = 100
            progress = prefs.getInt("strength", 90)
            progressTintList = android.content.res.ColorStateList.valueOf(accent)
            thumbTintList = android.content.res.ColorStateList.valueOf(accent)
            setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(s: SeekBar?, p: Int, u: Boolean) { updateStrength() }
                override fun onStartTrackingTouch(s: SeekBar?) {}
                override fun onStopTrackingTouch(s: SeekBar?) { prefs.edit().putInt("strength", progress).apply() }
            })
        }
        s2.addView(strengthBar, lp(4))
        updateStrength()
        polishBox = CheckBox(this).apply {
            text = "Studio polish (EQ, compression, loudness)"
            setTextColor(ink); textSize = 15f
            buttonTintList = android.content.res.ColorStateList.valueOf(accent)
            isChecked = prefs.getBoolean("polish", true)
            setOnCheckedChangeListener { _, c -> prefs.edit().putBoolean("polish", c).apply() }
        }
        s2.addView(polishBox, lp(8))

        goBtn = button("Enhance", primary = true) { if (busy) cancel() else start() }
        root.addView(goBtn, LinearLayout.LayoutParams(MATCH_PARENT, dp(56)).apply { topMargin = dp(16) })
        progress = ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal).apply {
            max = 100
            progressTintList = android.content.res.ColorStateList.valueOf(accent)
            visibility = View.GONE
        }
        root.addView(progress, lp(12))
        status = label("", 14f, dim)
        root.addView(status, lp(4))

        resultBox = section(root, "3 · RESULT")
        playOrig = button("▶ Original") { togglePlay(false) }
        playEnh = button("▶ Enhanced") { togglePlay(true) }
        resultBox.addView(row(playOrig, playEnh), lp(10))
        resultBox.addView(row(button("Save", primary = true) { save() }, button("Share") { share() }), lp(10))
        resultBox.visibility = View.GONE

        setContentView(ScrollView(this).apply { setBackgroundColor(bg); isFillViewport = true; addView(root) })
    }

    private fun updateStrength() {
        val p = strengthBar.progress
        val word = when { p >= 85 -> "Strong"; p >= 55 -> "Medium"; p >= 25 -> "Light"; else -> "Subtle" }
        strengthLabel.text = "Strength: $p%  ($word)"
    }

    private fun toast(t: String) = Toast.makeText(this, t, Toast.LENGTH_LONG).show()

    private fun setBusy(b: Boolean) {
        busy = b
        goBtn.text = if (b) "Cancel" else "Enhance"
        goBtn.background = round(if (b) Color.parseColor("#8A2E2E") else accent, 12)
        goBtn.setTextColor(if (b) Color.WHITE else Color.parseColor("#0B1F1C"))
        progress.visibility = if (b) View.VISIBLE else View.GONE
        strengthBar.isEnabled = !b
        polishBox.isEnabled = !b
        if (b) window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        else window.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
    }

    // ---------- Input ----------

    private fun pick() {
        startActivityForResult(Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE)
            type = "*/*"
            putExtra(Intent.EXTRA_MIME_TYPES, arrayOf("audio/*", "video/*"))
        }, REQ_PICK)
    }

    private fun setInput(uri: Uri) {
        stopPlayer()
        inputUri = uri
        var name = "audio"
        try {
            contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use {
                if (it.moveToFirst()) name = it.getString(0) ?: name
            }
        } catch (ignored: Exception) {}
        inputName = name.substringBeforeLast('.')
        fileText.text = "🎵  $name"
        fileText.setTextColor(ink)
        resultBox.visibility = View.GONE
        status.text = ""
    }

    @Deprecated("Deprecated in Java")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        val uri = data?.data
        if (resultCode != RESULT_OK || uri == null) return
        when (requestCode) {
            REQ_PICK -> {
                try { contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION) } catch (ignored: Exception) {}
                setInput(uri)
            }
            REQ_SAVE -> {
                try {
                    contentResolver.openOutputStream(uri, "w")!!.use { os -> outFile!!.inputStream().use { it.copyTo(os) } }
                    toast("Saved ✓")
                } catch (e: Exception) { toast("Save failed: ${e.message}") }
            }
        }
    }

    // ---------- Processing ----------

    private fun cancel() { cancelled = true; status.text = "Cancelling…" }

    private fun ui(pct: Int, text: String) = runOnUiThread { progress.progress = pct; status.text = text }

    private fun start() {
        val uri = inputUri ?: return toast("Choose an audio or video file first")
        stopPlayer()
        val strength = strengthBar.progress / 100f
        val polish = polishBox.isChecked
        cancelled = false
        setBusy(true)
        resultBox.visibility = View.GONE
        progress.progress = 0
        Thread {
            try {
                val t0 = System.currentTimeMillis()
                val isVideo = Exporter.hasVideo(this, uri)
                val pcm = AudioDecoder.decode(this, uri, { p -> ui(p, "1/3 Reading audio… $p%") }, { cancelled })
                if (pcm.size < 4800) throw RuntimeException("Audio is empty or too short")
                val enh = Df.enhance(pcm, { p -> ui(p, "2/3 Removing noise & echo… $p%") }, { cancelled })
                Polish.mix(enh, pcm, strength)
                if (polish) { ui(100, "Polishing…"); Polish.apply(enh) }
                if (cancelled) throw InterruptedException()

                val dir = File(cacheDir, "shared").apply { mkdirs(); listFiles()?.forEach { it.delete() } }
                val prev = File(dir, "preview.wav")
                Exporter.writeWav(enh, prev)
                val (aacFmt, samples) = Exporter.encodeAac(enh) { p -> ui(p, "3/3 Saving… $p%") }
                val out = File(dir, "${inputName}_enhanced.${if (isVideo) "mp4" else "m4a"}")
                if (isVideo) Exporter.writeVideo(this, uri, out, aacFmt, samples) else Exporter.writeM4a(out, aacFmt, samples)

                val secs = (System.currentTimeMillis() - t0) / 1000
                val audioSecs = pcm.size / AudioDecoder.TARGET
                runOnUiThread {
                    previewFile = prev; outFile = out
                    setBusy(false)
                    status.text = "Done ✓  ${fmt(audioSecs)} of audio in ${fmt(secs.toInt())}. Compare, then Save."
                    resultBox.visibility = View.VISIBLE
                }
            } catch (e: Throwable) {
                runOnUiThread {
                    setBusy(false)
                    status.text = if (cancelled) "Cancelled." else when (e) {
                        is OutOfMemoryError -> "File too long for this phone's memory. Try a shorter clip."
                        else -> "Error: ${e.message ?: e.javaClass.simpleName}"
                    }
                }
            }
        }.start()
    }

    private fun fmt(s: Int) = if (s >= 60) "${s / 60}m ${s % 60}s" else "${s}s"

    // ---------- Preview ----------

    private var playingEnhanced: Boolean? = null

    private fun stopPlayer() {
        try { player?.release() } catch (ignored: Exception) {}
        player = null
        playingEnhanced = null
        if (::playOrig.isInitialized) { playOrig.text = "▶ Original"; playEnh.text = "▶ Enhanced" }
    }

    private fun togglePlay(enhanced: Boolean) {
        val wasSame = playingEnhanced == enhanced
        val pos = try { player?.currentPosition ?: 0 } catch (e: Exception) { 0 }
        stopPlayer()
        if (wasSame) return
        try {
            val mp = MediaPlayer()
            if (enhanced) mp.setDataSource(previewFile!!.absolutePath) else mp.setDataSource(this, inputUri!!)
            mp.prepare()
            if (pos > 0 && pos < mp.duration) mp.seekTo(pos)
            mp.setOnCompletionListener { stopPlayer() }
            mp.start()
            player = mp
            playingEnhanced = enhanced
            if (enhanced) playEnh.text = "■ Stop" else playOrig.text = "■ Stop"
        } catch (e: Exception) { toast("Can't play: ${e.message}") }
    }

    // ---------- Output ----------

    private fun save() {
        val f = outFile ?: return
        val mime = if (f.name.endsWith(".mp4")) "video/mp4" else "audio/mp4"
        startActivityForResult(Intent(Intent.ACTION_CREATE_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE)
            type = mime
            putExtra(Intent.EXTRA_TITLE, f.name)
        }, REQ_SAVE)
    }

    private fun share() {
        val f = outFile ?: return
        val uri = FileProvider.getUriForFile(this, "$packageName.files", f)
        startActivity(Intent.createChooser(Intent(Intent.ACTION_SEND).apply {
            type = if (f.name.endsWith(".mp4")) "video/mp4" else "audio/mp4"
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }, "Share enhanced file"))
    }

    companion object {
        private const val REQ_PICK = 1
        private const val REQ_SAVE = 2
    }
}
