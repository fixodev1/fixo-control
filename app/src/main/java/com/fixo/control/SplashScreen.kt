package com.fixo.control

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fixo.control.ui.FixoColors
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onDone: () -> Unit) {
    val inf = rememberInfiniteTransition(label = "splash")
    val pulse by inf.animateFloat(
        0.95f, 1.08f,
        infiniteRepeatable(tween(1400), RepeatMode.Reverse), label = "pulse"
    )

    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        visible = true
        delay(2200)
        onDone()
    }

    Box(
        Modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(listOf(Color(0xFF3D0010), Color(0xFF1A0008), FixoColors.Bg))
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Canvas(
                Modifier
                    .size(130.dp)
                    .scale(pulse)
                    .alpha(if (visible) 1f else 0f)
            ) {
                val c = center
                val r = size.minDimension / 2f
                drawCircle(Color(0x40FF1744), r, c, style = Stroke(6f))
                drawCircle(Color(0xFF1A0008), r * 0.85f, c)

                val shield = Path().apply {
                    moveTo(c.x, c.y - r * 0.55f)
                    lineTo(c.x + r * 0.45f, c.y - r * 0.35f)
                    lineTo(c.x + r * 0.45f, c.y + r * 0.15f)
                    quadraticBezierTo(c.x + r * 0.45f, c.y + r * 0.5f, c.x, c.y + r * 0.65f)
                    quadraticBezierTo(c.x - r * 0.45f, c.y + r * 0.5f, c.x - r * 0.45f, c.y + r * 0.15f)
                    lineTo(c.x - r * 0.45f, c.y - r * 0.35f)
                    close()
                }
                drawPath(shield, Color(0xFF1A0008))
                drawPath(shield, FixoColors.Red, style = Stroke(5f))

                drawCircle(FixoColors.Red2, r * 0.16f, c, style = Stroke(3f))
                drawLine(FixoColors.Red2, Offset(c.x, c.y - r * 0.3f), Offset(c.x, c.y + r * 0.3f), 4f)
                drawLine(FixoColors.Red2, Offset(c.x - r * 0.3f, c.y), Offset(c.x + r * 0.3f, c.y), 4f)
                drawCircle(FixoColors.Red, r * 0.1f, c)
                drawCircle(Color.White, r * 0.04f, c)
            }

            Spacer(Modifier.height(22.dp))
            Text(
                "FIXO CONTROL",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 6.sp
            )
            Text(
                "DEVELOPED BY FIXO DEV",
                color = FixoColors.Red2,
                fontSize = 10.sp,
                letterSpacing = 5.sp,
                modifier = Modifier.padding(top = 6.dp)
            )
        }
    }
}
