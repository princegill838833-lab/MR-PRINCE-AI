package com.princeai.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

object PrinceColors {
    val Black = Color(0xFF000000)
    val Navy = Color(0xFF0A1128)
    val Neon = Color(0xFF00D4FF)
    val Text = Color(0xFFE6F6FF)
    val Muted = Color(0xFF8AA4B8)
}

@Composable
fun PrinceTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = PrinceColors.Neon,
            onPrimary = PrinceColors.Black,
            background = PrinceColors.Black,
            onBackground = PrinceColors.Text,
            surface = PrinceColors.Navy,
            onSurface = PrinceColors.Text
        ),
        content = content
    )
}
