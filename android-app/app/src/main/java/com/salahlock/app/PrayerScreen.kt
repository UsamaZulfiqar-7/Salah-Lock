package com.salahlock.app

import android.Manifest
import android.app.AlarmManager
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import java.time.*
import java.time.format.DateTimeFormatter

@Composable
fun Timetable() {
    val c = LocalContext.current
    var now by remember { mutableStateOf(Instant.now()) }
    LaunchedEffect(Unit) { while (true) { delay(1000); now = Instant.now() } }
    val date = today(c)
    val list = timesFor(c, date)
    val next = (list + timesFor(c, date.plusDays(1)))
        .first { it.first != "Sunrise" && it.second > now }
    val left = Duration.between(now, next.second).seconds
    val format = DateTimeFormatter.ofPattern("h:mm a").withZone(ZoneId.of(city(c).zone))
    Section("Next prayer: ${next.first}",
        "%02d:%02d:%02d remaining".format(left / 3600, left / 60 % 60, left % 60))
    Section("Today in ${city(c).name}",
        list.joinToString("\n") { "${it.first}   ${format.format(it.second)}" })
}

@Composable
fun PrayerScreen() {
    val c = LocalContext.current
    var version by remember { mutableIntStateOf(0) }
    fun save(key: String, value: String) {
        prefs(c).edit().putString(key, value).apply(); schedule(c); version++
    }
    val ask = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { schedule(c) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)) {
        key(version) {
            Choice("City: ${city(c).name}", cities.map { it.name }) { save("city", it) }
            Choice("Method: ${method(c).name}", methods.map { it.name }) { save("method", it) }
            Choice("Asr: ${if (hanafi(c)) "Hanafi" else "Standard"}", listOf("Hanafi", "Standard")) {
                prefs(c).edit().putBoolean("hanafi", it == "Hanafi").apply(); schedule(c); version++
            }
            Timetable()
        }
        Button(onClick = {
            if (Build.VERSION.SDK_INT >= 33) ask.launch(Manifest.permission.POST_NOTIFICATIONS)
            else schedule(c)
        }) { Text("Enable reminders") }
        if (Build.VERSION.SDK_INT >= 31 &&
            !c.getSystemService(AlarmManager::class.java).canScheduleExactAlarms()) {
            OutlinedButton(onClick = {
                c.startActivity(Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM,
                    Uri.parse("package:${c.packageName}")))
            }) { Text("Allow exact reminder times") }
        }
    }
}

@Composable
private fun Choice(label: String, options: List<String>, pick: (String) -> Unit) {
    var open by remember { mutableStateOf(false) }
    Box {
        OutlinedButton(onClick = { open = true }) { Text(label) }
        DropdownMenu(open, { open = false }) {
            options.forEach { DropdownMenuItem({ Text(it) }, { open = false; pick(it) }) }
        }
    }
}
