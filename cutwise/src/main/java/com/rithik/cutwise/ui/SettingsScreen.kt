package com.rithik.cutwise.ui

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.rithik.cutwise.data.AppSettings
import com.rithik.cutwise.data.ProcessingProfile
import com.rithik.cutwise.engine.PauseMode
import com.rithik.cutwise.media.ModelFile
import com.rithik.cutwise.media.ModelManager
import com.rithik.cutwise.nativebridge.WhisperNative
import com.rithik.cutwise.repo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

@Composable
fun SettingsScreen() {
    val ctx = LocalContext.current
    val repo = ctx.repo
    val scope = rememberCoroutineScope()
    val st by repo.settings.flow.collectAsStateWithLifecycle()
    var models by remember { mutableStateOf<List<ModelFile>>(emptyList()) }
    var refresh by remember { mutableIntStateOf(0) }
    var importing by remember { mutableStateOf<String?>(null) }
    var message by remember { mutableStateOf<String?>(null) }
    var langDialog by remember { mutableStateOf(false) }
    var check by remember { mutableStateOf<List<Pair<String, Boolean>>?>(null) }
    var checking by remember { mutableStateOf(false) }

    androidx.compose.runtime.LaunchedEffect(refresh) { models = withContext(Dispatchers.IO) { ModelManager.asrModels(ctx) } }

    val importer = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) scope.launch {
            importing = "Importing…"
            message = try {
                val m = withContext(Dispatchers.IO) { ModelManager.import(ctx, uri) { f -> importing = "Importing… ${(f * 100).toInt()}%" } }
                if (!m.name.contains("silero")) repo.settings.update { it.copy(asrModel = m.name) }
                "Imported ${m.name}"
            } catch (e: Exception) { e.message ?: "Import failed" }
            importing = null; refresh++
        }
    }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
        Spacer(Modifier.height(20.dp))
        Text("Settings", style = MaterialTheme.typography.headlineMedium)

        SectionTitle("Speech recognition")
        Row(Modifier.fillMaxWidth().clickable { langDialog = true }.padding(vertical = 10.dp)) {
            Column(Modifier.weight(1f)) {
                Text("Language", style = MaterialTheme.typography.bodyLarge)
                Text(AppSettings.LANGUAGES.firstOrNull { it.first == st.language }?.second ?: st.language, color = CW.muted)
            }
        }
        ToggleRow("Transcribe filler words", "Helps Whisper write out “um” and “uh” (English) so they can be removed.", st.transcribeFillers) { v -> repo.settings.update { it.copy(transcribeFillers = v) } }

        SectionTitle("Speech model")
        models.forEach { m ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    OptionRow(m.name + if (m.bundled) " (built in)" else "", "${if (m.bundled) "≈57" else m.sizeMb} MB", (st.asrModel ?: models.firstOrNull()?.name) == m.name, true) {
                        repo.settings.update { it.copy(asrModel = m.name) }
                    }
                }
                if (!m.bundled) IconButton(onClick = { ModelManager.delete(ctx, m); if (st.asrModel == m.name) repo.settings.update { it.copy(asrModel = null) }; refresh++ }) {
                    Icon(Icons.Default.Delete, "Delete model", tint = CW.muted)
                }
            }
        }
        if (models.isEmpty()) Text("No speech model found. Import one below.", color = CW.cut)
        Spacer(Modifier.height(6.dp))
        OutlinedButton(onClick = { importer.launch(arrayOf("*/*")) }, enabled = importing == null, modifier = Modifier.fillMaxWidth()) {
            if (importing != null) { CircularProgressIndicator(Modifier.height(16.dp), strokeWidth = 2.dp); Spacer(Modifier.padding(4.dp)); Text(importing!!) } else Text("Import model file (ggml-*.bin)")
        }
        Text("For better accuracy, copy a larger whisper.cpp model (e.g. ggml-small-q5_1.bin or ggml-large-v3-turbo-q5_0.bin) to this phone and import it. Models are never downloaded by the app.",
            color = CW.muted, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(top = 6.dp))
        message?.let { Text(it, color = CW.accent, modifier = Modifier.padding(top = 6.dp)) }

        SectionTitle("Processing profile")
        ProcessingProfile.values().forEach { p -> OptionRow(p.label, p.description, st.profile == p, true) { repo.settings.update { it.copy(profile = p) } } }

        SectionTitle("Editing")
        Text("Pause trimming", style = MaterialTheme.typography.bodyLarge)
        listOf(
            PauseMode.OFF to ("Off" to "Keep every pause as recorded."),
            PauseMode.NATURAL to ("Natural" to "Shorten only long pauses; keeps ~0.65 s between sentences, less inside sentences."),
            PauseMode.TIGHT to ("Tight" to "Faster pacing; keeps ~0.4 s between sentences."),
        ).forEach { (mode, t) -> OptionRow(t.first, t.second, st.pauseMode == mode, true) { repo.settings.update { it.copy(pauseMode = mode) } } }
        ToggleRow("Remove filler words", "Removes “um/uh/er” only when there is room to cut cleanly.", st.removeFillers) { v -> repo.settings.update { it.copy(removeFillers = v) } }
        ToggleRow("Normalise loudness on export", "Static gain to a consistent level with a gentle peak limiter.", st.normalizeLoudness) { v -> repo.settings.update { it.copy(normalizeLoudness = v) } }
        Text("Editing settings apply to the next analysis. Use “Re-run analysis” in Review to apply them to an existing project.", color = CW.muted, style = MaterialTheme.typography.bodySmall)

        SectionTitle("Privacy & offline check")
        Text("CUTWISE has no internet permission. Videos, audio, transcripts and projects stay on this phone. No accounts, no analytics, no ads.", style = MaterialTheme.typography.bodyMedium)
        Spacer(Modifier.height(8.dp))
        OutlinedButton(onClick = {
            checking = true
            scope.launch { check = withContext(Dispatchers.IO) { offlineSelfCheck(ctx, st.asrModel) }; checking = false }
        }, enabled = !checking, modifier = Modifier.fillMaxWidth()) { Text(if (checking) "Checking…" else "Run offline self-check") }
        check?.forEach { (label, ok) -> Text((if (ok) "✓ " else "✗ ") + label, color = if (ok) CW.keep else CW.cut, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(top = 4.dp)) }

        SectionTitle("About")
        Text("CUTWISE AI · on-device speech recognition by whisper.cpp, voice activity detection by Silero VAD, rendering by AndroidX Media3.", color = CW.muted, style = MaterialTheme.typography.bodySmall)
        Text("Native: " + if (WhisperNative.loaded) "loaded" else "not loaded (${WhisperNative.loadError})", color = CW.muted, style = MaterialTheme.typography.bodySmall)
        Spacer(Modifier.height(32.dp))
    }

    if (langDialog) AlertDialog(
        onDismissRequest = { langDialog = false },
        title = { Text("Spoken language") },
        text = {
            LazyColumn(Modifier.heightIn(max = 400.dp)) {
                items(AppSettings.LANGUAGES) { (code, name) ->
                    OptionRow(name, null, st.language == code, true) { repo.settings.update { it.copy(language = code) }; langDialog = false }
                }
            }
        },
        confirmButton = { TextButton(onClick = { langDialog = false }) { Text("Close") } },
    )
}

@Composable
private fun ToggleRow(title: String, sub: String, value: Boolean, onChange: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth().padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyLarge)
            Text(sub, color = CW.muted, style = MaterialTheme.typography.bodySmall)
        }
        Switch(value, onChange)
    }
}

/**
 * Verifies the offline guarantees on the device itself: no INTERNET permission is declared,
 * the native engine loads, and the speech + VAD models load from local storage.
 */
fun offlineSelfCheck(ctx: Context, asrModel: String?): List<Pair<String, Boolean>> {
    val out = ArrayList<Pair<String, Boolean>>()
    val perms = try {
        ctx.packageManager.getPackageInfo(ctx.packageName, PackageManager.GET_PERMISSIONS).requestedPermissions?.toList() ?: emptyList()
    } catch (e: Exception) { emptyList() }
    out.add("App does not request INTERNET permission" to (Manifest.permission.INTERNET !in perms))
    val cm = ctx.getSystemService(ConnectivityManager::class.java)
    val online = cm?.getNetworkCapabilities(cm.activeNetwork)?.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) == true
    out.add((if (online) "Phone is online (not needed — the app cannot use it)" else "Phone is offline — everything still works") to true)
    out.add("Native speech engine loaded" to WhisperNative.loaded)
    if (WhisperNative.loaded) {
        val asr: File? = try { ModelManager.asrFile(ctx, asrModel) } catch (e: Exception) { null }
        val asrOk = asr != null && WhisperNative.initContext(asr.path).let { p -> if (p != 0L) { WhisperNative.freeContext(p); true } else false }
        out.add("Speech model loads from local storage${asr?.let { " (${it.name})" } ?: ""}" to asrOk)
        val vad: File? = try { ModelManager.vadFile(ctx) } catch (e: Exception) { null }
        val vadOk = vad != null && WhisperNative.vadInit(vad.path, 1).let { p -> if (p != 0L) { WhisperNative.vadFree(p); true } else false }
        out.add("Silero VAD model loads from local storage" to vadOk)
    }
    return out
}
