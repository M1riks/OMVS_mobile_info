package com.example.sysmon

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.sysmon.ui.RootScreen 

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val settings = (application as App).settings
        setContent {
            val s by settings.flow.collectAsState(initial = AppSettings())
            AppTheme(dark = s.dark, palette = s.palette) {
                RootScreen(s, settings)
            }
        }
    }
}