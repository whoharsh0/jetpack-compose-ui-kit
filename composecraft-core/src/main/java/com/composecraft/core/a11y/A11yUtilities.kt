package com.composecraft.core.a11y

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import kotlin.math.pow

object A11yUtilities {
    fun contrastRatio(foreground: Color, background: Color): Double {
        val l1 = relativeLuminance(foreground) + 0.05
        val l2 = relativeLuminance(background) + 0.05
        return if (l1 > l2) l1 / l2 else l2 / l1
    }

    fun meetsWcagAa(foreground: Color, background: Color, largeText: Boolean = false): Boolean {
        val ratio = contrastRatio(foreground, background)
        return if (largeText) ratio >= 3.0 else ratio >= 4.5
    }

    fun meetsWcagAaa(foreground: Color, background: Color, largeText: Boolean = false): Boolean {
        val ratio = contrastRatio(foreground, background)
        return if (largeText) ratio >= 4.5 else ratio >= 7.0
    }

    fun contentDescription(label: String, state: String? = null): String =
        if (state.isNullOrBlank()) label else "$label, $state"

    private fun relativeLuminance(color: Color): Double {
        fun channel(c: Float): Double {
            val v = c.toDouble()
            return if (v <= 0.03928) v / 12.92 else ((v + 0.055) / 1.055).pow(2.4)
        }
        return 0.2126 * channel(color.red) + 0.7152 * channel(color.green) + 0.0722 * channel(color.blue)
    }
}
