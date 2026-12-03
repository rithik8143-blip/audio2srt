package com.rithik.productivity.ui

import android.Manifest
import android.net.Uri
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.DateRange
import androidx.compose.material.icons.rounded.Insights
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.rithik.productivity.AppContainer
import com.rithik.productivity.ProductivityApp
import com.rithik.productivity.core.model.PeriodType
import com.rithik.productivity.data.AppSettings
import com.rithik.productivity.ui.detail.DetailScreen
import com.rithik.productivity.ui.detail.DetailViewModel
import com.rithik.productivity.ui.editor.EditorScreen
import com.rithik.productivity.ui.editor.EditorViewModel
import com.rithik.productivity.ui.history.HistoryScreen
import com.rithik.productivity.ui.history.HistoryViewModel
import com.rithik.productivity.ui.settings.ArchivedScreen
import com.rithik.productivity.ui.settings.ArchivedViewModel
import com.rithik.productivity.ui.settings.SettingsScreen
import com.rithik.productivity.ui.settings.SettingsViewModel
import com.rithik.productivity.ui.tasks.PeriodScreen
import com.rithik.productivity.ui.tasks.PeriodViewModel
import com.rithik.productivity.ui.theme.DarkTokens
import com.rithik.productivity.ui.theme.LightTokens
import com.rithik.productivity.ui.theme.ProductivityTheme
import com.rithik.productivity.ui.theme.Tokens
import com.rithik.productivity.data.ThemeMode
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.time.LocalDate

class MainActivity : ComponentActivity() {
    private val container: AppContainer get() = (application as ProductivityApp).container

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        applyBars(dark = true)

        // Period reconciliation never depends only on a timer: it runs on every start/resume, and the
        // loop below only catches midnight while the app stays open.
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                refreshNow(force = true)
                while (true) {
                    delay(30_000)
                    refreshNow(force = false)
                }
            }
        }

        setContent {
            val settings by container.settings.settings.collectAsStateWithLifecycle(AppSettings())
            val dark = settings.theme == ThemeMode.DARK || (settings.theme == ThemeMode.SYSTEM && androidx.compose.foundation.isSystemInDarkTheme())
            DisposableEffect(dark) { applyBars(dark); onDispose { } }
            ProductivityTheme(settings.theme) { AppNav(container) }
        }
    }

    private suspend fun refreshNow(force: Boolean) {
        val now = container.time.now()
        val zone = container.time.zone()
        val dayChanged = LocalDate.ofInstant(now, zone) != LocalDate.ofInstant(container.now.value, zone)
        if (force || dayChanged) runCatching { container.repository.reconcile() }
        container.now.value = now
    }

    private fun applyBars(dark: Boolean) {
        val bg = (if (dark) DarkTokens.background else LightTokens.background).toArgb()
        enableEdgeToEdge(
            statusBarStyle = if (dark) SystemBarStyle.dark(bg) else SystemBarStyle.light(bg, bg),
            navigationBarStyle = if (dark) SystemBarStyle.dark(bg) else SystemBarStyle.light(bg, bg),
        )
    }
}

private inline fun <reified VM : androidx.lifecycle.ViewModel> factory(crossinline create: () -> VM) =
    viewModelFactory { initializer { create() } }

private object Routes {
    const val HOME = "home"
    const val EDITOR = "editor/{type}?def={def}"
    const val DETAIL = "task/{id}"
    const val HISTORY = "history/{type}"
    const val SETTINGS = "settings"
    const val ARCHIVED = "archived"
    fun editor(type: PeriodType, def: String? = null) = "editor/${type.name}" + (def?.let { "?def=${Uri.encode(it)}" } ?: "")
    fun detail(id: String) = "task/${Uri.encode(id)}"
    fun history(type: PeriodType) = "history/${type.name}"
}

@Composable
fun AppNav(container: AppContainer) {
    val nav = rememberNavController()
    val context = LocalContext.current
    val permission = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { }
    val askNotifications = {
        if (Build.VERSION.SDK_INT >= 33 &&
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != android.content.pm.PackageManager.PERMISSION_GRANTED
        ) permission.launch(Manifest.permission.POST_NOTIFICATIONS)
    }
    var tab by rememberSaveable { mutableIntStateOf(0) }

    NavHost(nav, startDestination = Routes.HOME) {
        composable(Routes.HOME) {
            HomeScaffold(
                container, tab, onTab = { tab = it },
                onAdd = { nav.navigate(Routes.editor(it)) },
                onOpen = { nav.navigate(Routes.detail(it)) },
                onHistory = { nav.navigate(Routes.history(it)) },
                onSettings = { nav.navigate(Routes.SETTINGS) },
            )
        }
        composable(
            Routes.EDITOR,
            arguments = listOf(navArgument("type") { type = NavType.StringType }, navArgument("def") { type = NavType.StringType; nullable = true; defaultValue = null }),
        ) { entry ->
            val type = PeriodType.valueOf(entry.arguments?.getString("type") ?: "DAILY")
            val def = entry.arguments?.getString("def")
            val vm: EditorViewModel = viewModel(factory = factory { EditorViewModel(type, def, container) })
            EditorScreen(vm, type, onClose = { nav.popBackStack() }, requestNotificationPermission = askNotifications)
        }
        composable(Routes.DETAIL, arguments = listOf(navArgument("id") { type = NavType.StringType })) { entry ->
            val id = entry.arguments?.getString("id").orEmpty()
            val vm: DetailViewModel = viewModel(factory = factory { DetailViewModel(id, container) })
            DetailScreen(vm, onBack = { nav.popBackStack() }, onEdit = { item, type -> nav.navigate(Routes.editor(type, item.definitionId)) })
        }
        composable(Routes.HISTORY, arguments = listOf(navArgument("type") { type = NavType.StringType })) { entry ->
            val type = PeriodType.valueOf(entry.arguments?.getString("type") ?: "DAILY")
            val vm: HistoryViewModel = viewModel(factory = factory { HistoryViewModel(type, container) })
            HistoryScreen(vm, onBack = { nav.popBackStack() }, onOpen = { nav.navigate(Routes.detail(it.recordId)) })
        }
        composable(Routes.SETTINGS) {
            val vm: SettingsViewModel = viewModel(factory = factory { SettingsViewModel(container) })
            SettingsScreen(vm, onBack = { nav.popBackStack() }, onArchived = { nav.navigate(Routes.ARCHIVED) })
        }
        composable(Routes.ARCHIVED) {
            val vm: ArchivedViewModel = viewModel(factory = factory { ArchivedViewModel(container) })
            ArchivedScreen(vm, onBack = { nav.popBackStack() })
        }
    }
}

private data class TabSpec(val type: PeriodType, val label: String, val icon: androidx.compose.ui.graphics.vector.ImageVector)

private val TABS = listOf(
    TabSpec(PeriodType.DAILY, "Daily", Icons.Rounded.WbSunny),
    TabSpec(PeriodType.WEEKLY, "Weekly", Icons.Rounded.DateRange),
    TabSpec(PeriodType.MONTHLY, "Monthly", Icons.Rounded.CalendarMonth),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeScaffold(
    container: AppContainer,
    tab: Int,
    onTab: (Int) -> Unit,
    onAdd: (PeriodType) -> Unit,
    onOpen: (String) -> Unit,
    onHistory: (PeriodType) -> Unit,
    onSettings: () -> Unit,
) {
    val snackbar = remember { SnackbarHostState() }
    // One independent ViewModel (and task list) per period type.
    val vms = TABS.map { spec -> viewModel<PeriodViewModel>(key = "period-${spec.type}", factory = factory { PeriodViewModel(spec.type, container) }) }
    val current = TABS[tab]
    Scaffold(
        containerColor = Tokens.colors.background,
        snackbarHost = { SnackbarHost(snackbar) },
        topBar = {
            TopAppBar(
                title = { Text("Productivity", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, color = Tokens.colors.textSecondary) },
                actions = {
                    IconButton(onClick = { onHistory(current.type) }, modifier = Modifier.testTag("open-history")) { Icon(Icons.Rounded.Insights, "History and statistics") }
                    IconButton(onClick = onSettings, modifier = Modifier.testTag("open-settings")) { Icon(Icons.Rounded.Settings, "Settings") }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Tokens.colors.background),
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { onAdd(current.type) }, containerColor = Tokens.colors.accent, contentColor = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.testTag("fab-add"),
            ) { Icon(Icons.Rounded.Add, "Add task") }
        },
        bottomBar = {
            NavigationBar(containerColor = Tokens.colors.surface) {
                TABS.forEachIndexed { i, spec ->
                    NavigationBarItem(
                        selected = i == tab, onClick = { onTab(i) },
                        icon = { Icon(spec.icon, null) }, label = { Text(spec.label) },
                        modifier = Modifier.testTag("tab-${spec.label.lowercase()}"),
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Tokens.colors.accent, selectedTextColor = Tokens.colors.accent,
                            indicatorColor = Tokens.colors.accent.copy(alpha = 0.16f),
                            unselectedIconColor = Tokens.colors.textSecondary, unselectedTextColor = Tokens.colors.textSecondary,
                        ),
                    )
                }
            }
        },
    ) { pad ->
        AnimatedContent(tab, transitionSpec = { fadeIn() togetherWith fadeOut() }, label = "tab") { t ->
            PeriodScreen(
                vm = vms[t], snackbar = snackbar,
                onAdd = { onAdd(TABS[t].type) }, onOpen = { onOpen(it.recordId) },
                contentPadding = pad,
            )
        }
    }
}
