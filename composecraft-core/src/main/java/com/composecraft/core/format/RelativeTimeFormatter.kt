package com.composecraft.core.format

import java.util.concurrent.TimeUnit

object RelativeTimeFormatter {
    fun format(epochMillis: Long, nowMillis: Long = System.currentTimeMillis()): String {
        val diff = nowMillis - epochMillis
        if (diff < TimeUnit.MINUTES.toMillis(1)) return "Just now"
        if (diff < TimeUnit.HOURS.toMillis(1)) return "${TimeUnit.MILLISECONDS.toMinutes(diff)}m ago"
        if (diff < TimeUnit.DAYS.toMillis(1)) return "${TimeUnit.MILLISECONDS.toHours(diff)}h ago"
        if (diff < TimeUnit.DAYS.toMillis(7)) return "${TimeUnit.MILLISECONDS.toDays(diff)}d ago"
        return "${TimeUnit.MILLISECONDS.toDays(diff) / 7}w ago"
    }
}
