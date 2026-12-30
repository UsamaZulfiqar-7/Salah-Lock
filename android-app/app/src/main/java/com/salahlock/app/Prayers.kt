package com.salahlock.app

import android.content.Context
import com.batoulapps.adhan.*
import com.batoulapps.adhan.data.DateComponents
import java.time.*

data class City(val name: String, val lat: Double, val lng: Double, val zone: String = "Asia/Karachi")

val cities = listOf(
    City("Sargodha", 32.0836, 72.6711), City("Faisalabad", 31.4504, 73.1350),
    City("Lahore", 31.5204, 74.3587), City("Karachi", 24.8607, 67.0011),
    City("Islamabad", 33.6844, 73.0479),
    City("Makkah", 21.3891, 39.8579, "Asia/Riyadh"), City("Riyadh", 24.7136, 46.6753, "Asia/Riyadh"))
val methods = listOf(CalculationMethod.KARACHI, CalculationMethod.MUSLIM_WORLD_LEAGUE,
    CalculationMethod.UMM_AL_QURA)

fun prefs(c: Context) = c.getSharedPreferences("app", Context.MODE_PRIVATE)
fun city(c: Context) = cities.find { it.name == prefs(c).getString("city", null) } ?: cities[0]
fun method(c: Context) = methods.find { it.name == prefs(c).getString("method", null) } ?: methods[0]
fun hanafi(c: Context) = prefs(c).getBoolean("hanafi", true)

// Sunrise is shown in the timetable but gets no reminder.
fun timesFor(c: Context, date: LocalDate): List<Pair<String, Instant>> {
    val place = city(c)
    val params = method(c).parameters
    params.madhab = if (hanafi(c)) Madhab.HANAFI else Madhab.SHAFI
    val t = PrayerTimes(Coordinates(place.lat, place.lng),
        DateComponents(date.year, date.monthValue, date.dayOfMonth), params)
    return listOf("Fajr" to t.fajr, "Sunrise" to t.sunrise, "Dhuhr" to t.dhuhr,
        "Asr" to t.asr, "Maghrib" to t.maghrib, "Isha" to t.isha)
        .map { it.first to it.second.toInstant() }
}

fun today(c: Context): LocalDate = LocalDate.now(ZoneId.of(city(c).zone))
