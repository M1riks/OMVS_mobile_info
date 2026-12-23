package com.example.sysmon.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.sysmon.AppSettings
import com.example.sysmon.Lang
import com.example.sysmon.Palette
import com.example.sysmon.Settings
import com.example.sysmon.Strings
import kotlinx.coroutines.launch

@Composable
fun SettingsScreen(s: AppSettings, settings: Settings) {
    val t = { k: String -> Strings.t(s.lang, k) }
    val scope = rememberCoroutineScope()

    Column(
        Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(t("set.lang"), style = MaterialTheme.typography.titleMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Lang.entries.forEach { l ->
                        FilterChip(
                            selected = s.lang == l,
                            onClick = { scope.launch { settings.setLang(l) } },
                            label = { Text(l.code.uppercase()) }
                        )
                    }
                }
            }
        }

        Card(Modifier.fillMaxWidth()) {
            Row(
                Modifier.padding(16.dp).fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(t("set.theme"), style = MaterialTheme.typography.titleMedium)
                Switch(
                    checked = s.dark,
                    onCheckedChange = { scope.launch { settings.setDark(it) } }
                )
            }
        }

        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(t("set.palette"), style = MaterialTheme.typography.titleMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Palette.entries.forEach { p ->
                        FilterChip(
                            selected = s.palette == p,
                            onClick = { scope.launch { settings.setPalette(p) } },
                            label = { Text(p.id) }
                        )
                    }
                }
            }
        }

        Button(
            onClick = { scope.launch { settings.reset() } },
            modifier = Modifier.fillMaxWidth()
        ) { Text(t("set.reset")) }
    }
}