package com.composecraft.core.math

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class NumberUtilitiesTest {
    @Test fun clamp() = assertEquals(100, NumberUtilities.clamp(150, 0, 100))
    @Test fun lerp() = assertEquals(50f, NumberUtilities.lerp(0f, 100f, 0.5f))
    @Test fun formatCompact() = assertEquals("1.5M", NumberUtilities.formatCompact(1_500_000))
    @Test fun medianOdd() = assertEquals(3.0, NumberUtilities.median(listOf(1, 3, 5)), 0.001)
    @Test fun isEven() = assertTrue(NumberUtilities.isEven(4))
}
