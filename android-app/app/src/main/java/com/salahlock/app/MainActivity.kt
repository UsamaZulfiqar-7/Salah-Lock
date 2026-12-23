package com.salahlock.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val prefs = getSharedPreferences("app", MODE_PRIVATE)
        setContent {
            SalahTheme {
                var stage by rememberSaveable { mutableStateOf("splash") }
                when (stage) {
                    "splash" -> {
                        SplashScreen()
                        LaunchedEffect(Unit) {
                            delay(1200)
                            stage = if (prefs.getBoolean("onboarded", false)) "main" else "onboarding"
                        }
                    }
                    "onboarding" -> OnboardingScreen {
                        prefs.edit().putBoolean("onboarded", true).apply()
                        stage = "main"
                    }
                    else -> MainScreen()
                }
            }
        }
    }
}
