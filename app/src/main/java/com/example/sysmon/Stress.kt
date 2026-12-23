package com.example.sysmon

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

data class StressResult(val ops: Long, val ms: Long) {
    val score: Int get() = if (ms == 0L) 0 else ((ops / ms) * 100).toInt().coerceAtMost(9999)
}

object Stress {
    suspend fun run(durationMs: Long = 3000): StressResult = withContext(Dispatchers.Default) {
        val start = System.currentTimeMillis()
        var ops = 0L
        var acc = 0L
        while (System.currentTimeMillis() - start < durationMs) {
            repeat(100_000) { acc += (it * 31L) xor (acc ushr 3) }
            ops += 100_000
        }
        if (acc == Long.MIN_VALUE) acc = 0
        StressResult(ops, System.currentTimeMillis() - start)
    }
}