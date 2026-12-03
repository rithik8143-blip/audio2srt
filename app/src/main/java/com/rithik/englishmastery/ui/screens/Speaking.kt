package com.rithik.englishmastery.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rithik.englishmastery.R
import com.rithik.englishmastery.audio.AudioPlayer
import com.rithik.englishmastery.audio.OnDeviceTranscriber
import com.rithik.englishmastery.audio.TranscriptionCapability
import com.rithik.englishmastery.audio.WavReader
import com.rithik.englishmastery.audio.WavRecorder
import com.rithik.englishmastery.audio.formatMs
import com.rithik.englishmastery.core.engine.PauseStats
import com.rithik.englishmastery.core.engine.SpeechAnalysis
import com.rithik.englishmastery.core.engine.SpeechMetrics
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.SpeakingPrompt
import com.rithik.englishmastery.core.model.TopicCategory
import com.rithik.englishmastery.data.LearningRepository
import com.rithik.englishmastery.data.RecordingEntity
import com.rithik.englishmastery.ui.TrackStudyTime
import com.rithik.englishmastery.ui.appContainer
import com.rithik.englishmastery.ui.appViewModel
import com.rithik.englishmastery.ui.components.*
import com.rithik.englishmastery.ui.theme.Palette
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

@Composable
fun SpeakingListScreen(nav: (String) -> Unit, onBack: () -> Unit) {
    val repo = appContainer().repository
    val levels by repo.skillLevels.collectAsState(initial = emptyMap())
    val myLevel = levels[com.rithik.englishmastery.core.model.Skill.SPEAKING] ?: CefrLevel.A1
    var filter by remember { mutableStateOf<TopicCategory?>(null) }
    Screen("Speaking prompts", onBack) {
        Muted("Speak for one, two, three or five minutes depending on the level. Record, listen, review the transcript (where supported), compare with the model answer and repeat.")
        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            ToggleChip("All", filter == null) { filter = null }
            TopicCategory.entries.forEach { t -> ToggleChip(t.title.substringBefore(" and").substringBefore(","), filter == t) { filter = t } }
        }
        repo.data.speaking.filter { filter == null || it.topic == filter }.sortedBy { it.level.ordinal }.forEach { p ->
            val unlocked = p.level.ordinal <= myLevel.ordinal + 1
            Panel(onClick = if (unlocked) ({ nav("speaking/${p.id}") }) else null) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(p.kind, style = MaterialTheme.typography.labelLarge, color = Palette.Green)
                        Text(p.prompt, style = MaterialTheme.typography.bodyMedium, color = if (unlocked) Palette.Text else Palette.TextFaint)
                        Muted("${p.topic.title} · ${p.targetSeconds / 60} min")
                    }
                    LevelPill(p.level)
                }
            }
        }
        Note("Prompts up to one level above your speaking level are open, so you can stretch yourself.")
    }
}

class SpeakingViewModel(private val repo: LearningRepository, private val transcriber: OnDeviceTranscriber, app: android.content.Context) : ViewModel() {
    val recorder = WavRecorder()
    val player = AudioPlayer(app)
    var capability by mutableStateOf<TranscriptionCapability?>(null); private set
    var current by mutableStateOf<RecordingEntity?>(null); private set
    var pauses by mutableStateOf<PauseStats?>(null); private set
    var metrics by mutableStateOf<SpeechMetrics?>(null); private set
    var transcribing by mutableStateOf(false); private set
    var error by mutableStateOf<String?>(null)
    var recording by mutableStateOf(false); private set
    private var file: File? = null

    init { viewModelScope.launch { capability = runCatching { transcriber.capability() }.getOrDefault(TranscriptionCapability.UNAVAILABLE) } }

    fun startRecording(promptId: String) {
        error = null
        player.release()
        val f = File(repo.recordingsDir, "rec-$promptId-${System.currentTimeMillis()}.wav")
        file = f
        try {
            recorder.start(viewModelScope, f); recording = true
            current = null; metrics = null; pauses = null
        } catch (e: Exception) { error = e.message ?: "Recording failed." }
    }

    fun stopRecording(prompt: SpeakingPrompt) {
        viewModelScope.launch {
            val ms = recorder.stop()
            recording = false
            val f = file ?: return@launch
            val p = withContext(Dispatchers.Default) { runCatching { SpeechAnalysis.detectPauses(WavReader.readPcm(f), WavRecorder.SAMPLE_RATE) }.getOrNull() }
            pauses = p
            val entity = RecordingEntity(promptId = prompt.id, fileName = f.name, durationMs = ms, transcript = null, transcriptSource = "NONE",
                rubric = null, selfScore = null, longPauses = p?.longPauses, speakingRatio = p?.speakingRatio, createdAt = System.currentTimeMillis())
            val id = repo.saveRecording(entity)
            current = entity.copy(id = id)
            metrics = SpeechAnalysis.analyze(null, ms, p, prompt.usefulLanguage)
            runCatching { player.load(f) }
        }
    }

    fun select(r: RecordingEntity, prompt: SpeakingPrompt) {
        current = r
        val f = repo.recordingFile(r)
        runCatching { player.load(f) }
        pauses = if (r.longPauses != null) PauseStats(r.durationMs, ((r.speakingRatio ?: 0.0) * r.durationMs).toLong(), r.longPauses, 0) else null
        metrics = SpeechAnalysis.analyze(r.transcript, r.durationMs, pauses, prompt.usefulLanguage)
    }

    fun transcribe(prompt: SpeakingPrompt) {
        val r = current ?: return
        transcribing = true; error = null
        viewModelScope.launch {
            try {
                val text = transcriber.transcribe(repo.recordingFile(r))
                if (text.isBlank()) error = "No speech was recognised. You can type your transcript instead."
                else saveTranscript(text, "ON_DEVICE", prompt)
            } catch (e: Exception) {
                error = e.message ?: "Transcription failed."
            } finally { transcribing = false }
        }
    }

    fun saveTranscript(text: String, source: String, prompt: SpeakingPrompt) {
        val r = current ?: return
        val updated = r.copy(transcript = text, transcriptSource = source)
        current = updated
        metrics = SpeechAnalysis.analyze(text, r.durationMs, pauses, prompt.usefulLanguage)
        viewModelScope.launch { repo.updateRecording(updated) }
    }

    fun saveRubric(scores: Map<String, Int>, prompt: SpeakingPrompt, recordEvidence: Boolean = true) {
        val r = current ?: return
        val avg = scores.values.average()
        val updated = r.copy(rubric = scores.entries.joinToString(";") { "${it.key}=${it.value}" }, selfScore = avg / 5.0)
        current = updated
        viewModelScope.launch {
            repo.updateRecording(updated)
            if (recordEvidence) repo.speakingSelfAssessed(prompt.level, avg / 5.0)
        }
    }

    fun delete(r: RecordingEntity) {
        if (current?.id == r.id) { player.release(); current = null; metrics = null }
        viewModelScope.launch { repo.deleteRecording(r) }
    }

    fun requestModel() = transcriber.requestModelDownload()

    override fun onCleared() {
        player.release()
    }
}

@Composable
fun SpeakingScreen(
    promptId: String, onBack: () -> Unit, overrideTitle: String? = null,
    onRubricSaved: ((Double) -> Unit)? = null, recordEvidence: Boolean = true,
) {
    val ctx = LocalContext.current
    val c = appContainer()
    val prompt = remember(promptId) { c.repository.data.speakingPrompt(promptId) } ?: return
    val vm = appViewModel("speak-$promptId") { SpeakingViewModel(it.repository, it.transcriber, ctx.applicationContext) }
    val recordings by c.repository.recordingsFor(promptId).collectAsState(initial = emptyList())
    val level by vm.recorder.level.collectAsState()
    val elapsed by vm.recorder.elapsedMs.collectAsState()
    val playing by vm.player.playing.collectAsState()
    val position by vm.player.position.collectAsState()
    val duration by vm.player.duration.collectAsState()
    val scope = rememberCoroutineScope()
    var rubricSaved by remember { mutableStateOf(false) }
    TrackStudyTime("SPEAKING", promptId, rubricSaved)

    var prepLeft by remember { mutableIntStateOf(0) }
    LaunchedEffect(prepLeft) { if (prepLeft > 0) { delay(1000); prepLeft-- } }

    val permission = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) vm.startRecording(prompt.id) else vm.error = "Microphone permission is needed to record. Recordings stay on your phone."
    }

    Screen(overrideTitle ?: prompt.kind, onBack) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            LevelPill(prompt.level); Pill(prompt.topic.title, Palette.TextMuted); Pill("${prompt.targetSeconds / 60} min", Palette.TextMuted)
        }
        // 1. Read the prompt
        Panel(highlight = true) { Text(prompt.prompt, style = MaterialTheme.typography.titleMedium) }

        // 2. Prepare
        Panel {
            SectionTitle("Prepare your thoughts")
            BulletList(prompt.prepNotes)
            SectionTitle("Useful language")
            Text(prompt.usefulLanguage.joinToString(" · "), style = MaterialTheme.typography.bodyMedium, color = Palette.GreenSoft)
            if (prepLeft > 0) Text("Preparation: ${prepLeft}s", style = MaterialTheme.typography.titleMedium, color = Palette.Amber)
            else SmallTextButton("Start 60-second preparation timer") { prepLeft = 60 }
        }

        // 3. Record
        Panel {
            SectionTitle("Record")
            if (vm.recording) {
                Text(formatMs(elapsed), style = MaterialTheme.typography.headlineSmall)
                Meter(level, color = Palette.Amber)
                Meter((elapsed / 1000f) / prompt.targetSeconds, threshold = 1f)
                Muted("Target: ${prompt.targetSeconds / 60} minute(s)")
                PrimaryButton("Stop recording") { vm.stopRecording(prompt) }
            } else {
                PrimaryButton(if (vm.current == null) "Start recording" else "Record again (repeat the exercise)") {
                    if (ContextCompat.checkSelfPermission(ctx, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) vm.startRecording(prompt.id)
                    else permission.launch(Manifest.permission.RECORD_AUDIO)
                }
                Note("Recording works offline. Audio is saved only on this phone and is never uploaded.")
            }
            vm.error?.let { Text(it, color = Palette.Rose, style = MaterialTheme.typography.bodyMedium) }
        }

        val cur = vm.current
        if (cur != null && !vm.recording) {
            // 4. Listen
            Panel {
                SectionTitle("Listen to your recording")
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { vm.player.toggle(scope) }) {
                        if (playing) Icon(painterResource(R.drawable.ic_pause), contentDescription = "Pause")
                        else Icon(Icons.Filled.PlayArrow, contentDescription = "Play")
                    }
                    Slider(value = if (duration > 0) position.toFloat() / duration else 0f, onValueChange = { vm.player.seekTo((it * duration).toInt()) }, modifier = Modifier.weight(1f))
                    Text(formatMs(position.toLong()), style = MaterialTheme.typography.labelSmall, color = Palette.TextMuted)
                }
                vm.pauses?.let { p ->
                    KeyValue("Length", formatMs(p.durationMs))
                    KeyValue("Speaking time", "${(p.speakingRatio * 100).toInt()}%")
                    KeyValue("Pauses over 2 seconds", "${p.longPauses}")
                    Note("Pause figures come from the audio's loudness, so background noise can affect them.")
                }
            }

            // 5-6. Transcript
            TranscriptPanel(vm, prompt, cur)

            // 7. Compare with a model answer
            var showModel by remember { mutableStateOf(false) }
            Panel(onClick = { showModel = !showModel }) {
                SectionTitle("Model answer")
                if (showModel) Text(prompt.modelAnswer, style = MaterialTheme.typography.bodyLarge, color = Palette.GreenSoft)
                else Muted("Tap to show. Compare structure, linking words and precision — not exact wording.")
            }

            // 8. Identify improvements
            vm.metrics?.let { m ->
                Panel {
                    SectionTitle("What the app can measure")
                    m.wordsPerMinute?.let { KeyValue("Pace", "$it words/min") }
                    if (m.words > 0) KeyValue("Words", "${m.words}")
                    if (m.fillers.isNotEmpty()) KeyValue("Fillers", m.fillers.entries.joinToString { "${it.key} ×${it.value}" })
                    if (m.connectorsUsed.isNotEmpty()) KeyValue("Linking words", m.connectorsUsed.joinToString())
                    if (m.usefulLanguageUsed.isNotEmpty()) KeyValue("Target phrases used", m.usefulLanguageUsed.joinToString())
                    m.grammarHits.take(4).forEach { h -> Text("• ${h.wrong} → ${h.right}: ${h.why}", style = MaterialTheme.typography.bodySmall) }
                    m.notes.forEach { Note(it) }
                    Note("The app does not score pronunciation, accent or confidence — those need a human listener or your own judgement below.")
                }
            }

            RubricPanel(saved = cur.selfScore != null) { scores ->
                vm.saveRubric(scores, prompt, recordEvidence); rubricSaved = true
                onRubricSaved?.invoke(scores.values.average() / 5.0)
            }
        }

        if (recordings.isNotEmpty()) {
            SectionTitle("Your recordings for this prompt")
            recordings.forEach { r ->
                Panel(onClick = { vm.select(r, prompt) }, padding = 12.dp, highlight = r.id == cur?.id) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(java.text.DateFormat.getDateTimeInstance().format(java.util.Date(r.createdAt)), style = MaterialTheme.typography.bodyMedium)
                            Muted(formatMs(r.durationMs) + (r.selfScore?.let { " · self-rating ${(it * 5).let { v -> "%.1f".format(v) }}/5" } ?: "") +
                                (if (r.transcript != null) " · transcript" else ""))
                        }
                        IconButton(onClick = { vm.delete(r) }) { Icon(Icons.Filled.Delete, contentDescription = "Delete recording", tint = Palette.TextMuted) }
                    }
                }
            }
        }
    }
}

@Composable
private fun TranscriptPanel(vm: SpeakingViewModel, prompt: SpeakingPrompt, cur: RecordingEntity) {
    var text by remember(cur.id) { mutableStateOf(cur.transcript ?: "") }
    LaunchedEffect(cur.transcript) { if (cur.transcript != null) text = cur.transcript }
    Panel {
        SectionTitle("Transcript")
        when (val cap = vm.capability) {
            null -> Muted("Checking on-device speech recognition…")
            TranscriptionCapability.AVAILABLE -> {
                Note(cap.message)
                PrimaryButton(if (vm.transcribing) "Transcribing on device…" else "Generate transcript (offline)", enabled = !vm.transcribing) { vm.transcribe(prompt) }
            }
            TranscriptionCapability.MODEL_NOT_INSTALLED -> {
                Note(cap.message)
                SecondaryButton("Ask Android to download the English model") { vm.requestModel() }
            }
            else -> Note(cap.message)
        }
        OutlinedTextField(value = text, onValueChange = { text = it }, modifier = Modifier.fillMaxWidth(), minLines = 3,
            label = { Text(if (cur.transcriptSource == "ON_DEVICE") "Review and correct the transcript" else "Type what you said (optional)") })
        SecondaryButton("Save transcript and analyse", enabled = text.isNotBlank()) {
            vm.saveTranscript(text, if (cur.transcriptSource == "ON_DEVICE" && text == cur.transcript) "ON_DEVICE" else "MANUAL", prompt)
        }
    }
}

@Composable
fun RubricPanel(saved: Boolean, onSave: (Map<String, Int>) -> Unit) {
    val scores = remember { mutableStateMapOf<String, Int>() }
    var done by remember { mutableStateOf(saved) }
    Panel {
        SectionTitle("Structured self-assessment")
        Muted("Listen once more, then rate each line from 1 (weak) to 5 (strong). Be honest — this is how speaking mastery is measured.")
        SpeechAnalysis.rubric.forEach { item ->
            Text(item.title, style = MaterialTheme.typography.titleSmall)
            Muted(item.question)
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                (1..5).forEach { v -> ToggleChip("$v", selected = scores[item.id] == v, enabled = !done) { scores[item.id] = v } }
            }
        }
        if (done) Note("Self-assessment saved. Record again to practise the same prompt and compare.")
        else PrimaryButton("Save self-assessment", enabled = scores.size == SpeechAnalysis.rubric.size) { onSave(scores.toMap()); done = true }
    }
}
