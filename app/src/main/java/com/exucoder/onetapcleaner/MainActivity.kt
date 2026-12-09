package com.exucoder.onetapcleaner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.exucoder.onetapcleaner.ui.navigation.CleanerApp
import com.exucoder.onetapcleaner.ui.theme.OneTapCleanerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            OneTapCleanerTheme {
                CleanerApp()
            }
        }
    }
}
