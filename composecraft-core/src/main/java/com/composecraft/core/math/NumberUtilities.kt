package com.composecraft.core.math

import kotlin.math.roundToInt

object NumberUtilities {
    fun clamp(value: Int, min: Int, max: Int): Int = value.coerceIn(min, max)
    fun clamp(value: Float, min: Float, max: Float): Float = value.coerceIn(min, max)
    fun clamp(value: Double, min: Double, max: Double): Double = value.coerceIn(min, max)

    fun lerp(start: Float, end: Float, fraction: Float): Float = start + (end - start) * fraction

    fun roundTo(value: Double, decimals: Int): Double {
        val factor = Math.pow(10.0, decimals.toDouble())
        return (value * factor).roundToInt() / factor
    }

    fun formatCompact(value: Long): String = when {
        value >= 1_000_000_000 -> "${roundTo(value / 1_000_000_000.0, 1)}B"
        value >= 1_000_000 -> "${roundTo(value / 1_000_000.0, 1)}M"
        value >= 1_000 -> "${roundTo(value / 1_000.0, 1)}K"
        else -> value.toString()
    }

    fun isBetween(value: Int, min: Int, max: Int): Boolean = value in min..max

    fun percentOf(part: Double, total: Double): Double =
        if (total == 0.0) 0.0 else (part / total) * 100.0

    fun toPercentage(value: Double, decimals: Int = 0): String = "${roundTo(value, decimals)}%"

    fun average(values: List<Double>): Double =
        if (values.isEmpty()) 0.0 else values.sum() / values.size

    fun median(values: List<Int>): Double {
        if (values.isEmpty()) return 0.0
        val sorted = values.sorted()
        val mid = sorted.size / 2
        return if (sorted.size % 2 == 0) (sorted[mid - 1] + sorted[mid]) / 2.0 else sorted[mid].toDouble()
    }

    fun mapRange(value: Float, inMin: Float, inMax: Float, outMin: Float, outMax: Float): Float {
        if (inMax - inMin == 0f) return outMin
        return outMin + (value - inMin) * (outMax - outMin) / (inMax - inMin)
    }

    fun isEven(value: Int): Boolean = value % 2 == 0
    fun isOdd(value: Int): Boolean = value % 2 != 0
}
