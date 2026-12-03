package com.rithik.openseed.ui

import android.Manifest
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.automirrored.rounded.LibraryBooks
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.testTagsAsResourceId
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.rithik.openseed.Incoming
import com.rithik.openseed.OpenSeedApp
import com.rithik.openseed.data.AppSettings
import com.rithik.openseed.ui.add.AddFlowHost
import com.rithik.openseed.ui.add.AddViewModel
import com.rithik.openseed.ui.components.appViewModel
import com.rithik.openseed.ui.detail.DetailScreen
import com.rithik.openseed.ui.downloads.DownloadsScreen
import com.rithik.openseed.ui.home.HomeScreen
import com.rithik.openseed.ui.library.LibraryScreen
import com.rithik.openseed.ui.search.SearchScreen
import com.rithik.openseed.ui.settings.SettingsScreen
import com.rithik.openseed.ui.theme.OpenSeedTheme

class MainActivity : ComponentActivity() {
    private val container get() = (application as OpenSeedApp).container

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        handleIntent(intent)
        val startTab = intent?.getStringExtra(EXTRA_TAB)
        setContent {
            val settings by container.settings.settings.collectAsState(initial = AppSettings())
            OpenSeedTheme(mode = settings.theme, dynamic = settings.dynamicColor) {
                AppRoot(startTab)
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        handleIntent(intent)
    }

    /** Magnet links, .torrent files and shared text from other apps. */
    private fun handleIntent(intent: Intent?) {
        intent ?: return
        val uri: Uri? = when (intent.action) {
            Intent.ACTION_VIEW -> intent.data
            Intent.ACTION_SEND -> if (Build.VERSION.SDK_INT >= 33) intent.getParcelableExtra(Intent.EXTRA_STREAM, Uri::class.java)
            else @Suppress("DEPRECATION") intent.getParcelableExtra(Intent.EXTRA_STREAM)
            else -> null
        }
        val text = intent.getStringExtra(Intent.EXTRA_TEXT)
        when {
            uri?.scheme == "magnet" -> container.offer(Incoming.Magnet(uri.toString()))
            uri != null && (uri.scheme == "content" || uri.scheme == "file") -> {
                val bytes = runCatching {
                    contentResolver.openInputStream(uri)?.use { it.readBytes() }
                }.getOrNull()
                if (bytes != null) container.offer(Incoming.TorrentBytes(bytes, uri.lastPathSegment))
            }
            text != null -> Regex("magnet:\\?[^\\s\"'<>]+").find(text)?.let { container.offer(Incoming.Magnet(it.value)) }
        }
        intent.action = null // handled once
    }

    companion object { const val EXTRA_TAB = "tab" }
}

private enum class Tab(val route: String, val label: String, val icon: ImageVector) {
    HOME("home", "Home", Icons.Rounded.Home),
    SEARCH("search", "Search", Icons.Rounded.Search),
    DOWNLOADS("downloads", "Downloads", Icons.Rounded.Download),
    LIBRARY("library", "Library", Icons.AutoMirrored.Rounded.LibraryBooks),
    SETTINGS("settings", "Settings", Icons.Rounded.Settings),
}

object Routes {
    fun search(query: String? = null, category: String? = null): String =
        "search?q=${Uri.encode(query.orEmpty())}&cat=${category.orEmpty()}"
    fun detail(id: String) = "detail/${Uri.encode(id)}"
}

@OptIn(ExperimentalComposeUiApi::class)
@Composable
private fun AppRoot(startTab: String?) {
    val nav = rememberNavController()
    val snackbar = remember { SnackbarHostState() }
    val addVm: AddViewModel = appViewModel { AddViewModel(it) }
    val container = (androidx.compose.ui.platform.LocalContext.current.applicationContext as OpenSeedApp).container
    val downloads by container.downloads.items.collectAsStateWithLifecycle()
    val activeCount = downloads.count { it.isActive }

    // Ask once for notification permission (progress + completion notifications).
    val notifLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { }
    LaunchedEffect(Unit) {
        if (Build.VERSION.SDK_INT >= 33) notifLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        container.downloads.ensureStarted()
    }
    LaunchedEffect(startTab) { if (startTab == "downloads" || startTab == "library") nav.navigateTab(startTab) }
    LaunchedEffect(Unit) {
        container.incoming.collect { inc ->
            container.consumed()
            addVm.prepareIncoming(inc)
        }
    }

    val backStack by nav.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route.orEmpty()
    val showBar = !currentRoute.startsWith("detail")

    Scaffold(
        snackbarHost = { SnackbarHost(snackbar) },
        bottomBar = {
            AnimatedVisibility(showBar, enter = slideInVertically { it } + fadeIn(), exit = slideOutVertically { it } + fadeOut()) {
                NavigationBar {
                    Tab.entries.forEach { tab ->
                        val selected = currentRoute.substringBefore('?') == tab.route
                        NavigationBarItem(
                            selected = selected,
                            onClick = { nav.navigateTab(tab.route) },
                            icon = {
                                if (tab == Tab.DOWNLOADS && activeCount > 0) {
                                    BadgedBox(badge = { Badge { Text("$activeCount") } }) { Icon(tab.icon, null) }
                                } else Icon(tab.icon, null)
                            },
                            label = { Text(tab.label, maxLines = 1, softWrap = false, style = androidx.compose.material3.MaterialTheme.typography.labelSmall.copy(letterSpacing = androidx.compose.ui.unit.TextUnit.Unspecified, fontSize = androidx.compose.ui.unit.TextUnit(10.5f, androidx.compose.ui.unit.TextUnitType.Sp))) },
                        )
                    }
                }
            }
        },
    ) { pad ->
        NavHost(
            nav, startDestination = "home", modifier = Modifier.padding(bottom = pad.calculateBottomPadding()).semantics { testTagsAsResourceId = true },
            enterTransition = { fadeIn() }, exitTransition = { fadeOut() },
        ) {
            composable("home") {
                HomeScreen(
                    onSearch = { q, cat -> nav.navigate(Routes.search(q, cat)) },
                    onOpen = { nav.navigate(Routes.detail(it)) },
                )
            }
            composable(
                "search?q={q}&cat={cat}",
                arguments = listOf(
                    navArgument("q") { type = NavType.StringType; defaultValue = "" },
                    navArgument("cat") { type = NavType.StringType; defaultValue = "" },
                ),
            ) { entry ->
                SearchScreen(
                    initialQuery = entry.arguments?.getString("q").orEmpty(),
                    initialCategory = entry.arguments?.getString("cat").orEmpty(),
                    onOpen = { nav.navigate(Routes.detail(it)) },
                )
            }
            composable(
                "detail/{id}",
                arguments = listOf(navArgument("id") { type = NavType.StringType }),
                enterTransition = { slideInHorizontally { it / 3 } + fadeIn() },
                popExitTransition = { slideOutHorizontally { it / 3 } + fadeOut() },
            ) { entry ->
                DetailScreen(
                    id = Uri.decode(entry.arguments?.getString("id").orEmpty()),
                    onBack = { nav.popBackStack() },
                    onOpen = { nav.navigate(Routes.detail(it)) },
                    onSearch = { q -> nav.navigate(Routes.search(q)) },
                    onDownload = { addVm.prepareResult(it) },
                )
            }
            composable("downloads") { DownloadsScreen(onAdd = { addVm.prepareIncoming(it) }) }
            composable("library") { LibraryScreen() }
            composable("settings") { SettingsScreen() }
        }
    }

    AddFlowHost(addVm, snackbar, onStarted = { nav.navigateTab("downloads") })
}

private fun NavHostController.navigateTab(route: String) {
    navigate(route) {
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
