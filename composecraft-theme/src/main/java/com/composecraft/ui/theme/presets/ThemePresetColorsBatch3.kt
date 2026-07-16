package com.composecraft.ui.theme.presets

import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Color

/** Batch 3 — 20 additional theme color builders (64 total). */
internal object ThemePresetColorsBatch3 {

    fun obsidian() = s(d = true,
        p = Color(0xFF94A3B8), op = Color(0xFF0F172A), pc = Color(0xFF334155), opc = Color(0xFFF1F5F9),
        sec = Color(0xFF64748B), os = Color(0xFF0F172A), sc = Color(0xFF475569), osc = Color(0xFFE2E8F0),
        ter = Color(0xFFCBD5E1), ot = Color(0xFF1E293B),
        bg = Color(0xFF020617), ob = Color(0xFFF1F5F9), sur = Color(0xFF0F172A), osur = Color(0xFFF1F5F9),
        sv = Color(0xFF1E293B), osv = Color(0xFF94A3B8), out = Color(0xFF334155))

    fun sapphire(d: Boolean) = if (d) s(d = true,
        p = Color(0xFF60A5FA), op = Color(0xFF1E3A8A), pc = Color(0xFF1D4ED8), opc = Color(0xFFDBEAFE),
        sec = Color(0xFF93C5FD), os = Color(0xFF1E3A8A), sc = Color(0xFF2563EB), osc = Color(0xFFDBEAFE),
        ter = Color(0xFFBFDBFE), ot = Color(0xFF1E40AF),
        bg = Color(0xFF020A1A), ob = Color(0xFFDBEAFE), sur = Color(0xFF0A1628), osur = Color(0xFFDBEAFE),
        sv = Color(0xFF1E3A8A), osv = Color(0xFF93C5FD), out = Color(0xFF2563EB))
    else s(d = false,
        p = Color(0xFF2563EB), op = Color.White, pc = Color(0xFFDBEAFE), opc = Color(0xFF1E40AF),
        sec = Color(0xFF3B82F6), os = Color.White, sc = Color(0xFFEFF6FF), osc = Color(0xFF1D4ED8),
        ter = Color(0xFF60A5FA), ot = Color.White,
        bg = Color(0xFFF0F9FF), ob = Color(0xFF1E3A8A), sur = Color.White, osur = Color(0xFF1E40AF),
        sv = Color(0xFFDBEAFE), osv = Color(0xFF2563EB), out = Color(0xFF93C5FD))

    fun emerald(d: Boolean) = if (d) s(d = true,
        p = Color(0xFF34D399), op = Color(0xFF064E3B), pc = Color(0xFF047857), opc = Color(0xFFD1FAE5),
        sec = Color(0xFF6EE7B7), os = Color(0xFF064E3B), sc = Color(0xFF059669), osc = Color(0xFFD1FAE5),
        ter = Color(0xFFA7F3D0), ot = Color(0xFF065F46),
        bg = Color(0xFF022C22), ob = Color(0xFFD1FAE5), sur = Color(0xFF064E3B), osur = Color(0xFFD1FAE5),
        sv = Color(0xFF065F46), osv = Color(0xFF6EE7B7), out = Color(0xFF10B981))
    else s(d = false,
        p = Color(0xFF059669), op = Color.White, pc = Color(0xFFD1FAE5), opc = Color(0xFF065F46),
        sec = Color(0xFF10B981), os = Color.White, sc = Color(0xFFECFDF5), osc = Color(0xFF047857),
        ter = Color(0xFF34D399), ot = Color.White,
        bg = Color(0xFFECFDF5), ob = Color(0xFF064E3B), sur = Color.White, osur = Color(0xFF065F46),
        sv = Color(0xFFD1FAE5), osv = Color(0xFF059669), out = Color(0xFF6EE7B7))

    fun ruby(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFFB7185), op = Color(0xFF881337), pc = Color(0xFFBE123C), opc = Color(0xFFFFE4E6),
        sec = Color(0xFFFDA4AF), os = Color(0xFF881337), sc = Color(0xFFE11D48), osc = Color(0xFFFFE4E6),
        ter = Color(0xFFFECDD3), ot = Color(0xFF9F1239),
        bg = Color(0xFF1A0010), ob = Color(0xFFFFE4E6), sur = Color(0xFF2D0018), osur = Color(0xFFFFE4E6),
        sv = Color(0xFF4A0028), osv = Color(0xFFFDA4AF), out = Color(0xFFE11D48))
    else s(d = false,
        p = Color(0xFFE11D48), op = Color.White, pc = Color(0xFFFFE4E6), opc = Color(0xFFBE123C),
        sec = Color(0xFFF43F5E), os = Color.White, sc = Color(0xFFFFF1F2), osc = Color(0xFF9F1239),
        ter = Color(0xFFFB7185), ot = Color.White,
        bg = Color(0xFFFFF1F2), ob = Color(0xFF881337), sur = Color.White, osur = Color(0xFF9F1239),
        sv = Color(0xFFFFE4E6), osv = Color(0xFFE11D48), out = Color(0xFFFDA4AF))

    fun amethyst(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFC084FC), op = Color(0xFF3B0764), pc = Color(0xFF7E22CE), opc = Color(0xFFF3E8FF),
        sec = Color(0xFFD8B4FE), os = Color(0xFF3B0764), sc = Color(0xFF9333EA), osc = Color(0xFFF3E8FF),
        ter = Color(0xFFE9D5FF), ot = Color(0xFF581C87),
        bg = Color(0xFF0F0020), ob = Color(0xFFF3E8FF), sur = Color(0xFF1A0033), osur = Color(0xFFF3E8FF),
        sv = Color(0xFF2E1065), osv = Color(0xFFD8B4FE), out = Color(0xFF9333EA))
    else s(d = false,
        p = Color(0xFF9333EA), op = Color.White, pc = Color(0xFFF3E8FF), opc = Color(0xFF6B21A8),
        sec = Color(0xFFA855F7), os = Color.White, sc = Color(0xFFFAF5FF), osc = Color(0xFF7E22CE),
        ter = Color(0xFFC084FC), ot = Color.White,
        bg = Color(0xFFFAF5FF), ob = Color(0xFF3B0764), sur = Color.White, osur = Color(0xFF581C87),
        sv = Color(0xFFF3E8FF), osv = Color(0xFF9333EA), out = Color(0xFFD8B4FE))

    fun steampunk(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFD4A574), op = Color(0xFF292018), pc = Color(0xFF78350F), opc = Color(0xFFFEF3C7),
        sec = Color(0xFF92400E), os = Color(0xFF1A1408), sc = Color(0xFF5C4033), osc = Color(0xFFF5E6D3),
        ter = Color(0xFFFBBF24), ot = Color(0xFF422006),
        bg = Color(0xFF1A1008), ob = Color(0xFFF5E6D3), sur = Color(0xFF292018), osur = Color(0xFFF5E6D3),
        sv = Color(0xFF3D2E1F), osv = Color(0xFFD4A574), out = Color(0xFF92400E))
    else s(d = false,
        p = Color(0xFF92400E), op = Color.White, pc = Color(0xFFFEF3C7), opc = Color(0xFF78350F),
        sec = Color(0xFF78350F), os = Color.White, sc = Color(0xFFFFEDD5), osc = Color(0xFF5C4033),
        ter = Color(0xFFD97706), ot = Color.White,
        bg = Color(0xFFFFFBEB), ob = Color(0xFF292018), sur = Color(0xFFFFF7ED), osur = Color(0xFF292018),
        sv = Color(0xFFFEF3C7), osv = Color(0xFF92400E), out = Color(0xFFD4A574))

    fun nordic(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFE2E8F0), op = Color(0xFF1E293B), pc = Color(0xFF475569), opc = Color(0xFFF8FAFC),
        sec = Color(0xFF94A3B8), os = Color(0xFF1E293B), sc = Color(0xFF64748B), osc = Color(0xFFF1F5F9),
        ter = Color(0xFFCBD5E1), ot = Color(0xFF334155),
        bg = Color(0xFF0F172A), ob = Color(0xFFF8FAFC), sur = Color(0xFF1E293B), osur = Color(0xFFF8FAFC),
        sv = Color(0xFF334155), osv = Color(0xFFCBD5E1), out = Color(0xFF475569))
    else s(d = false,
        p = Color(0xFF334155), op = Color.White, pc = Color(0xFFF1F5F9), opc = Color(0xFF1E293B),
        sec = Color(0xFF64748B), os = Color.White, sc = Color(0xFFF8FAFC), osc = Color(0xFF475569),
        ter = Color(0xFF94A3B8), ot = Color.White,
        bg = Color(0xFFF8FAFC), ob = Color(0xFF1E293B), sur = Color.White, osur = Color(0xFF334155),
        sv = Color(0xFFF1F5F9), osv = Color(0xFF64748B), out = Color(0xFFCBD5E1))

    fun grape(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFA78BFA), op = Color(0xFF2E1065), pc = Color(0xFF5B21B6), opc = Color(0xFFEDE9FE),
        sec = Color(0xFF8B5CF6), os = Color(0xFF2E1065), sc = Color(0xFF6D28D9), osc = Color(0xFFEDE9FE),
        ter = Color(0xFFC4B5FD), ot = Color(0xFF3B0764),
        bg = Color(0xFF0A0018), ob = Color(0xFFEDE9FE), sur = Color(0xFF1A0033), osur = Color(0xFFEDE9FE),
        sv = Color(0xFF2E1065), osv = Color(0xFFC4B5FD), out = Color(0xFF7C3AED))
    else s(d = false,
        p = Color(0xFF6D28D9), op = Color.White, pc = Color(0xFFEDE9FE), opc = Color(0xFF5B21B6),
        sec = Color(0xFF7C3AED), os = Color.White, sc = Color(0xFFF5F3FF), osc = Color(0xFF4C1D95),
        ter = Color(0xFF8B5CF6), ot = Color.White,
        bg = Color(0xFFF5F3FF), ob = Color(0xFF2E1065), sur = Color.White, osur = Color(0xFF4C1D95),
        sv = Color(0xFFEDE9FE), osv = Color(0xFF6D28D9), out = Color(0xFFC4B5FD))

    fun lime(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFA3E635), op = Color(0xFF1A2E05), pc = Color(0xFF4D7C0F), opc = Color(0xFFECFCCB),
        sec = Color(0xFFBEF264), os = Color(0xFF1A2E05), sc = Color(0xFF65A30D), osc = Color(0xFFECFCCB),
        ter = Color(0xFFD9F99D), ot = Color(0xFF365314),
        bg = Color(0xFF0A1A00), ob = Color(0xFFECFCCB), sur = Color(0xFF142810), osur = Color(0xFFECFCCB),
        sv = Color(0xFF1A2E05), osv = Color(0xFFBEF264), out = Color(0xFF84CC16))
    else s(d = false,
        p = Color(0xFF65A30D), op = Color.White, pc = Color(0xFFECFCCB), opc = Color(0xFF365314),
        sec = Color(0xFF84CC16), os = Color.White, sc = Color(0xFFF7FEE7), osc = Color(0xFF4D7C0F),
        ter = Color(0xFFA3E635), ot = Color(0xFF1A2E05),
        bg = Color(0xFFF7FEE7), ob = Color(0xFF1A2E05), sur = Color.White, osur = Color(0xFF365314),
        sv = Color(0xFFECFCCB), osv = Color(0xFF65A30D), out = Color(0xFFBEF264))

    fun skyline() = s(d = true,
        p = Color(0xFF818CF8), op = Color(0xFF1E1B4B), pc = Color(0xFF4338CA), opc = Color(0xFFE0E7FF),
        sec = Color(0xFFF472B6), os = Color(0xFF500724), sc = Color(0xFFFB923C), osc = Color(0xFF431407),
        ter = Color(0xFF38BDF8), ot = Color(0xFF082F49),
        bg = Color(0xFF0C0A1A), ob = Color(0xFFE0E7FF), sur = Color(0xFF151030), osur = Color(0xFFE0E7FF),
        sv = Color(0xFF1E1B4B), osv = Color(0xFF818CF8), out = Color(0xFF6366F1))

    fun pistachio(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFBEF264), op = Color(0xFF1A2E05), pc = Color(0xFF4D7C0F), opc = Color(0xFFECFCCB),
        sec = Color(0xFFD9F99D), os = Color(0xFF365314), sc = Color(0xFF84CC16), osc = Color(0xFFECFCCB),
        ter = Color(0xFF86EFAC), ot = Color(0xFF14532D),
        bg = Color(0xFF0F1A08), ob = Color(0xFFECFCCB), sur = Color(0xFF1A2810), osur = Color(0xFFECFCCB),
        sv = Color(0xFF2D4018), osv = Color(0xFFD9F99D), out = Color(0xFF65A30D))
    else s(d = false,
        p = Color(0xFF84CC16), op = Color.White, pc = Color(0xFFECFCCB), opc = Color(0xFF4D7C0F),
        sec = Color(0xFFA3E635), os = Color(0xFF1A2E05), sc = Color(0xFFF7FEE7), osc = Color(0xFF365314),
        ter = Color(0xFF4ADE80), ot = Color.White,
        bg = Color(0xFFF7FEE7), ob = Color(0xFF1A2E05), sur = Color(0xFFFEFFFE), osur = Color(0xFF365314),
        sv = Color(0xFFECFCCB), osv = Color(0xFF65A30D), out = Color(0xFFD9F99D))

    fun coralReef(d: Boolean) = if (d) s(d = true,
        p = Color(0xFF2DD4BF), op = Color(0xFF042F2E), pc = Color(0xFF0F766E), opc = Color(0xFFCCFBF1),
        sec = Color(0xFFFB7185), os = Color(0xFF881337), sc = Color(0xFFFBBF24), osc = Color(0xFF422006),
        ter = Color(0xFF34D399), ot = Color(0xFF064E3B),
        bg = Color(0xFF001A20), ob = Color(0xFFCCFBF1), sur = Color(0xFF002830), osur = Color(0xFFCCFBF1),
        sv = Color(0xFF004050), osv = Color(0xFF5EEAD4), out = Color(0xFF14B8A6))
    else s(d = false,
        p = Color(0xFF0D9488), op = Color.White, pc = Color(0xFFCCFBF1), opc = Color(0xFF115E59),
        sec = Color(0xFFF43F5E), os = Color.White, sc = Color(0xFFFEF3C7), osc = Color(0xFF92400E),
        ter = Color(0xFF14B8A6), ot = Color.White,
        bg = Color(0xFFF0FDFA), ob = Color(0xFF042F2E), sur = Color.White, osur = Color(0xFF0F766E),
        sv = Color(0xFFCCFBF1), osv = Color(0xFF0D9488), out = Color(0xFF5EEAD4))

    fun midnightBlue() = s(d = true,
        p = Color(0xFF60A5FA), op = Color(0xFF172554), pc = Color(0xFF1E3A8A), opc = Color(0xFFDBEAFE),
        sec = Color(0xFF93C5FD), os = Color(0xFF172554), sc = Color(0xFF2563EB), osc = Color(0xFFDBEAFE),
        ter = Color(0xFFBFDBFE), ot = Color(0xFF1E40AF),
        bg = Color(0xFF000818), ob = Color(0xFFDBEAFE), sur = Color(0xFF0A1020), osur = Color(0xFFDBEAFE),
        sv = Color(0xFF172554), osv = Color(0xFF93C5FD), out = Color(0xFF1D4ED8))

    fun champagne(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFD4AF37), op = Color(0xFF1A1400), pc = Color(0xFF3D3200), opc = Color(0xFFFEF3C7),
        sec = Color(0xFFF5F5DC), os = Color(0xFF1A1A1A), sc = Color(0xFFE5E5E5), osc = Color(0xFF262626),
        ter = Color(0xFFFBBF24), ot = Color(0xFF422006),
        bg = Color(0xFF0A0A08), ob = Color(0xFFFEF3C7), sur = Color(0xFF141410), osur = Color(0xFFF5F5DC),
        sv = Color(0xFF262620), osv = Color(0xFFD4AF37), out = Color(0xFFB8860B))
    else s(d = false,
        p = Color(0xFFB8860B), op = Color.White, pc = Color(0xFFFEF3C7), opc = Color(0xFF78350F),
        sec = Color(0xFF78716C), os = Color.White, sc = Color(0xFFFFFAF0), osc = Color(0xFF44403C),
        ter = Color(0xFFD4AF37), ot = Color(0xFF1A1400),
        bg = Color(0xFFFFFAF0), ob = Color(0xFF292524), sur = Color.White, osur = Color(0xFF44403C),
        sv = Color(0xFFFEF3C7), osv = Color(0xFF92400E), out = Color(0xFFD4AF37))

    fun charcoal() = s(d = true,
        p = Color(0xFFE5E5E5), op = Color(0xFF171717), pc = Color(0xFF404040), opc = Color(0xFFFAFAFA),
        sec = Color(0xFFA3A3A3), os = Color(0xFF171717), sc = Color(0xFF525252), osc = Color(0xFFF5F5F5),
        ter = Color(0xFFD4D4D4), ot = Color(0xFF262626),
        bg = Color(0xFF0A0A0A), ob = Color(0xFFFAFAFA), sur = Color(0xFF171717), osur = Color(0xFFFAFAFA),
        sv = Color(0xFF262626), osv = Color(0xFFA3A3A3), out = Color(0xFF404040))

    fun blush(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFF9A8D4), op = Color(0xFF500724), pc = Color(0xFF9D174D), opc = Color(0xFFFCE7F3),
        sec = Color(0xFFFBCFE8), os = Color(0xFF831843), sc = Color(0xFFF472B6), osc = Color(0xFFFDF2F8),
        ter = Color(0xFFFDA4AF), ot = Color(0xFF881337),
        bg = Color(0xFF1A0510), ob = Color(0xFFFCE7F3), sur = Color(0xFF2D0A18), osur = Color(0xFFFCE7F3),
        sv = Color(0xFF4A1530), osv = Color(0xFFF9A8D4), out = Color(0xFFDB2777))
    else s(d = false,
        p = Color(0xFFEC4899), op = Color.White, pc = Color(0xFFFCE7F3), opc = Color(0xFF9D174D),
        sec = Color(0xFFF472B6), os = Color.White, sc = Color(0xFFFFF1F2), osc = Color(0xFF831843),
        ter = Color(0xFFFB7185), ot = Color.White,
        bg = Color(0xFFFFF1F2), ob = Color(0xFF500724), sur = Color.White, osur = Color(0xFF831843),
        sv = Color(0xFFFCE7F3), osv = Color(0xFFDB2777), out = Color(0xFFF9A8D4))

    fun tealPro(d: Boolean) = if (d) s(d = true,
        p = Color(0xFF2DD4BF), op = Color(0xFF042F2E), pc = Color(0xFF0F766E), opc = Color(0xFFCCFBF1),
        sec = Color(0xFF5EEAD4), os = Color(0xFF042F2E), sc = Color(0xFF14B8A6), osc = Color(0xFFCCFBF1),
        ter = Color(0xFF99F6E4), ot = Color(0xFF134E4A),
        bg = Color(0xFF042F2E), ob = Color(0xFFCCFBF1), sur = Color(0xFF0F766E), osur = Color(0xFFCCFBF1),
        sv = Color(0xFF115E59), osv = Color(0xFF5EEAD4), out = Color(0xFF14B8A6))
    else s(d = false,
        p = Color(0xFF0D9488), op = Color.White, pc = Color(0xFFCCFBF1), opc = Color(0xFF115E59),
        sec = Color(0xFF14B8A6), os = Color.White, sc = Color(0xFFF0FDFA), osc = Color(0xFF0F766E),
        ter = Color(0xFF2DD4BF), ot = Color.White,
        bg = Color(0xFFF0FDFA), ob = Color(0xFF042F2E), sur = Color.White, osur = Color(0xFF0F766E),
        sv = Color(0xFFCCFBF1), osv = Color(0xFF0D9488), out = Color(0xFF5EEAD4))

    fun sunflower(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFFACC15), op = Color(0xFF422006), pc = Color(0xFF854D0E), opc = Color(0xFFFEF9C3),
        sec = Color(0xFFFDE047), os = Color(0xFF422006), sc = Color(0xFFEAB308), osc = Color(0xFFFEF9C3),
        ter = Color(0xFFFBBF24), ot = Color(0xFF451A03),
        bg = Color(0xFF1A1400), ob = Color(0xFFFEF9C3), sur = Color(0xFF292010), osur = Color(0xFFFEF9C3),
        sv = Color(0xFF422006), osv = Color(0xFFFDE047), out = Color(0xFFCA8A04))
    else s(d = false,
        p = Color(0xFFCA8A04), op = Color.White, pc = Color(0xFFFEF9C3), opc = Color(0xFF854D0E),
        sec = Color(0xFFEAB308), os = Color(0xFF422006), sc = Color(0xFFFFFBEB), osc = Color(0xFF713F12),
        ter = Color(0xFFFACC15), ot = Color(0xFF422006),
        bg = Color(0xFFFFFBEB), ob = Color(0xFF422006), sur = Color.White, osur = Color(0xFF713F12),
        sv = Color(0xFFFEF9C3), osv = Color(0xFFCA8A04), out = Color(0xFFFDE047))

    fun graphite() = s(d = true,
        p = Color(0xFF9CA3AF), op = Color(0xFF111827), pc = Color(0xFF374151), opc = Color(0xFFF3F4F6),
        sec = Color(0xFF6B7280), os = Color(0xFF111827), sc = Color(0xFF4B5563), osc = Color(0xFFE5E7EB),
        ter = Color(0xFFD1D5DB), ot = Color(0xFF1F2937),
        bg = Color(0xFF030712), ob = Color(0xFFF3F4F6), sur = Color(0xFF111827), osur = Color(0xFFF3F4F6),
        sv = Color(0xFF1F2937), osv = Color(0xFF9CA3AF), out = Color(0xFF374151))

    fun wisteria(d: Boolean) = if (d) s(d = true,
        p = Color(0xFFC4B5FD), op = Color(0xFF2E1065), pc = Color(0xFF6D28D9), opc = Color(0xFFEDE9FE),
        sec = Color(0xFFDDD6FE), os = Color(0xFF4C1D95), sc = Color(0xFFA78BFA), osc = Color(0xFFEDE9FE),
        ter = Color(0xFFE9D5FF), ot = Color(0xFF581C87),
        bg = Color(0xFF100828), ob = Color(0xFFEDE9FE), sur = Color(0xFF1A1040), osur = Color(0xFFEDE9FE),
        sv = Color(0xFF2E1065), osv = Color(0xFFC4B5FD), out = Color(0xFF8B5CF6))
    else s(d = false,
        p = Color(0xFF8B5CF6), op = Color.White, pc = Color(0xFFEDE9FE), opc = Color(0xFF5B21B6),
        sec = Color(0xFFA78BFA), os = Color.White, sc = Color(0xFFF5F3FF), osc = Color(0xFF6D28D9),
        ter = Color(0xFFC084FC), ot = Color.White,
        bg = Color(0xFFF5F3FF), ob = Color(0xFF2E1065), sur = Color.White, osur = Color(0xFF4C1D95),
        sv = Color(0xFFEDE9FE), osv = Color(0xFF7C3AED), out = Color(0xFFDDD6FE))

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
