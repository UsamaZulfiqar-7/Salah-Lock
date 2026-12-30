package com.salahlock.app

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.*

private val tabs = listOf("Home" to Icons.Default.Home, "Prayer" to Icons.Default.Notifications,
    "Quran" to Icons.Default.Menu, "Discipline" to Icons.Default.Star, "Profile" to Icons.Default.Person)

@Composable
fun MainScreen() {
    val nav = rememberNavController()
    val current = nav.currentBackStackEntryAsState().value?.destination?.route
    Scaffold(bottomBar = {
        NavigationBar {
            tabs.forEach { (name, icon) ->
                NavigationBarItem(selected = current == name,
                    onClick = {
                        nav.navigate(name) {
                            popUpTo("Home") { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    icon = { Icon(icon, null) }, label = { Text(name, maxLines = 1) })
            }
        }
    }) { padding ->
        NavHost(nav, "Home", Modifier.padding(padding)) {
            composable("Home") { HomeScreen() }
            composable("Prayer") { PrayerScreen() }
            tabs.drop(2).forEach { (name, _) ->
                composable(name) {
                    Box(Modifier.fillMaxSize(), Alignment.Center) { Text("$name: not built yet") }
                }
            }
        }
    }
}
