package com.composecraft.ui.theme

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** Spacing, elevation, and motion design tokens — work with any [presets.ThemePreset]. */
object ComposeCraftTokens {
    object Spacing {
        val xxs: Dp = 4.dp
        val xs: Dp = 8.dp
        val sm: Dp = 12.dp
        val md: Dp = 16.dp
        val lg: Dp = 24.dp
        val xl: Dp = 32.dp
        val xxl: Dp = 48.dp
    }

    object Elevation {
        val none: Dp = 0.dp
        val low: Dp = 2.dp
        val medium: Dp = 6.dp
        val high: Dp = 12.dp
    }

    object Motion {
        const val fastMs = 150
        const val normalMs = 300
        const val slowMs = 500
    }

    object TouchTarget {
        val minimum: Dp = 48.dp
    }
}
