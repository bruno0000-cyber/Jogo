package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val SabukColorScheme =
  darkColorScheme(
    primary = SabukGold,
    onPrimary = SabukObsidian,
    secondary = SabukAmber,
    onSecondary = SabukObsidian,
    tertiary = SabukCrimson,
    background = SabukObsidian,
    onBackground = SabukText,
    surface = SabukSurface,
    onSurface = SabukText,
  )

@Composable
fun MyApplicationTheme(content: @Composable () -> Unit) {
  MaterialTheme(colorScheme = SabukColorScheme, typography = Typography, content = content)
}
