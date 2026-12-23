package com.example.sysmon

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private fun paletteColors(p: Palette, dark: Boolean): Pair<Color, Color> = when (p) {
    Palette.BLUE -> if (dark) Color(0xFF90CAF9) to Color(0xFF0D47A1) else Color(0xFF1565C0) to Color(0xFFBBDEFB)
    Palette.GREEN -> if (dark) Color(0xFFA5D6A7) to Color(0xFF1B5E20) else Color(0xFF2E7D32) to Color(0xFFC8E6C9)
    Palette.VIOLET -> if (dark) Color(0xFFCE93D8) to Color(0xFF4A148C) else Color(0xFF6A1B9A) to Color(0xFFE1BEE7)
}

@Composable
fun AppTheme(dark: Boolean, palette: Palette, content: @Composable () -> Unit) {
    val (primary, container) = paletteColors(palette, dark)
    val scheme = if (dark) {
        darkColorScheme(primary = primary, primaryContainer = container)
    } else {
        lightColorScheme(primary = primary, primaryContainer = container)
    }
    MaterialTheme(colorScheme = scheme, content = content)
}