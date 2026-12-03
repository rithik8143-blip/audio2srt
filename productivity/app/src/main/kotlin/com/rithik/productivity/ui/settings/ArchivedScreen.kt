package com.rithik.productivity.ui.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import com.rithik.productivity.AppContainer
import com.rithik.productivity.core.model.TaskDefinition
import com.rithik.productivity.ui.components.AppCard
import com.rithik.productivity.ui.components.EmptyState
import com.rithik.productivity.ui.theme.Tokens
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ArchivedViewModel(private val c: AppContainer) : ViewModel() {
    val archived = c.repository.observeArchived().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)
    fun restore(id: String) = viewModelScope.launch { c.repository.unarchiveTask(id) }
    fun delete(id: String) = viewModelScope.launch { c.repository.deleteTask(id) }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArchivedScreen(vm: ArchivedViewModel, onBack: () -> Unit) {
    val list by vm.archived.collectAsStateWithLifecycle()
    var toDelete by remember { mutableStateOf<TaskDefinition?>(null) }
    Scaffold(
        containerColor = Tokens.colors.background,
        topBar = {
            TopAppBar(
                title = { Text("Archived tasks") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Rounded.ArrowBack, "Back") } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Tokens.colors.background),
            )
        },
    ) { pad ->
        val items = list
        if (items != null && items.isEmpty()) {
            EmptyState("No archived tasks", "Archived tasks stop appearing in new periods but keep their history.", Modifier.padding(pad))
        } else LazyColumn(
            Modifier.fillMaxSize().padding(pad),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            items(items.orEmpty(), key = { it.id }) { d ->
                AppCard(Modifier.fillMaxWidth()) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(d.title, style = MaterialTheme.typography.titleMedium)
                            Text(d.periodType.name.lowercase().replaceFirstChar { it.uppercase() }, style = MaterialTheme.typography.bodySmall, color = Tokens.colors.textSecondary)
                        }
                        TextButton(onClick = { vm.restore(d.id) }) { Text("Restore") }
                        TextButton(onClick = { toDelete = d }) { Text("Delete", color = Tokens.colors.danger) }
                    }
                }
            }
        }
    }
    toDelete?.let { d ->
        AlertDialog(
            onDismissRequest = { toDelete = null },
            title = { Text("Delete “${d.title}”?") },
            text = { Text("It is removed from this list. Past records that mention it stay in your history.") },
            confirmButton = { TextButton(onClick = { vm.delete(d.id); toDelete = null }) { Text("Delete", color = Tokens.colors.danger) } },
            dismissButton = { TextButton(onClick = { toDelete = null }) { Text("Cancel") } },
            containerColor = Tokens.colors.surface,
        )
    }
}
