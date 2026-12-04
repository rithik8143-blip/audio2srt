package com.rithik.academy.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.rithik.academy.data.AuditAnswerEntity
import com.rithik.academy.data.DocSection
import com.rithik.academy.data.WorkspaceDoc
import com.rithik.academy.engine.AuditAnswer
import com.rithik.academy.engine.AuditEngine
import com.rithik.academy.engine.CalcResult
import com.rithik.academy.engine.Calculators
import com.rithik.academy.mentor.LearnService
import kotlinx.coroutines.launch

// ================================================================= Concepts

@Composable
fun GlossaryScreen(nav: NavHostController) {
    val app = app()
    var q by rememberSaveable { mutableStateOf("") }
    val list = app.content.glossary.filter { q.isBlank() || it.term.contains(q, true) || it.def.contains(q, true) }.sortedBy { it.term }
    ScrollPage("Concepts", nav) {
        Muted("${app.content.glossary.size} business concepts, each with a definition, explanation, simpler version, example and how to apply it.")
        OutlinedTextField(q, { q = it }, Modifier.fillMaxWidth().padding(vertical = 8.dp), placeholder = { Text("Search concepts") }, singleLine = true)
        list.forEach { c ->
            InfoCard(Modifier.padding(bottom = 6.dp), onClick = { nav.navigate("concept/${c.id}") }) {
                Text(c.term, style = MaterialTheme.typography.titleSmall)
                Muted(c.def)
            }
        }
    }
}

@Composable
fun ConceptScreen(nav: NavHostController, id: String) {
    val app = app()
    val c = app.content.glossaryById[id] ?: return Page("Concept", nav) { Muted("Not found.") }
    var simple by remember(id) { mutableStateOf(false) }
    ScrollPage(c.term, nav) {
        Text(c.term, style = MaterialTheme.typography.headlineSmall)
        c.ref?.let { Muted("Taught in Level ${it.substringBefore('.')}, Chapter ${it.substringAfter('.')}") }
        SectionTitle("Definition")
        Rich(c.def)
        SectionTitle(if (simple) "In simple words" else "Explanation")
        Rich(if (simple) c.simple else c.explain)
        TextButton(onClick = { simple = !simple }) { Text(if (simple) "Show the full explanation" else "Explain it more simply") }
        SectionTitle("Example")
        Rich(c.example)
        SectionTitle("Apply it")
        Rich(c.apply)
        if (c.related.isNotEmpty()) {
            SectionTitle("Related concepts")
            c.related.mapNotNull { app.content.glossaryById[it] }.forEach { r -> TextButton(onClick = { nav.navigate("concept/${r.id}") }) { Text(r.term) } }
        }
        c.ref?.split('.')?.mapNotNull { it.toIntOrNull() }?.takeIf { it.size == 2 && app.content.hasContent(it[0], it[1]) }?.let { (l, ch) ->
            OutlinedButton(onClick = { nav.navigate("chapter/$l/$ch") }, modifier = Modifier.padding(top = 8.dp)) { Text("Open the chapter") }
        }
    }
}

// ================================================================= Calculators

@Composable
fun CalculatorsScreen(nav: NavHostController) {
    ScrollPage("Financial calculators", nav) {
        Muted("INR calculators that run on your phone. Each shows its formula. Results are estimates from your inputs, never guarantees.")
        Calculators.all.forEach { c ->
            InfoCard(Modifier.padding(top = 8.dp), onClick = { nav.navigate("calc/${c.id}") }) {
                Text(c.title, style = MaterialTheme.typography.titleMedium)
                Muted(c.summary)
            }
        }
    }
}

@Composable
fun CalculatorScreen(nav: NavHostController, id: String) {
    val calc = Calculators.byId(id) ?: return Page("Calculator", nav) { Muted("Not found.") }
    val values = remember(id) { mutableStateMapOf<String, String>().apply { calc.inputs.forEach { put(it.key, it.default) } } }
    var result by remember(id) { mutableStateOf<CalcResult?>(null) }
    val app = app()
    val scope = rememberCoroutineScope()
    ScrollPage(calc.title, nav) {
        Muted(calc.summary)
        InfoCard(Modifier.padding(vertical = 8.dp)) {
            Text("Formula", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
            Text(calc.formula, style = MaterialTheme.typography.bodyMedium)
        }
        calc.inputs.forEach { i ->
            OutlinedTextField(values[i.key] ?: "", { values[i.key] = it; result = null }, Modifier.fillMaxWidth().padding(vertical = 3.dp),
                label = { Text(i.label + if (i.unit.isNotBlank()) " (${i.unit})" else "") }, singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal))
        }
        Button(onClick = { result = Calculators.run(calc, values) }, modifier = Modifier.padding(top = 8.dp)) { Text("Calculate") }
        result?.let { r ->
            Spacer(Modifier.height(10.dp))
            if (r.error != null) ErrorBox(r.error)
            else InfoCard {
                r.lines.forEach { l ->
                    Row(Modifier.fillMaxWidth().padding(vertical = 3.dp)) {
                        Text(l.label, style = if (l.emphasis) MaterialTheme.typography.titleSmall else MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
                        Text(l.value, style = if (l.emphasis) MaterialTheme.typography.titleMedium else MaterialTheme.typography.bodyMedium,
                            color = if (l.emphasis) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurface)
                    }
                }
                r.notes.forEach { Muted("• $it", Modifier.padding(top = 4.dp)) }
            }
            if (r.error == null) TextButton(onClick = {
                scope.launch {
                    val md = "## ${calc.title} (${LearnService.today()})\n\n_Formula: ${calc.formula}_\n\n| Input | Value |\n|---|---|\n" +
                        calc.inputs.joinToString("\n") { "| ${it.label} | ${values[it.key]} |" } + "\n\n| Result | Value |\n|---|---|\n" +
                        r.lines.joinToString("\n") { "| ${it.label} | ${it.value} |" } + "\n\n" + r.notes.joinToString("\n") { "- $it" }
                    app.db.workspace().upsertDoc(WorkspaceDoc(section = DocSection.FINANCE, title = "${calc.title} — ${LearnService.today()}", markdown = md))
                }
            }) { Text("Save to Financial Education") }
        }
        Muted("Educational model, not accounting or tax advice.", Modifier.padding(top = 12.dp))
    }
}

// ================================================================= Templates

@Composable
fun TemplatesScreen(nav: NavHostController) {
    val app = app()
    val scope = rememberCoroutineScope()
    ScrollPage("Planning templates", nav) {
        Muted("Each template creates an editable document in your Business workspace.")
        app.content.templates.forEach { t ->
            InfoCard(Modifier.padding(top = 8.dp), onClick = {
                scope.launch {
                    val id = app.db.workspace().upsertDoc(WorkspaceDoc(section = t.section, title = t.title, markdown = t.body))
                    nav.navigate("doc/$id")
                }
            }) {
                Text(t.title, style = MaterialTheme.typography.titleMedium)
                Muted("Goes to: ${t.section}")
            }
        }
    }
}

// ================================================================= Audit

@Composable
fun AuditScreen(nav: NavHostController) {
    val app = app()
    val scope = rememberCoroutineScope()
    val script = remember { app.content.audit }
    val rows by app.db.offline().auditAnswers().collectAsState(null)
    val answers = rows?.associate { it.qid to AuditAnswer(it.value, it.followUp) } ?: emptyMap()
    var input by rememberSaveable { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }

    ScrollPage("Business audit", nav) {
        if (rows == null) { Busy("Loading…"); return@ScrollPage }
        when (val step = AuditEngine.next(script, answers)) {
            is AuditEngine.Step.Ask -> {
                if (answers.isEmpty()) Muted(script.intro, Modifier.padding(bottom = 8.dp))
                Text("Question ${step.index + 1} of ${step.total} · ${step.q.area}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
                Progress(step.index / step.total.toFloat(), Modifier.padding(vertical = 6.dp))
                if (step.isFollowUp) {
                    Muted("You said: “${answers[step.q.id]?.value}”")
                    Text(step.q.followUp!!, style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(top = 4.dp))
                } else Text(step.q.q, style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(8.dp))
                val q = step.q
                when {
                    step.isFollowUp || q.type == "text" -> OutlinedTextField(input, { input = it; error = null }, Modifier.fillMaxWidth().height(150.dp))
                    q.type == "number" || q.type == "scale" -> OutlinedTextField(input, { input = it; error = null }, Modifier.fillMaxWidth(), singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
                    q.type == "choice" -> q.options.forEach { o ->
                        Row(Modifier.fillMaxWidth().clickable { input = o; error = null }, verticalAlignment = Alignment.CenterVertically) {
                            RadioButton(input == o, { input = o; error = null }); Text(o, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                    q.type == "multi" -> {
                        val picked = input.split("|").filter { it.isNotBlank() }.toSet()
                        q.options.forEach { o ->
                            Row(Modifier.fillMaxWidth().clickable { input = (if (o in picked) picked - o else picked + o).joinToString("|"); error = null },
                                verticalAlignment = Alignment.CenterVertically) {
                                Checkbox(o in picked, { input = (if (o in picked) picked - o else picked + o).joinToString("|"); error = null })
                                Text(o, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }
                error?.let { Text(it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = 4.dp)) }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 10.dp)) {
                    Button(onClick = {
                        val err = if (step.isFollowUp) (if (input.isBlank()) "Please add a little more detail." else null) else AuditEngine.validate(q, input)
                        if (err != null) { error = err; return@Button }
                        scope.launch {
                            val prev = app.db.offline().auditAnswersNow().firstOrNull { it.qid == q.id }
                            app.db.offline().upsertAudit(
                                if (step.isFollowUp) AuditAnswerEntity(q.id, prev?.value ?: "", input.trim())
                                else AuditAnswerEntity(q.id, input.trim(), null))
                            input = ""
                        }
                    }) { Text("Next") }
                    if (step.isFollowUp) TextButton(onClick = {
                        scope.launch {
                            val prev = app.db.offline().auditAnswersNow().first { it.qid == q.id }
                            app.db.offline().upsertAudit(prev.copy(followUp = "(skipped)"))
                        }
                    }) { Text("Skip follow-up") }
                }
                Muted("Answers are saved as you go — you can leave and continue later.", Modifier.padding(top = 10.dp))
            }
            AuditEngine.Step.Done -> {
                Text("Audit complete", style = MaterialTheme.typography.headlineSmall)
                Muted("The report is generated on your phone by transparent rules from your answers. Each recommendation shows the rule behind it.")
                Spacer(Modifier.height(10.dp))
                Button(onClick = {
                    scope.launch {
                        val md = AuditEngine.report(answers, LearnService.today())
                        val id = app.db.workspace().upsertDoc(WorkspaceDoc(section = DocSection.REPORT, title = "Business Assessment Report — ${LearnService.today()}", markdown = md))
                        app.prefs.update { it.copy(auditDone = true) }
                        nav.navigate("doc/$id")
                    }
                }) { Text("Generate my report") }
                OutlinedButton(onClick = { scope.launch { app.db.offline().clearAudit() } }, modifier = Modifier.padding(top = 8.dp)) { Text("Redo the audit") }
                SectionTitle("Your answers")
                script.questions.forEach { q ->
                    val a = answers[q.id]
                    Text(q.q, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.secondary, modifier = Modifier.padding(top = 6.dp))
                    Text(listOfNotNull(a?.value?.replace("|", ", "), a?.followUp).joinToString(" — "), style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}

