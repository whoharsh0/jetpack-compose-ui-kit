package com.composecraft.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import com.composecraft.ui.theme.presets.ThemePreset
import com.composecraft.ui.theme.presets.colorScheme
import com.composecraft.ui.theme.presets.isDarkByDefault

/**
 * ComposeCraft design system theme with 24 preset palettes.
 *
 * ```
 * ComposeCraftTheme(preset = ThemePreset.BOHO) {
 *     PrimaryGradientButton(text = "Continue", onClick = {})
 * }
 * ```
 */
@Composable
fun ComposeCraftTheme(
    preset: ThemePreset = ThemePreset.DEFAULT,
    darkTheme: Boolean = preset.isDarkByDefault() || isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = preset.colorScheme(darkTheme),
        typography = ComposeCraftTypography,
        content = content,
    )
}
