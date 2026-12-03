package com.rithik.cutwise.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

private data class Tab(val route: String, val label: String, val icon: ImageVector)

private val tabs = listOf(
    Tab("home", "Home", Icons.Default.Home),
    Tab("projects", "Projects", Icons.AutoMirrored.Filled.List),
    Tab("settings", "Settings", Icons.Default.Settings),
)

object Routes {
    const val IMPORT = "import"
    fun analysis(id: String) = "analysis/$id"
    fun review(id: String) = "review/$id"
    fun export(id: String) = "export/$id"
}

/** Opens a project at the right screen for its state. */
fun NavHostController.openProject(id: String, ready: Boolean) = navigate(if (ready) Routes.review(id) else Routes.analysis(id))

@Composable
fun AppNav() {
    val nav = rememberNavController()
    val entry by nav.currentBackStackEntryAsState()
    val route = entry?.destination?.route
    Scaffold(
        bottomBar = {
            if (tabs.any { it.route == route }) NavigationBar(containerColor = CW.surface) {
                tabs.forEach { t ->
                    NavigationBarItem(
                        selected = route == t.route,
                        onClick = {
                            nav.navigate(t.route) {
                                popUpTo(nav.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true; restoreState = true
                            }
                        },
                        icon = { Icon(t.icon, contentDescription = t.label) },
                        label = { Text(t.label) },
                        colors = NavigationBarItemDefaults.colors(indicatorColor = CW.accent.copy(alpha = 0.18f)),
                    )
                }
            }
        },
        containerColor = CW.bg,
    ) { pad ->
        NavHost(nav, startDestination = "home", modifier = Modifier.padding(pad)) {
            composable("home") { HomeScreen(nav) }
            composable("projects") { ProjectsScreen(nav) }
            composable("settings") { SettingsScreen() }
            composable(Routes.IMPORT) { ImportScreen(nav) }
            composable("analysis/{id}", arguments = listOf(navArgument("id") { type = NavType.StringType })) { e ->
                AnalysisScreen(nav, e.arguments?.getString("id") ?: "")
            }
            composable("review/{id}", arguments = listOf(navArgument("id") { type = NavType.StringType })) {
                ReviewScreen(nav)
            }
            composable("export/{id}", arguments = listOf(navArgument("id") { type = NavType.StringType })) { e ->
                ExportScreen(nav, e.arguments?.getString("id") ?: "")
            }
        }
    }
}
