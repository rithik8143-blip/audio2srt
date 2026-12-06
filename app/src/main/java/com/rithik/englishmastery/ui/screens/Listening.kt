package com.rithik.englishmastery.ui.screens

import android.content.Intent
import android.media.MediaMetadataRetriever
import android.net.Uri
import android.provider.OpenableColumns
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.rithik.englishmastery.R
import com.rithik.englishmastery.audio.AudioPlayer
import com.rithik.englishmastery.audio.formatMs
import com.rithik.englishmastery.core.engine.CorrectionEngine
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.Exercise
import com.rithik.englishmastery.core.model.ExerciseType
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Requirement
import com.rithik.englishmastery.core.model.Skill
import com.rithik.englishmastery.data.AudioImportEntity
import com.rithik.englishmastery.data.ListeningQuestionEntity
import com.rithik.englishmastery.ui.TrackStudyTime
import com.rithik.englishmastery.ui.appContainer
import com.rithik.englishmastery.ui.onMain
import com.rithik.englishmastery.ui.components.*
import com.rithik.englishmastery.ui.theme.Palette
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun ListeningScreen(nav: (String) -> Unit, onBack: () -> Unit) {
    val ctx = LocalContext.current
    val repo = appContainer().repository
    val audios by repo.audios.collectAsState(initial = emptyList())
    val scope = rememberCoroutineScope()
    var error by remember { mutableStateOf<String?>(null) }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        if (uri == null) return@rememberLauncherForActivityResult
        scope.launch {
            try {
                runCatching { ctx.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION) }
                val (name, duration) = withContext(Dispatchers.IO) {
                    val n = ctx.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { c ->
                        if (c.moveToFirst()) c.getString(0) else null
                    } ?: "Audio"
                    val d = runCatching {
                        val r = MediaMetadataRetriever()
                        r.setDataSource(ctx, uri)
                        val v = r.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION)?.toLongOrNull() ?: 0L
                        r.release(); v
                    }.getOrDefault(0L)
                    n to d
                }
                val id = repo.addAudio(AudioImportEntity(uri = uri.toString(), displayName = name, durationMs = duration, notes = "", transcript = "", summary = "", createdAt = System.currentTimeMillis()))
                onMain { nav("listening/$id") }
            } catch (e: Exception) { error = "Could not import this file: ${e.message}" }
        }
    }
    val progress by repo.lessonProgress.collectAsState(initial = emptyMap())
    Screen("Listening Comprehension", onBack) {
        val tint = moduleColor(com.rithik.englishmastery.core.model.Module.LISTENING)
        HeroHeader(eyebrow = "Module F", title = "Listening", subtitle = "Your phone's own voice reads each exercise aloud (offline text-to-speech). You type what you hear or answer a question. Nothing is recorded.", accent = tint,
            trailing = { IconBadge(tint, size = 56.dp) { Icon(painterResource(R.drawable.ic_headphones), contentDescription = null, tint = tint, modifier = Modifier.size(26.dp)) } })
        SectionTitle("Built-in listening practice")
        val levels by repo.skillLevels.collectAsState(initial = emptyMap())
        val myLevel = levels[Skill.LISTENING] ?: CefrLevel.A1
        CefrLevel.entries.forEach { lvl ->
            val all = repo.data.lessons(com.rithik.englishmastery.core.model.Module.LISTENING, lvl)
            if (all.isEmpty()) return@forEach
            val unlocked = lvl.ordinal <= myLevel.ordinal
            val groups = all.partition { !it.id.startsWith("pr-") }
            listOf("${lvl.code} listening" to groups.first, "${lvl.code} pronunciation (listening only)" to groups.second).forEach { (title, list) ->
                if (list.isEmpty()) return@forEach
                val done = list.count { progress[it.id]?.completedAt != null }
                SectionTitle("$title · $done/${list.size}")
                Panel(spacing = 0.dp, padding = 16.dp) {
                    list.forEachIndexed { i, l ->
                        val p = progress[l.id]
                        ListRow(
                            l.title, l.summary, divider = i > 0,
                            titleColor = if (unlocked) Palette.Text else Palette.TextFaint,
                            onClick = if (unlocked) ({ nav("lesson/${l.id}") }) else null,
                            leading = { StatusCircle(if (!unlocked) StepState.LOCKED else if (p?.completedAt != null) StepState.DONE else StepState.OPEN, "${i + 1}", size = 30.dp, accent = tint) },
                            trailing = {
                                when {
                                    !unlocked -> Icon(Icons.Filled.Lock, contentDescription = "Locked", tint = Palette.TextFaint, modifier = Modifier.size(18.dp))
                                    p?.completedAt != null -> Text("${(p.bestScore * 100).toInt()}%", style = MaterialTheme.typography.labelMedium, color = Palette.Green)
                                }
                            },
                        )
                    }
                }
            }
            if (!unlocked && lvl == myLevel.next()) Note("Unlocks when you pass the ${myLevel.code} stage examination (Progress → Stage examination).")
        }
        SectionTitle("Your own audio")
        Panel(highlight = true) {
            Text("Practise with your own audio", style = MaterialTheme.typography.titleMedium)
            Muted("Import audio files from your phone — a podcast episode, a lecture, a recorded conversation — and build your own comprehension practice: notes, questions, transcript and summary.")
            PrimaryButton("Import an audio file") { picker.launch(arrayOf("audio/*")) }
            error?.let { Text(it, color = Palette.Rose) }
        }
        if (audios.isEmpty()) Muted("No audio imported yet.")
        audios.forEach { a ->
            Panel(onClick = { nav("listening/${a.id}") }) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(a.displayName, style = MaterialTheme.typography.titleSmall)
                        Muted(formatMs(a.durationMs) + if (a.summary.isNotBlank()) " · summary written" else "")
                    }
                    IconButton(onClick = { scope.launch { repo.deleteAudio(a.id) } }) { Icon(Icons.Filled.Delete, contentDescription = "Remove", tint = Palette.TextMuted) }
                }
            }
        }
        Note("Imported files stay where they are on your phone; the app only keeps a link and your notes.")
    }
}

@Composable
fun ListeningSessionScreen(id: Long, onBack: () -> Unit) {
    val ctx = LocalContext.current
    val repo = appContainer().repository
    val audio by repo.audio(id).collectAsState(initial = null)
    val questions by repo.questions(id).collectAsState(initial = emptyList())
    val scope = rememberCoroutineScope()
    val player = remember { AudioPlayer(ctx.applicationContext) }
    DisposableEffect(Unit) { onDispose { player.release() } }
    val playing by player.playing.collectAsState()
    val position by player.position.collectAsState()
    val duration by player.duration.collectAsState()
    var loadError by remember { mutableStateOf<String?>(null) }
    TrackStudyTime("LISTENING", "audio-$id", completed = false)

    val a = audio
    LaunchedEffect(a?.uri) {
        if (a != null) runCatching { player.load(Uri.parse(a.uri)) }.onFailure { loadError = "This file can no longer be opened. It may have been moved or deleted." }
    }

    Screen(a?.displayName ?: "Listening", onBack) {
        if (a == null) { Muted("Loading…"); return@Screen }
        Panel {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                IconButton(onClick = { player.skip(-10_000) }) { Icon(painterResource(R.drawable.ic_replay10), contentDescription = "Back 10 seconds") }
                IconButton(onClick = { player.toggle(scope) }) {
                    if (playing) Icon(painterResource(R.drawable.ic_pause), contentDescription = "Pause") else Icon(Icons.Filled.PlayArrow, contentDescription = "Play")
                }
                IconButton(onClick = { player.skip(10_000) }) { Icon(painterResource(R.drawable.ic_forward10), contentDescription = "Forward 10 seconds") }
                SmallTextButton("Replay") { player.seekTo(0); if (!playing) player.toggle(scope) }
            }
            Slider(value = if (duration > 0) position.toFloat() / duration else 0f, onValueChange = { player.seekTo((it * duration).toInt()) })
            Row { Text(formatMs(position.toLong()), Modifier.weight(1f), color = Palette.TextMuted); Text(formatMs(duration.toLong()), color = Palette.TextMuted) }
            loadError?.let { Text(it, color = Palette.Rose) }
        }

        TextArea("Listening notes", a.notes, "Key points, names, numbers, new words…") { scope.launch { repo.updateAudio(a.copy(notes = it)) } }
        TextArea("Transcript (type what you hear)", a.transcript, "Pause and type a section at a time.") { scope.launch { repo.updateAudio(a.copy(transcript = it)) } }

        SummaryArea(a) { scope.launch { repo.updateAudio(a.copy(summary = it)) } }

        SectionTitle("Your comprehension questions")
        Muted("Write questions about the audio and their answers. Later, answer them from memory and mark yourself — that builds listening evidence.")
        var q by remember { mutableStateOf("") }
        var ans by remember { mutableStateOf("") }
        Panel {
            OutlinedTextField(q, { q = it }, label = { Text("Question") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(ans, { ans = it }, label = { Text("Answer (from the audio)") }, modifier = Modifier.fillMaxWidth())
            SecondaryButton("Add question", enabled = q.isNotBlank() && ans.isNotBlank()) {
                scope.launch { repo.addQuestion(ListeningQuestionEntity(audioId = id, question = q, answer = ans, myAnswer = "", correct = null, createdAt = System.currentTimeMillis())) }
                q = ""; ans = ""
            }
        }
        questions.forEach { item -> QuestionCard(item, onUpdate = { scope.launch { repo.updateQuestion(it) } }, onDelete = { scope.launch { repo.deleteQuestion(item.id) } }) }
    }
}

@Composable
private fun TextArea(label: String, initial: String, placeholder: String, onSave: (String) -> Unit) {
    var text by remember(initial) { mutableStateOf(initial) }
    Panel {
        SectionTitle(label)
        OutlinedTextField(text, { text = it }, modifier = Modifier.fillMaxWidth(), minLines = 3, placeholder = { Text(placeholder) })
        if (text != initial) SecondaryButton("Save") { onSave(text) }
    }
}

@Composable
private fun SummaryArea(a: AudioImportEntity, onSave: (String) -> Unit) {
    var text by remember(a.id) { mutableStateOf(a.summary) }
    var feedback by remember { mutableStateOf<com.rithik.englishmastery.core.engine.Correction?>(null) }
    val ex = remember(a.id) {
        Exercise("listen-summary-${a.id}", ExerciseType.PARAGRAPH, Skill.LISTENING, CefrLevel.B1, "Summarise", "Summarise the audio in 3–5 sentences.",
            reference = "A good summary states the main idea, two or three key points and the conclusion, in your own words.",
            requirements = listOf(Requirement.MinSentences(3), Requirement.MinWords(35)), category = MistakeCategory.THOUGHT_ORGANIZATION)
    }
    Panel {
        SectionTitle("Summary")
        OutlinedTextField(text, { text = it }, modifier = Modifier.fillMaxWidth(), minLines = 4, placeholder = { Text("Main idea, key points, conclusion — in your own words.") })
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            SecondaryButton("Save", Modifier.weight(1f), enabled = text != a.summary) { onSave(text) }
            PrimaryButton("Check writing", Modifier.weight(1f), enabled = text.isNotBlank()) { feedback = CorrectionEngine.check(ex, text); onSave(text) }
        }
        feedback?.let { f ->
            Text(f.verdict.title, color = verdictColor(f.verdict), style = MaterialTheme.typography.titleSmall)
            Muted(f.message)
            f.errors.forEach { e -> Text("• ${e.wrong} → ${e.right}: ${e.why}", style = MaterialTheme.typography.bodySmall) }
            f.requirementChecks.forEach { r -> Text((if (r.met) "✓ " else "✗ ") + r.requirement.label, style = MaterialTheme.typography.bodySmall) }
            Note("The checker reviews your English, not whether the summary matches the audio — only you can judge that.")
        }
    }
}

@Composable
private fun QuestionCard(q: ListeningQuestionEntity, onUpdate: (ListeningQuestionEntity) -> Unit, onDelete: () -> Unit) {
    var mine by remember(q.id) { mutableStateOf(q.myAnswer) }
    var reveal by remember(q.id) { mutableStateOf(q.correct != null) }
    Panel {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(q.question, style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
            IconButton(onClick = onDelete) { Icon(Icons.Filled.Delete, contentDescription = "Delete", tint = Palette.TextMuted) }
        }
        OutlinedTextField(mine, { mine = it }, label = { Text("Your answer from memory") }, modifier = Modifier.fillMaxWidth())
        if (!reveal) SecondaryButton("Show the answer", enabled = mine.isNotBlank()) { reveal = true }
        else {
            Text("Answer: ${q.answer}", color = Palette.GreenSoft)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ToggleChip("I got it", q.correct == true) { onUpdate(q.copy(myAnswer = mine, correct = true)) }
                ToggleChip("I missed it", q.correct == false) { onUpdate(q.copy(myAnswer = mine, correct = false)) }
            }
        }
    }
}
