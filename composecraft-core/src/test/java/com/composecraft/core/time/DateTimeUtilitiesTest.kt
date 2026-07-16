package com.composecraft.core.time

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DateTimeUtilitiesTest {
    @Test fun isSameDay() {
        val now = System.currentTimeMillis()
        assertTrue(DateTimeUtilities.isSameDay(now, now))
    }

    @Test fun daysBetween() = assertEquals(3, DateTimeUtilities.daysBetween(0, 86_400_000L * 3))
    @Test fun formatDuration() = assertEquals("01:01:01", DateTimeUtilities.formatDurationMillis(3_661_000))
}
