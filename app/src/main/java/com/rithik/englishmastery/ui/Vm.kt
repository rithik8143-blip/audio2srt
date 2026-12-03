package com.rithik.englishmastery.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rithik.englishmastery.AppContainer
import com.rithik.englishmastery.container
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/** Navigation and other UI calls must happen on the main thread, even after background work. */
suspend fun onMain(block: () -> Unit) = withContext(Dispatchers.Main) { block() }

/** Create a ViewModel with access to the app container. */
@Composable
inline fun <reified T : ViewModel> appViewModel(key: String? = null, crossinline create: (AppContainer) -> T): T {
    val c = LocalContext.current.container
    return viewModel(key = key, factory = object : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <V : ViewModel> create(modelClass: Class<V>): V = create(c) as V
    })
}

@Composable
fun appContainer(): AppContainer = LocalContext.current.container

/**
 * Logs study time for as long as this composable is on screen. [completed] is read when the
 * screen is left, so a finished lesson is recorded as completed.
 */
@Composable
fun TrackStudyTime(block: String, refId: String?, completed: Boolean) {
    val c = appContainer()
    val done by rememberUpdatedState(completed)
    DisposableEffect(block, refId) {
        val start = System.currentTimeMillis()
        onDispose {
            c.appScope.launch { c.repository.logSession(block, refId, start, done) }
        }
    }
}
