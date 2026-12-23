package com.example.sysmon.ui

import android.os.Environment
import android.os.StatFs
import android.os.SystemClock
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.sysmon.AppSettings
import com.example.sysmon.Strings
import kotlinx.coroutines.delay

@Composable
fun DashboardScreen(s: AppSettings) {
    val t = { k: String -> Strings.t(s.lang, k) }
    var ram by remember { mutableStateOf("—") }
    var storage by remember { mutableStateOf("—") }
    var uptime by remember { mutableStateOf("—") }

    LaunchedEffect(Unit) {
        while (true) {
            val rt = Runtime.getRuntime()
            val used = (rt.totalMemory() - rt.freeMemory()) / (1024 * 1024)
            val total = rt.totalMemory() / (1024 * 1024)
            ram = "$used / $total MB"

            val stat = StatFs(Environment.getDataDirectory().path)
            val free = stat.availableBytes / (1024 * 1024 * 1024)
            val totalS = stat.totalBytes / (1024 * 1024 * 1024)
            storage = "$free / $totalS GB"

            val sec = SystemClock.elapsedRealtime() / 1000
            uptime = "%02d:%02d:%02d".format(sec / 3600, (sec % 3600) / 60, sec % 60)
            delay(2000)
        }
    }

    Column(
        Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(t("dash.title"), style = MaterialTheme.typography.headlineSmall)
        MetricCard(t("dash.ram"), ram)
        MetricCard(t("dash.storage"), storage)
        MetricCard(t("dash.uptime"), uptime)
    }
}

@Composable
private fun MetricCard(title: String, value: String) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.labelLarge)
            Text(value, style = MaterialTheme.typography.titleLarge)
        }
    }
}