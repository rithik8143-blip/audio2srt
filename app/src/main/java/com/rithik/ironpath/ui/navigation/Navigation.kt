package com.rithik.ironpath.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.rithik.ironpath.AppContainer
import com.rithik.ironpath.IronPathApp
import com.rithik.ironpath.ui.exercises.ExerciseDetailScreen
import com.rithik.ironpath.ui.exercises.ExerciseLibraryScreen
import com.rithik.ironpath.ui.home.HomeScreen
import com.rithik.ironpath.ui.nutrition.NutritionScreen
import com.rithik.ironpath.ui.onboarding.OnboardingScreen
import com.rithik.ironpath.ui.profile.ProfileScreen
import com.rithik.ironpath.ui.progress.ProgressScreen
import com.rithik.ironpath.ui.recovery.RecoveryScreen
import com.rithik.ironpath.ui.theme.Ip
import com.rithik.ironpath.ui.training.DayDetailScreen
import com.rithik.ironpath.ui.training.ReassessScreen
import com.rithik.ironpath.ui.training.TrainingScreen
import com.rithik.ironpath.ui.workout.SessionSummaryScreen
import com.rithik.ironpath.ui.workout.WorkoutScreen

object Routes {
    const val ONBOARDING = "onboarding"
    const val HOME = "home"
    const val TRAINING = "training"
    const val EXERCISES = "exercises"
    const val PROGRESS = "progress"
    const val NUTRITION = "nutrition"
    const val RECOVERY = "recovery"
    const val PROFILE = "profile"
    const val REASSESS = "reassess"
    const val EXERCISE = "exercise/{id}"
    const val DAY = "day/{block}/{slot}"
    const val WORKOUT = "workout/{sessionId}"
    const val SUMMARY = "summary/{sessionId}"

    fun exercise(id: String) = "exercise/$id"
    fun day(block: Int, slot: Int) = "day/$block/$slot"
    fun workout(id: Long) = "workout/$id"
    fun summary(id: Long) = "summary/$id"
}

data class TopDestination(val route: String, val label: String, val icon: ImageVector)

val topDestinations = listOf(
    TopDestination(Routes.HOME, "Home", Icons.Filled.Home),
    TopDestination(Routes.TRAINING, "Training", Icons.Filled.FitnessCenter),
    TopDestination(Routes.EXERCISES, "Exercises", Icons.Filled.MenuBook),
    TopDestination(Routes.PROGRESS, "Progress", Icons.Filled.ShowChart),
    TopDestination(Routes.NUTRITION, "Nutrition", Icons.Filled.Restaurant),
    TopDestination(Routes.RECOVERY, "Recovery", Icons.Filled.Spa)
)

/** Creates a ViewModel from the application's [AppContainer] (manual DI). */
@Composable
inline fun <reified VM : ViewModel> ipViewModel(key: String? = null, crossinline create: (AppContainer) -> VM): VM {
    val container = (LocalContext.current.applicationContext as IronPathApp).container
    return viewModel(key = key, factory = viewModelFactory { initializer { create(container) } })
}

@Composable
fun IronPathNavHost(onboardingComplete: Boolean, openSessionId: Long?, nav: NavHostController = rememberNavController()) {
    val backStack by nav.currentBackStackEntryAsState()
    val route = backStack?.destination?.route
    val showBar = route in topDestinations.map { it.route }
    // Fixed for the lifetime of the host so finishing onboarding does not rebuild the graph.
    val start = androidx.compose.runtime.remember { if (onboardingComplete) Routes.HOME else Routes.ONBOARDING }

    // Crash/close recovery: reopen an unfinished workout once on launch.
    LaunchedEffect(openSessionId, onboardingComplete) {
        if (onboardingComplete && openSessionId != null && nav.currentDestination?.route == Routes.HOME) {
            nav.navigate(Routes.workout(openSessionId))
        }
    }

    Scaffold(
        containerColor = Ip.colors.background,
        bottomBar = { if (showBar) BottomBar(nav, route) }
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            NavHost(nav, startDestination = start) {
                composable(Routes.ONBOARDING) {
                    OnboardingScreen(onDone = {
                        nav.navigate(Routes.HOME) { popUpTo(Routes.ONBOARDING) { inclusive = true } }
                    })
                }
                composable(Routes.HOME) {
                    HomeScreen(
                        openWorkout = { nav.navigate(Routes.workout(it)) },
                        openProfile = { nav.navigate(Routes.PROFILE) },
                        openDay = { b, s -> nav.navigate(Routes.day(b, s)) },
                        openRecovery = { navigateTop(nav, Routes.RECOVERY) }
                    )
                }
                composable(Routes.TRAINING) {
                    TrainingScreen(
                        openDay = { b, s -> nav.navigate(Routes.day(b, s)) },
                        openReassess = { nav.navigate(Routes.REASSESS) }
                    )
                }
                composable(Routes.DAY, arguments = listOf(navArgument("block") { type = NavType.IntType }, navArgument("slot") { type = NavType.IntType })) { e ->
                    DayDetailScreen(
                        block = e.arguments?.getInt("block") ?: 0,
                        slot = e.arguments?.getInt("slot") ?: 0,
                        back = { nav.popBackStack() },
                        openExercise = { nav.navigate(Routes.exercise(it)) },
                        openWorkout = { nav.navigate(Routes.workout(it)) { popUpTo(Routes.HOME) } }
                    )
                }
                composable(Routes.REASSESS) { ReassessScreen(back = { nav.popBackStack() }) }
                composable(Routes.EXERCISES) { ExerciseLibraryScreen(open = { nav.navigate(Routes.exercise(it)) }) }
                composable(Routes.EXERCISE, arguments = listOf(navArgument("id") { type = NavType.StringType })) { e ->
                    ExerciseDetailScreen(
                        id = e.arguments?.getString("id").orEmpty(),
                        back = { nav.popBackStack() },
                        open = { nav.navigate(Routes.exercise(it)) }
                    )
                }
                composable(Routes.PROGRESS) { ProgressScreen(openExercise = { nav.navigate(Routes.exercise(it)) }, openSession = { nav.navigate(Routes.summary(it)) }) }
                composable(Routes.NUTRITION) { NutritionScreen() }
                composable(Routes.RECOVERY) { RecoveryScreen() }
                composable(Routes.PROFILE) {
                    ProfileScreen(back = { nav.popBackStack() }, openReassess = { nav.navigate(Routes.REASSESS) }, restarted = {
                        nav.navigate(Routes.HOME) { popUpTo(0) }
                    })
                }
                composable(Routes.WORKOUT, arguments = listOf(navArgument("sessionId") { type = NavType.LongType })) { e ->
                    val id = e.arguments?.getLong("sessionId") ?: 0L
                    WorkoutScreen(
                        sessionId = id,
                        close = { nav.popBackStack(Routes.HOME, inclusive = false) },
                        finished = { nav.navigate(Routes.summary(id)) { popUpTo(Routes.HOME) } },
                        openExercise = { nav.navigate(Routes.exercise(it)) }
                    )
                }
                composable(Routes.SUMMARY, arguments = listOf(navArgument("sessionId") { type = NavType.LongType })) { e ->
                    SessionSummaryScreen(sessionId = e.arguments?.getLong("sessionId") ?: 0L, done = { nav.popBackStack() })
                }
            }
        }
    }
}

private fun navigateTop(nav: NavHostController, route: String) {
    nav.navigate(route) {
        popUpTo(nav.graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}

@Composable
private fun BottomBar(nav: NavHostController, current: String?) {
    val c = Ip.colors
    NavigationBar(containerColor = c.surface, tonalElevation = 0.dp) {
        topDestinations.forEach { d ->
            NavigationBarItem(
                selected = current == d.route,
                onClick = { navigateTop(nav, d.route) },
                icon = { Icon(d.icon, contentDescription = d.label) },
                label = { Text(d.label, style = MaterialTheme.typography.labelSmall, maxLines = 1, overflow = TextOverflow.Clip) },
                alwaysShowLabel = true,
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = c.onAccent, indicatorColor = c.accent, selectedTextColor = c.text,
                    unselectedIconColor = c.textMuted, unselectedTextColor = c.textMuted
                )
            )
        }
    }
}

