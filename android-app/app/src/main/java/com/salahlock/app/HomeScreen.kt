package com.salahlock.app

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.time.LocalDate
import java.time.chrono.HijrahDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoField
import java.util.Locale

private val hijriMonths = listOf("Muharram", "Safar", "Rabi al-Awwal", "Rabi al-Thani",
    "Jumada al-Ula", "Jumada al-Akhirah", "Rajab", "Shaban", "Ramadan", "Shawwal",
    "Dhu al-Qadah", "Dhu al-Hijjah")

@Composable
fun HomeScreen() {
    val today = LocalDate.now()
    val h = HijrahDate.from(today)
    val hijri = "${h.get(ChronoField.DAY_OF_MONTH)} ${hijriMonths[h.get(ChronoField.MONTH_OF_YEAR) - 1]} " +
        "${h.get(ChronoField.YEAR_OF_ERA)} AH"
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(today.format(DateTimeFormatter.ofPattern("EEEE, d MMMM yyyy", Locale.ENGLISH)),
            style = MaterialTheme.typography.titleLarge)
        Text("$hijri (calculated; moon sighting may differ)", color = MaterialTheme.colorScheme.primary)
        Section("Next prayer", "Set up location in Phase 2 to see the countdown.")
        Section("Today's prayers", listOf("Fajr", "Sunrise", "Dhuhr", "Asr", "Maghrib", "Isha")
            .joinToString("\n") { "$it   --:--" })
        Section("Progress", "Prayer tracking is not active yet.")
        Section("Restriction", "Inactive. No apps are being restricted.")
    }
}

@Composable
private fun Section(title: String, body: String) = Card(Modifier.fillMaxWidth()) {
    Column(Modifier.padding(16.dp)) {
        Text(title, style = MaterialTheme.typography.titleMedium)
        Text(body)
    }
}
