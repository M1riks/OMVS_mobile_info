package com.example.sysmon.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.sysmon.AppSettings
import com.example.sysmon.Settings
import com.example.sysmon.Strings

private enum class Tab { DASH, STRESS, SETTINGS }

@Composable
fun RootScreen(s: AppSettings, settings: Settings) {
    var tab by remember { mutableStateOf(Tab.DASH) }
    val t = { key: String -> Strings.t(s.lang, key) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = tab == Tab.DASH,
                    onClick = { tab = Tab.DASH },
                    icon = { Icon(Icons.Default.Home, null) },
                    label = { Text(t("tab.summary")) }
                )
                NavigationBarItem(
                    selected = tab == Tab.STRESS,
                    onClick = { tab = Tab.STRESS },
                    icon = { Icon(Icons.Default.Build, null) },
                    label = { Text(t("tab.stress")) }
                )
                NavigationBarItem(
                    selected = tab == Tab.SETTINGS,
                    onClick = { tab = Tab.SETTINGS },
                    icon = { Icon(Icons.Default.Settings, null) },
                    label = { Text(t("tab.settings")) }
                )
            }
        }
    ) { pad ->
        Box(Modifier.fillMaxSize().padding(pad)) {
            when (tab) {
                Tab.DASH -> DashboardScreen(s)
                Tab.STRESS -> StressScreen(s)
                Tab.SETTINGS -> SettingsScreen(s, settings)
            }
        }
    }
}