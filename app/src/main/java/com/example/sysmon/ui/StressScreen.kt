package com.example.sysmon.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.sysmon.AppSettings
import com.example.sysmon.Stress
import com.example.sysmon.StressResult
import com.example.sysmon.Strings
import kotlinx.coroutines.launch

@Composable
fun StressScreen(s: AppSettings) {
    val t = { k: String -> Strings.t(s.lang, k) }
    var running by remember { mutableStateOf(false) }
    var result by remember { mutableStateOf<StressResult?>(null) }
    val scope = rememberCoroutineScope()

    Column(
        Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(t("stress.title"), style = MaterialTheme.typography.headlineSmall)
        Button(
            onClick = {
                running = true
                result = null
                scope.launch {
                    result = Stress.run(3000)
                    running = false
                }
            },
            enabled = !running,
            modifier = Modifier.fillMaxWidth()
        ) { Text(if (running) t("stress.running") else t("stress.start")) }

        result?.let { r ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(t("stress.result"), style = MaterialTheme.typography.titleMedium)
                    Text("${t("stress.ops")}: ${r.ops}")
                    Text("${t("stress.ms")}: ${r.ms}")
                    Text("${t("stress.score")}: ${r.score}")
                }
            }
        }
    }
}