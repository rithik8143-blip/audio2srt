package com.rithik.productivity

import android.app.Application
import android.content.Context
import com.rithik.productivity.core.domain.ReminderScheduler
import com.rithik.productivity.core.domain.TimeSource
import com.rithik.productivity.data.RoomTaskRepository
import com.rithik.productivity.data.SettingsRepository
import com.rithik.productivity.data.db.AppDatabase
import com.rithik.productivity.reminders.AlarmReminderScheduler
import com.rithik.productivity.reminders.Notifications
import kotlinx.coroutines.flow.MutableStateFlow

/**
 * Manual dependency injection: one small container created by the Application.
 * (Chosen over Hilt to keep the dependency graph and build simple; every dependency is
 * constructor-injected, so swapping to Hilt later is mechanical.)
 */
class AppContainer(
    context: Context,
    val time: TimeSource = TimeSource.System,
    dbName: String? = AppDatabase.NAME,
    scheduler: ReminderScheduler = AlarmReminderScheduler(context.applicationContext),
) {
    val database: AppDatabase = AppDatabase.build(context.applicationContext, dbName)
    val repository = RoomTaskRepository(database, time, scheduler)
    val settings = SettingsRepository(database.settings())
    val appVersion: String = BuildConfig.VERSION_NAME

    /** "Now" as seen by the UI; refreshed on resume and every 30 s so period headers roll over at midnight. */
    val now = MutableStateFlow(time.now())
}

class ProductivityApp : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
        Notifications.createChannel(this)
    }
}
