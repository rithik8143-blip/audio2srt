package com.rithik.englishmastery.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rithik.englishmastery.core.engine.EvidenceSource
import com.rithik.englishmastery.core.engine.RevisionScheduler
import com.rithik.englishmastery.core.engine.RevisionType
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Skill
import com.rithik.englishmastery.core.model.VocabDomain
import com.rithik.englishmastery.ui.TrackStudyTime
import com.rithik.englishmastery.ui.appContainer
import com.rithik.englishmastery.ui.onMain
import com.rithik.englishmastery.ui.components.*
import com.rithik.englishmastery.ui.theme.Palette
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.text.DateFormat
import java.util.Date

// ================================================================ Vocabulary

@Composable
fun VocabularyScreen(nav: (String) -> Unit, onBack: () -> Unit) {
    val repo = appContainer().repository
    val revisions by repo.revisionStates.collectAsState(initial = emptyList())
    val studied = revisions.filter { it.type == RevisionType.VOCAB }.associateBy { it.refId }
    var domain by remember { mutableStateOf<VocabDomain?>(null) }
    var level by remember { mutableStateOf(CefrLevel.A1) }
    var topic by remember { mutableStateOf(CORE_WORDS) }
    Screen("Word bank", onBack) {
        val studiedCount = studied.size
        val longTerm = studied.values.count { it.mastered }
        HeroHeader(eyebrow = "Vocabulary", title = "Word bank", subtitle = "Words are taught in context with collocations and usage. Studied words return on a spaced repetition schedule.", accent = Palette.Amber) {
            MetricStrip(listOf("${repo.data.vocabulary.size}" to "words", "$studiedCount" to "studied", "$longTerm" to "long-term"))
        }
        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            CefrLevel.entries.forEach { l ->
                val n = repo.data.vocabulary.count { it.level == l }
                if (n > 0) ToggleChip("${l.code} ($n)", level == l) { level = l; topic = CORE_WORDS }
            }
        }
        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            ToggleChip("All", domain == null) { domain = null }
            VocabDomain.entries.forEach { d -> ToggleChip(d.title, domain == d) { domain = d } }
        }
        val levelWords = repo.data.vocabulary.filter { it.level == level && (domain == null || it.domain == domain) }
        val topics = levelWords.map { it.topic.ifBlank { CORE_WORDS } }.distinct()
        if (topics.size > 1) {
            SectionTitle("Topics")
            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                topics.forEach { t -> ToggleChip(t, topic == t) { topic = t } }
            }
        }
        val shownTopic = if (topic in topics) topic else topics.firstOrNull() ?: CORE_WORDS
        val words = levelWords.filter { it.topic.ifBlank { CORE_WORDS } == shownTopic }
        SectionTitle("${level.display} · $shownTopic (${words.size})")
        Panel(spacing = 0.dp, padding = 16.dp) {
            words.forEachIndexed { i, w ->
                val st = studied[w.word]
                ListRow(w.word, w.meaning, divider = i > 0, onClick = { nav("word/${w.word}") }, trailing = {
                    when {
                        st == null -> Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = null, tint = Palette.TextFaint)
                        st.mastered -> Pill("Long-term")
                        else -> Pill("Studying", Palette.Amber)
                    }
                })
            }
        }
    }
}

private const val CORE_WORDS = "Core words"

@Composable
fun WordScreen(word: String, onBack: () -> Unit) {
    val repo = appContainer().repository
    val w = remember(word) { repo.data.word(word) } ?: return
    val lesson = remember(word) { repo.data.lessons.firstOrNull { it.module.name == "VOCABULARY" && it.sections.any { s -> s.heading.substringBefore(" (") == w.word } } }
    Screen(w.word, onBack) {
        HeroHeader(eyebrow = w.partOfSpeech, title = w.word, subtitle = w.meaning, accent = Palette.Amber) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) { LevelPill(w.level); Pill(w.partOfSpeech, Palette.TextMuted); Pill(w.domain.title, Palette.TextMuted) }
        }
        Panel(spacing = 8.dp) {
            SectionTitle("Meaning"); Text(w.meaning, style = MaterialTheme.typography.bodyLarge)
            SectionTitle("Example")
            Row(Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
                Box(Modifier.width(3.dp).fillMaxHeight().clip(RoundedCornerShape(2.dp)).background(Palette.Amber))
                Spacer(Modifier.width(12.dp))
                Text(w.example, style = MaterialTheme.typography.bodyLarge.copy(fontStyle = FontStyle.Italic), color = Palette.GreenSoft)
            }
            SectionTitle("Common usage"); Text(w.usage)
        }
        Panel {
            if (w.synonyms.isNotEmpty()) { SectionTitle("Synonyms"); Text(w.synonyms.joinToString(", ")) }
            if (w.antonyms.isNotEmpty()) { SectionTitle("Antonyms"); Text(w.antonyms.joinToString(", ")) }
            SectionTitle("Collocations"); BulletList(w.collocations)
            if (w.related.isNotEmpty()) { SectionTitle("Related words"); Text(w.related.joinToString(", ")) }
            SectionTitle("Practical application"); Text(w.application)
        }
        if (lesson != null) Muted("Practised in: ${lesson.title}")
    }
}

// ================================================================ Mistake Library

@Composable
fun MistakesScreen(nav: (String) -> Unit) {
    val repo = appContainer().repository
    val mistakes by repo.mistakes.collectAsState(initial = emptyList())
    val scope = rememberCoroutineScope()
    var confirmAll by remember { mutableStateOf(false) }
    var filter by remember { mutableStateOf<String?>(null) }
    Screen("Mistake Library", actions = {
        if (mistakes.isNotEmpty()) SmallTextButton("Clear all") { confirmAll = true }
    }) {
        if (mistakes.isEmpty()) {
            EmptyState(Icons.Rounded.CheckCircle, "A clean slate", "No mistakes yet. Every mistake you make in exercises is saved here with its correction, rule and explanation, and scheduled for revision.")
            return@Screen
        }
        val byCat = mistakes.groupBy { it.category }
        val recurring = mistakes.filter { it.count >= 2 && it.status != "RESOLVED" }
        HeroHeader(eyebrow = "Learn from every error", title = "${mistakes.count { it.status != "RESOLVED" }} open mistakes", accent = Palette.Rose) {
            MetricStrip(listOf(
                "${mistakes.size}" to "saved",
                "${recurring.size}" to "recurring",
                "${mistakes.count { it.status == "RESOLVED" }}" to "resolved",
            ))
        }
        if (recurring.isNotEmpty()) {
            Panel(spacing = 10.dp) {
                SectionTitle("Recurring mistakes")
                recurring.take(4).forEach { m ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.weight(1f)) { DiffLine(m.wrongPart, m.rightPart) }
                        Pill("×${m.count}", Palette.Rose)
                    }
                }
                PrimaryButton("Practise recurring mistakes") { nav("practice/mistakes/ALL") }
            }
        }
        SectionTitle("By category")
        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            ToggleChip("All (${mistakes.size})", filter == null) { filter = null }
            byCat.entries.sortedByDescending { it.value.size }.forEach { (cat, list) ->
                ToggleChip("${categoryTitle(cat)} (${list.size})", filter == cat) { filter = cat }
            }
        }
        if (filter != null) SecondaryButton("Practise ${categoryTitle(filter!!)}") { nav("practice/mistakes/$filter") }
        mistakes.filter { filter == null || it.category == filter }.forEach { m ->
            Panel(onClick = { nav("mistake/${m.id}") }, padding = 14.dp) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(categoryTitle(m.category), style = MaterialTheme.typography.labelMedium, color = if (m.status == "RESOLVED") Palette.Green else Palette.Rose)
                        DiffLine(m.wrongPart, m.rightPart)
                        Text("${m.exerciseCategory} · ×${m.count} · ${DateFormat.getDateInstance().format(Date(m.lastSeen))}" + if (m.status == "RESOLVED") " · resolved" else "",
                            style = MaterialTheme.typography.bodySmall, color = Palette.TextMuted)
                    }
                    IconButton(onClick = { scope.launch { repo.deleteMistake(m.id) } }) { Icon(Icons.Filled.Delete, contentDescription = "Delete", tint = Palette.TextMuted) }
                }
            }
        }
    }
    if (confirmAll) AlertDialog(
        onDismissRequest = { confirmAll = false },
        title = { Text("Delete all mistakes?") },
        text = { Text("This removes every stored mistake and its revision schedule. Your lesson progress and assessments are kept.") },
        confirmButton = { TextButton(onClick = { scope.launch { repo.deleteAllMistakes() }; confirmAll = false }) { Text("Delete all") } },
        dismissButton = { TextButton(onClick = { confirmAll = false }) { Text("Cancel") } },
    )
}

fun categoryTitle(name: String) = runCatching { MistakeCategory.valueOf(name).title }.getOrDefault(name)

@Composable
fun MistakeDetailScreen(id: Long, nav: (String) -> Unit, onBack: () -> Unit) {
    val repo = appContainer().repository
    val m by repo.mistake(id).collectAsState(initial = null)
    val scope = rememberCoroutineScope()
    val mm = m
    Screen("Mistake", onBack) {
        if (mm == null) { Muted("This mistake was deleted."); return@Screen }
        val rule = repo.data.rule(mm.ruleId)
        HeroHeader(eyebrow = categoryTitle(mm.category), title = "The mistake", accent = Palette.Rose) {
            DiffLine(mm.wrongPart, mm.rightPart)
        }
        Panel(spacing = 8.dp) {
            SectionTitle("Original answer"); Text(mm.original, style = MaterialTheme.typography.bodyLarge)
            SectionTitle("Corrected answer"); Text(mm.corrected, style = MaterialTheme.typography.bodyLarge, color = Palette.GreenSoft)
            SectionTitle("Why it is incorrect"); Text(mm.explanation)
        }
        if (rule != null) Panel {
            SectionTitle("Rule: ${rule.title}"); Text(rule.rule)
            SectionTitle("Correct examples"); BulletList(rule.correct)
            SectionTitle("Learning tip"); Text(rule.tip, color = Palette.Amber)
        }
        Panel {
            KeyValue("Exercise type", mm.exerciseCategory)
            KeyValue("Times made", "${mm.count}")
            KeyValue("First seen", DateFormat.getDateInstance().format(Date(mm.firstSeen)))
            KeyValue("Last seen", DateFormat.getDateInstance().format(Date(mm.lastSeen)))
            KeyValue("Revision status", when (mm.status) { "RESOLVED" -> "Resolved"; "REVISING" -> "Revising"; else -> "New" })
        }
        if (rule != null) PrimaryButton("Additional practice: ${rule.title}") { nav("practice/rule/${rule.id}") }
        SecondaryButton("Delete this mistake") { scope.launch { repo.deleteMistake(mm.id); onMain { onBack() } } }
    }
}

@Composable
fun MistakePractice(category: String, nav: (String) -> Unit, onBack: () -> Unit) {
    val repo = appContainer().repository
    val cat = if (category == "ALL") null else runCatching { MistakeCategory.valueOf(category) }.getOrNull()
    var done by remember { mutableStateOf(false) }
    TrackStudyTime("MISTAKE_REVISION", "revision", done)
    ExerciseRunner(
        key = "mistakes-$category", title = "Practise: ${cat?.title ?: "your mistakes"}",
        config = RunConfig(RunMode.PRACTICE, record = true, source = EvidenceSource.REVISION),
        onBack = onBack, onPractice = { nav("practice/rule/$it") },
        loader = {
            if (cat == null) {
                val recurring = repo.mistakes.first().filter { it.count >= 2 && it.status != "RESOLVED" }
                if (recurring.isEmpty()) repo.mistakeTasks(null) else recurring.take(12).map { com.rithik.englishmastery.data.RevisionTask(repo.mistakeExercise(it), "mistake:${it.id}") }
            } else repo.mistakeTasks(cat)
        },
    ) { vm -> LaunchedEffect(Unit) { done = true }; RunSummary(vm, onDone = onBack) }
}

// ================================================================ Revision Centre

@Composable
fun RevisionScreen(nav: (String) -> Unit) {
    val repo = appContainer().repository
    val states by repo.revisionStates.collectAsState(initial = emptyList())
    val mistakes by repo.mistakes.collectAsState(initial = emptyList())
    val now = repo.now()
    val due = states.filter { RevisionScheduler.isDue(it, now) }
    val week = states.count { it.dueAt in (now + 1)..(now + 7 * RevisionScheduler.DAY_MS) }
    Screen("Revision Centre") {
        val mastered = states.count { it.mastered }
        HeroHeader(
            eyebrow = "Spaced repetition",
            title = if (due.isEmpty()) "Nothing due right now" else "${due.size} item(s) due",
            subtitle = "Spaced repetition combined with your mistakes, recurring errors and weak skills. Items you get right come back less often; items you repeat come back sooner.",
            trailing = {
                ProgressRing(if (states.isEmpty()) 0f else mastered.toFloat() / states.size, size = 66.dp, stroke = 6.dp) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("$mastered", style = MaterialTheme.typography.titleMedium)
                        Text("long-term", style = MaterialTheme.typography.bodySmall, color = Palette.TextMuted)
                    }
                }
            },
        ) {
            if (due.isNotEmpty()) PrimaryButton("Start revision (${minOf(due.size, 12)})") { nav("practice/revision") }
        }
        if (states.isEmpty()) EmptyState(Icons.Rounded.Refresh, "Your revision queue is empty", "Finish a lesson and the words, rules and mistakes from it will start coming back here on a smart schedule.")
        SectionTitle("Due now by type")
        Panel(spacing = 6.dp) {
            RevisionType.entries.forEach { t ->
                val n = due.count { it.type == t }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(t.title + "s", style = MaterialTheme.typography.bodyMedium, color = Palette.TextMuted, modifier = Modifier.width(110.dp))
                    Meter(if (due.isEmpty()) 0f else n.toFloat() / due.size, Modifier.weight(1f), height = 6.dp)
                    Spacer(Modifier.width(10.dp))
                    Text("$n", style = MaterialTheme.typography.labelLarge, modifier = Modifier.width(28.dp), textAlign = androidx.compose.ui.text.style.TextAlign.End)
                }
            }
        }
        SectionTitle("Schedule")
        Panel {
            KeyValue("Due in the next 7 days", "$week")
            KeyValue("In long-term memory (30+ day interval)", "${states.count { it.mastered }}")
            KeyValue("Items being tracked", "${states.size}")
        }
        val weakRules = states.filter { it.type == RevisionType.RULE && it.mistakeCount > 0 }.sortedByDescending { it.mistakeCount }.take(5)
        if (weakRules.isNotEmpty()) {
            SectionTitle("Rules you find difficult")
            Panel(spacing = 0.dp, padding = 16.dp) {
                weakRules.forEachIndexed { i, s ->
                    val rule = repo.data.rule(s.refId)
                    ListRow(rule?.title ?: s.refId, divider = i > 0, onClick = { nav("practice/rule/${s.refId}") },
                        trailing = { Pill("${s.mistakeCount} mistake(s)", Palette.Rose) })
                }
            }
        }
        if (mistakes.any { it.count >= 2 }) SecondaryButton("Practise recurring mistakes") { nav("practice/mistakes/ALL") }
        Note("Previously mastered items still return occasionally, so that knowledge stays fresh.")
    }
}

@Composable
fun RevisionPractice(nav: (String) -> Unit, onBack: () -> Unit) {
    val repo = appContainer().repository
    var done by remember { mutableStateOf(false) }
    TrackStudyTime("MISTAKE_REVISION", "revision", done)
    ExerciseRunner(
        key = "revision", title = "Revision",
        config = RunConfig(RunMode.PRACTICE, record = true, source = EvidenceSource.REVISION),
        onBack = onBack, onPractice = { nav("practice/rule/$it") },
        loader = {
            val tasks = repo.revisionTasks(12)
            // Nothing due: review the most recent mistakes instead, so the 5-minute block is never empty.
            tasks.ifEmpty { repo.mistakeTasks(null).take(5) }
        },
    ) { vm -> LaunchedEffect(Unit) { done = true }; RunSummary(vm, onDone = onBack) }
}
