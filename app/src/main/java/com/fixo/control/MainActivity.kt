package com.fixo.control

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import com.fixo.control.ui.FixoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        setContent {
            FixoTheme {
                val ctx = LocalContext.current
                var screen by remember { mutableStateOf("splash") }
                var key by remember { mutableStateOf<String?>(Session.getKey(ctx)) }

                when (screen) {
                    "splash" -> SplashScreen {
                        screen = if (key != null) "dash" else "login"
                    }
                    "login" -> LoginScreen { k ->
                        key = k
                        screen = "dash"
                    }
                    "dash" -> DashboardScreen(
                        key = key ?: "",
                        onOwner = { screen = "owner" },
                        onLogout = {
                            Session.clear(ctx)
                            key = null
                            screen = "login"
                        }
                    )
                    "owner" -> OwnerScreen(onBack = { screen = "dash" })
                }
            }
        }
    }
}
