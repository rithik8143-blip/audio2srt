package com.rithik.englishmastery.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Column
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.HorizontalDivider
import androidx.compose.ui.unit.dp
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

private data class Tab(val route: String, val label: String, val icon: ImageVector? = null, val drawable: Int? = null, val selectedIcon: ImageVector? = null)

private val tabs = listOf(
    Tab("home", "Today", icon = Icons.Outlined.Home, selectedIcon = Icons.Rounded.Home),
    Tab("learn", "Learn", drawable = R.drawable.ic_book),
    Tab("revision", "Revise", icon = Icons.Rounded.Refresh),
    Tab("mistakes", "Mistakes", icon = Icons.Outlined.Edit, selectedIcon = Icons.Rounded.Edit),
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
                Column {
                    HorizontalDivider(thickness = 1.dp, color = Palette.Border)
                    NavigationBar(containerColor = Palette.Surface, tonalElevation = 0.dp) {
                        tabs.forEach { t ->
                            val selected = route == t.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = { switchTab(nav, t.route) },
                                icon = {
                                    val v = if (selected) t.selectedIcon ?: t.icon else t.icon
                                    if (v != null) Icon(v, contentDescription = t.label)
                                    else Icon(painterResource(t.drawable!!), contentDescription = t.label)
                                },
                                label = { Text(t.label, style = MaterialTheme.typography.labelMedium) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = Palette.Green,
                                    selectedTextColor = Palette.Text,
                                    indicatorColor = Palette.GreenDeep,
                                    unselectedIconColor = Palette.TextFaint,
                                    unselectedTextColor = Palette.TextFaint,
                                ),
                            )
                        }
                    }
                }
            }
        },
    ) { pad ->
        NavHost(
            nav, startDestination = start, modifier = Modifier.padding(pad),
            enterTransition = { fadeIn(tween(260)) + slideInVertically(tween(320)) { it / 24 } },
            exitTransition = { fadeOut(tween(180)) },
            popEnterTransition = { fadeIn(tween(240)) },
            popExitTransition = { fadeOut(tween(180)) + slideOutVertically(tween(260)) { it / 24 } },
        ) {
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
