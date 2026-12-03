package com.rithik.ironpath

import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.rithik.ironpath.data.prefs.Settings
import com.rithik.ironpath.ui.navigation.IronPathNavHost
import com.rithik.ironpath.ui.theme.Ip
import com.rithik.ironpath.ui.theme.IronPathTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val container = (application as IronPathApp).container
        setContent {
            val settings by container.settings.settings.collectAsState(initial = null)
            val open by container.workouts.openSession.collectAsState(initial = null)
            val s = settings
            IronPathTheme(s?.themeMode ?: com.rithik.ironpath.data.prefs.ThemeMode.DARK) {
                Box(Modifier.fillMaxSize().background(Ip.colors.background)) {
                    if (s != null) {
                        KeepScreenOn(s.keepScreenOn && open != null)
                        // The initial open session is read once so the app can resume an interrupted workout.
                        var initialOpen by remember { mutableStateOf<Long?>(-1L) }
                        LaunchedEffect(Unit) { initialOpen = container.workouts.openSessionNow()?.id }
                        if (initialOpen != -1L) IronPathNavHost(onboardingComplete = s.onboardingComplete, openSessionId = initialOpen)
                    }
                }
            }
        }
    }

    @Composable
    private fun KeepScreenOn(on: Boolean) {
        LaunchedEffect(on) {
            if (on) window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
            else window.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        }
    }
}

@Suppress("unused")
private fun Settings.describe() = "onboarding=$onboardingComplete theme=$themeMode"
