package com.rithik.academy.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.rithik.academy.data.ChatMessage
import com.rithik.academy.mentor.MentorMode
import com.rithik.academy.mentor.Parsing
import kotlinx.coroutines.launch

@Composable
fun ChatScreen(nav: NavHostController, threadId: Long) {
    val app = app()
    val thread by app.db.chat().thread(threadId).collectAsState(null)
    val messages by app.db.chat().messages(threadId).collectAsState(emptyList())
    val busy by app.mentor.busy.collectAsState()
    val errors by app.mentor.errors.collectAsState()
    val proposals by app.db.workspace().proposals().collectAsState(emptyList())
    val settings by app.prefs.flow.collectAsState()
    val scope = rememberCoroutineScope()
    var input by rememberSaveable { mutableStateOf("") }
    val list = rememberLazyListState()
    val t = thread ?: return Page("Conversation", nav) {}
    val mode = MentorMode.of(t.mode)
    val thinking = "thread:$threadId" in busy
    val reportKey = "report:$threadId"
    val memKey = "memory:$threadId"
    val pendingHere = proposals.count { it.sourceThreadId == threadId && it.status == "PENDING" }

    LaunchedEffect(messages.size, thinking) { if (messages.isNotEmpty()) list.animateScrollToItem(messages.size + 1) }

    Page(mode.label, nav, actions = {
        IconButton(onClick = { scope.launch { app.db.chat().updateThread(t.copy(keep = !t.keep)) } }) {
            Icon(if (t.keep) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                if (t.keep) "Kept in library" else "Keep in library", tint = MaterialTheme.colorScheme.secondary)
        }
    }, bottomBar = {
        if (!t.closed) Row(Modifier.fillMaxWidth().padding(10.dp), verticalAlignment = Alignment.Bottom) {
            OutlinedTextField(
                value = input, onValueChange = { input = it }, modifier = Modifier.weight(1f),
                placeholder = { Text(if (mode == MentorMode.AUDIT || mode == MentorMode.LEVEL_EXAM) "Your answer…" else "Write to your mentor…") },
                maxLines = 6, shape = RoundedCornerShape(16.dp),
            )
            IconButton(enabled = input.isNotBlank() && !thinking, onClick = { app.mentor.send(threadId, input); input = "" }) {
                Icon(Icons.AutoMirrored.Filled.Send, "Send", tint = MaterialTheme.colorScheme.primary)
            }
        }
    }) { pad ->
        LazyColumn(Modifier.fillMaxSize().padding(pad).padding(horizontal = 14.dp), state = list,
            verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item {
                Text(t.title, style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(top = 4.dp))
                Muted(mode.blurb)
            }
            items(messages, key = { it.id }) { m -> MessageView(m) }
            item {
                if (thinking) Busy(if (mode == MentorMode.RESEARCH) "Researching…" else "Thinking…")
                errors["thread:$threadId"]?.let { ErrorBox(it, onRetry = { app.mentor.retry(threadId) }, onDismiss = { app.mentor.clearError("thread:$threadId") }) }
                if (pendingHere > 0) InfoCard(onClick = { nav.navigate(Tab.GOALS.route) }) {
                    Text("$pendingHere roadmap suggestion${if (pendingHere > 1) "s" else ""} need your approval", style = MaterialTheme.typography.titleSmall)
                    Muted("Nothing is added to your official roadmap until you approve it in Goals.")
                }
                Spacer(Modifier.height(6.dp))
                val userTurns = messages.count { it.role == "user" }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (mode == MentorMode.AUDIT && userTurns >= 3) {
                        if (reportKey in busy) Busy("Writing your report…")
                        else Button(onClick = {
                            app.mentor.generateAuditReport(threadId) { docId -> scope.launch { nav.navigate("doc/$docId") } }
                        }) { Text("Generate report") }
                    }
                    if (userTurns >= 1) {
                        if (memKey in busy) Busy("Finding what to remember…")
                        else OutlinedButton(onClick = { app.mentor.proposeMemory(threadId) }) { Text("Save to memory") }
                    }
                }
                if (mode == MentorMode.AUDIT && userTurns in 3..9 && settings.auditDone.not())
                    Muted("You can generate the report any time; it marks gaps as “Not covered in audit”.", Modifier.padding(top = 4.dp))
                errors[reportKey]?.let { ErrorBox(it, onDismiss = { app.mentor.clearError(reportKey) }) }
                errors[memKey]?.let { ErrorBox(it, onDismiss = { app.mentor.clearError(memKey) }) }
                if (t.closed) Muted("This examination is finished. Results are in Analytics.", Modifier.padding(top = 6.dp))
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun MessageView(m: ChatMessage) {
    when (m.role) {
        "kickoff" -> Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) { Chip("Session started") }
        "user" -> Row(Modifier.fillMaxWidth()) {
            Spacer(Modifier.width(40.dp))
            Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = RoundedCornerShape(16.dp), modifier = Modifier.weight(1f)) {
                SelectionContainer {
                    Text(m.content, modifier = Modifier.padding(12.dp), style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer)
                }
            }
        }
        else -> Column(Modifier.fillMaxWidth()) {
            SelectionContainer { MarkdownView(Parsing.display(m.content), body = MaterialTheme.typography.bodyMedium) }
            val cites = m.citations.lines().filter { it.contains('\t') }
            if (cites.isNotEmpty()) {
                Text("Sources", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.padding(top = 6.dp))
                cites.forEachIndexed { i, c ->
                    val (title, url) = c.split('\t', limit = 2)
                    Rich("${i + 1}. [${title.replace("[", "(").replace("]", ")")}]($url)", MaterialTheme.typography.bodySmall)
                }
            }
            if (m.model.isNotBlank()) Text("Cloud AI · ${m.provider} · ${m.model}", style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.outline, modifier = Modifier.padding(top = 4.dp))
        }
    }
}
