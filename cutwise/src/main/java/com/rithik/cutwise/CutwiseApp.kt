package com.rithik.cutwise

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import com.rithik.cutwise.data.AppDatabase
import com.rithik.cutwise.data.AppSettings
import com.rithik.cutwise.data.Repository

class CutwiseApp : Application() {
    lateinit var repo: Repository
        private set

    override fun onCreate() {
        super.onCreate()
        repo = Repository(this, AppDatabase.get(this), AppSettings(this))
        if (Build.VERSION.SDK_INT >= 26) {
            val nm = getSystemService(NotificationManager::class.java)
            nm.createNotificationChannel(NotificationChannel(CHANNEL_WORK, "Analysis and export", NotificationManager.IMPORTANCE_LOW))
            nm.createNotificationChannel(NotificationChannel(CHANNEL_DONE, "Finished", NotificationManager.IMPORTANCE_DEFAULT))
        }
    }

    companion object {
        const val CHANNEL_WORK = "work"
        const val CHANNEL_DONE = "done"
    }
}

val android.content.Context.repo: Repository get() = (applicationContext as CutwiseApp).repo
