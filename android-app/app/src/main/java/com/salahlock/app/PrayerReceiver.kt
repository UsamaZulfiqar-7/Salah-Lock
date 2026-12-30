package com.salahlock.app

import android.app.*
import android.content.*
import android.os.Build

class PrayerReceiver : BroadcastReceiver() {
    override fun onReceive(c: Context, intent: Intent) {
        intent.getStringExtra("prayer")?.let { name ->
            val manager = c.getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(
                NotificationChannel("prayer", "Prayer reminders", NotificationManager.IMPORTANCE_HIGH))
            val open = PendingIntent.getActivity(c, 0, Intent(c, MainActivity::class.java),
                PendingIntent.FLAG_IMMUTABLE)
            manager.notify(name.hashCode(), Notification.Builder(c, "prayer")
                .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
                .setContentTitle("$name time").setContentText("It is time for $name prayer.")
                .setContentIntent(open).setAutoCancel(true).build())
        }
        schedule(c)
    }
}

// Schedules today's and tomorrow's reminders.
fun schedule(c: Context) {
    val alarms = c.getSystemService(AlarmManager::class.java)
    val exact = Build.VERSION.SDK_INT < 31 || alarms.canScheduleExactAlarms()
    for (day in 0L..1L) {
        val date = today(c).plusDays(day)
        timesFor(c, date).forEachIndexed { i, (name, at) ->
            if (name == "Sunrise" || at.toEpochMilli() <= System.currentTimeMillis()) return@forEachIndexed
            val pi = PendingIntent.getBroadcast(c, (date.toEpochDay() % 100).toInt() * 10 + i,
                Intent(c, PrayerReceiver::class.java).putExtra("prayer", name),
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
            if (exact) alarms.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at.toEpochMilli(), pi)
            else alarms.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at.toEpochMilli(), pi)
        }
    }
}
