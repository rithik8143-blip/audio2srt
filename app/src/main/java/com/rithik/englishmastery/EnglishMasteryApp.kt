package com.rithik.englishmastery

import android.app.Application
import android.content.Context
import com.rithik.englishmastery.core.content.Curriculum
import com.rithik.englishmastery.data.AppDatabase
import com.rithik.englishmastery.data.BackupManager
import com.rithik.englishmastery.data.LearningRepository
import com.rithik.englishmastery.data.SettingsStore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob

/** Simple manual dependency container (no DI framework needed for an app of this size). */
class AppContainer(context: Context) {
    val database = AppDatabase.create(context)
    val settings = SettingsStore(context)
    val repository = LearningRepository(context, database, settings)
    val backup = BackupManager(context, repository)
    /** Offline text-to-speech for listening exercises. */
    val speaker = com.rithik.englishmastery.audio.Speaker(context)
    /** Learner reports about exercises that look wrong (stored on the phone, exported from Settings). */
    val problemReports = com.rithik.englishmastery.data.ProblemReports(context)
    /** For short writes that must outlive a screen (e.g. logging study time when leaving it). */
    val appScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
}

class EnglishMasteryApp : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
        // Build the curriculum index in the background so the first screen opens instantly.
        Thread { Curriculum.data.allExercises.size }.start()
        // Recording was removed from the app: delete any audio left by an older version.
        Thread { container.repository.deleteLegacyRecordings() }.start()
    }
}

val Context.container: AppContainer get() = (applicationContext as EnglishMasteryApp).container
