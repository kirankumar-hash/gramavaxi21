package com.rural.gramavaxi.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Teal = Color(0xFF2C5F5D)
val Green = Color(0xFF4A7C59)
val Orange = Color(0xFFFF6B35)
val Cream = Color(0xFFF7FAF7)
val Red = Color(0xFFD32F2F)

private val GramaVaxiColors: ColorScheme = lightColorScheme(
    primary = Teal,
    secondary = Green,
    tertiary = Orange,
    background = Cream,
    surface = Color.White,
    error = Red,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White
)

@Composable
fun GramaVaxiTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = GramaVaxiColors,
        typography = MaterialTheme.typography,
        content = content
    )
}
