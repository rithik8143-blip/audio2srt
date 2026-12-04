package com.rithik.academy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.rithik.academy.ui.AcademyRoot
import com.rithik.academy.ui.AcademyTheme
import com.rithik.academy.ui.BudgetDialogHost
import com.rithik.academy.ui.MemoryReviewHost

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val app = application as AcademyApp
        setContent {
            val settings by app.prefs.flow.collectAsState()
            AcademyTheme(settings.theme) {
                Surface {
                    AcademyRoot()
                    BudgetDialogHost()
                    MemoryReviewHost()
                }
            }
        }
    }
}
