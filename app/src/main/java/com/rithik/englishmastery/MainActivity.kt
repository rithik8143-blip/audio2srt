package com.rithik.englishmastery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.rithik.englishmastery.ui.AppNav
import com.rithik.englishmastery.ui.theme.EnglishMasteryTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { EnglishMasteryTheme { AppNav() } }
    }
}
