package com.composecraft.ui.theme.presets

import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Color

/** Batch 2 theme color builders — referenced from [ThemePreset.colorScheme]. */
internal object ThemePresetColorsBatch2 {

    fun stone(d: Boolean): ColorScheme = if (d) {
        ThemePresetInternals.scheme(
            primary = Color(0xFFD6D3D1), onPrimary = Color(0xFF1C1917),
            primaryContainer = Color(0xFF44403C), onPrimaryContainer = Color(0xFFF5F5F4),
            secondary = Color(0xFFA8A29E), onSecondary = Color(0xFF1C1917),
            secondaryContainer = Color(0xFF57534E), onSecondaryContainer = Color(0xFFE7E5E4),
            tertiary = Color(0xFF78716C), onTertiary = Color(0xFF1C1917),
            background = Color(0xFF1C1917), onBackground = Color(0xFFFAFAF9),
            surface = Color(0xFF292524), onSurface = Color(0xFFFAFAF9),
            surfaceVariant = Color(0xFF44403C), onSurfaceVariant = Color(0xFFD6D3D1),
            outline = Color(0xFF57534E), dark = true,
        )
    } else {
        ThemePresetInternals.scheme(
            primary = Color(0xFF57534E), onPrimary = Color.White,
            primaryContainer = Color(0xFFE7E5E4), onPrimaryContainer = Color(0xFF292524),
            secondary = Color(0xFF78716C), onSecondary = Color.White,
            secondaryContainer = Color(0xFFF5F5F4), onSecondaryContainer = Color(0xFF44403C),
            tertiary = Color(0xFFA8A29E), onTertiary = Color(0xFF292524),
            background = Color(0xFFFAFAF9), onBackground = Color(0xFF1C1917),
            surface = Color.White, onSurface = Color(0xFF1C1917),
            surfaceVariant = Color(0xFFF5F5F4), onSurfaceVariant = Color(0xFF57534E),
            outline = Color(0xFFD6D3D1), dark = false,
        )
    }

    fun lavender(d: Boolean): ColorScheme = if (d) {
        ThemePresetInternals.scheme(
            primary = Color(0xFFC4B5FD), onPrimary = Color(0xFF2E1065),
            primaryContainer = Color(0xFF5B21B6), onPrimaryContainer = Color(0xFFEDE9FE),
            secondary = Color(0xFFE9D5FF), onSecondary = Color(0xFF581C87),
            secondaryContainer = Color(0xFF7E22CE), onSecondaryContainer = Color(0xFFF3E8FF),
            tertiary = Color(0xFFD8B4FE), onTertiary = Color(0xFF3B0764),
            background = Color(0xFF1A0A2E), onBackground = Color(0xFFEDE9FE),
            surface = Color(0xFF2D1B4E), onSurface = Color(0xFFEDE9FE),
            surfaceVariant = Color(0xFF3B2667), onSurfaceVariant = Color(0xFFE9D5FF),
            outline = Color(0xFF7C3AED), dark = true,
        )
    } else {
        ThemePresetInternals.scheme(
            primary = Color(0xFF7C3AED), onPrimary = Color.White,
            primaryContainer = Color(0xFFEDE9FE), onPrimaryContainer = Color(0xFF4C1D95),
            secondary = Color(0xFFA855F7), onSecondary = Color.White,
            secondaryContainer = Color(0xFFF3E8FF), onSecondaryContainer = Color(0xFF6B21A8),
            tertiary = Color(0xFFC084FC), onTertiary = Color.White,
            background = Color(0xFFFAF5FF), onBackground = Color(0xFF2E1065),
            surface = Color.White, onSurface = Color(0xFF2E1065),
            surfaceVariant = Color(0xFFEDE9FE), onSurfaceVariant = Color(0xFF6D28D9),
            outline = Color(0xFFDDD6FE), dark = false,
        )
    }

    fun crimson(d: Boolean): ColorScheme = if (d) {
        ThemePresetInternals.scheme(
            primary = Color(0xFFF87171), onPrimary = Color(0xFF450A0A),
            primaryContainer = Color(0xFF991B1B), onPrimaryContainer = Color(0xFFFEE2E2),
            secondary = Color(0xFFFCA5A5), onSecondary = Color(0xFF450A0A),
            secondaryContainer = Color(0xFF7F1D1D), onSecondaryContainer = Color(0xFFFECACA),
            tertiary = Color(0xFFFBBF24), onTertiary = Color(0xFF451A03),
            background = Color(0xFF0A0000), onBackground = Color(0xFFFEE2E2),
            surface = Color(0xFF1A0505), onSurface = Color(0xFFFEE2E2),
            surfaceVariant = Color(0xFF3B0A0A), onSurfaceVariant = Color(0xFFFECACA),
            outline = Color(0xFFDC2626), dark = true,
        )
    } else {
        ThemePresetInternals.scheme(
            primary = Color(0xFFDC2626), onPrimary = Color.White,
            primaryContainer = Color(0xFFFEE2E2), onPrimaryContainer = Color(0xFF991B1B),
            secondary = Color(0xFFB91C1C), onSecondary = Color.White,
            secondaryContainer = Color(0xFFFECACA), onSecondaryContainer = Color(0xFF7F1D1D),
            tertiary = Color(0xFFF59E0B), onTertiary = Color.White,
            background = Color(0xFFFFF5F5), onBackground = Color(0xFF450A0A),
            surface = Color.White, onSurface = Color(0xFF450A0A),
            surfaceVariant = Color(0xFFFEE2E2), onSurfaceVariant = Color(0xFF991B1B),
            outline = Color(0xFFFCA5A5), dark = false,
        )
    }

    fun mint(d: Boolean): ColorScheme = if (d) {
        ThemePresetInternals.scheme(
            primary = Color(0xFF6EE7B7), onPrimary = Color(0xFF064E3B),
            primaryContainer = Color(0xFF047857), onPrimaryContainer = Color(0xFFD1FAE5),
            secondary = Color(0xFF99F6E4), onSecondary = Color(0xFF134E4A),
            secondaryContainer = Color(0xFF0F766E), onSecondaryContainer = Color(0xFFCCFBF1),
            tertiary = Color(0xFFA7F3D0), onTertiary = Color(0xFF065F46),
            background = Color(0xFF022C22), onBackground = Color(0xFFD1FAE5),
            surface = Color(0xFF064E3B), onSurface = Color(0xFFD1FAE5),
            surfaceVariant = Color(0xFF065F46), onSurfaceVariant = Color(0xFFA7F3D0),
            outline = Color(0xFF10B981), dark = true,
        )
    } else {
        ThemePresetInternals.scheme(
            primary = Color(0xFF059669), onPrimary = Color.White,
            primaryContainer = Color(0xFFD1FAE5), onPrimaryContainer = Color(0xFF065F46),
            secondary = Color(0xFF0D9488), onSecondary = Color.White,
            secondaryContainer = Color(0xFFCCFBF1), onSecondaryContainer = Color(0xFF115E59),
            tertiary = Color(0xFF34D399), onTertiary = Color.White,
            background = Color(0xFFECFDF5), onBackground = Color(0xFF064E3B),
            surface = Color.White, onSurface = Color(0xFF064E3B),
            surfaceVariant = Color(0xFFD1FAE5), onSurfaceVariant = Color(0xFF047857),
            outline = Color(0xFF6EE7B7), dark = false,
        )
    }

    fun copper(d: Boolean): ColorScheme = if (d) {
        ThemePresetInternals.scheme(
            primary = Color(0xFFF59E0B), onPrimary = Color(0xFF451A03),
            primaryContainer = Color(0xFF92400E), onPrimaryContainer = Color(0xFFFEF3C7),
            secondary = Color(0xFFD97706), onSecondary = Color(0xFF451A03),
            secondaryContainer = Color(0xFF78350F), onSecondaryContainer = Color(0xFFFFEDD5),
            tertiary = Color(0xFFFBBF24), onTertiary = Color(0xFF422006),
            background = Color(0xFF1A0F00), onBackground = Color(0xFFFEF3C7),
            surface = Color(0xFF292018), onSurface = Color(0xFFFEF3C7),
            surfaceVariant = Color(0xFF422006), onSurfaceVariant = Color(0xFFFDE68A),
            outline = Color(0xFFB45309), dark = true,
        )
    } else {
        ThemePresetInternals.scheme(
            primary = Color(0xFFB45309), onPrimary = Color.White,
            primaryContainer = Color(0xFFFEF3C7), onPrimaryContainer = Color(0xFF78350F),
            secondary = Color(0xFFD97706), onSecondary = Color.White,
            secondaryContainer = Color(0xFFFFEDD5), onSecondaryContainer = Color(0xFF92400E),
            tertiary = Color(0xFFF59E0B), onTertiary = Color.White,
            background = Color(0xFFFFFBEB), onBackground = Color(0xFF451A03),
            surface = Color(0xFFFFF7ED), onSurface = Color(0xFF451A03),
            surfaceVariant = Color(0xFFFEF3C7), onSurfaceVariant = Color(0xFF92400E),
            outline = Color(0xFFFCD34D), dark = false,
        )
    }

    fun slatePro(d: Boolean): ColorScheme = if (d) {
        ThemePresetInternals.scheme(
            primary = Color(0xFF94A3B8), onPrimary = Color(0xFF0F172A),
            primaryContainer = Color(0xFF334155), onPrimaryContainer = Color(0xFFF1F5F9),
            secondary = Color(0xFF64748B), onSecondary = Color(0xFF0F172A),
            secondaryContainer = Color(0xFF475569), onSecondaryContainer = Color(0xFFE2E8F0),
            tertiary = Color(0xFF38BDF8), onTertiary = Color(0xFF082F49),
            background = Color(0xFF0F172A), onBackground = Color(0xFFF1F5F9),
            surface = Color(0xFF1E293B), onSurface = Color(0xFFF1F5F9),
            surfaceVariant = Color(0xFF334155), onSurfaceVariant = Color(0xFFCBD5E1),
            outline = Color(0xFF475569), dark = true,
        )
    } else {
        ThemePresetInternals.scheme(
            primary = Color(0xFF475569), onPrimary = Color.White,
            primaryContainer = Color(0xFFE2E8F0), onPrimaryContainer = Color(0xFF1E293B),
            secondary = Color(0xFF64748B), onSecondary = Color.White,
            secondaryContainer = Color(0xFFF1F5F9), onSecondaryContainer = Color(0xFF334155),
            tertiary = Color(0xFF0EA5E9), onTertiary = Color.White,
            background = Color(0xFFF8FAFC), onBackground = Color(0xFF0F172A),
            surface = Color.White, onSurface = Color(0xFF0F172A),
            surfaceVariant = Color(0xFFF1F5F9), onSurfaceVariant = Color(0xFF475569),
            outline = Color(0xFFCBD5E1), dark = false,
        )
    }

    fun honey(d: Boolean): ColorScheme = if (d) {
        ThemePresetInternals.scheme(
            primary = Color(0xFFFBBF24), onPrimary = Color(0xFF422006),
            primaryContainer = Color(0xFF92400E), onPrimaryContainer = Color(0xFFFEF3C7),
            secondary = Color(0xFFFDE68A), onSecondary = Color(0xFF422006),
            secondaryContainer = Color(0xFF78350F), onSecondaryContainer = Color(0xFFFFFBEB),
            tertiary = Color(0xFFF59E0B), onTertiary = Color(0xFF451A03),
            background = Color(0xFF1A1400), onBackground = Color(0xFFFEF3C7),
            surface = Color(0xFF292010), onSurface = Color(0xFFFEF3C7),
            surfaceVariant = Color(0xFF422006), onSurfaceVariant = Color(0xFFFDE68A),
            outline = Color(0xFFD97706), dark = true,
        )
    } else {
        ThemePresetInternals.scheme(
            primary = Color(0xFFD97706), onPrimary = Color.White,
            primaryContainer = Color(0xFFFEF3C7), onPrimaryContainer = Color(0xFF78350F),
            secondary = Color(0xFFF59E0B), onSecondary = Color.White,
            secondaryContainer = Color(0xFFFFFBEB), onSecondaryContainer = Color(0xFF92400E),
            tertiary = Color(0xFFFBBF24), onTertiary = Color(0xFF422006),
            background = Color(0xFFFFFBEB), onBackground = Color(0xFF422006),
            surface = Color(0xFFFFFDF5), onSurface = Color(0xFF422006),
            surfaceVariant = Color(0xFFFEF3C7), onSurfaceVariant = Color(0xFF92400E),
            outline = Color(0xFFFDE68A), dark = false,
        )
    }

    fun berry(d: Boolean): ColorScheme = if (d) {
        ThemePresetInternals.scheme(
            primary = Color(0xFFE879F9), onPrimary = Color(0xFF4A044E),
            primaryContainer = Color(0xFF86198F), onPrimaryContainer = Color(0xFFFAE8FF),
            secondary = Color(0xFFF472B6), onSecondary = Color(0xFF500724),
            secondaryContainer = Color(0xFF9D174D), onSecondaryContainer = Color(0xFFFCE7F3),
            tertiary = Color(0xFFC084FC), onTertiary = Color(0xFF3B0764),
            background = Color(0xFF1A0020), onBackground = Color(0xFFFAE8FF),
            surface = Color(0xFF2D0040), onSurface = Color(0xFFFAE8FF),
            surfaceVariant = Color(0xFF4A1060), onSurfaceVariant = Color(0xFFF0ABFC),
            outline = Color(0xFFC026D3), dark = true,
        )
    } else {
        ThemePresetInternals.scheme(
            primary = Color(0xFFC026D3), onPrimary = Color.White,
            primaryContainer = Color(0xFFFAE8FF), onPrimaryContainer = Color(0xFF86198F),
            secondary = Color(0xFFDB2777), onSecondary = Color.White,
            secondaryContainer = Color(0xFFFCE7F3), onSecondaryContainer = Color(0xFF9D174D),
            tertiary = Color(0xFFA855F7), onTertiary = Color.White,
            background = Color(0xFFFDF4FF), onBackground = Color(0xFF4A044E),
            surface = Color.White, onSurface = Color(0xFF4A044E),
            surfaceVariant = Color(0xFFFAE8FF), onSurfaceVariant = Color(0xFF86198F),
            outline = Color(0xFFE879F9), dark = false,
        )
    }

    fun cloud(d: Boolean): ColorScheme = if (d) {
        ThemePresetInternals.scheme(
            primary = Color(0xFFBAE6FD), onPrimary = Color(0xFF0C4A6E),
            primaryContainer = Color(0xFF0369A1), onPrimaryContainer = Color(0xFFE0F2FE),
            secondary = Color(0xFFE0F2FE), onSecondary = Color(0xFF075985),
            secondaryContainer = Color(0xFF0284C7), onSecondaryContainer = Color(0xFFF0F9FF),
            tertiary = Color(0xFF7DD3FC), onTertiary = Color(0xFF082F49),
            background = Color(0xFF0C1929), onBackground = Color(0xFFF0F9FF),
            surface = Color(0xFF1E3A5F), onSurface = Color(0xFFF0F9FF),
            surfaceVariant = Color(0xFF1E40AF), onSurfaceVariant = Color(0xFFBAE6FD),
            outline = Color(0xFF38BDF8), dark = true,
        )
    } else {
        ThemePresetInternals.scheme(
            primary = Color(0xFF0EA5E9), onPrimary = Color.White,
            primaryContainer = Color(0xFFE0F2FE), onPrimaryContainer = Color(0xFF075985),
            secondary = Color(0xFF38BDF8), onSecondary = Color(0xFF082F49),
            secondaryContainer = Color(0xFFF0F9FF), onSecondaryContainer = Color(0xFF0369A1),
            tertiary = Color(0xFF7DD3FC), onTertiary = Color(0xFF0C4A6E),
            background = Color(0xFFF8FAFC), onBackground = Color(0xFF0C4A6E),
            surface = Color.White, onSurface = Color(0xFF082F49),
            surfaceVariant = Color(0xFFF0F9FF), onSurfaceVariant = Color(0xFF0284C7),
            outline = Color(0xFFBAE6FD), dark = false,
        )
    }

    fun volcanic(): ColorScheme = ThemePresetInternals.scheme(
        primary = Color(0xFFEF4444), onPrimary = Color(0xFF1A0000),
        primaryContainer = Color(0xFF7F1D1D), onPrimaryContainer = Color(0xFFFECACA),
        secondary = Color(0xFFF97316), onSecondary = Color(0xFF1A0500),
        secondaryContainer = Color(0xFF9A3412), onSecondaryContainer = Color(0xFFFFEDD5),
        tertiary = Color(0xFFFCA5A5), onTertiary = Color(0xFF450A0A),
        background = Color(0xFF0A0000), onBackground = Color(0xFFFECACA),
        surface = Color(0xFF1A0808), onSurface = Color(0xFFFFEDD5),
        surfaceVariant = Color(0xFF3B1010), onSurfaceVariant = Color(0xFFFCA5A5),
        outline = Color(0xFFEF4444), dark = true,
    )

    fun tropical(d: Boolean): ColorScheme = if (d) {
        ThemePresetInternals.scheme(
            primary = Color(0xFF4ADE80), onPrimary = Color(0xFF052E16),
            primaryContainer = Color(0xFF15803D), onPrimaryContainer = Color(0xFFDCFCE7),
            secondary = Color(0xFF2DD4BF), onSecondary = Color(0xFF042F2E),
            secondaryContainer = Color(0xFF0F766E), onSecondaryContainer = Color(0xFFCCFBF1),
            tertiary = Color(0xFFFBBF24), onTertiary = Color(0xFF422006),
            background = Color(0xFF022C22), onBackground = Color(0xFFDCFCE7),
            surface = Color(0xFF064E3B), onSurface = Color(0xFFDCFCE7),
            surfaceVariant = Color(0xFF065F46), onSurfaceVariant = Color(0xFF6EE7B7),
            outline = Color(0xFF10B981), dark = true,
        )
    } else {
        ThemePresetInternals.scheme(
            primary = Color(0xFF059669), onPrimary = Color.White,
            primaryContainer = Color(0xFFD1FAE5), onPrimaryContainer = Color(0xFF065F46),
            secondary = Color(0xFF14B8A6), onSecondary = Color.White,
            secondaryContainer = Color(0xFFCCFBF1), onSecondaryContainer = Color(0xFF115E59),
            tertiary = Color(0xFFF59E0B), onTertiary = Color.White,
            background = Color(0xFFECFDF5), onBackground = Color(0xFF064E3B),
            surface = Color(0xFFF0FDF4), onSurface = Color(0xFF064E3B),
            surfaceVariant = Color(0xFFD1FAE5), onSurfaceVariant = Color(0xFF047857),
            outline = Color(0xFF34D399), dark = false,
        )
    }

    fun paper(d: Boolean): ColorScheme = if (d) {
        ThemePresetInternals.scheme(
            primary = Color(0xFFD4D4D8), onPrimary = Color(0xFF18181B),
            primaryContainer = Color(0xFF3F3F46), onPrimaryContainer = Color(0xFFFAFAF9),
            secondary = Color(0xFFA8A29E), onSecondary = Color(0xFF1C1917),
            secondaryContainer = Color(0xFF44403C), onSecondaryContainer = Color(0xFFF5F5F4),
            tertiary = Color(0xFF78716C), onTertiary = Color(0xFF1C1917),
            background = Color(0xFF1C1917), onBackground = Color(0xFFFAFAF9),
            surface = Color(0xFF292524), onSurface = Color(0xFFFAFAF9),
            surfaceVariant = Color(0xFF44403C), onSurfaceVariant = Color(0xFFE7E5E4),
            outline = Color(0xFF57534E), dark = true,
        )
    } else {
        ThemePresetInternals.scheme(
            primary = Color(0xFF44403C), onPrimary = Color(0xFFFFFBF5),
            primaryContainer = Color(0xFFF5F0E8), onPrimaryContainer = Color(0xFF292524),
            secondary = Color(0xFF78716C), onSecondary = Color.White,
            secondaryContainer = Color(0xFFFAF7F2), onSecondaryContainer = Color(0xFF44403C),
            tertiary = Color(0xFFA8A29E), onTertiary = Color(0xFF292524),
            background = Color(0xFFFFFBF5), onBackground = Color(0xFF292524),
            surface = Color(0xFFFFFAF5), onSurface = Color(0xFF292524),
            surfaceVariant = Color(0xFFF5F0E8), onSurfaceVariant = Color(0xFF57534E),
            outline = Color(0xFFD6D3D1), dark = false,
        )
    }

    fun cyber(): ColorScheme = ThemePresetInternals.scheme(
        primary = Color(0xFF00FF00), onPrimary = Color(0xFF001A00),
        primaryContainer = Color(0xFF003300), onPrimaryContainer = Color(0xFF00FF00),
        secondary = Color(0xFF39FF14), onSecondary = Color(0xFF001A00),
        secondaryContainer = Color(0xFF004D00), onSecondaryContainer = Color(0xFF7FFF00),
        tertiary = Color(0xFFADFF2F), onTertiary = Color(0xFF1A2E05),
        background = Color(0xFF000000), onBackground = Color(0xFF00FF00),
        surface = Color(0xFF0A0F0A), onSurface = Color(0xFF39FF14),
        surfaceVariant = Color(0xFF0F1A0F), onSurfaceVariant = Color(0xFF7FFF00),
        outline = Color(0xFF00FF00), dark = true,
    )

    fun peach(d: Boolean): ColorScheme = if (d) {
        ThemePresetInternals.scheme(
            primary = Color(0xFFFDBA74), onPrimary = Color(0xFF431407),
            primaryContainer = Color(0xFF9A3412), onPrimaryContainer = Color(0xFFFFEDD5),
            secondary = Color(0xFFFED7AA), onSecondary = Color(0xFF431407),
            secondaryContainer = Color(0xFF7C2D12), onSecondaryContainer = Color(0xFFFFEDD5),
            tertiary = Color(0xFFFBBF24), onTertiary = Color(0xFF422006),
            background = Color(0xFF1A0A00), onBackground = Color(0xFFFFEDD5),
            surface = Color(0xFF2D1508), onSurface = Color(0xFFFFEDD5),
            surfaceVariant = Color(0xFF4A2510), onSurfaceVariant = Color(0xFFFED7AA),
            outline = Color(0xFFFB923C), dark = true,
        )
    } else {
        ThemePresetInternals.scheme(
            primary = Color(0xFFEA580C), onPrimary = Color.White,
            primaryContainer = Color(0xFFFFEDD5), onPrimaryContainer = Color(0xFF7C2D12),
            secondary = Color(0xFFFB923C), onSecondary = Color.White,
            secondaryContainer = Color(0xFFFFF7ED), onSecondaryContainer = Color(0xFF9A3412),
            tertiary = Color(0xFFFBBF24), onTertiary = Color.White,
            background = Color(0xFFFFF7ED), onBackground = Color(0xFF431407),
            surface = Color(0xFFFFFBF5), onSurface = Color(0xFF431407),
            surfaceVariant = Color(0xFFFFEDD5), onSurfaceVariant = Color(0xFF9A3412),
            outline = Color(0xFFFDBA74), dark = false,
        )
    }

    fun indigoNight(): ColorScheme = ThemePresetInternals.scheme(
        primary = Color(0xFF818CF8), onPrimary = Color(0xFF1E1B4B),
        primaryContainer = Color(0xFF312E81), onPrimaryContainer = Color(0xFFE0E7FF),
        secondary = Color(0xFFA5B4FC), onSecondary = Color(0xFF1E1B4B),
        secondaryContainer = Color(0xFF3730A3), onSecondaryContainer = Color(0xFFE0E7FF),
        tertiary = Color(0xFFC4B5FD), onTertiary = Color(0xFF2E1065),
        background = Color(0xFF0F0A2E), onBackground = Color(0xFFE0E7FF),
        surface = Color(0xFF1A1440), onSurface = Color(0xFFE0E7FF),
        surfaceVariant = Color(0xFF2D2460), onSurfaceVariant = Color(0xFFC4B5FD),
        outline = Color(0xFF6366F1), dark = true,
    )

    fun roseGold(d: Boolean): ColorScheme = if (d) {
        ThemePresetInternals.scheme(
            primary = Color(0xFFF9A8D4), onPrimary = Color(0xFF500724),
            primaryContainer = Color(0xFF9D174D), onPrimaryContainer = Color(0xFFFCE7F3),
            secondary = Color(0xFFD4AF37), onSecondary = Color(0xFF1A1400),
            secondaryContainer = Color(0xFF78350F), onSecondaryContainer = Color(0xFFFEF3C7),
            tertiary = Color(0xFFFBCFE8), onTertiary = Color(0xFF831843),
            background = Color(0xFF1A0510), onBackground = Color(0xFFFCE7F3),
            surface = Color(0xFF2D0A18), onSurface = Color(0xFFFCE7F3),
            surfaceVariant = Color(0xFF4A1530), onSurfaceVariant = Color(0xFFF9A8D4),
            outline = Color(0xFFD4AF37), dark = true,
        )
    } else {
        ThemePresetInternals.scheme(
            primary = Color(0xFFBE185D), onPrimary = Color.White,
            primaryContainer = Color(0xFFFCE7F3), onPrimaryContainer = Color(0xFF831843),
            secondary = Color(0xFFB8860B), onSecondary = Color.White,
            secondaryContainer = Color(0xFFFEF3C7), onSecondaryContainer = Color(0xFF78350F),
            tertiary = Color(0xFFEC4899), onTertiary = Color.White,
            background = Color(0xFFFFF1F2), onBackground = Color(0xFF500724),
            surface = Color.White, onSurface = Color(0xFF500724),
            surfaceVariant = Color(0xFFFCE7F3), onSurfaceVariant = Color(0xFF9D174D),
            outline = Color(0xFFD4AF37), dark = false,
        )
    }

    fun mocha(d: Boolean): ColorScheme = if (d) {
        ThemePresetInternals.scheme(
            primary = Color(0xFFD4A574), onPrimary = Color(0xFF292018),
            primaryContainer = Color(0xFF5C4033), onPrimaryContainer = Color(0xFFF5E6D3),
            secondary = Color(0xFF8B7355), onSecondary = Color(0xFF1A1408),
            secondaryContainer = Color(0xFF3D2E1F), onSecondaryContainer = Color(0xFFEDE0D4),
            tertiary = Color(0xFFA0522D), onTertiary = Color(0xFF2D1810),
            background = Color(0xFF1A1008), onBackground = Color(0xFFF5E6D3),
            surface = Color(0xFF292018), onSurface = Color(0xFFF5E6D3),
            surfaceVariant = Color(0xFF3D2E1F), onSurfaceVariant = Color(0xFFD4A574),
            outline = Color(0xFF8B7355), dark = true,
        )
    } else {
        ThemePresetInternals.scheme(
            primary = Color(0xFF78350F), onPrimary = Color.White,
            primaryContainer = Color(0xFFF5E6D3), onPrimaryContainer = Color(0xFF5C4033),
            secondary = Color(0xFF92400E), onSecondary = Color.White,
            secondaryContainer = Color(0xFFFFEDD5), onSecondaryContainer = Color(0xFF78350F),
            tertiary = Color(0xFFA0522D), onTertiary = Color.White,
            background = Color(0xFFFAF0E6), onBackground = Color(0xFF292018),
            surface = Color(0xFFFFF8F0), onSurface = Color(0xFF292018),
            surfaceVariant = Color(0xFFF5E6D3), onSurfaceVariant = Color(0xFF5C4033),
            outline = Color(0xFFD4A574), dark = false,
        )
    }

    fun electric(d: Boolean): ColorScheme = if (d) {
        ThemePresetInternals.scheme(
            primary = Color(0xFF38BDF8), onPrimary = Color(0xFF082F49),
            primaryContainer = Color(0xFF0369A1), onPrimaryContainer = Color(0xFFE0F2FE),
            secondary = Color(0xFFFACC15), onSecondary = Color(0xFF422006),
            secondaryContainer = Color(0xFF854D0E), onSecondaryContainer = Color(0xFFFEF9C3),
            tertiary = Color(0xFF22D3EE), onTertiary = Color(0xFF083344),
            background = Color(0xFF030712), onBackground = Color(0xFFE0F2FE),
            surface = Color(0xFF0F172A), onSurface = Color(0xFFFEF9C3),
            surfaceVariant = Color(0xFF1E3A5F), onSurfaceVariant = Color(0xFF38BDF8),
            outline = Color(0xFFFACC15), dark = true,
        )
    } else {
        ThemePresetInternals.scheme(
            primary = Color(0xFF0284C7), onPrimary = Color.White,
            primaryContainer = Color(0xFFE0F2FE), onPrimaryContainer = Color(0xFF075985),
            secondary = Color(0xFFEAB308), onSecondary = Color(0xFF422006),
            secondaryContainer = Color(0xFFFEF9C3), onSecondaryContainer = Color(0xFF854D0E),
            tertiary = Color(0xFF06B6D4), onTertiary = Color.White,
            background = Color(0xFFF0F9FF), onBackground = Color(0xFF082F49),
            surface = Color.White, onSurface = Color(0xFF0F172A),
            surfaceVariant = Color(0xFFE0F2FE), onSurfaceVariant = Color(0xFF0284C7),
            outline = Color(0xFFFACC15), dark = false,
        )
    }

    fun glacier(d: Boolean): ColorScheme = if (d) {
        ThemePresetInternals.scheme(
            primary = Color(0xFFBAE6FD), onPrimary = Color(0xFF0C4A6E),
            primaryContainer = Color(0xFF0C4A6E), onPrimaryContainer = Color(0xFFE0F2FE),
            secondary = Color(0xFFE0F2FE), onSecondary = Color(0xFF075985),
            secondaryContainer = Color(0xFF0369A1), onSecondaryContainer = Color(0xFFF0F9FF),
            tertiary = Color(0xFF7DD3FC), onTertiary = Color(0xFF082F49),
            background = Color(0xFF0A1628), onBackground = Color(0xFFF0F9FF),
            surface = Color(0xFF142840), onSurface = Color(0xFFF0F9FF),
            surfaceVariant = Color(0xFF1E4060), onSurfaceVariant = Color(0xFFBAE6FD),
            outline = Color(0xFF38BDF8), dark = true,
        )
    } else {
        ThemePresetInternals.scheme(
            primary = Color(0xFF0284C7), onPrimary = Color.White,
            primaryContainer = Color(0xFFE0F2FE), onPrimaryContainer = Color(0xFF075985),
            secondary = Color(0xFFBAE6FD), onSecondary = Color(0xFF0C4A6E),
            secondaryContainer = Color(0xFFF0F9FF), onSecondaryContainer = Color(0xFF0369A1),
            tertiary = Color(0xFF7DD3FC), onTertiary = Color(0xFF082F49),
            background = Color(0xFFF8FAFC), onBackground = Color(0xFF0C4A6E),
            surface = Color(0xFFF0F9FF), onSurface = Color(0xFF082F49),
            surfaceVariant = Color(0xFFE0F2FE), onSurfaceVariant = Color(0xFF0284C7),
            outline = Color(0xFFBAE6FD), dark = false,
        )
    }

    fun zen(d: Boolean): ColorScheme = if (d) {
        ThemePresetInternals.scheme(
            primary = Color(0xFFD6D3D1), onPrimary = Color(0xFF1C1917),
            primaryContainer = Color(0xFF44403C), onPrimaryContainer = Color(0xFFFAFAF9),
            secondary = Color(0xFFA8A29E), onSecondary = Color(0xFF1C1917),
            secondaryContainer = Color(0xFF57534E), onSecondaryContainer = Color(0xFFF5F5F4),
            tertiary = Color(0xFF78716C), onTertiary = Color(0xFF292524),
            background = Color(0xFF1A1814), onBackground = Color(0xFFF5F5F4),
            surface = Color(0xFF292520), onSurface = Color(0xFFF5F5F4),
            surfaceVariant = Color(0xFF3D3A35), onSurfaceVariant = Color(0xFFD6D3D1),
            outline = Color(0xFF78716C), dark = true,
        )
    } else {
        ThemePresetInternals.scheme(
            primary = Color(0xFF78716C), onPrimary = Color.White,
            primaryContainer = Color(0xFFF5F5F4), onPrimaryContainer = Color(0xFF44403C),
            secondary = Color(0xFFA8A29E), onSecondary = Color.White,
            secondaryContainer = Color(0xFFFAFAF9), onSecondaryContainer = Color(0xFF57534E),
            tertiary = Color(0xFFD6D3D1), onTertiary = Color(0xFF44403C),
            background = Color(0xFFFAFAF9), onBackground = Color(0xFF292524),
            surface = Color(0xFFFFFBF5), onSurface = Color(0xFF44403C),
            surfaceVariant = Color(0xFFF5F5F4), onSurfaceVariant = Color(0xFF78716C),
            outline = Color(0xFFE7E5E4), dark = false,
        )
    }
}

/** Shared scheme builder extracted for batch files. */
internal object ThemePresetInternals {
    fun scheme(
        primary: Color,
        onPrimary: Color,
        primaryContainer: Color,
        onPrimaryContainer: Color,
        secondary: Color,
        onSecondary: Color,
        secondaryContainer: Color,
        onSecondaryContainer: Color,
        tertiary: Color,
        onTertiary: Color,
        background: Color,
        onBackground: Color,
        surface: Color,
        onSurface: Color,
        surfaceVariant: Color,
        onSurfaceVariant: Color,
        outline: Color,
        dark: Boolean,
    ): ColorScheme {
        return if (dark) {
            androidx.compose.material3.darkColorScheme(
                primary = primary, onPrimary = onPrimary,
                primaryContainer = primaryContainer, onPrimaryContainer = onPrimaryContainer,
                secondary = secondary, onSecondary = onSecondary,
                secondaryContainer = secondaryContainer, onSecondaryContainer = onSecondaryContainer,
                tertiary = tertiary, onTertiary = onTertiary,
                background = background, onBackground = onBackground,
                surface = surface, onSurface = onSurface,
                surfaceVariant = surfaceVariant, onSurfaceVariant = onSurfaceVariant,
                outline = outline,
            )
        } else {
            androidx.compose.material3.lightColorScheme(
                primary = primary, onPrimary = onPrimary,
                primaryContainer = primaryContainer, onPrimaryContainer = onPrimaryContainer,
                secondary = secondary, onSecondary = onSecondary,
                secondaryContainer = secondaryContainer, onSecondaryContainer = onSecondaryContainer,
                tertiary = tertiary, onTertiary = onTertiary,
                background = background, onBackground = onBackground,
                surface = surface, onSurface = onSurface,
                surfaceVariant = surfaceVariant, onSurfaceVariant = onSurfaceVariant,
                outline = outline,
            )
        }
    }
}
