package com.rithik.academy.ui

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

enum class Tab(val route: String, val label: String, val icon: ImageVector) {
    LEARN("learn", "Learn", Icons.Filled.Home),
    BUSINESS("business", "Business", Icons.Filled.Build),
    LIBRARY("library", "Library", Icons.Filled.Search),
    ANALYTICS("analytics", "Analytics", Icons.Filled.DateRange),
    GOALS("goals", "Goals", Icons.Filled.Star),
    RESOURCES("resources", "Resources", Icons.Filled.Info),
}

@Composable
fun AcademyRoot() {
    val nav = rememberNavController()
    val entry by nav.currentBackStackEntryAsState()
    val route = entry?.destination?.route
    Scaffold(
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            if (Tab.values().any { it.route == route }) NavigationBar {
                Tab.values().forEach { t ->
                    NavigationBarItem(
                        selected = route == t.route,
                        onClick = {
                            nav.navigate(t.route) {
                                popUpTo(Tab.LEARN.route) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(t.icon, contentDescription = t.label) },
                        label = { Text(t.label, maxLines = 1, style = MaterialTheme.typography.labelSmall) },
                    )
                }
            }
        },
    ) { pad ->
        NavHost(nav, startDestination = Tab.LEARN.route, modifier = Modifier.padding(pad)) {
            composable(Tab.LEARN.route) { LearnHome(nav) }
            composable(Tab.BUSINESS.route) { BusinessHome(nav) }
            composable(Tab.LIBRARY.route) { LibraryScreen(nav) }
            composable(Tab.ANALYTICS.route) { AnalyticsScreen(nav) }
            composable(Tab.GOALS.route) { GoalsScreen(nav) }
            composable(Tab.RESOURCES.route) { ResourcesScreen(nav) }
            composable("settings") { SettingsScreen(nav) }
            composable("memory") { MemoryScreen(nav) }
            composable("archive") { ArchiveScreen(nav) }
            composable("session") { SessionScreen(nav) }
            composable("audit") { AuditScreen(nav) }
            composable("glossary") { GlossaryScreen(nav) }
            composable("calculators") { CalculatorsScreen(nav) }
            composable("simulations") { SimulationsScreen(nav) }
            composable("templates") { TemplatesScreen(nav) }
            composable("revision") { RevisionScreen(nav) }
            composable("level/{n}", listOf(navArgument("n") { type = NavType.IntType })) {
                LevelScreen(nav, it.arguments!!.getInt("n"))
            }
            composable("chapter/{l}/{c}", listOf(navArgument("l") { type = NavType.IntType }, navArgument("c") { type = NavType.IntType })) {
                ChapterScreen(nav, it.arguments!!.getInt("l"), it.arguments!!.getInt("c"))
            }
            composable("lesson/{key}") { ReaderScreen(nav, it.arguments!!.getString("key")!!) }
            composable("quiz/{kind}/{l}/{c}?lesson={lesson}", listOf(navArgument("l") { type = NavType.IntType }, navArgument("c") { type = NavType.IntType },
                navArgument("lesson") { type = NavType.IntType; defaultValue = 0 })) {
                QuizScreen(nav, it.arguments!!.getString("kind")!!, it.arguments!!.getInt("l"), it.arguments!!.getInt("c"), it.arguments!!.getInt("lesson"))
            }
            composable("socratic/{l}/{c}", listOf(navArgument("l") { type = NavType.IntType }, navArgument("c") { type = NavType.IntType })) {
                SocraticScreen(nav, it.arguments!!.getInt("l"), it.arguments!!.getInt("c"))
            }
            composable("case/{l}/{c}?i={i}", listOf(navArgument("l") { type = NavType.IntType }, navArgument("c") { type = NavType.IntType },
                navArgument("i") { type = NavType.IntType; defaultValue = 0 })) {
                CaseScreen(nav, it.arguments!!.getInt("l"), it.arguments!!.getInt("c"), it.arguments!!.getInt("i"))
            }
            composable("assignment/{l}/{c}?i={i}", listOf(navArgument("l") { type = NavType.IntType }, navArgument("c") { type = NavType.IntType },
                navArgument("i") { type = NavType.IntType; defaultValue = 0 })) {
                AssignmentScreen(nav, it.arguments!!.getInt("l"), it.arguments!!.getInt("c"), it.arguments!!.getInt("i"))
            }
            composable("inquiry/{l}/{c}", listOf(navArgument("l") { type = NavType.IntType }, navArgument("c") { type = NavType.IntType })) {
                InquiryScreen(nav, it.arguments!!.getInt("l"), it.arguments!!.getInt("c"))
            }
            composable("sim/{id}") { SimulationScreen(nav, it.arguments!!.getString("id")!!) }
            composable("concept/{id}") { ConceptScreen(nav, it.arguments!!.getString("id")!!) }
            composable("calc/{id}") { CalculatorScreen(nav, it.arguments!!.getString("id")!!) }
            composable("chat/{id}", listOf(navArgument("id") { type = NavType.LongType })) {
                ArchivedChatScreen(nav, it.arguments!!.getLong("id"))
            }
            composable("oldlesson/{id}", listOf(navArgument("id") { type = NavType.LongType })) {
                ArchivedLessonScreen(nav, it.arguments!!.getLong("id"))
            }
            composable("project/{id}", listOf(navArgument("id") { type = NavType.LongType })) {
                ProjectScreen(nav, it.arguments!!.getLong("id"))
            }
            composable("doc/{id}", listOf(navArgument("id") { type = NavType.LongType })) {
                DocScreen(nav, it.arguments!!.getLong("id"))
            }
            composable("reader/{id}", listOf(navArgument("id") { type = NavType.LongType })) {
                DocumentReaderScreen(nav, it.arguments!!.getLong("id"))
            }
            composable("note/{id}?ref={ref}&project={project}", listOf(
                navArgument("id") { type = NavType.LongType },
                navArgument("ref") { type = NavType.StringType; nullable = true; defaultValue = null },
                navArgument("project") { type = NavType.LongType; defaultValue = -1L },
            )) {
                val a = it.arguments!!
                NoteScreen(nav, a.getLong("id"), a.getString("ref"), a.getLong("project").takeIf { v -> v > 0 })
            }
        }
    }
}

/** Standard page: top bar (back arrow on detail pages, settings gear on tabs) and a body. */
@Composable
fun Page(
    title: String,
    nav: NavHostController,
    back: Boolean = true,
    actions: @Composable RowScope.() -> Unit = {},
    bottomBar: @Composable () -> Unit = {},
    content: @Composable (PaddingValues) -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                navigationIcon = {
                    if (back) IconButton(onClick = { nav.popBackStack() }) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") }
                },
                actions = {
                    actions()
                    if (!back) IconButton(onClick = { nav.navigate("settings") }) { Icon(Icons.Filled.Settings, "Settings") }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background),
            )
        },
        bottomBar = bottomBar,
        contentWindowInsets = if (back) WindowInsets.navigationBars else WindowInsets(0, 0, 0, 0),
        modifier = Modifier.imePadding(),
    ) { pad -> content(pad) }
}

/** Page with a single scrolling column — most screens. */
@Composable
fun ScrollPage(
    title: String,
    nav: NavHostController,
    back: Boolean = true,
    actions: @Composable RowScope.() -> Unit = {},
    content: @Composable ColumnScope.() -> Unit,
) = Page(title, nav, back, actions) { pad ->
    Column(
        Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 18.dp, vertical = 4.dp),
        content = { content(); androidx.compose.foundation.layout.Spacer(Modifier.padding(bottom = 24.dp)) },
    )
}
