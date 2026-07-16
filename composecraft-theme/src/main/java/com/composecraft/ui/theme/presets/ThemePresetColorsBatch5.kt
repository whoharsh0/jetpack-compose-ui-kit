package com.composecraft.ui.theme.presets

import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Color

/** Batch 5 — 16 additional theme color builders (100 total). */
internal object ThemePresetColorsBatch5 {

    fun moss(d: Boolean) = if (d) s(d = true,
        p = Color(0xFF86EFAC), op = Color(0xFF14532D), pc = Color(0xFF166534), opc = Color(0xFFDCFCE7),
        sec = Color(0xFF4ADE80), os = Color(0xFF14532D), sc = Color(0xFF15803D), osc = Color(0xFFDCFCE7),
        ter = Color(0xFFBBF7D0), ot = Color(0xFF166534),
        bg = Color(0xFF052E16), ob = Color(0xFFDCFCE7), sur = Color(0xFF14532D), osur = Color(0xFFDCFCE7),
        sv = Color(0xFF166534), osv = Color(0xFF86EFAC), out = Color(0xFF22C55E))
    else s(d = false,
        p = Color(0xFF16A34A), op = Color.White, pc = Color(0xFFDCFCE7), opc = Color(0xFF166534),
        sec = Color(0xFF22C55E), os = Color.White, sc = Color(0xFFF0FDF4), osc = Color(0xFF15803D),
        ter = Color(0xFF4ADE80), ot = Color.White,
        bg = Color(0xFFF0FDF4), ob = Color(0xFF14532D), sur = Color.White, osur = Color(0xFF166534),
        sv = Color(0xFFDCFCE7), osv = Color(0xFF16A34A), out = Color(0xFF86EFAC))

    fun cinnamon(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFD97706), op = Color(0xFF1A0A00), pc = Color(0xFF92400E), opc = Color(0xFFFFEDD5),
        sec = Color(0xFFF59E0B), os = Color(0xFF1A0A00), sc = Color(0xFFB45309), osc = Color(0xFFFFEDD5),
        ter = Color(0xFFFBBF24), ot = Color(0xFF451A03),
        bg = Color(0xFF140800), ob = Color(0xFFFFEDD5), sur = Color(0xFF1F1000), osur = Color(0xFFFFEDD5),
        sv = Color(0xFF431407), osv = Color(0xFFF59E0B), out = Color(0xFFEA580C))
    else s(d = false,
        p = Color(0xFFB45309), op = Color.White, pc = Color(0xFFFFEDD5), opc = Color(0xFF92400E),
        sec = Color(0xFFD97706), os = Color.White, sc = Color(0xFFFFF7ED), osc = Color(0xFF78350F),
        ter = Color(0xFFF59E0B), ot = Color.White,
        bg = Color(0xFFFFF7ED), ob = Color(0xFF431407), sur = Color.White, osur = Color(0xFF78350F),
        sv = Color(0xFFFFEDD5), osv = Color(0xFFB45309), out = Color(0xFFFBBF24))

    fun denim(d: Boolean) = if (d) s(d = true,
        p = Color(0xFF60A5FA), op = Color(0xFF1E3A5F), pc = Color(0xFF1D4ED8), opc = Color(0xFFDBEAFE),
        sec = Color(0xFF3B82F6), os = Color.White, sc = Color(0xFF1E40AF), osc = Color(0xFFDBEAFE),
        ter = Color(0xFF93C5FD), ot = Color(0xFF1E3A8A),
        bg = Color(0xFF0A1628), ob = Color(0xFFDBEAFE), sur = Color(0xFF1E293B), osur = Color(0xFFDBEAFE),
        sv = Color(0xFF334155), osv = Color(0xFF60A5FA), out = Color(0xFF2563EB))
    else s(d = false,
        p = Color(0xFF2563EB), op = Color.White, pc = Color(0xFFDBEAFE), opc = Color(0xFF1E40AF),
        sec = Color(0xFF1D4ED8), os = Color.White, sc = Color(0xFFEFF6FF), osc = Color(0xFF1D4ED8),
        ter = Color(0xFF3B82F6), ot = Color.White,
        bg = Color(0xFFF8FAFC), ob = Color(0xFF1E3A5F), sur = Color.White, osur = Color(0xFF1E40AF),
        sv = Color(0xFFE2E8F0), osv = Color(0xFF2563EB), out = Color(0xFF93C5FD))

    fun fog(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFCBD5E1), op = Color(0xFF0F172A), pc = Color(0xFF475569), opc = Color(0xFFF1F5F9),
        sec = Color(0xFF94A3B8), os = Color(0xFF0F172A), sc = Color(0xFF64748B), osc = Color(0xFFE2E8F0),
        ter = Color(0xFFE2E8F0), ot = Color(0xFF334155),
        bg = Color(0xFF0F172A), ob = Color(0xFFF1F5F9), sur = Color(0xFF1E293B), osur = Color(0xFFF1F5F9),
        sv = Color(0xFF334155), osv = Color(0xFFCBD5E1), out = Color(0xFF64748B))
    else s(d = false,
        p = Color(0xFF64748B), op = Color.White, pc = Color(0xFFF1F5F9), opc = Color(0xFF475569),
        sec = Color(0xFF94A3B8), os = Color.White, sc = Color(0xFFF8FAFC), osc = Color(0xFF475569),
        ter = Color(0xFFCBD5E1), ot = Color(0xFF334155),
        bg = Color(0xFFF8FAFC), ob = Color(0xFF0F172A), sur = Color(0xFFF1F5F9), osur = Color(0xFF334155),
        sv = Color(0xFFE2E8F0), osv = Color(0xFF64748B), out = Color(0xFFCBD5E1))

    fun ink() = s(d = true,
        p = Color(0xFFE5E5E5), op = Color(0xFF0A0A0A), pc = Color(0xFF262626), opc = Color(0xFFFAFAFA),
        sec = Color(0xFFA3A3A3), os = Color(0xFF0A0A0A), sc = Color(0xFF404040), osc = Color(0xFFE5E5E5),
        ter = Color(0xFFD4D4D4), ot = Color(0xFF171717),
        bg = Color(0xFF000000), ob = Color(0xFFFAFAFA), sur = Color(0xFF0A0A0A), osur = Color(0xFFFAFAFA),
        sv = Color(0xFF171717), osv = Color(0xFFA3A3A3), out = Color(0xFF262626))

    fun citrus(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFF97316), op = Color(0xFF1A0800), pc = Color(0xFFEA580C), opc = Color(0xFFFFEDD5),
        sec = Color(0xFFFACC15), os = Color(0xFF422006), sc = Color(0xFFEAB308), osc = Color(0xFFFEF9C3),
        ter = Color(0xFF84CC16), ot = Color(0xFF1A2E05),
        bg = Color(0xFF1A0E00), ob = Color(0xFFFFEDD5), sur = Color(0xFF292010), osur = Color(0xFFFFEDD5),
        sv = Color(0xFF431407), osv = Color(0xFFF97316), out = Color(0xFFEA580C))
    else s(d = false,
        p = Color(0xFFEA580C), op = Color.White, pc = Color(0xFFFFEDD5), opc = Color(0xFF9A3412),
        sec = Color(0xFFEAB308), os = Color(0xFF422006), sc = Color(0xFFFEF9C3), osc = Color(0xFF854D0E),
        ter = Color(0xFF84CC16), ot = Color.White,
        bg = Color(0xFFFFFBEB), ob = Color(0xFF431407), sur = Color.White, osur = Color(0xFF9A3412),
        sv = Color(0xFFFFEDD5), osv = Color(0xFFEA580C), out = Color(0xFFFBBF24))

    fun moonlight() = s(d = true,
        p = Color(0xFFBAE6FD), op = Color(0xFF0C4A6E), pc = Color(0xFF0369A1), opc = Color(0xFFE0F2FE),
        sec = Color(0xFF7DD3FC), os = Color(0xFF0C4A6E), sc = Color(0xFF0284C7), osc = Color(0xFFE0F2FE),
        ter = Color(0xFFE0F2FE), ot = Color(0xFF075985),
        bg = Color(0xFF020617), ob = Color(0xFFE0F2FE), sur = Color(0xFF0F172A), osur = Color(0xFFE0F2FE),
        sv = Color(0xFF1E293B), osv = Color(0xFF7DD3FC), out = Color(0xFF334155))

    fun porcelain(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFF5F5F4), op = Color(0xFF292524), pc = Color(0xFF78716C), opc = Color(0xFFFAFAF9),
        sec = Color(0xFFE7E5E4), os = Color(0xFF292524), sc = Color(0xFFA8A29E), osc = Color(0xFFFAFAF9),
        ter = Color(0xFFD6D3D1), ot = Color(0xFF44403C),
        bg = Color(0xFF1C1917), ob = Color(0xFFFAFAF9), sur = Color(0xFF292524), osur = Color(0xFFFAFAF9),
        sv = Color(0xFF44403C), osv = Color(0xFFE7E5E4), out = Color(0xFF78716C))
    else s(d = false,
        p = Color(0xFF57534E), op = Color.White, pc = Color(0xFFFAFAF9), opc = Color(0xFF44403C),
        sec = Color(0xFF78716C), os = Color.White, sc = Color(0xFFF5F5F4), osc = Color(0xFF57534E),
        ter = Color(0xFFA8A29E), ot = Color.White,
        bg = Color(0xFFFFFBF5), ob = Color(0xFF292524), sur = Color(0xFFFFFDF8), osur = Color(0xFF44403C),
        sv = Color(0xFFF5F5F4), osv = Color(0xFF78716C), out = Color(0xFFE7E5E4))

    fun hazelnut(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFD4A574), op = Color(0xFF1A1008), pc = Color(0xFF78350F), opc = Color(0xFFFEF3C7),
        sec = Color(0xFFA16207), os = Color(0xFF1A1008), sc = Color(0xFF92400E), osc = Color(0xFFFFEDD5),
        ter = Color(0xFFFBBF24), ot = Color(0xFF422006),
        bg = Color(0xFF120C06), ob = Color(0xFFFEF3C7), sur = Color(0xFF1A1008), osur = Color(0xFFFEF3C7),
        sv = Color(0xFF292018), osv = Color(0xFFD4A574), out = Color(0xFF92400E))
    else s(d = false,
        p = Color(0xFF92400E), op = Color.White, pc = Color(0xFFFEF3C7), opc = Color(0xFF78350F),
        sec = Color(0xFFB45309), os = Color.White, sc = Color(0xFFFFFBEB), osc = Color(0xFF78350F),
        ter = Color(0xFFD97706), ot = Color.White,
        bg = Color(0xFFFFFBEB), ob = Color(0xFF292018), sur = Color(0xFFFFF7ED), osur = Color(0xFF57534E),
        sv = Color(0xFFFEF3C7), osv = Color(0xFF92400E), out = Color(0xFFD4A574))

    fun aquamarine(d: Boolean) = if (d) s(d = true,
        p = Color(0xFF2DD4BF), op = Color(0xFF042F2E), pc = Color(0xFF0F766E), opc = Color(0xFFCCFBF1),
        sec = Color(0xFF5EEAD4), os = Color(0xFF042F2E), sc = Color(0xFF14B8A6), osc = Color(0xFFCCFBF1),
        ter = Color(0xFF99F6E4), ot = Color(0xFF115E59),
        bg = Color(0xFF011A18), ob = Color(0xFFCCFBF1), sur = Color(0xFF042F2E), osur = Color(0xFFCCFBF1),
        sv = Color(0xFF134E4A), osv = Color(0xFF2DD4BF), out = Color(0xFF0D9488))
    else s(d = false,
        p = Color(0xFF0D9488), op = Color.White, pc = Color(0xFFCCFBF1), opc = Color(0xFF115E59),
        sec = Color(0xFF14B8A6), os = Color.White, sc = Color(0xFFF0FDFA), osc = Color(0xFF0F766E),
        ter = Color(0xFF2DD4BF), ot = Color.White,
        bg = Color(0xFFF0FDFA), ob = Color(0xFF042F2E), sur = Color.White, osur = Color(0xFF115E59),
        sv = Color(0xFFCCFBF1), osv = Color(0xFF0D9488), out = Color(0xFF5EEAD4))

    fun rust(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFDC2626), op = Color.White, pc = Color(0xFF991B1B), opc = Color(0xFFFEE2E2),
        sec = Color(0xFFEA580C), os = Color.White, sc = Color(0xFF9A3412), osc = Color(0xFFFFEDD5),
        ter = Color(0xFF78350F), ot = Color.White,
        bg = Color(0xFF1A0000), ob = Color(0xFFFEE2E2), sur = Color(0xFF2D0000), osur = Color(0xFFFEE2E2),
        sv = Color(0xFF450A0A), osv = Color(0xFFF87171), out = Color(0xFFDC2626))
    else s(d = false,
        p = Color(0xFFB91C1C), op = Color.White, pc = Color(0xFFFEE2E2), opc = Color(0xFF991B1B),
        sec = Color(0xFFEA580C), os = Color.White, sc = Color(0xFFFFEDD5), osc = Color(0xFF9A3412),
        ter = Color(0xFF92400E), ot = Color.White,
        bg = Color(0xFFFFF1F2), ob = Color(0xFF450A0A), sur = Color.White, osur = Color(0xFF991B1B),
        sv = Color(0xFFFEE2E2), osv = Color(0xFFB91C1C), out = Color(0xFFFCA5A5))

    fun frost(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFBAE6FD), op = Color(0xFF0C4A6E), pc = Color(0xFF0369A1), opc = Color(0xFFE0F2FE),
        sec = Color(0xFFE0F2FE), os = Color(0xFF0C4A6E), sc = Color(0xFF7DD3FC), osc = Color(0xFF082F49),
        ter = Color(0xFFF0F9FF), ot = Color(0xFF075985),
        bg = Color(0xFF0C1929), ob = Color(0xFFF0F9FF), sur = Color(0xFF1E3A5F), osur = Color(0xFFF0F9FF),
        sv = Color(0xFF334155), osv = Color(0xFFBAE6FD), out = Color(0xFF64748B))
    else s(d = false,
        p = Color(0xFF0284C7), op = Color.White, pc = Color(0xFFE0F2FE), opc = Color(0xFF0369A1),
        sec = Color(0xFF38BDF8), os = Color.White, sc = Color(0xFFF0F9FF), osc = Color(0xFF075985),
        ter = Color(0xFFBAE6FD), ot = Color(0xFF0C4A6E),
        bg = Color(0xFFF0F9FF), ob = Color(0xFF0C4A6E), sur = Color(0xFFFAFDFF), osur = Color(0xFF075985),
        sv = Color(0xFFE0F2FE), osv = Color(0xFF0284C7), out = Color(0xFF7DD3FC))

    fun midnightRose() = s(d = true,
        p = Color(0xFFFB7185), op = Color(0xFF4C0519), pc = Color(0xFFBE123C), opc = Color(0xFFFFE4E6),
        sec = Color(0xFFF472B6), os = Color(0xFF500724), sc = Color(0xFFDB2777), osc = Color(0xFFFCE7F3),
        ter = Color(0xFFC084FC), ot = Color(0xFF3B0764),
        bg = Color(0xFF0A0010), ob = Color(0xFFFFE4E6), sur = Color(0xFF1A0020), osur = Color(0xFFFFE4E6),
        sv = Color(0xFF4C0519), osv = Color(0xFFFB7185), out = Color(0xFFBE123C))

    fun goldenHour(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFFBBF24), op = Color(0xFF451A03), pc = Color(0xFFD97706), opc = Color(0xFFFEF3C7),
        sec = Color(0xFFF97316), os = Color.White, sc = Color(0xFFEA580C), osc = Color(0xFFFFEDD5),
        ter = Color(0xFFFDE68A), ot = Color(0xFF422006),
        bg = Color(0xFF1A0E00), ob = Color(0xFFFEF3C7), sur = Color(0xFF292010), osur = Color(0xFFFEF3C7),
        sv = Color(0xFF422006), osv = Color(0xFFFBBF24), out = Color(0xFFEA580C))
    else s(d = false,
        p = Color(0xFFEA580C), op = Color.White, pc = Color(0xFFFFEDD5), opc = Color(0xFF9A3412),
        sec = Color(0xFFF97316), os = Color.White, sc = Color(0xFFFFF7ED), osc = Color(0xFFC2410C),
        ter = Color(0xFFFBBF24), ot = Color(0xFF451A03),
        bg = Color(0xFFFFFBEB), ob = Color(0xFF431407), sur = Color.White, osur = Color(0xFF9A3412),
        sv = Color(0xFFFFEDD5), osv = Color(0xFFEA580C), out = Color(0xFFFDE68A))

    fun voidTheme() = s(d = true,
        p = Color(0xFF737373), op = Color(0xFF000000), pc = Color(0xFF262626), opc = Color(0xFFE5E5E5),
        sec = Color(0xFF525252), os = Color(0xFFFAFAFA), sc = Color(0xFF404040), osc = Color(0xFFD4D4D4),
        ter = Color(0xFFA3A3A3), ot = Color(0xFF171717),
        bg = Color(0xFF000000), ob = Color(0xFFFAFAFA), sur = Color(0xFF0A0A0A), osur = Color(0xFFFAFAFA),
        sv = Color(0xFF171717), osv = Color(0xFF737373), out = Color(0xFF262626))

    fun meadow(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFA3E635), op = Color(0xFF1A2E05), pc = Color(0xFF4D7C0F), opc = Color(0xFFECFCCB),
        sec = Color(0xFF84CC16), os = Color(0xFF1A2E05), sc = Color(0xFF65A30D), osc = Color(0xFFECFCCB),
        ter = Color(0xFFFDE047), ot = Color(0xFF422006),
        bg = Color(0xFF0A1400), ob = Color(0xFFECFCCB), sur = Color(0xFF142000), osur = Color(0xFFECFCCB),
        sv = Color(0xFF365314), osv = Color(0xFFA3E635), out = Color(0xFF65A30D))
    else s(d = false,
        p = Color(0xFF65A30D), op = Color.White, pc = Color(0xFFECFCCB), opc = Color(0xFF4D7C0F),
        sec = Color(0xFF84CC16), os = Color.White, sc = Color(0xFFF7FEE7), osc = Color(0xFF3F6212),
        ter = Color(0xFFEAB308), ot = Color(0xFF422006),
        bg = Color(0xFFF7FEE7), ob = Color(0xFF1A2E05), sur = Color.White, osur = Color(0xFF365314),
        sv = Color(0xFFECFCCB), osv = Color(0xFF65A30D), out = Color(0xFFBEF264))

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
