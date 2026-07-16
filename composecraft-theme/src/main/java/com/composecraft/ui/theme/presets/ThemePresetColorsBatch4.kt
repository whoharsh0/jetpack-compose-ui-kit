package com.composecraft.ui.theme.presets

import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Color

/** Batch 4 — 20 additional theme color builders (84 total). */
internal object ThemePresetColorsBatch4 {

    fun bronze(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFCD7F32), op = Color(0xFF1A0F00), pc = Color(0xFF78350F), opc = Color(0xFFFFEDD5),
        sec = Color(0xFFD97706), os = Color(0xFF1A0F00), sc = Color(0xFF92400E), osc = Color(0xFFFFEDD5),
        ter = Color(0xFFFBBF24), ot = Color(0xFF422006),
        bg = Color(0xFF0F0A04), ob = Color(0xFFFFEDD5), sur = Color(0xFF1A1008), osur = Color(0xFFFFEDD5),
        sv = Color(0xFF292018), osv = Color(0xFFCD7F32), out = Color(0xFF92400E))
    else s(d = false,
        p = Color(0xFFB45309), op = Color.White, pc = Color(0xFFFFEDD5), opc = Color(0xFF78350F),
        sec = Color(0xFFD97706), os = Color.White, sc = Color(0xFFFFF7ED), osc = Color(0xFF92400E),
        ter = Color(0xFFF59E0B), ot = Color.White,
        bg = Color(0xFFFFFBEB), ob = Color(0xFF1A0F00), sur = Color.White, osur = Color(0xFF78350F),
        sv = Color(0xFFFFEDD5), osv = Color(0xFFB45309), out = Color(0xFFD97706))

    fun platinum(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFE5E7EB), op = Color(0xFF111827), pc = Color(0xFF6B7280), opc = Color(0xFFF9FAFB),
        sec = Color(0xFFD1D5DB), os = Color(0xFF111827), sc = Color(0xFF9CA3AF), osc = Color(0xFFF3F4F6),
        ter = Color(0xFFF9FAFB), ot = Color(0xFF374151),
        bg = Color(0xFF030712), ob = Color(0xFFF9FAFB), sur = Color(0xFF111827), osur = Color(0xFFF9FAFB),
        sv = Color(0xFF1F2937), osv = Color(0xFFD1D5DB), out = Color(0xFF6B7280))
    else s(d = false,
        p = Color(0xFF6B7280), op = Color.White, pc = Color(0xFFF3F4F6), opc = Color(0xFF374151),
        sec = Color(0xFF9CA3AF), os = Color.White, sc = Color(0xFFF9FAFB), osc = Color(0xFF4B5563),
        ter = Color(0xFFD1D5DB), ot = Color(0xFF374151),
        bg = Color(0xFFFAFAFA), ob = Color(0xFF111827), sur = Color.White, osur = Color(0xFF374151),
        sv = Color(0xFFF3F4F6), osv = Color(0xFF6B7280), out = Color(0xFFD1D5DB))

    fun onyx() = s(d = true,
        p = Color(0xFFFAFAFA), op = Color(0xFF09090B), pc = Color(0xFF27272A), opc = Color(0xFFFAFAFA),
        sec = Color(0xFFA1A1AA), os = Color(0xFF09090B), sc = Color(0xFF3F3F46), osc = Color(0xFFE4E4E7),
        ter = Color(0xFFD4D4D8), ot = Color(0xFF18181B),
        bg = Color(0xFF000000), ob = Color(0xFFFAFAFA), sur = Color(0xFF09090B), osur = Color(0xFFFAFAFA),
        sv = Color(0xFF18181B), osv = Color(0xFFA1A1AA), out = Color(0xFF27272A))

    fun ivory(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFF5F0E8), op = Color(0xFF292524), pc = Color(0xFF78716C), opc = Color(0xFFFFFBF5),
        sec = Color(0xFFE7E5E4), os = Color(0xFF292524), sc = Color(0xFFA8A29E), osc = Color(0xFFFAFAF9),
        ter = Color(0xFFD6D3D1), ot = Color(0xFF44403C),
        bg = Color(0xFF1C1917), ob = Color(0xFFFFFBF5), sur = Color(0xFF292524), osur = Color(0xFFFFFBF5),
        sv = Color(0xFF44403C), osv = Color(0xFFD6D3D1), out = Color(0xFF78716C))
    else s(d = false,
        p = Color(0xFF78716C), op = Color.White, pc = Color(0xFFF5F5F4), opc = Color(0xFF44403C),
        sec = Color(0xFFA8A29E), os = Color.White, sc = Color(0xFFFFFBF5), osc = Color(0xFF57534E),
        ter = Color(0xFFD6D3D1), ot = Color(0xFF44403C),
        bg = Color(0xFFFFFBF5), ob = Color(0xFF292524), sur = Color(0xFFFFFDF8), osur = Color(0xFF44403C),
        sv = Color(0xFFF5F0E8), osv = Color(0xFF78716C), out = Color(0xFFE7E5E4))

    fun terracotta(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFEA580C), op = Color(0xFF1A0800), pc = Color(0xFF9A3412), opc = Color(0xFFFFEDD5),
        sec = Color(0xFFFB923C), os = Color(0xFF1A0800), sc = Color(0xFFC2410C), osc = Color(0xFFFFEDD5),
        ter = Color(0xFFFDBA74), ot = Color(0xFF431407),
        bg = Color(0xFF140600), ob = Color(0xFFFFEDD5), sur = Color(0xFF1F0A00), osur = Color(0xFFFFEDD5),
        sv = Color(0xFF431407), osv = Color(0xFFFB923C), out = Color(0xFFEA580C))
    else s(d = false,
        p = Color(0xFFEA580C), op = Color.White, pc = Color(0xFFFFEDD5), opc = Color(0xFF9A3412),
        sec = Color(0xFFF97316), os = Color.White, sc = Color(0xFFFFF7ED), osc = Color(0xFFC2410C),
        ter = Color(0xFFFB923C), ot = Color.White,
        bg = Color(0xFFFFF7ED), ob = Color(0xFF431407), sur = Color.White, osur = Color(0xFF9A3412),
        sv = Color(0xFFFFEDD5), osv = Color(0xFFEA580C), out = Color(0xFFFDBA74))

    fun sepia(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFD4A574), op = Color(0xFF1A1208), pc = Color(0xFF6B4423), opc = Color(0xFFFEF3C7),
        sec = Color(0xFFA16207), os = Color(0xFF1A1208), sc = Color(0xFF854D0E), osc = Color(0xFFFEF3C7),
        ter = Color(0xFFFDE68A), ot = Color(0xFF422006),
        bg = Color(0xFF120C06), ob = Color(0xFFFEF3C7), sur = Color(0xFF1A1208), osur = Color(0xFFFEF3C7),
        sv = Color(0xFF292018), osv = Color(0xFFD4A574), out = Color(0xFF854D0E))
    else s(d = false,
        p = Color(0xFF92400E), op = Color.White, pc = Color(0xFFFEF3C7), opc = Color(0xFF6B4423),
        sec = Color(0xFFB45309), os = Color.White, sc = Color(0xFFFFFBEB), osc = Color(0xFF78350F),
        ter = Color(0xFFD97706), ot = Color.White,
        bg = Color(0xFFFFFBEB), ob = Color(0xFF292018), sur = Color(0xFFFFFDF5), osur = Color(0xFF6B4423),
        sv = Color(0xFFFEF3C7), osv = Color(0xFF92400E), out = Color(0xFFD4A574))

    fun marine(d: Boolean) = if (d) s(d = true,
        p = Color(0xFF38BDF8), op = Color(0xFF082F49), pc = Color(0xFF0369A1), opc = Color(0xFFE0F2FE),
        sec = Color(0xFF0EA5E9), os = Color(0xFF082F49), sc = Color(0xFF0284C7), osc = Color(0xFFE0F2FE),
        ter = Color(0xFF7DD3FC), ot = Color(0xFF0C4A6E),
        bg = Color(0xFF020A14), ob = Color(0xFFE0F2FE), sur = Color(0xFF082F49), osur = Color(0xFFE0F2FE),
        sv = Color(0xFF0C4A6E), osv = Color(0xFF38BDF8), out = Color(0xFF0284C7))
    else s(d = false,
        p = Color(0xFF0284C7), op = Color.White, pc = Color(0xFFE0F2FE), opc = Color(0xFF0369A1),
        sec = Color(0xFF0EA5E9), os = Color.White, sc = Color(0xFFF0F9FF), osc = Color(0xFF075985),
        ter = Color(0xFF38BDF8), ot = Color.White,
        bg = Color(0xFFF0F9FF), ob = Color(0xFF082F49), sur = Color.White, osur = Color(0xFF0C4A6E),
        sv = Color(0xFFE0F2FE), osv = Color(0xFF0284C7), out = Color(0xFF7DD3FC))

    fun saffron(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFF59E0B), op = Color(0xFF451A03), pc = Color(0xFFB45309), opc = Color(0xFFFFFBEB),
        sec = Color(0xFFFBBF24), os = Color(0xFF451A03), sc = Color(0xFFD97706), osc = Color(0xFFFFFBEB),
        ter = Color(0xFFFDE68A), ot = Color(0xFF422006),
        bg = Color(0xFF1A0E00), ob = Color(0xFFFFFBEB), sur = Color(0xFF292010), osur = Color(0xFFFFFBEB),
        sv = Color(0xFF422006), osv = Color(0xFFFBBF24), out = Color(0xFFD97706))
    else s(d = false,
        p = Color(0xFFD97706), op = Color.White, pc = Color(0xFFFFFBEB), opc = Color(0xFFB45309),
        sec = Color(0xFFF59E0B), os = Color(0xFF451A03), sc = Color(0xFFFEF3C7), osc = Color(0xFF92400E),
        ter = Color(0xFFFBBF24), ot = Color(0xFF451A03),
        bg = Color(0xFFFFFBEB), ob = Color(0xFF451A03), sur = Color.White, osur = Color(0xFF78350F),
        sv = Color(0xFFFEF3C7), osv = Color(0xFFD97706), out = Color(0xFFFDE68A))

    fun lilac(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFE879F9), op = Color(0xFF4A044E), pc = Color(0xFF86198F), opc = Color(0xFFFAE8FF),
        sec = Color(0xFFF0ABFC), os = Color(0xFF4A044E), sc = Color(0xFFA21CAF), osc = Color(0xFFFAE8FF),
        ter = Color(0xFFF5D0FE), ot = Color(0xFF701A75),
        bg = Color(0xFF140014), ob = Color(0xFFFAE8FF), sur = Color(0xFF1F001F), osur = Color(0xFFFAE8FF),
        sv = Color(0xFF4A044E), osv = Color(0xFFE879F9), out = Color(0xFFA21CAF))
    else s(d = false,
        p = Color(0xFFC026D3), op = Color.White, pc = Color(0xFFFAE8FF), opc = Color(0xFF86198F),
        sec = Color(0xFFD946EF), os = Color.White, sc = Color(0xFFFDF4FF), osc = Color(0xFF701A75),
        ter = Color(0xFFE879F9), ot = Color.White,
        bg = Color(0xFFFDF4FF), ob = Color(0xFF4A044E), sur = Color.White, osur = Color(0xFF701A75),
        sv = Color(0xFFFAE8FF), osv = Color(0xFFC026D3), out = Color(0xFFF0ABFC))

    fun iron() = s(d = true,
        p = Color(0xFF71717A), op = Color(0xFF09090B), pc = Color(0xFF3F3F46), opc = Color(0xFFFAFAFA),
        sec = Color(0xFF52525B), os = Color(0xFFFAFAFA), sc = Color(0xFF27272A), osc = Color(0xFFE4E4E7),
        ter = Color(0xFFA1A1AA), ot = Color(0xFF18181B),
        bg = Color(0xFF09090B), ob = Color(0xFFFAFAFA), sur = Color(0xFF18181B), osur = Color(0xFFFAFAFA),
        sv = Color(0xFF27272A), osv = Color(0xFFA1A1AA), out = Color(0xFF3F3F46))

    fun cobalt(d: Boolean) = if (d) s(d = true,
        p = Color(0xFF3B82F6), op = Color(0xFF1E3A8A), pc = Color(0xFF1D4ED8), opc = Color(0xFFDBEAFE),
        sec = Color(0xFF2563EB), os = Color.White, sc = Color(0xFF1E40AF), osc = Color(0xFFDBEAFE),
        ter = Color(0xFF60A5FA), ot = Color(0xFF1E3A8A),
        bg = Color(0xFF020617), ob = Color(0xFFDBEAFE), sur = Color(0xFF0F172A), osur = Color(0xFFDBEAFE),
        sv = Color(0xFF1E3A8A), osv = Color(0xFF60A5FA), out = Color(0xFF2563EB))
    else s(d = false,
        p = Color(0xFF1D4ED8), op = Color.White, pc = Color(0xFFDBEAFE), opc = Color(0xFF1E40AF),
        sec = Color(0xFF2563EB), os = Color.White, sc = Color(0xFFEFF6FF), osc = Color(0xFF1D4ED8),
        ter = Color(0xFF3B82F6), ot = Color.White,
        bg = Color(0xFFEFF6FF), ob = Color(0xFF1E3A8A), sur = Color.White, osur = Color(0xFF1E40AF),
        sv = Color(0xFFDBEAFE), osv = Color(0xFF1D4ED8), out = Color(0xFF93C5FD))

    fun jade(d: Boolean) = if (d) s(d = true,
        p = Color(0xFF2DD4BF), op = Color(0xFF042F2E), pc = Color(0xFF0F766E), opc = Color(0xFFCCFBF1),
        sec = Color(0xFF14B8A6), os = Color(0xFF042F2E), sc = Color(0xFF0D9488), osc = Color(0xFFCCFBF1),
        ter = Color(0xFF5EEAD4), ot = Color(0xFF134E4A),
        bg = Color(0xFF011A18), ob = Color(0xFFCCFBF1), sur = Color(0xFF042F2E), osur = Color(0xFFCCFBF1),
        sv = Color(0xFF134E4A), osv = Color(0xFF2DD4BF), out = Color(0xFF0D9488))
    else s(d = false,
        p = Color(0xFF0D9488), op = Color.White, pc = Color(0xFFCCFBF1), opc = Color(0xFF115E59),
        sec = Color(0xFF14B8A6), os = Color.White, sc = Color(0xFFF0FDFA), osc = Color(0xFF0F766E),
        ter = Color(0xFF2DD4BF), ot = Color.White,
        bg = Color(0xFFF0FDFA), ob = Color(0xFF042F2E), sur = Color.White, osur = Color(0xFF115E59),
        sv = Color(0xFFCCFBF1), osv = Color(0xFF0D9488), out = Color(0xFF5EEAD4))

    fun magentaBurst(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFF472B6), op = Color(0xFF500724), pc = Color(0xFFBE185D), opc = Color(0xFFFCE7F3),
        sec = Color(0xFFEC4899), os = Color(0xFF500724), sc = Color(0xFFDB2777), osc = Color(0xFFFCE7F3),
        ter = Color(0xFFF9A8D4), ot = Color(0xFF831843),
        bg = Color(0xFF1A0010), ob = Color(0xFFFCE7F3), sur = Color(0xFF2D0018), osur = Color(0xFFFCE7F3),
        sv = Color(0xFF500724), osv = Color(0xFFF472B6), out = Color(0xFFDB2777))
    else s(d = false,
        p = Color(0xFFDB2777), op = Color.White, pc = Color(0xFFFCE7F3), opc = Color(0xFFBE185D),
        sec = Color(0xFFEC4899), os = Color.White, sc = Color(0xFFFDF2F8), osc = Color(0xFF9D174D),
        ter = Color(0xFFF472B6), ot = Color.White,
        bg = Color(0xFFFDF2F8), ob = Color(0xFF500724), sur = Color.White, osur = Color(0xFF831843),
        sv = Color(0xFFFCE7F3), osv = Color(0xFFDB2777), out = Color(0xFFF9A8D4))

    fun slateNight() = s(d = true,
        p = Color(0xFF64748B), op = Color(0xFF0F172A), pc = Color(0xFF334155), opc = Color(0xFFF1F5F9),
        sec = Color(0xFF475569), os = Color(0xFFF1F5F9), sc = Color(0xFF1E293B), osc = Color(0xFFCBD5E1),
        ter = Color(0xFF94A3B8), ot = Color(0xFF0F172A),
        bg = Color(0xFF020617), ob = Color(0xFFF1F5F9), sur = Color(0xFF0F172A), osur = Color(0xFFF1F5F9),
        sv = Color(0xFF1E293B), osv = Color(0xFF94A3B8), out = Color(0xFF334155))

    fun cream(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFFEF3C7), op = Color(0xFF422006), pc = Color(0xFF92400E), opc = Color(0xFFFFFBEB),
        sec = Color(0xFFFDE68A), os = Color(0xFF422006), sc = Color(0xFFD97706), osc = Color(0xFFFFFBEB),
        ter = Color(0xFFFBBF24), ot = Color(0xFF451A03),
        bg = Color(0xFF1A1408), ob = Color(0xFFFFFBEB), sur = Color(0xFF292010), osur = Color(0xFFFFFBEB),
        sv = Color(0xFF422006), osv = Color(0xFFFDE68A), out = Color(0xFF92400E))
    else s(d = false,
        p = Color(0xFF78716C), op = Color.White, pc = Color(0xFFFFFBEB), opc = Color(0xFF57534E),
        sec = Color(0xFFA8A29E), os = Color.White, sc = Color(0xFFFFFDF5), osc = Color(0xFF44403C),
        ter = Color(0xFFFEF3C7), ot = Color(0xFF422006),
        bg = Color(0xFFFFFDF5), ob = Color(0xFF292524), sur = Color(0xFFFFFBEB), osur = Color(0xFF44403C),
        sv = Color(0xFFFEF3C7), osv = Color(0xFF78716C), out = Color(0xFFE7E5E4))

    fun bamboo(d: Boolean) = if (d) s(d = true,
        p = Color(0xFF84CC16), op = Color(0xFF1A2E05), pc = Color(0xFF4D7C0F), opc = Color(0xFFECFCCB),
        sec = Color(0xFFA3E635), os = Color(0xFF1A2E05), sc = Color(0xFF65A30D), osc = Color(0xFFECFCCB),
        ter = Color(0xFFBEF264), ot = Color(0xFF365314),
        bg = Color(0xFF0A1400), ob = Color(0xFFECFCCB), sur = Color(0xFF142000), osur = Color(0xFFECFCCB),
        sv = Color(0xFF365314), osv = Color(0xFFA3E635), out = Color(0xFF65A30D))
    else s(d = false,
        p = Color(0xFF65A30D), op = Color.White, pc = Color(0xFFECFCCB), opc = Color(0xFF4D7C0F),
        sec = Color(0xFF84CC16), os = Color.White, sc = Color(0xFFF7FEE7), osc = Color(0xFF3F6212),
        ter = Color(0xFFA3E635), ot = Color(0xFF365314),
        bg = Color(0xFFF7FEE7), ob = Color(0xFF1A2E05), sur = Color.White, osur = Color(0xFF365314),
        sv = Color(0xFFECFCCB), osv = Color(0xFF65A30D), out = Color(0xFFBEF264))

    fun flame() = s(d = true,
        p = Color(0xFFEF4444), op = Color(0xFF1A0000), pc = Color(0xFF991B1B), opc = Color(0xFFFEE2E2),
        sec = Color(0xFFF97316), os = Color(0xFF1A0800), sc = Color(0xFFEA580C), osc = Color(0xFFFFEDD5),
        ter = Color(0xFFFBBF24), ot = Color(0xFF422006),
        bg = Color(0xFF0A0000), ob = Color(0xFFFEE2E2), sur = Color(0xFF1A0000), osur = Color(0xFFFEE2E2),
        sv = Color(0xFF450A0A), osv = Color(0xFFF87171), out = Color(0xFFDC2626))

    fun polarNight() = s(d = true,
        p = Color(0xFF67E8F9), op = Color(0xFF083344), pc = Color(0xFF155E75), opc = Color(0xFFCFFAFE),
        sec = Color(0xFF22D3EE), os = Color(0xFF083344), sc = Color(0xFF0E7490), osc = Color(0xFFCFFAFE),
        ter = Color(0xFFA5F3FC), ot = Color(0xFF164E63),
        bg = Color(0xFF001018), ob = Color(0xFFCFFAFE), sur = Color(0xFF042028), osur = Color(0xFFCFFAFE),
        sv = Color(0xFF164E63), osv = Color(0xFF67E8F9), out = Color(0xFF0E7490))

    fun rosewood(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFBE123C), op = Color.White, pc = Color(0xFF881337), opc = Color(0xFFFFE4E6),
        sec = Color(0xFF9F1239), os = Color.White, sc = Color(0xFF4C0519), osc = Color(0xFFFECDD3),
        ter = Color(0xFFFDA4AF), ot = Color(0xFF881337),
        bg = Color(0xFF1A0010), ob = Color(0xFFFFE4E6), sur = Color(0xFF2D0018), osur = Color(0xFFFFE4E6),
        sv = Color(0xFF500724), osv = Color(0xFFFDA4AF), out = Color(0xFFBE123C))
    else s(d = false,
        p = Color(0xFF9F1239), op = Color.White, pc = Color(0xFFFFE4E6), opc = Color(0xFF881337),
        sec = Color(0xFFBE123C), os = Color.White, sc = Color(0xFFFFF1F2), osc = Color(0xFF9F1239),
        ter = Color(0xFFF43F5E), ot = Color.White,
        bg = Color(0xFFFFF1F2), ob = Color(0xFF4C0519), sur = Color.White, osur = Color(0xFF881337),
        sv = Color(0xFFFFE4E6), osv = Color(0xFFBE123C), out = Color(0xFFFDA4AF))

    fun periwinkle(d: Boolean) = if (d) s(d = true,
        p = Color(0xFF818CF8), op = Color(0xFF1E1B4B), pc = Color(0xFF4338CA), opc = Color(0xFFE0E7FF),
        sec = Color(0xFFA5B4FC), os = Color(0xFF1E1B4B), sc = Color(0xFF4F46E5), osc = Color(0xFFE0E7FF),
        ter = Color(0xFFC7D2FE), ot = Color(0xFF312E81),
        bg = Color(0xFF0A0820), ob = Color(0xFFE0E7FF), sur = Color(0xFF1E1B4B), osur = Color(0xFFE0E7FF),
        sv = Color(0xFF312E81), osv = Color(0xFF818CF8), out = Color(0xFF4F46E5))
    else s(d = false,
        p = Color(0xFF4F46E5), op = Color.White, pc = Color(0xFFE0E7FF), opc = Color(0xFF3730A3),
        sec = Color(0xFF6366F1), os = Color.White, sc = Color(0xFFEEF2FF), osc = Color(0xFF4338CA),
        ter = Color(0xFF818CF8), ot = Color.White,
        bg = Color(0xFFEEF2FF), ob = Color(0xFF1E1B4B), sur = Color.White, osur = Color(0xFF312E81),
        sv = Color(0xFFE0E7FF), osv = Color(0xFF4F46E5), out = Color(0xFFC7D2FE))

    private fun s(
        d: Boolean,
        p: Color, op: Color, pc: Color, opc: Color,
        sec: Color, os: Color, sc: Color, osc: Color,
        ter: Color, ot: Color,
        bg: Color, ob: Color, sur: Color, osur: Color,
        sv: Color, osv: Color, out: Color,
    ): ColorScheme = ThemePresetInternals.scheme(
        primary = p, onPrimary = op, primaryContainer = pc, onPrimaryContainer = opc,
        secondary = sec, onSecondary = os, secondaryContainer = sc, onSecondaryContainer = osc,
        tertiary = ter, onTertiary = ot,
        background = bg, onBackground = ob, surface = sur, onSurface = osur,
        surfaceVariant = sv, onSurfaceVariant = osv, outline = out, dark = d,
    )
}
