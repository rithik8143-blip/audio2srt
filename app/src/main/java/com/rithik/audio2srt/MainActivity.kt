package com.rithik.audio2srt

import android.app.Activity
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Bundle
import android.provider.OpenableColumns
import android.text.InputType
import android.util.TypedValue
import android.view.Gravity
import android.view.View
import android.view.ViewGroup.LayoutParams.MATCH_PARENT
import android.view.ViewGroup.LayoutParams.WRAP_CONTENT
import android.view.WindowManager
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.ScrollView
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.FileProvider
import java.io.File

class MainActivity : Activity() {

    private val languages = listOf(
        "Auto detect" to "auto", "Telugu" to "te", "English" to "en", "Hindi" to "hi",
        "Tamil" to "ta", "Kannada" to "kn", "Malayalam" to "ml", "Marathi" to "mr",
        "Bengali" to "bn", "Gujarati" to "gu", "Punjabi" to "pa", "Urdu" to "ur",
        "Spanish" to "es", "French" to "fr", "German" to "de", "Arabic" to "ar",
        "Japanese" to "ja", "Korean" to "ko", "Chinese" to "zh", "Russian" to "ru",
        "Portuguese" to "pt", "Italian" to "it", "Indonesian" to "id"
    )

    private lateinit var fileText: TextView
    private lateinit var modelSpinner: Spinner
    private lateinit var modelStatus: TextView
    private lateinit var downloadBtn: Button
    private lateinit var langSpinner: Spinner
    private lateinit var translateBox: CheckBox
    private lateinit var shortBox: CheckBox
    private lateinit var beamBox: CheckBox
    private lateinit var goBtn: Button
    private lateinit var progress: ProgressBar
    private lateinit var status: TextView
    private lateinit var output: EditText
    private lateinit var actions: LinearLayout

    private var audioUri: Uri? = null
    private var audioName = "subtitles"
    @Volatile private var busy = false
    @Volatile private var cancelled = false

    private val prefs by lazy { getSharedPreferences("settings", Context.MODE_PRIVATE) }

    private val accent = Color.parseColor("#FF6B3D")
    private val bg = Color.parseColor("#14161B")
    private val card = Color.parseColor("#1F232B")
    private val ink = Color.parseColor("#F2F2F2")
    private val dim = Color.parseColor("#9AA3B2")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        buildUi()
        refreshModelStatus()
        if (intent?.action == Intent.ACTION_SEND) {
            @Suppress("DEPRECATION")
            (intent.getParcelableExtra<Uri>(Intent.EXTRA_STREAM))?.let { setAudio(it) }
        } else if (intent?.action == Intent.ACTION_VIEW) {
            intent.data?.let { setAudio(it) }
        }
    }

    override fun onNewIntent(intent: Intent?) {
        super.onNewIntent(intent)
        if (intent?.action == Intent.ACTION_SEND && !busy) {
            @Suppress("DEPRECATION")
            (intent.getParcelableExtra<Uri>(Intent.EXTRA_STREAM))?.let { setAudio(it) }
        }
    }

    // ---------- UI ----------

    private fun dp(v: Int) = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, v.toFloat(), resources.displayMetrics).toInt()

    private fun round(color: Int, r: Int = 14) = GradientDrawable().apply { setColor(color); cornerRadius = dp(r).toFloat() }

    private fun label(t: String, size: Float = 15f, color: Int = ink, bold: Boolean = false) = TextView(this).apply {
        text = t; textSize = size; setTextColor(color)
        if (bold) typeface = Typeface.DEFAULT_BOLD
    }

    private fun button(t: String, primary: Boolean = false, onClick: () -> Unit) = Button(this).apply {
        text = t; isAllCaps = false; textSize = 16f
        setTextColor(if (primary) Color.WHITE else ink)
        background = round(if (primary) accent else Color.parseColor("#2C323D"), 12)
        minHeight = dp(50)
        setOnClickListener { onClick() }
    }

    private fun section(parent: LinearLayout, title: String): LinearLayout {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            background = round(card)
            setPadding(dp(16), dp(14), dp(16), dp(16))
        }
        box.addView(label(title, 13f, dim, true))
        parent.addView(box, LinearLayout.LayoutParams(MATCH_PARENT, WRAP_CONTENT).apply { topMargin = dp(12) })
        return box
    }

    private fun gap(v: View, top: Int = 8) = LinearLayout.LayoutParams(MATCH_PARENT, WRAP_CONTENT).apply { topMargin = dp(top) }

    private fun spinner(items: List<String>, key: String, def: Int) = Spinner(this).apply {
        val ad = object : ArrayAdapter<String>(this@MainActivity, android.R.layout.simple_spinner_item, items) {
            override fun getView(p: Int, c: View?, g: android.view.ViewGroup): View =
                (super.getView(p, c, g) as TextView).apply { setTextColor(ink); textSize = 16f }
        }
        ad.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        adapter = ad
        background = round(Color.parseColor("#2C323D"), 10)
        setPadding(dp(10), dp(10), dp(10), dp(10))
        setSelection(prefs.getInt(key, def).coerceIn(0, items.size - 1))
        onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(p: AdapterView<*>?, v: View?, pos: Int, id: Long) {
                prefs.edit().putInt(key, pos).apply()
                if (key == "model") refreshModelStatus()
            }
            override fun onNothingSelected(p: AdapterView<*>?) {}
        }
    }

    private fun check(t: String, key: String, def: Boolean) = CheckBox(this).apply {
        text = t; setTextColor(ink); textSize = 15f
        buttonTintList = android.content.res.ColorStateList.valueOf(accent)
        isChecked = prefs.getBoolean(key, def)
        setOnCheckedChangeListener { _, c -> prefs.edit().putBoolean(key, c).apply() }
    }

    private fun buildUi() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(20), dp(16), dp(32))
        }
        root.addView(label("Audio → SRT", 28f, ink, true))
        root.addView(label("Offline Whisper subtitles. Nothing leaves your phone.", 14f, dim))

        val s1 = section(root, "1 · AUDIO OR VIDEO")
        fileText = label("No file chosen", 15f, dim)
        s1.addView(fileText, gap(fileText, 6))
        val pick = button("Choose file") { pickAudio() }
        s1.addView(pick, gap(pick, 10))

        val s2 = section(root, "2 · MODEL")
        modelSpinner = spinner(Models.all.map { it.label }, "model", 1)
        s2.addView(modelSpinner, gap(modelSpinner))
        modelStatus = label("", 14f, dim)
        s2.addView(modelStatus, gap(modelStatus, 8))
        downloadBtn = button("Download model") { downloadModel() }
        s2.addView(downloadBtn, gap(downloadBtn, 8))

        val s3 = section(root, "3 · LANGUAGE & OPTIONS")
        langSpinner = spinner(languages.map { it.first }, "lang", 0)
        s3.addView(langSpinner, gap(langSpinner))
        shortBox = check("Short subtitle lines (best for videos)", "short", true)
        s3.addView(shortBox, gap(shortBox, 6))
        beamBox = check("Best quality (beam search, ~2× slower)", "beam", false)
        s3.addView(beamBox, gap(beamBox, 0))
        translateBox = check("Translate to English", "translate", false)
        s3.addView(translateBox, gap(translateBox, 0))

        goBtn = button("Transcribe", primary = true) { if (busy) cancelWork() else startTranscribe() }
        root.addView(goBtn, LinearLayout.LayoutParams(MATCH_PARENT, dp(56)).apply { topMargin = dp(16) })

        progress = ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal).apply {
            max = 100; progress = 0
            progressTintList = android.content.res.ColorStateList.valueOf(accent)
            visibility = View.GONE
        }
        root.addView(progress, gap(progress, 12))
        status = label("", 14f, dim)
        root.addView(status, gap(status, 4))

        val s4 = section(root, "SUBTITLES (you can edit before saving)")
        output = EditText(this).apply {
            setTextColor(ink); textSize = 14f
            typeface = Typeface.MONOSPACE
            background = round(Color.parseColor("#161A20"), 10)
            setPadding(dp(12), dp(12), dp(12), dp(12))
            gravity = Gravity.TOP
            minLines = 8
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_MULTI_LINE or InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS
            hint = "Your .srt will appear here"
            setHintTextColor(dim)
        }
        s4.addView(output, gap(output))
        actions = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        val save = button("Save .srt", primary = true) { saveSrt() }
        val share = button("Share") { shareSrt() }
        val copy = button("Copy") { copySrt() }
        for ((i, b) in listOf(save, share, copy).withIndex()) {
            actions.addView(b, LinearLayout.LayoutParams(0, dp(50), 1f).apply { if (i > 0) leftMargin = dp(8) })
        }
        s4.addView(actions, gap(actions, 10))

        val scroll = ScrollView(this).apply {
            setBackgroundColor(bg)
            isFillViewport = true
            addView(root)
        }
        setContentView(scroll)
    }

    private fun selectedModel() = Models.all[modelSpinner.selectedItemPosition.coerceAtLeast(0)]

    private fun refreshModelStatus() {
        if (!::modelStatus.isInitialized) return
        val m = selectedModel()
        if (Models.isDownloaded(this, m)) {
            modelStatus.text = "✓ Ready (downloaded)"
            modelStatus.setTextColor(Color.parseColor("#6FD08C"))
            downloadBtn.visibility = View.GONE
        } else {
            modelStatus.text = "Needs a one-time download (${m.sizeMb} MB). Use Wi-Fi."
            modelStatus.setTextColor(dim)
            downloadBtn.visibility = View.VISIBLE
        }
    }

    private fun setBusy(b: Boolean, label: String = "Transcribe") {
        busy = b
        goBtn.text = if (b) "Cancel" else label
        goBtn.background = round(if (b) Color.parseColor("#8A2E2E") else accent, 12)
        progress.visibility = if (b) View.VISIBLE else View.GONE
        downloadBtn.isEnabled = !b
        modelSpinner.isEnabled = !b
        if (b) window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        else window.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
    }

    private fun toast(t: String) = Toast.makeText(this, t, Toast.LENGTH_LONG).show()

    // ---------- File picking ----------

    private fun pickAudio() {
        val i = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE)
            type = "*/*"
            putExtra(Intent.EXTRA_MIME_TYPES, arrayOf("audio/*", "video/*"))
        }
        startActivityForResult(i, REQ_PICK)
    }

    private fun setAudio(uri: Uri) {
        audioUri = uri
        var name = "audio"
        try {
            contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use {
                if (it.moveToFirst()) name = it.getString(0) ?: name
            }
        } catch (ignored: Exception) {}
        audioName = name.substringBeforeLast('.')
        fileText.text = "🎵  $name"
        fileText.setTextColor(ink)
    }

    @Deprecated("Deprecated in Java")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode != RESULT_OK || data?.data == null) return
        val uri = data.data!!
        when (requestCode) {
            REQ_PICK -> {
                try { contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION) } catch (ignored: Exception) {}
                setAudio(uri)
            }
            REQ_SAVE -> {
                try {
                    contentResolver.openOutputStream(uri, "wt")!!.use { it.write(output.text.toString().toByteArray(Charsets.UTF_8)) }
                    toast("Saved ✓")
                } catch (e: Exception) {
                    toast("Save failed: ${e.message}")
                }
            }
        }
    }

    // ---------- Model download ----------

    private fun downloadModel() {
        if (busy) return
        val m = selectedModel()
        cancelled = false
        setBusy(true, "Transcribe")
        progress.isIndeterminate = false
        status.text = "Downloading ${m.file}…"
        Thread {
            try {
                Models.download(this, m, { done, total ->
                    runOnUiThread {
                        val mb = done / 1_048_576
                        if (total > 0) {
                            progress.progress = (done * 100 / total).toInt()
                            status.text = "Downloading model… $mb / ${total / 1_048_576} MB"
                        } else status.text = "Downloading model… $mb MB"
                    }
                }, { cancelled })
                runOnUiThread { status.text = "Model ready ✓"; setBusy(false); refreshModelStatus() }
            } catch (e: Exception) {
                runOnUiThread {
                    setBusy(false)
                    status.text = if (cancelled) "Download paused. Tap Download again to resume." else "Download error: ${e.message}. Tap Download to retry."
                    refreshModelStatus()
                }
            }
        }.start()
    }

    // ---------- Transcription ----------

    private fun cancelWork() {
        cancelled = true
        WhisperLib.cancel()
        status.text = "Cancelling…"
    }

    private fun startTranscribe() {
        val uri = audioUri ?: return toast("Choose an audio or video file first")
        val m = selectedModel()
        if (!Models.isDownloaded(this, m)) return toast("Download the model first (step 2)")
        val lang = languages[langSpinner.selectedItemPosition.coerceAtLeast(0)].second
        val translate = translateBox.isChecked
        val beam = beamBox.isChecked
        val maxLen = if (shortBox.isChecked) 42 else 0
        val modelPath = Models.fileFor(this, m).absolutePath

        cancelled = false
        setBusy(true)
        output.setText("")
        progress.isIndeterminate = false
        progress.progress = 0
        status.text = "Reading audio…"

        Thread {
            var ctx = 0L
            try {
                val started = System.currentTimeMillis()
                val pcm = AudioDecoder.decode(this, uri, { p ->
                    runOnUiThread { progress.progress = p; status.text = "Reading audio… $p%" }
                }, { cancelled })
                if (pcm.size < 1600) throw RuntimeException("Audio is empty or too short")
                val audioSec = pcm.size / 16000

                runOnUiThread { progress.isIndeterminate = true; status.text = "Loading model…" }
                ctx = WhisperLib.initContext(modelPath)
                if (ctx == 0L) throw RuntimeException("Model file is broken. Delete & re-download it.")

                val segs = ArrayList<Srt.Seg>()
                var pending = ByteArray(0)
                runOnUiThread { progress.isIndeterminate = false; progress.progress = 0; status.text = "Transcribing ${fmtDur(audioSec)} of audio…" }

                val rc = WhisperLib.transcribe(ctx, WhisperLib.preferredThreads(), pcm, lang, translate, beam, maxLen,
                    object : TranscribeListener {
                        override fun onProgress(progress: Int) {
                            runOnUiThread {
                                this@MainActivity.progress.progress = progress
                                status.text = "Transcribing… $progress%  (${fmtDur(audioSec)} audio)"
                            }
                        }

                        override fun onSegment(t0: Long, t1: Long, text: ByteArray) {
                            val all = pending + text
                            val cut = validUtf8Prefix(all)
                            pending = all.copyOfRange(cut, all.size)
                            val s = String(all, 0, cut, Charsets.UTF_8)
                            segs.add(Srt.Seg(t0, t1, s))
                            val srt = Srt.build(segs)
                            runOnUiThread { output.setText(srt) }
                        }
                    })
                WhisperLib.freeContext(ctx); ctx = 0L

                val took = (System.currentTimeMillis() - started) / 1000
                runOnUiThread {
                    setBusy(false)
                    when {
                        rc == -100 || cancelled -> status.text = "Cancelled. Partial subtitles kept below."
                        rc != 0 -> status.text = "Whisper error ($rc)"
                        else -> {
                            progress.progress = 100
                            status.text = "Done ✓  ${segs.size} lines in ${fmtDur(took.toInt())}. Tap Save .srt"
                        }
                    }
                }
            } catch (e: Throwable) {
                if (ctx != 0L) WhisperLib.freeContext(ctx)
                runOnUiThread {
                    setBusy(false)
                    status.text = if (cancelled) "Cancelled." else "Error: ${e.message ?: e.javaClass.simpleName}"
                }
            }
        }.start()
    }

    private fun validUtf8Prefix(b: ByteArray): Int {
        // returns length of b without a trailing incomplete UTF-8 sequence
        var i = b.size - 1
        var cont = 0
        while (i >= 0 && cont < 4) {
            val x = b[i].toInt() and 0xFF
            if (x and 0xC0 == 0x80) { cont++; i--; continue }
            val need = when {
                x and 0x80 == 0 -> 0
                x and 0xE0 == 0xC0 -> 1
                x and 0xF0 == 0xE0 -> 2
                x and 0xF8 == 0xF0 -> 3
                else -> return b.size
            }
            return if (cont >= need) b.size else i
        }
        return b.size
    }

    private fun fmtDur(sec: Int) = if (sec >= 60) "${sec / 60}m ${sec % 60}s" else "${sec}s"

    // ---------- Output ----------

    private fun currentSrt(): String? {
        val t = output.text.toString()
        if (t.isBlank()) { toast("Nothing to save yet"); return null }
        return t
    }

    private fun saveSrt() {
        currentSrt() ?: return
        val i = Intent(Intent.ACTION_CREATE_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE)
            type = "application/x-subrip"
            putExtra(Intent.EXTRA_TITLE, "$audioName.srt")
        }
        try { startActivityForResult(i, REQ_SAVE) } catch (e: Exception) { toast("No file manager found") }
    }

    private fun shareSrt() {
        val t = currentSrt() ?: return
        val dir = File(cacheDir, "shared").apply { mkdirs() }
        val f = File(dir, "$audioName.srt")
        f.writeText(t, Charsets.UTF_8)
        val uri = FileProvider.getUriForFile(this, "$packageName.files", f)
        val i = Intent(Intent.ACTION_SEND).apply {
            type = "application/x-subrip"
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        startActivity(Intent.createChooser(i, "Share subtitles"))
    }

    private fun copySrt() {
        val t = currentSrt() ?: return
        (getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager)
            .setPrimaryClip(ClipData.newPlainText("srt", t))
        toast("Copied")
    }

    companion object {
        private const val REQ_PICK = 1
        private const val REQ_SAVE = 2
    }
}
