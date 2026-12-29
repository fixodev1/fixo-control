package com.fixo.control.ui

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke

@Composable
fun ShieldLogo(modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val c = center
        val r = size.minDimension / 2f
        drawCircle(Color(0x40FF1744), r, c, style = Stroke(3f))
        drawCircle(Color(0xFF1A0008), r * 0.85f, c)
        drawCircle(FixoColors.Red2, r * 0.2f, c, style = Stroke(2f))
        drawLine(FixoColors.Red2, Offset(c.x, c.y - r * 0.35f), Offset(c.x, c.y + r * 0.35f), 2f)
        drawLine(FixoColors.Red2, Offset(c.x - r * 0.35f, c.y), Offset(c.x + r * 0.35f, c.y), 2f)
        drawCircle(FixoColors.Red, r * 0.1f, c)
    }
}
