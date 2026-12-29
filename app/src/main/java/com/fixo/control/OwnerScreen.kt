package com.fixo.control

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fixo.control.ui.*

@Composable
fun OwnerScreen(onBack: () -> Unit) {
    val ctx = LocalContext.current

    Column(
        Modifier
            .fillMaxSize()
            .background(Brush.radialGradient(listOf(Color(0xFF3D0010), Color(0xFF1A0008), FixoColors.Bg)))
            .verticalScroll(rememberScrollState())
            .padding(18.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier.size(38.dp).clip(RoundedCornerShape(50))
                    .background(Color(0x14FFFFFF))
                    .border(1.dp, FixoColors.Stroke, RoundedCornerShape(50))
                    .clickable { onBack() },
                contentAlignment = Alignment.Center
            ) { Text("←", color = FixoColors.Red2, fontSize = 18.sp) }
            Spacer(Modifier.width(12.dp))
            Column {
                Text("Owner", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
                Text("DEVELOPER DETAILS", color = FixoColors.Red2, fontSize = 9.sp, letterSpacing = 4.sp)
            }
        }

        Spacer(Modifier.height(18.dp))

        GlassCard(Modifier.fillMaxWidth()) {
            CardLabel("Developer")
            Row(verticalAlignment = Alignment.CenterVertically) {
                ShieldLogo(Modifier.size(56.dp))
                Spacer(Modifier.width(14.dp))
                Column {
                    Text("Fixo Dev", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
                    Text("CREATOR OF FIXO CONTROL", color = FixoColors.Red2,
                        fontSize = 11.sp, letterSpacing = 2.sp)
                }
            }
        }

        Spacer(Modifier.height(12.dp))

        GlassCard(Modifier.fillMaxWidth()) {
            CardLabel("Contact")
            OwnerRow("WhatsApp", "+94 70 394 5265", "https://wa.me/94703945265") {
                ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(it)))
            }
        }

        Spacer(Modifier.height(12.dp))

        GlassCard(Modifier.fillMaxWidth()) {
            CardLabel("Social Links")
            OwnerRow("YouTube", "@fixo_modz",
                "https://youtube.com/@fixo_modz?si=AupMIDRu-wKyswkf"
            ) { ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(it))) }

            OwnerRow("WhatsApp Channel", "DARK_DEV_OFC",
                "https://whatsapp.com/channel/0029Vb8c75l1SWstC9vY7c37"
            ) { ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(it))) }

            OwnerRow("Telegram", "DARK_DEV_OFC", "https://t.me/DARK_DEV_OFC") {
                ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(it)))
            }
        }

        Spacer(Modifier.height(12.dp))

        GlassCard(Modifier.fillMaxWidth()) {
            Text("Fixo Control v1.0\nDeveloped by Fixo Dev",
                color = Color(0x66FFFFFF), fontSize = 12.sp, lineHeight = 18.sp)
        }
    }
}

@Composable
private fun OwnerRow(title: String, subtitle: String, url: String, onClick: (String) -> Unit) {
    Row(
        Modifier.fillMaxWidth()
            .padding(vertical = 6.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(Color(0x0AFFFFFF))
            .border(1.dp, Color(0x38FF4569), RoundedCornerShape(14.dp))
            .clickable { onClick(url) }
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(title, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            Text(subtitle, color = Color(0x80FFFFFF), fontSize = 11.sp, modifier = Modifier.padding(top = 2.dp))
        }
        Text("→", color = FixoColors.Red2, fontSize = 16.sp)
    }
}
