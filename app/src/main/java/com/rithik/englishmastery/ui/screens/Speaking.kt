package com.rithik.englishmastery.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rithik.englishmastery.audio.formatMs
import com.rithik.englishmastery.core.engine.SpeechAnalysis
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.TopicCategory
import com.rithik.englishmastery.ui.TrackStudyTime
import com.rithik.englishmastery.ui.appContainer
import com.rithik.englishmastery.ui.components.*
import com.rithik.englishmastery.ui.theme.Palette
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SpeakingListScreen(nav: (String) -> Unit, onBack: () -> Unit) {
    val repo = appContainer().repository
    val levels by repo.skillLevels.collectAsState(initial = emptyMap())
    val myLevel = levels[com.rithik.englishmastery.core.model.Skill.SPEAKING] ?: CefrLevel.A1
    var filter by remember { mutableStateOf<TopicCategory?>(null) }
    Screen("Speaking prompts", onBack) {
        Muted("Speak aloud for one, two, three or five minutes depending on the level. Prepare, speak, compare with the model answer, rate yourself and repeat.")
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

/**
 * A speaking task: read the prompt, prepare, speak aloud against a timer, compare with the
 * model answer and rate yourself. Nothing is recorded; the self-assessment is the speaking evidence.
 */
@Composable
fun SpeakingScreen(
    promptId: String, onBack: () -> Unit, overrideTitle: String? = null,
    onRubricSaved: ((Double) -> Unit)? = null, recordEvidence: Boolean = true,
) {
    val repo = appContainer().repository
    val prompt = remember(promptId) { repo.data.speakingPrompt(promptId) } ?: return
    val scope = rememberCoroutineScope()
    var rubricSaved by remember { mutableStateOf(false) }
    TrackStudyTime("SPEAKING", promptId, rubricSaved)

    var prepLeft by remember { mutableIntStateOf(0) }
    LaunchedEffect(prepLeft) { if (prepLeft > 0) { delay(1000); prepLeft-- } }
    var speaking by remember { mutableStateOf(false) }
    var spokenMs by remember { mutableLongStateOf(0L) }
    LaunchedEffect(speaking) {
        while (speaking) { delay(1000); spokenMs += 1000 }
    }
    var attempts by remember { mutableIntStateOf(0) }
    var showModel by remember { mutableStateOf(false) }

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

        // 3. Speak aloud
        Panel {
            SectionTitle("Speak aloud")
            Text(formatMs(spokenMs), style = MaterialTheme.typography.headlineSmall)
            Meter((spokenMs / 1000f) / prompt.targetSeconds, threshold = 1f)
            Muted("Target: ${prompt.targetSeconds / 60} minute(s). Speak your answer out loud without stopping to restart.")
            if (speaking) PrimaryButton("Stop timer") { speaking = false; attempts++ }
            else PrimaryButton(if (attempts == 0) "Start speaking timer" else "Speak again (repeat the exercise)") { spokenMs = 0; speaking = true }
        }

        // 4. Compare with a model answer
        Panel(onClick = { showModel = !showModel }) {
            SectionTitle("Model answer")
            if (showModel) Text(prompt.modelAnswer, style = MaterialTheme.typography.bodyLarge, color = Palette.GreenSoft)
            else Muted("Tap to show. Compare structure, linking words and precision — not exact wording.")
        }

        // 5. Rate yourself
        RubricPanel(saved = false) { scores ->
            val score = SpeechAnalysis.score(scores)
            rubricSaved = true
            if (recordEvidence) scope.launch { repo.speakingSelfAssessed(prompt.level, score) }
            onRubricSaved?.invoke(score)
        }
    }
}

@Composable
fun RubricPanel(saved: Boolean, onSave: (Map<String, Int>) -> Unit) {
    val scores = remember { mutableStateMapOf<String, Int>() }
    var done by remember { mutableStateOf(saved) }
    Panel {
        SectionTitle("Structured self-assessment")
        Muted("Think back over what you just said, then rate each line from 1 (weak) to 5 (strong). Be honest — this is how speaking mastery is measured.")
        SpeechAnalysis.rubric.forEach { item ->
            Text(item.title, style = MaterialTheme.typography.titleSmall)
            Muted(item.question)
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                (1..5).forEach { v -> ToggleChip("$v", selected = scores[item.id] == v, enabled = !done) { scores[item.id] = v } }
            }
        }
        if (done) Note("Self-assessment saved. Speak again to practise the same prompt.")
        else PrimaryButton("Save self-assessment", enabled = scores.size == SpeechAnalysis.rubric.size) { onSave(scores.toMap()); done = true }
    }
}
