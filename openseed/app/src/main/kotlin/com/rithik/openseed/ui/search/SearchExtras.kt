package com.rithik.openseed.ui.search

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.rithik.openseed.core.model.SearchResponse
import com.rithik.openseed.core.model.SourceOutcome
import com.rithik.openseed.core.source.BookCatalog
import com.rithik.openseed.core.source.CatalogEntry
import com.rithik.openseed.core.source.StoreLink

private fun open(ctx: Context, url: String) {
    runCatching { ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) }
}

/** One chip per provider: how many results it returned, or why it failed. */
@Composable
fun ProviderRow(resp: SearchResponse) {
    val all = resp.outcomes + listOfNotNull(resp.catalogOutcome)
    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        items(all, key = { it.source.id }) { o -> ProviderChip(o) }
    }
}

@Composable
private fun ProviderChip(o: SourceOutcome) {
    val cs = MaterialTheme.colorScheme
    val failed = o.error != null
    Surface(
        shape = RoundedCornerShape(50),
        color = when {
            failed -> cs.errorContainer
            o.count > 0 -> cs.secondaryContainer
            else -> cs.surfaceContainerHigh
        },
    ) {
        Row(Modifier.padding(horizontal = 10.dp, vertical = 5.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(if (failed) Icons.Rounded.ErrorOutline else Icons.Rounded.CheckCircle, null, Modifier.size(14.dp))
            Spacer(Modifier.width(5.dp))
            Text(
                o.source.name + if (failed) " · ${o.error?.take(24)}" else " · ${o.count}",
                style = MaterialTheme.typography.labelSmall,
            )
        }
    }
}

fun LazyListScope.catalogSection(entries: List<CatalogEntry>, query: String, primary: Boolean, onSearch: (String) -> Unit) {
    item(key = "catalog-header") {
        Column(Modifier.padding(top = 6.dp)) {
            Text(
                if (primary) "Found in the book catalog" else "Also in the book catalog",
                style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold,
            )
            Text(
                "Where “$query” can be legally read, borrowed or bought",
                style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
    items(entries.take(if (primary) 8 else 4), key = { "cat:" + it.pageUrl }) { e -> CatalogCard(e, onSearch) }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CatalogCard(e: CatalogEntry, onSearch: (String) -> Unit) {
    val ctx = LocalContext.current
    val cs = MaterialTheme.colorScheme
    Surface(onClick = { open(ctx, e.pageUrl) }, shape = RoundedCornerShape(20.dp), color = cs.surfaceContainerLow, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp)) {
            Row {
                Box(Modifier.size(width = 60.dp, height = 88.dp).clip(RoundedCornerShape(10.dp)).background(cs.surfaceContainerHighest), contentAlignment = Alignment.Center) {
                    Icon(Icons.AutoMirrored.Rounded.MenuBook, null, tint = cs.onSurfaceVariant)
                    if (e.coverUrl != null) AsyncImage(e.coverUrl, null, contentScale = ContentScale.Crop, modifier = Modifier.size(width = 60.dp, height = 88.dp))
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(e.title, style = MaterialTheme.typography.titleSmall, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    if (e.authors.isNotEmpty()) Text(e.authors.joinToString(), style = MaterialTheme.typography.bodySmall, color = cs.primary, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Text(
                        listOfNotNull(e.year?.toString(), "${e.editionCount} edition${if (e.editionCount == 1) "" else "s"}").joinToString(" · "),
                        style = MaterialTheme.typography.labelSmall, color = cs.onSurfaceVariant,
                    )
                    Spacer(Modifier.height(6.dp))
                    val (bg, fg) = when (e.access) {
                        CatalogEntry.Access.PUBLIC -> cs.primaryContainer to cs.onPrimaryContainer
                        CatalogEntry.Access.BORROWABLE -> cs.tertiaryContainer to cs.onTertiaryContainer
                        else -> cs.surfaceContainerHighest to cs.onSurfaceVariant
                    }
                    Surface(color = bg, contentColor = fg, shape = RoundedCornerShape(8.dp)) {
                        Text(e.access.label, style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                    }
                }
            }
            Spacer(Modifier.height(8.dp))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                e.links.forEach { l -> LinkChip(l) }
                if (e.access == CatalogEntry.Access.PUBLIC) {
                    AssistChip(onClick = { onSearch(e.title) }, label = { Text("Find torrent") })
                }
            }
        }
    }
}

@Composable
private fun LinkChip(l: StoreLink) {
    val ctx = LocalContext.current
    AssistChip(
        onClick = { open(ctx, l.url) },
        label = { Text(l.label, maxLines = 1) },
        trailingIcon = { Icon(Icons.AutoMirrored.Rounded.OpenInNew, null, Modifier.size(14.dp)) },
    )
}

/** Generic legal places to look when no source has a free copy. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LegalFinders(query: String) {
    Column(Modifier.fillMaxWidth()) {
        Text("Find “$query” legally", style = MaterialTheme.typography.titleSmall)
        Spacer(Modifier.height(6.dp))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            BookCatalog.legalFinders(query).forEach { LinkChip(it) }
        }
    }
}
