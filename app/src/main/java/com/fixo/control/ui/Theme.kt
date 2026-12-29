package com.fixo.control.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

object FixoColors {
    val Red = Color(0xFFFF1744)
    val Red2 = Color(0xFFFF4569)
    val Deep = Color(0xFF1A0008)
    val Bg = Color(0xFF0A0A0F)
    val Glass = Color(0x14FFFFFF)
    val Stroke = Color(0x59FF4569)
    val TextDim = Color(0xB3FFFFFF)
    val Green = Color(0xFF00E676)
    val GreenDim = Color(0x3325D366)
}

private val FixoScheme = darkColorScheme(
    primary = FixoColors.Red,
    onPrimary = Color.White,
    secondary = FixoColors.Red2,
    background = FixoColors.Bg,
    surface = FixoColors.Deep,
    onBackground = Color.White,
    onSurface = Color.White
)

@Composable
fun FixoTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = FixoScheme, content = content)
}