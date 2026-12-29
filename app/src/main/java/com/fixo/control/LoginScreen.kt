package com.fixo.control

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fixo.control.net.Api
import com.fixo.control.ui.*

@Composable
fun LoginScreen(onLogin: (String) -> Unit) {
    var email by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var loading by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }
    val ctx = LocalContext.current

    Column(
        Modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(listOf(Color(0xFF3D0010), Color(0xFF1A0008), FixoColors.Bg))
            )
            .verticalScroll(rememberScrollState())
            .padding(18.dp)
    ) {
        Spacer(Modifier.height(30.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            ShieldLogo(Modifier.size(44.dp))
            Spacer(Modifier.width(12.dp))
            Column {
                Text("Fixo Control", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
                Text("COMMAND CENTER", color = FixoColors.Red2, fontSize = 9.sp, letterSpacing = 4.sp)
            }
        }

        Spacer(Modifier.height(24.dp))

        GlassCard(Modifier.fillMaxWidth()) {
            CardLabel("Authentication")

            Text("EMAIL", color = FixoColors.Red2, fontSize = 10.sp, letterSpacing = 2.sp)
            Spacer(Modifier.height(6.dp))
            FixoInput(email, { email = it }, "you@fixo.dev")

            Spacer(Modifier.height(10.dp))
            Text("USERNAME", color = FixoColors.Red2, fontSize = 10.sp, letterSpacing = 2.sp)
            Spacer(Modifier.height(6.dp))
            FixoInput(username, { username = it }, "fixo_dev")

            Spacer(Modifier.height(10.dp))
            Text("PASSWORD", color = FixoColors.Red2, fontSize = 10.sp, letterSpacing = 2.sp)
            Spacer(Modifier.height(6.dp))
            FixoInput(password, { password = it }, "••••••••", password = true)

            val e = error
            if (e != null) {
                Spacer(Modifier.height(10.dp))
                Text(e, color = FixoColors.Red, fontSize = 12.sp)
            }

            Spacer(Modifier.height(14.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FixoButton(
                    label = if (loading) "..." else "Login",
                    modifier = Modifier.weight(1f)
                ) {
                    if (loading) return@FixoButton
                    loading = true; error = null
                    Api.login(email, password) { key ->
                        loading = false
                        if (key != null) {
                            Session.saveKey(ctx, key)
                            onLogin(key)
                        } else error = "Login failed — check credentials"
                    }
                }
                FixoButton(
                    label = "Register",
                    modifier = Modifier.weight(1f),
                    ghost = true
                ) {
                    if (loading) return@FixoButton
                    loading = true; error = null
                    Api.register(email, username, password) { key ->
                        loading = false
                        if (key != null) {
                            Session.saveKey(ctx, key)
                            onLogin(key)
                        } else error = "Register failed — try another email"
                    }
                }
            }
        }
    }
}
