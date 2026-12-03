package com.rithik.ironpath

import android.app.Application
import com.rithik.ironpath.work.RestTimerScheduler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class IronPathApp : Application() {
    lateinit var container: AppContainer
        private set

    val appScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
        RestTimerScheduler.createChannel(this)
        appScope.launch { container.seed() }
    }
}
