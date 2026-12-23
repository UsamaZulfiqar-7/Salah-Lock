package com.salahlock.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SplashScreen() = Box(Modifier.fillMaxSize().background(Emerald), Alignment.Center) {
    Text("۞ SalahLock", color = Gold, fontSize = 36.sp)
}

private val pages = listOf(
    "Pray on time" to "See your five daily prayers in one place.",
    "Stay disciplined" to "Confirm each prayer and follow your real progress.",
    "You stay in control" to "App restriction is optional and will ask for your permission first."
)

@Composable
fun OnboardingScreen(onDone: () -> Unit) {
    var page by rememberSaveable { mutableIntStateOf(0) }
    Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(Modifier.safeDrawingPadding().padding(24.dp),
            Arrangement.Center, Alignment.CenterHorizontally) {
            Text(pages[page].first, style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.height(12.dp))
            Text(pages[page].second, textAlign = TextAlign.Center)
            Spacer(Modifier.height(32.dp))
            Button(onClick = { if (page < pages.lastIndex) page++ else onDone() }) {
                Text(if (page < pages.lastIndex) "Next" else "Get started")
            }
        }
    }
}
