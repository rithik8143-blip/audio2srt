package com.rithik.academy.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.rithik.academy.AcademyApp
import com.rithik.academy.data.MemoryKind
import com.rithik.academy.mentor.MemoryCandidate
import com.rithik.academy.text.Markdown
import com.rithik.academy.text.MdBlock
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun app(): AcademyApp = LocalContext.current.applicationContext as AcademyApp

fun inr(v: Double): String = if (v < 10) "₹%.2f".format(v) else "₹%,.0f".format(v)
fun shortDate(t: Long): String = if (t <= 0) "—" else SimpleDateFormat("d MMM yyyy", Locale.US).format(Date(t))
fun dateTime(t: Long): String = if (t <= 0) "—" else SimpleDateFormat("d MMM, HH:mm", Locale.US).format(Date(t))

// ---------------------------------------------------------------- markdown

@Composable
fun inlineText(text: String): AnnotatedString {
    val codeBg = MaterialTheme.colorScheme.surfaceContainerHigh
    val link = MaterialTheme.colorScheme.primary
    return remember(text, codeBg, link) {
        buildAnnotatedString {
            for (s in Markdown.spans(text)) when (s) {
                is Markdown.Span.Text -> withStyle(SpanStyle(
                    fontWeight = if (s.bold) FontWeight.SemiBold else null,
                    fontStyle = if (s.italic) FontStyle.Italic else null,
                    fontFamily = if (s.code) FontFamily.Monospace else null,
                    background = if (s.code) codeBg else androidx.compose.ui.graphics.Color.Unspecified,
                )) { append(s.text) }
                is Markdown.Span.Link -> {
                    pushStringAnnotation("url", s.url)
                    withStyle(SpanStyle(color = link, textDecoration = TextDecoration.Underline)) { append(s.text) }
                    pop()
                }
            }
        }
    }
}

@Composable
fun Rich(text: String, style: TextStyle = MaterialTheme.typography.bodyLarge, modifier: Modifier = Modifier) {
    val uri = LocalUriHandler.current
    val a = inlineText(text)
    ClickableText(a, modifier = modifier, style = style.copy(color = MaterialTheme.colorScheme.onSurface)) { off ->
        a.getStringAnnotations("url", off, off).firstOrNull()?.let { runCatching { uri.openUri(it.item) } }
    }
}

@Composable
fun MarkdownView(md: String, modifier: Modifier = Modifier, body: TextStyle = MaterialTheme.typography.bodyLarge) {
    val blocks = remember(md) { Markdown.parse(md) }
    Column(modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        for (b in blocks) when (b) {
            is MdBlock.Heading -> Text(b.text, modifier = Modifier.padding(top = if (b.level <= 2) 10.dp else 4.dp),
                style = when (b.level) { 1 -> MaterialTheme.typography.headlineSmall; 2 -> MaterialTheme.typography.titleLarge; else -> MaterialTheme.typography.titleMedium })
            is MdBlock.Paragraph -> Rich(b.text, body)
            is MdBlock.Bullet -> Row(Modifier.padding(start = (b.indent * 16).dp)) {
                Text(if (b.number != null) "${b.number}." else "•", style = body, modifier = Modifier.widthIn(min = 22.dp),
                    color = MaterialTheme.colorScheme.secondary)
                Rich(b.text, body)
            }
            is MdBlock.Quote -> Row(Modifier.fillMaxWidth()) {
                Box(Modifier.width(3.dp).height(24.dp).background(MaterialTheme.colorScheme.secondary))
                Spacer(Modifier.width(10.dp))
                Rich(b.text, body.copy(fontStyle = FontStyle.Italic))
            }
            is MdBlock.Code -> Surface(color = MaterialTheme.colorScheme.surfaceContainerHigh, shape = RoundedCornerShape(8.dp)) {
                Text(b.text, fontFamily = FontFamily.Monospace, style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.horizontalScroll(rememberScrollState()).padding(12.dp))
            }
            is MdBlock.Table -> TableView(b)
            MdBlock.Rule -> HorizontalDivider(Modifier.padding(vertical = 6.dp))
        }
    }
}

@Composable
private fun TableView(t: MdBlock.Table) {
    val line = MaterialTheme.colorScheme.outlineVariant
    Column(Modifier.horizontalScroll(rememberScrollState()).border(1.dp, line, RoundedCornerShape(6.dp))) {
        val cols = maxOf(t.header.size, t.rows.maxOfOrNull { it.size } ?: 0)
        @Composable fun row(cells: List<String>, header: Boolean) = Row(
            Modifier.background(if (header) MaterialTheme.colorScheme.surfaceContainerHigh else MaterialTheme.colorScheme.surface)
        ) {
            for (i in 0 until cols) Box(Modifier.width(150.dp).padding(8.dp)) {
                Rich(cells.getOrElse(i) { "" }, if (header) MaterialTheme.typography.labelLarge else MaterialTheme.typography.bodyMedium)
            }
        }
        row(t.header, true)
        t.rows.forEach { HorizontalDivider(color = line); row(it, false) }
    }
}

// ---------------------------------------------------------------- small building blocks

@Composable
fun SectionTitle(text: String, modifier: Modifier = Modifier) =
    Text(text.uppercase(), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.secondary,
        modifier = modifier.padding(top = 18.dp, bottom = 6.dp))

@Composable
fun InfoCard(modifier: Modifier = Modifier, onClick: (() -> Unit)? = null, content: @Composable () -> Unit) {
    val m = modifier.fillMaxWidth().let { if (onClick != null) it.clickable(onClick = onClick) else it }
    Card(m, colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shape = RoundedCornerShape(14.dp)) {
        Column(Modifier.padding(16.dp)) { content() }
    }
}

@Composable
fun Muted(text: String, modifier: Modifier = Modifier) =
    Text(text, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = modifier)

@Composable
fun EmptyState(title: String, body: String) {
    Column(Modifier.fillMaxWidth().padding(vertical = 28.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(title, style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(4.dp))
        Muted(body)
    }
}

@Composable
fun Busy(text: String) = Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 8.dp)) {
    CircularProgressIndicator(Modifier.size(18.dp), strokeWidth = 2.dp)
    Spacer(Modifier.width(10.dp))
    Muted(text)
}

@Composable
fun ErrorBox(message: String, onRetry: (() -> Unit)? = null, onDismiss: (() -> Unit)? = null) {
    Surface(color = MaterialTheme.colorScheme.errorContainer, shape = RoundedCornerShape(10.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp)) {
            Text(message, color = MaterialTheme.colorScheme.onErrorContainer, style = MaterialTheme.typography.bodyMedium)
            Row {
                if (onRetry != null) TextButton(onClick = onRetry) { Text("Try again") }
                if (onDismiss != null) TextButton(onClick = onDismiss) { Text("Dismiss") }
            }
        }
    }
}

@Composable
fun Progress(fraction: Float, modifier: Modifier = Modifier) =
    LinearProgressIndicator(progress = { fraction.coerceIn(0f, 1f) }, modifier = modifier.fillMaxWidth().height(6.dp),
        color = MaterialTheme.colorScheme.secondary, trackColor = MaterialTheme.colorScheme.surfaceContainerHigh)

@Composable
fun Chip(text: String, modifier: Modifier = Modifier) = Surface(
    color = MaterialTheme.colorScheme.secondaryContainer, shape = RoundedCornerShape(50), modifier = modifier
) { Text(text, style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
    color = MaterialTheme.colorScheme.onSecondaryContainer) }

// ---------------------------------------------------------------- app-wide dialogs

/** Shown when a request would exceed the monthly budget. Approves ONE request; never raises the budget. */
@Composable
fun BudgetDialogHost() {
    val app = app()
    val ask by app.mentor.budgetAsk.collectAsState()
    val a = ask ?: return
    AlertDialog(
        onDismissRequest = { app.mentor.dismissBudgetAsk() },
        title = { Text("Monthly AI budget reached") },
        text = {
            Text("Spent this month: ${inr(a.spentInr)} of ${inr(a.budgetInr.toDouble())} (estimate).\n" +
                "This request will cost about ${inr(a.estimateInr)}.\n\n" +
                "Allow just this one request? Your budget will not be changed. These are estimates; your provider's bill is the real number.")
        },
        confirmButton = { TextButton(onClick = a.retry) { Text("Allow once") } },
        dismissButton = { TextButton(onClick = { app.mentor.dismissBudgetAsk() }) { Text("Cancel") } },
    )
}

@Composable
fun MemoryReviewHost() {
    val app = app()
    val review by app.mentor.memoryReview.collectAsState()
    val r = review ?: return
    val keep = remember(r) { mutableStateListOf(*r.items.toTypedArray()) }
    val scope = rememberCoroutineScope()
    AlertDialog(
        onDismissRequest = { app.mentor.dismissMemoryReview() },
        title = { Text("Save to learning memory?") },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                Muted("Untick anything that's wrong. You can edit or delete memory later in Library → Memory.")
                Spacer(Modifier.height(8.dp))
                r.items.forEach { item: MemoryCandidate ->
                    Row(verticalAlignment = Alignment.Top) {
                        Checkbox(checked = item in keep, onCheckedChange = { if (it) keep.add(item) else keep.remove(item) })
                        Column(Modifier.padding(top = 12.dp)) {
                            Text(MemoryKind.label(item.kind), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.secondary)
                            Text(if (item.topic.isNotBlank()) "${item.topic}: ${item.text}" else item.text, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = { scope.launch { app.mentor.saveMemory(r.threadId, keep.toList()) } }) { Text("Save ${keep.size}") } },
        dismissButton = { TextButton(onClick = { app.mentor.dismissMemoryReview() }) { Text("Cancel") } },
    )
}
