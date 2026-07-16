package com.composecraft.core.color

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance

object ColorUtilities {
    fun parseHex(hex: String): Color? = runCatching {
        val clean = hex.removePrefix("#")
        val value = clean.toLong(16)
        when (clean.length) {
            6 -> Color(0xFF000000 or value)
            8 -> Color(value)
            else -> throw IllegalArgumentException()
        }
    }.getOrNull()

    fun toHex(color: Color, includeAlpha: Boolean = false): String {
        val r = (color.red * 255).toInt()
        val g = (color.green * 255).toInt()
        val b = (color.blue * 255).toInt()
        return if (includeAlpha) {
            val a = (color.alpha * 255).toInt()
            "#%02X%02X%02X%02X".format(a, r, g, b)
        } else {
            "#%02X%02X%02X".format(r, g, b)
        }
    }

    fun isDark(color: Color): Boolean = color.luminance() < 0.5f

    fun contentColorFor(background: Color): Color =
        if (isDark(background)) Color.White else Color.Black

    fun withAlpha(color: Color, alpha: Float): Color = color.copy(alpha = alpha)

    fun blend(c1: Color, c2: Color, ratio: Float): Color {
        val r = ratio.coerceIn(0f, 1f)
        return Color(
            red = c1.red * (1 - r) + c2.red * r,
            green = c1.green * (1 - r) + c2.green * r,
            blue = c1.blue * (1 - r) + c2.blue * r,
            alpha = c1.alpha * (1 - r) + c2.alpha * r,
        )
    }
}
