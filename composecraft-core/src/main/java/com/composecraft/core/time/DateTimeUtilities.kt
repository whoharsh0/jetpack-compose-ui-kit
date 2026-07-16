package com.composecraft.core.time

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

object DateTimeUtilities {
    private val isoFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US)

    fun isToday(epochMillis: Long, now: Long = System.currentTimeMillis()): Boolean =
        isSameDay(epochMillis, now)

    fun isYesterday(epochMillis: Long, now: Long = System.currentTimeMillis()): Boolean =
        isSameDay(epochMillis, now - TimeUnit.DAYS.toMillis(1))

    fun isSameDay(a: Long, b: Long): Boolean {
        val calA = Calendar.getInstance().apply { timeInMillis = a }
        val calB = Calendar.getInstance().apply { timeInMillis = b }
        return calA.get(Calendar.YEAR) == calB.get(Calendar.YEAR) &&
            calA.get(Calendar.DAY_OF_YEAR) == calB.get(Calendar.DAY_OF_YEAR)
    }

    fun startOfDay(epochMillis: Long): Long {
        val cal = Calendar.getInstance().apply { timeInMillis = epochMillis }
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        return cal.timeInMillis
    }

    fun endOfDay(epochMillis: Long): Long = startOfDay(epochMillis) + TimeUnit.DAYS.toMillis(1) - 1

    fun daysBetween(start: Long, end: Long): Long =
        TimeUnit.MILLISECONDS.toDays(end - start)

    fun addDays(epochMillis: Long, days: Int): Long =
        epochMillis + TimeUnit.DAYS.toMillis(days.toLong())

    fun addHours(epochMillis: Long, hours: Int): Long =
        epochMillis + TimeUnit.HOURS.toMillis(hours.toLong())

    fun formatIso(epochMillis: Long): String = isoFormat.format(Date(epochMillis))

    fun parseIsoOrNull(value: String): Long? = runCatching { isoFormat.parse(value)?.time }.getOrNull()

    fun ageFromBirthday(birthdayMillis: Long, now: Long = System.currentTimeMillis()): Int {
        val birth = Calendar.getInstance().apply { timeInMillis = birthdayMillis }
        val current = Calendar.getInstance().apply { timeInMillis = now }
        var age = current.get(Calendar.YEAR) - birth.get(Calendar.YEAR)
        if (current.get(Calendar.DAY_OF_YEAR) < birth.get(Calendar.DAY_OF_YEAR)) age--
        return age.coerceAtLeast(0)
    }

    fun formatDurationMillis(millis: Long): String {
        val seconds = millis / 1000
        val minutes = seconds / 60
        val hours = minutes / 60
        return when {
            hours > 0 -> "%02d:%02d:%02d".format(hours, minutes % 60, seconds % 60)
            minutes > 0 -> "%02d:%02d".format(minutes, seconds % 60)
            else -> "00:%02d".format(seconds)
        }
    }

    fun isFuture(epochMillis: Long, now: Long = System.currentTimeMillis()): Boolean = epochMillis > now
    fun isPast(epochMillis: Long, now: Long = System.currentTimeMillis()): Boolean = epochMillis < now
}
