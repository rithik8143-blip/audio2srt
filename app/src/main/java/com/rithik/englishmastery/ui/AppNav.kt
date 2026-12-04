package com.rithik.englishmastery.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.rithik.englishmastery.R
import com.rithik.englishmastery.data.AppSettings
import com.rithik.englishmastery.ui.screens.*
import com.rithik.englishmastery.ui.theme.Palette
import kotlinx.coroutines.launch

private data class Tab(val route: String, val label: String, val icon: ImageVector? = null, val drawable: Int? = null)

private val tabs = listOf(
    Tab("home", "Today", icon = Icons.Filled.Home),
    Tab("learn", "Learn", drawable = R.drawable.ic_book),
    Tab("revision", "Revise", icon = Icons.Filled.Refresh),
    Tab("mistakes", "Mistakes", icon = Icons.Filled.Warning),
    Tab("progress", "Progress", drawable = R.drawable.ic_chart),
)

@Composable
fun AppNav() {
    val c = appContainer()
    val settings by c.settings.settings.collectAsState(initial = null as AppSettings?)
    val s = settings ?: return // wait for settings before choosing the start screen
    val start = remember { if (s.onboardingDone) "home" else "onboarding" }
    val nav = rememberNavController()
    val scope = rememberCoroutineScope()
    val entry by nav.currentBackStackEntryAsState()
    val route = entry?.destination?.route
    val go: (String) -> Unit = { r -> nav.navigate(r) { launchSingleTop = true } }
    val back: () -> Unit = { if (!nav.popBackStack()) nav.navigate("home") }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            if (route in tabs.map { it.route }) {
                NavigationBar(containerColor = Palette.Surface) {
                    tabs.forEach { t ->
                        NavigationBarItem(
                            selected = route == t.route,
                            onClick = { switchTab(nav, t.route) },
                            icon = {
                                if (t.icon != null) Icon(t.icon, contentDescription = t.label)
                                else Icon(painterResource(t.drawable!!), contentDescription = t.label)
                            },
                            label = { Text(t.label) },
                            colors = NavigationBarItemDefaults.colors(indicatorColor = Palette.GreenDeep),
                        )
                    }
                }
            }
        },
    ) { pad ->
        NavHost(nav, startDestination = start, modifier = Modifier.padding(pad)) {
            composable("onboarding") {
                OnboardingScreen(go) {
                    scope.launch { c.repository.startAsBeginner(); onMain { nav.navigate("home") { popUpTo("onboarding") { inclusive = true } } } }
                }
            }
            composable("placement") {
                PlacementScreen(go, onBack = back) {
                    nav.navigate("placement/result") { popUpTo(nav.graph.findStartDestination().id) { inclusive = true } }
                }
            }
            composable("placement/result") { PlacementResultScreen({ r -> if (r == "home") nav.navigate("home") { popUpTo(0) } else go(r) }, onBack = back) }
            composable("home") { DashboardScreen(go) }
            composable("learn") { LearnScreen(go) }
            composable("revision") { RevisionScreen(go) }
            composable("mistakes") { MistakesScreen(go) }
            composable("progress") { ProgressScreen(go) }
            composable("settings") {
                SettingsScreen(go, onBack = back) { nav.navigate("onboarding") { popUpTo(0) } }
            }
            composable("module/{m}") { e -> ModuleScreen(e.arguments?.getString("m") ?: "SENTENCE_CONSTRUCTION", go, back) }
            composable("lesson/{id}") { e -> LessonScreen(e.arguments?.getString("id").orEmpty(), go, back) }
            composable("practice/lesson/{id}") { e -> LessonPractice(e.arguments?.getString("id").orEmpty(), go, back) }
            composable("practice/lesson/{id}/{set}") { e -> LessonPractice(e.arguments?.getString("id").orEmpty(), go, back, e.arguments?.getString("set")?.toIntOrNull()) }
            composable("practice/rule/{id}") { e -> RulePractice(e.arguments?.getString("id").orEmpty(), go, back) }
            composable("practice/revision") { RevisionPractice(go, back) }
            composable("drills") { DrillsScreen(go, back) }
            composable("practice/drill/{id}") { e -> DrillPractice(e.arguments?.getString("id") ?: "ALL", go, back) }
            composable("practice/mistakes/{cat}") { e -> MistakePractice(e.arguments?.getString("cat") ?: "ALL", go, back) }
            composable("vocabulary") { VocabularyScreen(go, back) }
            composable("word/{w}") { e -> WordScreen(e.arguments?.getString("w").orEmpty(), back) }
            composable("topics") { TopicsScreen(back) }
            composable("listening") { ListeningScreen(go, back) }
            composable("listening/{id}") { e -> ListeningSessionScreen(e.arguments?.getString("id")?.toLongOrNull() ?: 0L, back) }
            composable("mistake/{id}") { e -> MistakeDetailScreen(e.arguments?.getString("id")?.toLongOrNull() ?: 0L, go, back) }
            composable("assessments") { AssessmentsScreen(go, back) }
            composable("assessment/{type}") { e -> AssessmentRun(e.arguments?.getString("type") ?: "WEEKLY", go, back) }
        }
    }
}

private fun switchTab(nav: NavHostController, route: String) {
    nav.navigate(route) {
        popUpTo(nav.graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
