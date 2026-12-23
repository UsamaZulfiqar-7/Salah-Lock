package com.salahlock.app

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Emerald = Color(0xFF075B46)
val Gold = Color(0xFFC9A34A)
val Cream = Color(0xFFF8F6EF)

private val Light = lightColorScheme(primary = Emerald, secondary = Gold,
    background = Cream, surface = Color.White, onPrimary = Color.White)
private val Dark = darkColorScheme(primary = Gold, secondary = Emerald,
    background = Color(0xFF101C18), surface = Color(0xFF182822), onPrimary = Color(0xFF101C18))

@Composable
fun SalahTheme(content: @Composable () -> Unit) =
    MaterialTheme(colorScheme = if (isSystemInDarkTheme()) Dark else Light, content = content)
