package com.rithik.openseed.ui.library

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.webkit.MimeTypeMap
import android.widget.Toast
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.InsertDriveFile
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.VideoLibrary
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.rithik.openseed.OpenSeedApp
import com.rithik.openseed.core.model.Category
import com.rithik.openseed.core.torrent.FileSafety
import com.rithik.openseed.download.DownloadItem
import com.rithik.openseed.engine.FileSnapshot
import com.rithik.openseed.ui.components.EmptyState
import com.rithik.openseed.ui.components.categoryIcon
import com.rithik.openseed.ui.components.formatBytes
import java.io.File
import java.text.DateFormat
import java.util.Date

@Composable
fun LibraryScreen() {
    val ctx = LocalContext.current
    val controller = (ctx.applicationContext as OpenSeedApp).container.downloads
    val all by controller.items.collectAsStateWithLifecycle()
    val done = all.filter { it.isComplete && (!it.entity.removed || it.contentFile.exists()) }
    var filter by remember { mutableStateOf<Category?>(null) }
    var pendingOpen by remember { mutableStateOf<File?>(null) }
    var toDelete by remember { mutableStateOf<DownloadItem?>(null) }
    val cats = done.map { cat(it) }.distinct()
    val shown = done.filter { filter == null || cat(it) == filter }

    LazyColumn(
        Modifier.fillMaxSize().statusBarsPadding(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        item {
            Text("Library", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text("${done.size} completed · ${formatBytes(done.sumOf { it.entity.totalBytes })}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        if (cats.size > 1) item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item { FilterChip(filter == null, { filter = null }, label = { Text("All") }) }
                items(cats) { c -> FilterChip(filter == c, { filter = if (filter == c) null else c }, label = { Text(c.label) }, leadingIcon = { Icon(categoryIcon(c), null, Modifier.size(16.dp)) }) }
            }
        }
        if (done.isEmpty()) item { EmptyState(Icons.Rounded.VideoLibrary, "Nothing here yet", "Finished downloads appear here. Tap a file to open it with any installed app.") }
        items(shown, key = { it.hash }) { d ->
            LibraryCard(
                d, files = { controller.files(d) },
                onOpen = { f -> if (FileSafety.ext(f.name) in FileSafety.executableExt) pendingOpen = f else open(ctx, f) },
                onShare = { f -> share(ctx, f) },
                onDelete = { toDelete = d },
            )
        }
    }

    pendingOpen?.let { f ->
        AlertDialog(
            onDismissRequest = { pendingOpen = null },
            title = { Text("Open a program file?") },
            text = { Text("“${f.name}” is an executable or installer. Only open it if you trust the source and expected a program.") },
            confirmButton = { TextButton(onClick = { pendingOpen = null; open(ctx, f) }) { Text("Open anyway") } },
            dismissButton = { TextButton(onClick = { pendingOpen = null }) { Text("Cancel") } },
        )
    }
    toDelete?.let { d ->
        AlertDialog(
            onDismissRequest = { toDelete = null },
            title = { Text("Delete from device?") },
            text = { Text("“${d.name}” and its files (${formatBytes(d.entity.totalBytes)}) will be deleted.") },
            confirmButton = { TextButton(onClick = { controller.remove(d, deleteFiles = true); toDelete = null }) { Text("Delete") } },
            dismissButton = { TextButton(onClick = { toDelete = null }) { Text("Cancel") } },
        )
    }
}

private fun cat(d: DownloadItem) = runCatching { Category.valueOf(d.entity.category) }.getOrDefault(Category.OTHER)

@Composable
private fun LibraryCard(d: DownloadItem, files: () -> List<FileSnapshot>, onOpen: (File) -> Unit, onShare: (File) -> Unit, onDelete: () -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    // Listing files touches the disk: do it once per item, not on every progress tick.
    val list = remember(d.hash, d.entity.completedAt) { files().filter { it.selected } }
    Surface(onClick = {
        // Single-file downloads open directly; folders expand.
        val single = list.singleOrNull()
        if (single != null) onOpen(File(single.absolutePath)) else expanded = !expanded
    }, shape = RoundedCornerShape(20.dp), color = MaterialTheme.colorScheme.surfaceContainerLow, modifier = Modifier.fillMaxWidth().animateContentSize()) {
        Column(Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(categoryIcon(cat(d)), null, tint = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(d.name, style = MaterialTheme.typography.titleSmall, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    val date = d.entity.completedAt?.let { DateFormat.getDateInstance(DateFormat.MEDIUM).format(Date(it)) }
                    Text(listOfNotNull(formatBytes(d.entity.totalBytes), date, d.entity.sourceName).joinToString(" · "), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                IconButton(onClick = onDelete) { Icon(Icons.Rounded.Delete, "Delete") }
            }
            if (list.isEmpty() && !d.contentFile.exists()) {
                Text("Files not found — they may have been moved or deleted.", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.error)
            }
            if (expanded) {
                Spacer(Modifier.height(6.dp))
                list.forEach { f ->
                    val file = File(f.absolutePath)
                    Row(Modifier.fillMaxWidth().padding(vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.AutoMirrored.Rounded.InsertDriveFile, null, Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(Modifier.width(8.dp))
                        TextButton(onClick = { onOpen(file) }, modifier = Modifier.weight(1f)) {
                            Text(f.path.substringAfter('/'), maxLines = 2, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.bodySmall, modifier = Modifier.fillMaxWidth())
                        }
                        Text(formatBytes(f.size), style = MaterialTheme.typography.labelSmall)
                        IconButton(onClick = { onShare(file) }) { Icon(Icons.Rounded.Share, "Share", Modifier.size(18.dp)) }
                    }
                }
            }
        }
    }
}

private fun mime(f: File): String =
    MimeTypeMap.getSingleton().getMimeTypeFromExtension(FileSafety.ext(f.name)) ?: when (FileSafety.ext(f.name)) {
        "m4b" -> "audio/mp4"
        "epub" -> "application/epub+zip"
        "mkv" -> "video/x-matroska"
        "srt" -> "text/plain"
        else -> "*/*"
    }

private fun uriFor(ctx: Context, f: File) = FileProvider.getUriForFile(ctx, ctx.packageName + ".files", f)

private fun open(ctx: Context, f: File) {
    if (!f.exists()) { Toast.makeText(ctx, "File not found", Toast.LENGTH_SHORT).show(); return }
    val i = Intent(Intent.ACTION_VIEW).setDataAndType(uriFor(ctx, f), mime(f)).addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    try { ctx.startActivity(Intent.createChooser(i, "Open with")) } catch (_: ActivityNotFoundException) {
        Toast.makeText(ctx, "No app can open this file type", Toast.LENGTH_SHORT).show()
    }
}

private fun share(ctx: Context, f: File) {
    if (!f.exists()) return
    val i = Intent(Intent.ACTION_SEND).setType(mime(f)).putExtra(Intent.EXTRA_STREAM, uriFor(ctx, f)).addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    runCatching { ctx.startActivity(Intent.createChooser(i, "Share")) }
}
