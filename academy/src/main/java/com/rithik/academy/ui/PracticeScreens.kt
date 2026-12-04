package com.rithik.academy.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.rithik.academy.content.QType
import com.rithik.academy.content.Question
import com.rithik.academy.data.Reflection
import com.rithik.academy.data.SimRun
import com.rithik.academy.engine.Exams
import com.rithik.academy.engine.Grade
import com.rithik.academy.engine.Grader
import com.rithik.academy.engine.Response
import com.rithik.academy.engine.SimState
import com.rithik.academy.engine.SimulationEngine
import com.rithik.academy.mentor.SessionStep
import kotlinx.coroutines.launch
import kotlin.random.Random

// ================================================================= Quiz / test / exam

@Composable
fun QuizScreen(nav: NavHostController, kind: String, level: Int, chapter: Int, lessonNo: Int) {
    val app = app()
    val scope = rememberCoroutineScope()
    val seed = remember { System.currentTimeMillis() }
    // Questions are chosen once per visit (revision questions must not vanish when items are cleared).
    var loaded by remember { mutableStateOf<List<Question>?>(null) }
    LaunchedEffect(kind, level, chapter, lessonNo) {
        loaded = when (kind) {
            "SESSION" -> Exams.sessionQuiz(app.content.chapter(level, chapter)?.questions ?: emptyList(), lessonNo.coerceAtLeast(1), 4, seed)
            "CHAPTER" -> Exams.chapterTest(app.content.chapter(level, chapter)?.questions ?: emptyList())
            "LEVEL" -> Exams.levelExam(app.content.questionsOfLevel(level), seed)
            else -> Exams.revisionQuiz(app.curriculum.levels.flatMap { app.content.questionsOfLevel(it.no) },
                app.db.offline().openRevisionNow().map { it.questionId }.toSet(), 8, seed)
        }
    }
    val questions: List<Question> = loaded ?: emptyList()
    var index by remember { mutableIntStateOf(0) }
    val grades = remember { mutableStateMapOf<Int, Grade>() }
    val responses = remember { mutableStateMapOf<Int, String>() }
    var saved by remember { mutableStateOf<com.rithik.academy.data.Attempt?>(null) }
    val title = when (kind) { "SESSION" -> "Evaluation"; "CHAPTER" -> "Chapter test"; "LEVEL" -> "Level $level examination"; else -> "Revision quiz" }

    ScrollPage(title, nav) {
        if (loaded == null) { Busy("Preparing questions…"); return@ScrollPage }
        if (questions.isEmpty()) { EmptyState("No questions", "There are no questions for this yet."); return@ScrollPage }
        val finished = index >= questions.size
        if (!finished) {
            val q = questions[index]
            Text("Question ${index + 1} of ${questions.size}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
            Progress(index / questions.size.toFloat(), Modifier.padding(vertical = 6.dp))
            QuestionView(q, grades[index]) { g, raw -> grades[index] = g; responses[index] = raw }
            Spacer(Modifier.height(12.dp))
            if (grades[index] != null) Button(onClick = {
                index++
                if (index >= questions.size) scope.launch {
                    val qs = questions
                    val gs = qs.indices.map { grades[it]!! }
                    val rs = qs.indices.map { responses[it] ?: "" }
                    saved = app.learn.recordAttempt(if (kind == "REVISION") "REVISION" else kind, if (kind == "REVISION") 0 else level, chapter, qs, gs, rs)
                    if (kind == "SESSION") app.learn.completeStepIfOpen(SessionStep.EVALUATION)
                }
            }) { Text(if (index == questions.size - 1) "Finish" else "Next question") }
        } else {
            val objective = questions.indices.filter { grades[it]?.correct != null }
            val score = objective.sumOf { grades[it]!!.score }
            val max = objective.sumOf { grades[it]!!.max }
            val pct = Exams.percent(score, max)
            val passed = Exams.passed(score, max)
            Text("$pct%", style = MaterialTheme.typography.displaySmall)
            Text("${Grader.fmt(score)} of ${Grader.fmt(max)} points (auto-marked questions)", style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(8.dp))
            InfoCard {
                Text(if (passed) "Passed (70% needed)" else "Not yet — 70% needed", style = MaterialTheme.typography.titleMedium)
                if (kind == "LEVEL" && passed && level < 12) Muted("Level ${level + 1} is now unlocked.")
                if (!passed) Muted("Your wrong answers were added to the revision list. Re-read those lessons and try again whenever you're ready — no penalty.")
                if (saved == null) Busy("Saving…")
            }
            val wrong = questions.indices.filter { grades[it]?.correct == false }
            if (wrong.isNotEmpty()) {
                SectionTitle("Revise these")
                wrong.forEach { i ->
                    val q = questions[i]
                    InfoCard(Modifier.padding(bottom = 6.dp), onClick = { nav.navigate("lesson/${q.lessonKey}") }) {
                        Text(q.objective, style = MaterialTheme.typography.titleSmall)
                        Muted("Lesson ${q.lessonKey} · ${q.prompt.take(90)}")
                    }
                }
            }
            val selfAssessed = questions.indices.filter { grades[it]?.selfAssessed == true }
            if (selfAssessed.isNotEmpty()) Muted("${selfAssessed.size} written answer(s) were self-assessed against the rubric and saved; they don't count toward the pass mark.",
                Modifier.padding(top = 6.dp))
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { nav.popBackStack() }) { Text("Done") }
                if (kind != "SESSION") OutlinedButton(onClick = { nav.navigate("revision") }) { Text("Revision list") }
            }
        }
    }
}

/** Renders one question of any type and calls [onGraded] when the learner checks their answer. */
@Composable
fun QuestionView(q: Question, grade: Grade?, onGraded: (Grade, String) -> Unit) {
    val locked = grade != null
    Chip(when (q.type) {
        QType.MCQ -> "Multiple choice"; QType.SCENARIO -> "Scenario"; QType.TF -> "True or false"; QType.MATCH -> "Matching"
        QType.ORDER -> "Put in order"; QType.FILL -> "Fill in the blank"; QType.NUMERIC -> "Numerical"; QType.WRITTEN -> "Written answer"
    })
    Spacer(Modifier.height(6.dp))
    Rich(q.prompt, MaterialTheme.typography.titleMedium)
    Spacer(Modifier.height(8.dp))
    when (q.type) {
        QType.MCQ, QType.SCENARIO -> {
            var pick by remember(q.id) { mutableIntStateOf(-1) }
            q.options.forEachIndexed { i, o ->
                Row(Modifier.fillMaxWidth().clickable(enabled = !locked) { pick = i }.padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(selected = pick == i, onClick = { if (!locked) pick = i })
                    Text(o, style = MaterialTheme.typography.bodyMedium, color = when {
                        locked && i == q.answerIndex -> MaterialTheme.colorScheme.secondary
                        else -> MaterialTheme.colorScheme.onSurface
                    })
                }
            }
            if (!locked) Button(enabled = pick >= 0, onClick = { onGraded(Grader.grade(q, Response.Choice(pick)), q.options[pick]) }) { Text("Check") }
        }
        QType.TF -> if (!locked) Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { onGraded(Grader.grade(q, Response.Bool(true)), "true") }) { Text("True") }
            Button(onClick = { onGraded(Grader.grade(q, Response.Bool(false)), "false") }) { Text("False") }
        }
        QType.MATCH -> {
            val rightOrder = remember(q.id) { q.pairs.indices.shuffled(Random(q.id.hashCode())) }
            val picks = remember(q.id) { mutableStateListOf(*Array(q.pairs.size) { -1 }) }
            q.pairs.forEachIndexed { i, (left, _) ->
                var open by remember(q.id, i) { mutableStateOf(false) }
                Text(left, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 6.dp))
                Column {
                    OutlinedButton(enabled = !locked, onClick = { open = true }, modifier = Modifier.fillMaxWidth()) {
                        Text(if (picks[i] >= 0) q.pairs[picks[i]].second else "Choose…")
                    }
                    DropdownMenu(expanded = open, onDismissRequest = { open = false }) {
                        rightOrder.forEach { r -> DropdownMenuItem(text = { Text(q.pairs[r].second) }, onClick = { picks[i] = r; open = false }) }
                    }
                }
            }
            if (!locked) Button(enabled = picks.all { it >= 0 }, onClick = {
                onGraded(Grader.grade(q, Response.Matching(picks.toList())), picks.joinToString(","))
            }, modifier = Modifier.padding(top = 8.dp)) { Text("Check") }
        }
        QType.ORDER -> {
            val items = remember(q.id) { mutableStateListOf(*q.items.shuffled(Random(q.id.hashCode() + 7)).toTypedArray()) }
            items.forEachIndexed { i, s ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("${i + 1}.", modifier = Modifier.width(24.dp), color = MaterialTheme.colorScheme.secondary)
                    Text(s, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
                    if (!locked) {
                        IconButton(enabled = i > 0, onClick = { val t = items[i - 1]; items[i - 1] = items[i]; items[i] = t }) { Icon(Icons.Filled.KeyboardArrowUp, "Up") }
                        IconButton(enabled = i < items.lastIndex, onClick = { val t = items[i + 1]; items[i + 1] = items[i]; items[i] = t }) { Icon(Icons.Filled.KeyboardArrowDown, "Down") }
                    }
                }
            }
            if (!locked) Button(onClick = { onGraded(Grader.grade(q, Response.Ordering(items.toList())), items.joinToString(" | ")) }) { Text("Check") }
        }
        QType.FILL, QType.NUMERIC -> {
            var t by remember(q.id) { mutableStateOf("") }
            OutlinedTextField(t, { t = it }, Modifier.fillMaxWidth(), enabled = !locked, singleLine = true,
                label = { Text(if (q.type == QType.NUMERIC) "Your answer (number)" else "Your answer") },
                keyboardOptions = if (q.type == QType.NUMERIC) KeyboardOptions(keyboardType = KeyboardType.Decimal) else KeyboardOptions.Default)
            if (!locked) Button(enabled = t.isNotBlank(), onClick = { onGraded(Grader.grade(q, Response.Text(t)), t) }, modifier = Modifier.padding(top = 8.dp)) { Text("Check") }
        }
        QType.WRITTEN -> {
            var t by remember(q.id) { mutableStateOf("") }
            var reveal by remember(q.id) { mutableStateOf(false) }
            val scores = remember(q.id) { mutableStateListOf(*Array(q.rubric.size) { -1 }) }
            OutlinedTextField(t, { t = it }, Modifier.fillMaxWidth().height(180.dp), enabled = !reveal, label = { Text("Your answer") })
            if (!reveal) Button(enabled = t.isNotBlank(), onClick = { reveal = true }, modifier = Modifier.padding(top = 8.dp)) { Text("Show rubric & model answer") }
            else {
                SectionTitle("Model answer")
                Rich(q.model, MaterialTheme.typography.bodyMedium)
                SectionTitle("Score yourself honestly")
                Muted("This app has no AI, so written answers are self-assessed against transparent criteria — they don't count toward pass marks.")
                q.rubric.forEachIndexed { i, c ->
                    Text(c, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 6.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        listOf("Missing", "Partly", "Fully").forEachIndexed { v, label ->
                            FilterChip(selected = scores[i] == v, enabled = !locked, onClick = { scores[i] = v }, label = { Text(label) })
                        }
                    }
                }
                if (!locked) Button(enabled = scores.all { it >= 0 }, onClick = { onGraded(Grader.grade(q, Response.Written(t, scores.toList())), t) },
                    modifier = Modifier.padding(top = 8.dp)) { Text("Save") }
            }
        }
    }
    grade?.let { g ->
        Spacer(Modifier.height(10.dp))
        InfoCard {
            Text(when (g.correct) { true -> "Correct"; false -> "Not quite"; null -> "Saved: ${Grader.fmt(g.score)}/${Grader.fmt(g.max)} (self-assessed)" },
                style = MaterialTheme.typography.titleMedium, color = if (g.correct == false) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.secondary)
            if (g.keywordsFound.isNotEmpty()) Muted("Key ideas you mentioned: ${g.keywordsFound.joinToString(", ")}")
            Rich(g.feedback, MaterialTheme.typography.bodyMedium)
        }
    }
}

// ================================================================= Socratic

@Composable
fun SocraticScreen(nav: NavHostController, level: Int, chapter: Int) {
    val app = app()
    val scope = rememberCoroutineScope()
    val ch = remember { app.content.chapter(level, chapter) } ?: return Page("Socratic", nav) { Muted("Not available.") }
    val tree = ch.socratic
    var nodeId by remember { mutableStateOf(tree.start) }
    var answer by remember { mutableStateOf("") }
    var hints by remember { mutableIntStateOf(0) }
    var showPerspective by remember { mutableStateOf(false) }
    val trail = remember { mutableStateListOf<Pair<String, String>>() }
    val past by app.db.offline().reflectionsFor("$level.$chapter:").collectAsState(emptyList())
    val node = tree.nodes.getValue(nodeId)

    ScrollPage("Socratic discussion", nav) {
        Text(tree.title, style = MaterialTheme.typography.headlineSmall)
        Muted("Think before reading hints. Write your own answer first; there is no single correct answer. The questions ask what you think, what evidence you have, what you assume, and what happens if the opposite is true.")
        trail.forEach { (q, a) ->
            Spacer(Modifier.height(8.dp))
            Text(q, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.secondary)
            Text(a, style = MaterialTheme.typography.bodyMedium)
        }
        HorizontalDivider(Modifier.padding(vertical = 10.dp))
        Rich(node.question, MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(answer, { answer = it }, Modifier.fillMaxWidth().height(140.dp), label = { Text("Your thinking") }, enabled = !showPerspective)
        node.hints.take(hints).forEach { Muted("Hint: $it", Modifier.padding(top = 4.dp)) }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 6.dp)) {
            if (hints < node.hints.size && !showPerspective) TextButton(onClick = { hints++ }) { Text("Show a hint") }
            if (!showPerspective) Button(enabled = answer.isNotBlank(), onClick = {
                showPerspective = true
                scope.launch { app.db.offline().addReflection(Reflection(kind = "SOCRATIC", ref = "$level.$chapter:${node.id}", prompt = node.question, text = answer)) }
            }) { Text("Compare perspectives") }
        }
        if (showPerspective) {
            InfoCard(Modifier.padding(top = 8.dp)) {
                Text("Perspectives to consider", style = MaterialTheme.typography.titleSmall)
                Rich(node.perspectives, MaterialTheme.typography.bodyMedium)
                Muted("Does this change your view? Where do you still disagree, and why?", Modifier.padding(top = 4.dp))
            }
            Spacer(Modifier.height(8.dp))
            if (node.next.isEmpty()) {
                Text("Discussion complete.", style = MaterialTheme.typography.titleMedium)
                Button(onClick = { scope.launch { app.learn.completeStepIfOpen(SessionStep.SOCRATIC); nav.popBackStack() } }) { Text("Finish") }
            } else node.next.forEach { (label, to) ->
                OutlinedButton(onClick = {
                    trail += node.question to answer
                    nodeId = to; answer = ""; hints = 0; showPerspective = false
                }, modifier = Modifier.fillMaxWidth()) { Text(label) }
            }
        }
        if (past.isNotEmpty()) {
            SectionTitle("Your earlier reflections")
            past.take(6).forEach { r ->
                Text(shortDate(r.createdAt) + " · " + r.prompt.take(60), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.secondary)
                Text(r.text, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(bottom = 6.dp))
            }
        }
    }
}

// ================================================================= Case study

@Composable
fun CaseScreen(nav: NavHostController, level: Int, chapter: Int, index: Int = 0) {
    val app = app()
    val scope = rememberCoroutineScope()
    val ch = remember { app.content.chapter(level, chapter) } ?: return Page("Case study", nav) { Muted("Not available.") }
    val idx = index.coerceIn(0, ch.cases.size - 1)
    val case = ch.cases[idx]
    val refBase = if (idx == 0) "$level.$chapter" else "$level.$chapter.c${idx + 1}"
    val answers = remember { mutableStateMapOf<Int, String>() }
    val revealed = remember { mutableStateMapOf<Int, Boolean>() }

    ScrollPage("Case study", nav) {
        Text(case.title, style = MaterialTheme.typography.headlineSmall)
        Muted(case.company)
        Spacer(Modifier.height(8.dp))
        androidx.compose.foundation.text.selection.SelectionContainer { MarkdownView(case.body) }
        Muted("Sources: ${case.sources}", Modifier.padding(top = 8.dp))
        SectionTitle("Analysis")
        case.questions.forEachIndexed { i, cq ->
            Rich("${i + 1}. ${cq.q}", MaterialTheme.typography.titleSmall)
            OutlinedTextField(answers[i] ?: "", { answers[i] = it }, Modifier.fillMaxWidth().height(120.dp).padding(top = 4.dp), enabled = revealed[i] != true)
            if (revealed[i] != true) TextButton(enabled = !answers[i].isNullOrBlank(), onClick = {
                revealed[i] = true
                scope.launch { app.db.offline().addReflection(Reflection(kind = "CASE", ref = "$refBase:q${i + 1}", prompt = cq.q, text = answers[i] ?: "")) }
            }) { Text("Compare with model answer") }
            else InfoCard(Modifier.padding(vertical = 6.dp)) {
                Text("Model answer", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
                Rich(cq.model, MaterialTheme.typography.bodyMedium)
            }
            Spacer(Modifier.height(8.dp))
        }
        if (revealed.size == case.questions.size) Button(onClick = { scope.launch { app.learn.completeStepIfOpen(SessionStep.CASE); nav.popBackStack() } }) { Text("Finish") }
    }
}

// ================================================================= Socratic questions & critical thinking

@Composable
fun InquiryScreen(nav: NavHostController, level: Int, chapter: Int) {
    val app = app()
    val scope = rememberCoroutineScope()
    val ch = remember { app.content.chapter(level, chapter) } ?: return Page("Socratic questions", nav) { Muted("Not available.") }
    val answers = remember { mutableStateMapOf<String, String>() }
    val shown = remember { mutableStateMapOf<String, Boolean>() }
    val past by app.db.offline().reflectionsFor("$level.$chapter:inquiry").collectAsState(emptyList())

    ScrollPage("Think it through", nav) {
        Text(app.curriculum.chapter(level, chapter).title, style = MaterialTheme.typography.headlineSmall)
        Muted("Questions get harder as you go. There are no answers to memorise: write what you actually think, then open the hint. Saved answers stay on this phone.")
        if (ch.inquiry.isNotEmpty()) SectionTitle("Socratic questions")
        ch.inquiry.forEachIndexed { i, iq ->
            val k = "q$i"
            Text("${i + 1}. ${iq.angle.replaceFirstChar { it.uppercase() }}", style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.secondary, modifier = Modifier.padding(top = 10.dp))
            Rich(iq.q, MaterialTheme.typography.titleSmall)
            OutlinedTextField(answers[k] ?: "", { answers[k] = it }, Modifier.fillMaxWidth().height(100.dp).padding(top = 4.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TextButton(onClick = { shown[k] = !(shown[k] ?: false) }) { Text(if (shown[k] == true) "Hide hint" else "Hint") }
                TextButton(enabled = !answers[k].isNullOrBlank(), onClick = {
                    val text = answers[k] ?: ""
                    scope.launch { app.db.offline().addReflection(Reflection(kind = "SOCRATIC", ref = "$level.$chapter:inquiry", prompt = iq.q, text = text)) }
                    answers[k] = ""
                }) { Text("Save answer") }
            }
            if (shown[k] == true) Muted(iq.hint)
        }
        if (ch.practice.isNotEmpty()) SectionTitle("Critical-thinking practice")
        ch.practice.forEachIndexed { i, p ->
            val k = "p$i"
            InfoCard(Modifier.padding(vertical = 6.dp)) {
                Text(p.title, style = MaterialTheme.typography.titleSmall)
                Muted("Skills: " + p.skills.joinToString(", "))
                Spacer(Modifier.height(4.dp))
                Rich(p.task, MaterialTheme.typography.bodyMedium)
                OutlinedTextField(answers[k] ?: "", { answers[k] = it }, Modifier.fillMaxWidth().height(140.dp).padding(top = 6.dp), enabled = shown[k] != true)
                if (shown[k] != true) TextButton(enabled = !answers[k].isNullOrBlank(), onClick = {
                    shown[k] = true
                    val text = answers[k] ?: ""
                    scope.launch { app.db.offline().addReflection(Reflection(kind = "PRACTICE", ref = "$level.$chapter:inquiry", prompt = p.title, text = text)) }
                }) { Text("Compare with model reasoning") }
                else {
                    Text("Model reasoning", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary, modifier = Modifier.padding(top = 6.dp))
                    Rich(p.model, MaterialTheme.typography.bodyMedium)
                }
            }
        }
        Button(onClick = { scope.launch { app.learn.completeStepIfOpen(SessionStep.SOCRATIC); nav.popBackStack() } }, modifier = Modifier.padding(top = 10.dp)) { Text("Done for now") }
        if (past.isNotEmpty()) {
            SectionTitle("Your saved answers")
            past.take(12).forEach { r ->
                Text(shortDate(r.createdAt) + " · " + r.prompt.take(70), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.secondary)
                Text(r.text, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(bottom = 6.dp))
            }
        }
    }
}

// ================================================================= Assignment

@Composable
fun AssignmentScreen(nav: NavHostController, level: Int, chapter: Int, index: Int = 0) {
    val app = app()
    val scope = rememberCoroutineScope()
    val ch = remember { app.content.chapter(level, chapter) } ?: return Page("Assignment", nav) { Muted("Not available.") }
    val idx = index.coerceIn(0, ch.assignments.size - 1)
    val a = ch.assignments[idx]
    val ref = if (idx == 0) "$level.$chapter:assignment" else "$level.$chapter:assignment${idx + 1}"
    var text by remember { mutableStateOf("") }
    var reveal by remember { mutableStateOf(false) }
    val scores = remember { mutableStateListOf(*Array(a.rubric.size) { -1 }) }
    val past by app.db.offline().reflectionsFor(ref).collectAsState(emptyList())

    ScrollPage("Practical assignment", nav) {
        Text(a.title, style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(6.dp))
        Rich(a.task)
        SectionTitle("How it's judged")
        a.rubric.forEach { Rich("• $it", MaterialTheme.typography.bodyMedium) }
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(text, { text = it }, Modifier.fillMaxWidth().height(260.dp), label = { Text("Your work") }, enabled = !reveal)
        if (!reveal) Button(enabled = text.isNotBlank(), onClick = { reveal = true }, modifier = Modifier.padding(top = 8.dp)) { Text("Review against the rubric") }
        else {
            SectionTitle("Example of a strong answer")
            Rich(a.model, MaterialTheme.typography.bodyMedium)
            SectionTitle("Score yourself")
            a.rubric.forEachIndexed { i, c ->
                Text(c, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("Missing", "Partly", "Fully").forEachIndexed { v, label -> FilterChip(scores[i] == v, { scores[i] = v }, { Text(label) }) }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 10.dp)) {
                Button(enabled = scores.all { it >= 0 }, onClick = {
                    scope.launch {
                        app.db.offline().addReflection(Reflection(kind = "ASSIGNMENT", ref = ref, prompt = a.title, text = text,
                            selfScore = scores.sum(), maxScore = a.rubric.size * 2))
                        app.learn.completeStepIfOpen(SessionStep.ASSIGNMENT)
                        nav.popBackStack()
                    }
                }) { Text("Save") }
                OutlinedButton(onClick = {
                    scope.launch {
                        app.db.workspace().upsertDoc(com.rithik.academy.data.WorkspaceDoc(section = "Assignments", title = a.title, markdown = text))
                    }
                }) { Text("Also save to workspace") }
            }
        }
        if (past.isNotEmpty()) {
            SectionTitle("Earlier submissions")
            past.forEach { r -> Muted("${shortDate(r.createdAt)} · self-score ${r.selfScore}/${r.maxScore}") }
        }
    }
}

// ================================================================= Simulations

@Composable
fun SimulationsScreen(nav: NavHostController) {
    val app = app()
    val runs by app.db.offline().simRuns().collectAsState(emptyList())
    ScrollPage("Business simulations", nav) {
        Muted("Deterministic scenarios calculated on your phone. Every company, person and number in them is fictional.")
        app.content.simulations.forEach { s ->
            val best = runs.filter { it.simId == s.id && it.finished }.maxOfOrNull { if (it.maxQuality > 0) it.quality * 100 / it.maxQuality else 0 }
            InfoCard(Modifier.padding(top = 8.dp), onClick = { nav.navigate("sim/${s.id}") }) {
                Text(s.title, style = MaterialTheme.typography.titleMedium)
                Muted("Chapters ${s.chapters.joinToString()} · difficulty ${"●".repeat(s.difficulty)}" + (best?.let { " · best reasoning $it%" } ?: ""))
            }
        }
    }
}

@Composable
fun SimulationScreen(nav: NavHostController, id: String) {
    val app = app()
    val scope = rememberCoroutineScope()
    val sim = remember(id) { app.content.simulation(id) } ?: return Page("Simulation", nav) { Muted("Not found.") }
    var state by remember { mutableStateOf<SimState?>(null) }
    var runId by remember { mutableStateOf(0L) }
    var lastFeedback by remember { mutableStateOf<String?>(null) }
    val s = state

    fun persist(st: SimState) = scope.launch {
        val run = SimRun(id = runId, simId = sim.id, path = SimulationEngine.path(st), finished = st.ended(sim), quality = st.decisionQuality,
            maxQuality = st.maxQuality, metrics = st.metrics.entries.joinToString(",") { "${it.key}=${it.value}" }, updatedAt = System.currentTimeMillis())
        val newId = app.db.offline().upsertSimRun(run)
        if (runId == 0L) runId = newId
        if (st.ended(sim)) app.learn.completeStepIfOpen(SessionStep.SIMULATION)
    }

    ScrollPage(sim.title, nav) {
        Chip("All figures fictional")
        Spacer(Modifier.height(6.dp))
        if (s == null) {
            Rich(sim.intro)
            Spacer(Modifier.height(10.dp))
            Button(onClick = { state = SimulationEngine.start(sim); runId = 0 }) { Text("Start") }
            return@ScrollPage
        }
        InfoCard {
            s.metrics.forEach { (k, v) -> Stat(SimulationEngine.labels[k] ?: k, if (k == "cash") com.rithik.academy.engine.Fmt.inr(v.toDouble()) else v.toString()) }
        }
        lastFeedback?.let { InfoCard(Modifier.padding(top = 8.dp)) { Text("What happened", style = MaterialTheme.typography.titleSmall); Rich(it, MaterialTheme.typography.bodyMedium) } }
        val node = sim.nodes.getValue(s.nodeId)
        Spacer(Modifier.height(10.dp))
        Rich(node.text)
        if (node.end) {
            SectionTitle("Results")
            SimulationEngine.summary(sim, s).forEach { Text(it, style = MaterialTheme.typography.bodyMedium) }
            Text("Decision quality: ${s.decisionQuality}/${s.maxQuality}", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(top = 6.dp))
            Muted(SimulationEngine.verdict(s))
            SectionTitle("Lessons learned")
            node.lessons.forEach { Rich("• $it", MaterialTheme.typography.bodyMedium) }
            SectionTitle("Your decisions")
            s.steps.forEachIndexed { i, st -> Muted("${i + 1}. ${st.choice.label} (${listOf("weak", "reasonable", "strong")[st.choice.quality.coerceIn(0, 2)]})") }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 10.dp)) {
                Button(onClick = { nav.popBackStack() }) { Text("Done") }
                OutlinedButton(onClick = { state = SimulationEngine.start(sim); runId = 0; lastFeedback = null }) { Text("Play again") }
            }
        } else {
            SectionTitle("Your decision")
            node.choices.forEachIndexed { i, c ->
                OutlinedButton(onClick = {
                    val ns = SimulationEngine.choose(sim, s, i)
                    lastFeedback = c.feedback
                    state = ns
                    persist(ns)
                }, modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp)) { Text(c.label) }
            }
            Muted("Think about revenue, trust, ethics, energy and long-term effects before choosing. The best answer isn't revealed until you decide.",
                Modifier.padding(top = 6.dp))
        }
    }
}

// ================================================================= Revision

@Composable
fun RevisionScreen(nav: NavHostController) {
    val app = app()
    val items by app.db.offline().openRevision().collectAsState(emptyList())
    ScrollPage("Revision plan", nav) {
        if (items.isEmpty()) { EmptyState("Nothing to revise", "Questions you miss in quizzes and exams appear here."); return@ScrollPage }
        Muted("Built from your wrong answers. Step 1: re-read each lesson section. Step 2: take the revision quiz — items you answer correctly are cleared.")
        items.groupBy { it.lessonKey }.forEach { (key, list) ->
            val l = app.content.lesson(key)
            InfoCard(Modifier.padding(top = 8.dp), onClick = { nav.navigate("lesson/$key") }) {
                Text(l?.title ?: "Lesson $key", style = MaterialTheme.typography.titleSmall)
                list.forEach { Muted("• ${it.reason}") }
            }
        }
        Spacer(Modifier.height(10.dp))
        Button(onClick = { nav.navigate("quiz/REVISION/0/0") }) { Text("Take revision quiz") }
    }
}
