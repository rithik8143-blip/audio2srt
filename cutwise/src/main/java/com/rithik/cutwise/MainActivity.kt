package com.rithik.cutwise

import android.Manifest
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.lifecycle.lifecycleScope
import com.rithik.cutwise.ui.AppNav
import com.rithik.cutwise.ui.CutwiseTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private val notifPermission = registerForActivityResult(ActivityResultContracts.RequestPermission()) { }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { CutwiseTheme { AppNav() } }
        // Progress notifications for long analyses are optional; ask once.
        val prefs = getSharedPreferences("ui", MODE_PRIVATE)
        if (Build.VERSION.SDK_INT >= 33 && !prefs.getBoolean("askedNotif", false)) {
            prefs.edit().putBoolean("askedNotif", true).apply()
            notifPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
        // Mark analyses that died with the process as resumable.
        lifecycleScope.launch(Dispatchers.IO) { repo.reconcile(repo.dao.allOnce()) }
    }
}
