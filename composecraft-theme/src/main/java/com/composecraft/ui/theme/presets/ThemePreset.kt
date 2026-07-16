package com.composecraft.ui.theme.presets

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * 64 curated design themes. Switch instantly — every component adapts via MaterialTheme.
 *
 * ```
 * ComposeCraftTheme(preset = ThemePreset.BOHO) { YourApp() }
 * ```
 */
enum class ThemePreset(
    val displayName: String,
    val description: String,
    val category: ThemeCategory,
) {
    DEFAULT("Default", "Indigo & teal — the ComposeCraft signature", ThemeCategory.STANDARD),
    MIDNIGHT("Midnight", "Deep OLED black with electric accents", ThemeCategory.DARK),
    PURE_WHITE("Pure White", "Ultra-clean minimal white surfaces", ThemeCategory.MINIMAL),
    MINIMAL_GRAY("Minimal Gray", "Soft gray monochrome restraint", ThemeCategory.MINIMAL),
    FLOWERY("Flowery", "Pastel blossoms — lavender, rose, mint", ThemeCategory.ARTISTIC),
    BOHO("Boho", "Earth tones — terracotta, sage, sand", ThemeCategory.ARTISTIC),
    MAXIMALIST("Maximalist", "Bold saturated jewel tones", ThemeCategory.ARTISTIC),
    NEON("Neon", "Cyberpunk neon on dark canvas", ThemeCategory.DARK),
    OCEAN("Ocean", "Deep sea blues and aqua foam", ThemeCategory.NATURE),
    FOREST("Forest", "Moss greens and woodland browns", ThemeCategory.NATURE),
    SUNSET("Sunset", "Warm orange, coral, and dusky purple", ThemeCategory.NATURE),
    DESERT("Desert", "Sand dunes and clay warmth", ThemeCategory.NATURE),
    ARCTIC("Arctic", "Ice blue and crisp white frost", ThemeCategory.NATURE),
    SAKURA("Sakura", "Cherry blossom pink and soft cream", ThemeCategory.ARTISTIC),
    CANDY("Candy", "Playful bright pastels", ThemeCategory.PLAYFUL),
    ROYAL("Royal", "Regal purple and gold accents", ThemeCategory.LUXURY),
    LUXURY("Luxury", "Black tie — onyx and champagne gold", ThemeCategory.LUXURY),
    CORPORATE("Corporate", "Navy professional trust", ThemeCategory.STANDARD),
    VINTAGE("Vintage", "Sepia warmth and aged paper", ThemeCategory.ARTISTIC),
    MONOCHROME("Monochrome", "Pure black and white contrast", ThemeCategory.MINIMAL),
    PLAYFUL("Playful", "Rainbow energy for fun apps", ThemeCategory.PLAYFUL),
    RETRO("Retro", "80s synthwave magenta and cyan", ThemeCategory.PLAYFUL),
    MATCHA("Matcha", "Japanese green tea calm", ThemeCategory.NATURE),
    AURORA("Aurora", "Northern lights teal and violet", ThemeCategory.ARTISTIC),
    // Batch 2 — 20 additional presets
    STONE("Stone", "Warm neutral stone and pebble gray", ThemeCategory.MINIMAL),
    LAVENDER("Lavender", "Soft purple lavender fields", ThemeCategory.ARTISTIC),
    CRIMSON("Crimson", "Bold passionate red energy", ThemeCategory.PLAYFUL),
    MINT("Mint", "Fresh cool mint refresh", ThemeCategory.NATURE),
    COPPER("Copper", "Metallic copper warmth", ThemeCategory.LUXURY),
    SLATE_PRO("Slate Pro", "Developer-focused cool slate", ThemeCategory.STANDARD),
    HONEY("Honey", "Golden honey amber glow", ThemeCategory.NATURE),
    BERRY("Berry", "Rich berry purple pink", ThemeCategory.ARTISTIC),
    CLOUD("Cloud", "Soft sky cloud lightness", ThemeCategory.MINIMAL),
    VOLCANIC("Volcanic", "Dark lava and ember heat", ThemeCategory.DARK),
    TROPICAL("Tropical", "Palm green and turquoise paradise", ThemeCategory.NATURE),
    PAPER("Paper", "Newspaper off-white editorial", ThemeCategory.MINIMAL),
    CYBER("Cyber", "Matrix green terminal hacker", ThemeCategory.DARK),
    PEACH("Peach", "Peach fuzz warm comfort", ThemeCategory.ARTISTIC),
    INDIGO_NIGHT("Indigo Night", "Deep indigo starlight", ThemeCategory.DARK),
    ROSE_GOLD("Rose Gold", "Rose gold luxury blush", ThemeCategory.LUXURY),
    MOCHA("Mocha", "Coffee shop mocha brown", ThemeCategory.STANDARD),
    ELECTRIC("Electric", "Electric blue and yellow voltage", ThemeCategory.PLAYFUL),
    GLACIER("Glacier", "Pale frozen glacier ice", ThemeCategory.NATURE),
    ZEN("Zen", "Japanese zen calm beige", ThemeCategory.MINIMAL),
    // Batch 3 — 20 additional presets
    OBSIDIAN("Obsidian", "Dark volcanic glass gray", ThemeCategory.DARK),
    SAPPHIRE("Sapphire", "Precious blue gem brilliance", ThemeCategory.LUXURY),
    EMERALD("Emerald", "Rich green gemstone", ThemeCategory.LUXURY),
    RUBY("Ruby", "Deep red ruby elegance", ThemeCategory.LUXURY),
    AMETHYST("Amethyst", "Purple amethyst mystique", ThemeCategory.ARTISTIC),
    STEAMPUNK("Steampunk", "Brass gears and copper pipes", ThemeCategory.ARTISTIC),
    NORDIC("Nordic", "Scandinavian hygge minimalism", ThemeCategory.MINIMAL),
    GRAPE("Grape", "Deep vineyard grape purple", ThemeCategory.NATURE),
    LIME("Lime", "Zesty electric lime green", ThemeCategory.PLAYFUL),
    SKYLINE("Skyline", "City dusk neon horizon", ThemeCategory.DARK),
    PISTACHIO("Pistachio", "Soft pistachio nut green", ThemeCategory.NATURE),
    CORAL_REEF("Coral Reef", "Underwater coral paradise", ThemeCategory.NATURE),
    MIDNIGHT_BLUE("Midnight Blue", "Deep navy starless night", ThemeCategory.DARK),
    CHAMPAGNE("Champagne", "Effervescent champagne gold", ThemeCategory.LUXURY),
    CHARCOAL("Charcoal", "Professional charcoal pro", ThemeCategory.STANDARD),
    BLUSH("Blush", "Soft romantic blush pink", ThemeCategory.ARTISTIC),
    TEAL_PRO("Teal Pro", "Professional teal workspace", ThemeCategory.STANDARD),
    SUNFLOWER("Sunflower", "Bright sunflower yellow joy", ThemeCategory.PLAYFUL),
    GRAPHITE("Graphite", "Tech graphite developer dark", ThemeCategory.DARK),
    WISTERIA("Wisteria", "Wisteria vine soft purple", ThemeCategory.ARTISTIC),
    // Batch 4 — 20 additional presets
    BRONZE("Bronze", "Warm metallic bronze patina", ThemeCategory.LUXURY),
    PLATINUM("Platinum", "Cool silver platinum elegance", ThemeCategory.LUXURY),
    ONYX("Onyx", "Pure black onyx depth", ThemeCategory.DARK),
    IVORY("Ivory", "Warm ivory parchment calm", ThemeCategory.MINIMAL),
    TERRACOTTA("Terracotta", "Mediterranean clay warmth", ThemeCategory.ARTISTIC),
    SEPIA("Sepia", "Vintage sepia photograph tones", ThemeCategory.ARTISTIC),
    MARINE("Marine", "Deep ocean marine blue", ThemeCategory.NATURE),
    SAFFRON("Saffron", "Spiced saffron golden warmth", ThemeCategory.PLAYFUL),
    LILAC("Lilac", "Soft lilac spring bloom", ThemeCategory.ARTISTIC),
    IRON("Iron", "Industrial iron steel gray", ThemeCategory.STANDARD),
    COBALT("Cobalt", "Vivid cobalt blue energy", ThemeCategory.STANDARD),
    JADE("Jade", "Precious jade green stone", ThemeCategory.LUXURY),
    MAGENTA_BURST("Magenta Burst", "Electric magenta pop", ThemeCategory.PLAYFUL),
    SLATE_NIGHT("Slate Night", "Cool slate developer night", ThemeCategory.DARK),
    CREAM("Cream", "Soft cream vanilla comfort", ThemeCategory.MINIMAL),
    BAMBOO("Bamboo", "Fresh bamboo forest green", ThemeCategory.NATURE),
    FLAME("Flame", "Fiery red-orange blaze", ThemeCategory.DARK),
    POLAR_NIGHT("Polar Night", "Arctic polar night cyan", ThemeCategory.DARK),
    ROSEWOOD("Rosewood", "Rich rosewood mahogany", ThemeCategory.LUXURY),
    PERIWINKLE("Periwinkle", "Soft periwinkle blue-lavender", ThemeCategory.ARTISTIC),
    // Batch 5 — 16 additional presets (100 total)
    MOSS("Moss", "Forest moss green tranquility", ThemeCategory.NATURE),
    CINNAMON("Cinnamon", "Warm cinnamon spice comfort", ThemeCategory.NATURE),
    DENIM("Denim", "Classic denim blue casual", ThemeCategory.STANDARD),
    FOG("Fog", "Misty fog gray softness", ThemeCategory.MINIMAL),
    INK("Ink", "Deep ink black calligraphy", ThemeCategory.DARK),
    CITRUS("Citrus", "Zesty citrus orange lemon", ThemeCategory.PLAYFUL),
    MOONLIGHT("Moonlight", "Cool moonlight silver blue", ThemeCategory.DARK),
    PORCELAIN("Porcelain", "Delicate porcelain white", ThemeCategory.MINIMAL),
    HAZELNUT("Hazelnut", "Roasted hazelnut brown", ThemeCategory.NATURE),
    AQUAMARINE("Aquamarine", "Crystal aquamarine sea glass", ThemeCategory.NATURE),
    RUST("Rust", "Weathered rust oxidized red", ThemeCategory.ARTISTIC),
    FROST("Frost", "Icy frost winter pale", ThemeCategory.MINIMAL),
    MIDNIGHT_ROSE("Midnight Rose", "Dark rose midnight romance", ThemeCategory.DARK),
    GOLDEN_HOUR("Golden Hour", "Sunset golden hour glow", ThemeCategory.NATURE),
    VOID("Void", "Absolute void deep black", ThemeCategory.DARK),
    MEADOW("Meadow", "Sunlit meadow spring green", ThemeCategory.NATURE),
}

enum class ThemeCategory(val label: String) {
    STANDARD("Standard"),
    DARK("Dark"),
    MINIMAL("Minimal"),
    ARTISTIC("Artistic"),
    NATURE("Nature"),
    LUXURY("Luxury"),
    PLAYFUL("Playful"),
}

fun ThemePreset.colorScheme(useDarkTheme: Boolean): ColorScheme = when (this) {
    ThemePreset.DEFAULT -> if (useDarkTheme) defaultDark() else defaultLight()
    ThemePreset.MIDNIGHT -> midnight()
    ThemePreset.PURE_WHITE -> pureWhite()
    ThemePreset.MINIMAL_GRAY -> minimalGray(useDarkTheme)
    ThemePreset.FLOWERY -> flowery(useDarkTheme)
    ThemePreset.BOHO -> boho(useDarkTheme)
    ThemePreset.MAXIMALIST -> maximalist(useDarkTheme)
    ThemePreset.NEON -> neon()
    ThemePreset.OCEAN -> ocean(useDarkTheme)
    ThemePreset.FOREST -> forest(useDarkTheme)
    ThemePreset.SUNSET -> sunset(useDarkTheme)
    ThemePreset.DESERT -> desert(useDarkTheme)
    ThemePreset.ARCTIC -> arctic(useDarkTheme)
    ThemePreset.SAKURA -> sakura(useDarkTheme)
    ThemePreset.CANDY -> candy(useDarkTheme)
    ThemePreset.ROYAL -> royal(useDarkTheme)
    ThemePreset.LUXURY -> luxury(useDarkTheme)
    ThemePreset.CORPORATE -> corporate(useDarkTheme)
    ThemePreset.VINTAGE -> vintage(useDarkTheme)
    ThemePreset.MONOCHROME -> monochrome(useDarkTheme)
    ThemePreset.PLAYFUL -> playful(useDarkTheme)
    ThemePreset.RETRO -> retro()
    ThemePreset.MATCHA -> matcha(useDarkTheme)
    ThemePreset.AURORA -> aurora(useDarkTheme)
    ThemePreset.STONE -> ThemePresetColorsBatch2.stone(useDarkTheme)
    ThemePreset.LAVENDER -> ThemePresetColorsBatch2.lavender(useDarkTheme)
    ThemePreset.CRIMSON -> ThemePresetColorsBatch2.crimson(useDarkTheme)
    ThemePreset.MINT -> ThemePresetColorsBatch2.mint(useDarkTheme)
    ThemePreset.COPPER -> ThemePresetColorsBatch2.copper(useDarkTheme)
    ThemePreset.SLATE_PRO -> ThemePresetColorsBatch2.slatePro(useDarkTheme)
    ThemePreset.HONEY -> ThemePresetColorsBatch2.honey(useDarkTheme)
    ThemePreset.BERRY -> ThemePresetColorsBatch2.berry(useDarkTheme)
    ThemePreset.CLOUD -> ThemePresetColorsBatch2.cloud(useDarkTheme)
    ThemePreset.VOLCANIC -> ThemePresetColorsBatch2.volcanic()
    ThemePreset.TROPICAL -> ThemePresetColorsBatch2.tropical(useDarkTheme)
    ThemePreset.PAPER -> ThemePresetColorsBatch2.paper(useDarkTheme)
    ThemePreset.CYBER -> ThemePresetColorsBatch2.cyber()
    ThemePreset.PEACH -> ThemePresetColorsBatch2.peach(useDarkTheme)
    ThemePreset.INDIGO_NIGHT -> ThemePresetColorsBatch2.indigoNight()
    ThemePreset.ROSE_GOLD -> ThemePresetColorsBatch2.roseGold(useDarkTheme)
    ThemePreset.MOCHA -> ThemePresetColorsBatch2.mocha(useDarkTheme)
    ThemePreset.ELECTRIC -> ThemePresetColorsBatch2.electric(useDarkTheme)
    ThemePreset.GLACIER -> ThemePresetColorsBatch2.glacier(useDarkTheme)
    ThemePreset.ZEN -> ThemePresetColorsBatch2.zen(useDarkTheme)
    ThemePreset.OBSIDIAN -> ThemePresetColorsBatch3.obsidian()
    ThemePreset.SAPPHIRE -> ThemePresetColorsBatch3.sapphire(useDarkTheme)
    ThemePreset.EMERALD -> ThemePresetColorsBatch3.emerald(useDarkTheme)
    ThemePreset.RUBY -> ThemePresetColorsBatch3.ruby(useDarkTheme)
    ThemePreset.AMETHYST -> ThemePresetColorsBatch3.amethyst(useDarkTheme)
    ThemePreset.STEAMPUNK -> ThemePresetColorsBatch3.steampunk(useDarkTheme)
    ThemePreset.NORDIC -> ThemePresetColorsBatch3.nordic(useDarkTheme)
    ThemePreset.GRAPE -> ThemePresetColorsBatch3.grape(useDarkTheme)
    ThemePreset.LIME -> ThemePresetColorsBatch3.lime(useDarkTheme)
    ThemePreset.SKYLINE -> ThemePresetColorsBatch3.skyline()
    ThemePreset.PISTACHIO -> ThemePresetColorsBatch3.pistachio(useDarkTheme)
    ThemePreset.CORAL_REEF -> ThemePresetColorsBatch3.coralReef(useDarkTheme)
    ThemePreset.MIDNIGHT_BLUE -> ThemePresetColorsBatch3.midnightBlue()
    ThemePreset.CHAMPAGNE -> ThemePresetColorsBatch3.champagne(useDarkTheme)
    ThemePreset.CHARCOAL -> ThemePresetColorsBatch3.charcoal()
    ThemePreset.BLUSH -> ThemePresetColorsBatch3.blush(useDarkTheme)
    ThemePreset.TEAL_PRO -> ThemePresetColorsBatch3.tealPro(useDarkTheme)
    ThemePreset.SUNFLOWER -> ThemePresetColorsBatch3.sunflower(useDarkTheme)
    ThemePreset.GRAPHITE -> ThemePresetColorsBatch3.graphite()
    ThemePreset.WISTERIA -> ThemePresetColorsBatch3.wisteria(useDarkTheme)
    ThemePreset.BRONZE -> ThemePresetColorsBatch4.bronze(useDarkTheme)
    ThemePreset.PLATINUM -> ThemePresetColorsBatch4.platinum(useDarkTheme)
    ThemePreset.ONYX -> ThemePresetColorsBatch4.onyx()
    ThemePreset.IVORY -> ThemePresetColorsBatch4.ivory(useDarkTheme)
    ThemePreset.TERRACOTTA -> ThemePresetColorsBatch4.terracotta(useDarkTheme)
    ThemePreset.SEPIA -> ThemePresetColorsBatch4.sepia(useDarkTheme)
    ThemePreset.MARINE -> ThemePresetColorsBatch4.marine(useDarkTheme)
    ThemePreset.SAFFRON -> ThemePresetColorsBatch4.saffron(useDarkTheme)
    ThemePreset.LILAC -> ThemePresetColorsBatch4.lilac(useDarkTheme)
    ThemePreset.IRON -> ThemePresetColorsBatch4.iron()
    ThemePreset.COBALT -> ThemePresetColorsBatch4.cobalt(useDarkTheme)
    ThemePreset.JADE -> ThemePresetColorsBatch4.jade(useDarkTheme)
    ThemePreset.MAGENTA_BURST -> ThemePresetColorsBatch4.magentaBurst(useDarkTheme)
    ThemePreset.SLATE_NIGHT -> ThemePresetColorsBatch4.slateNight()
    ThemePreset.CREAM -> ThemePresetColorsBatch4.cream(useDarkTheme)
    ThemePreset.BAMBOO -> ThemePresetColorsBatch4.bamboo(useDarkTheme)
    ThemePreset.FLAME -> ThemePresetColorsBatch4.flame()
    ThemePreset.POLAR_NIGHT -> ThemePresetColorsBatch4.polarNight()
    ThemePreset.ROSEWOOD -> ThemePresetColorsBatch4.rosewood(useDarkTheme)
    ThemePreset.PERIWINKLE -> ThemePresetColorsBatch4.periwinkle(useDarkTheme)
    ThemePreset.MOSS -> ThemePresetColorsBatch5.moss(useDarkTheme)
    ThemePreset.CINNAMON -> ThemePresetColorsBatch5.cinnamon(useDarkTheme)
    ThemePreset.DENIM -> ThemePresetColorsBatch5.denim(useDarkTheme)
    ThemePreset.FOG -> ThemePresetColorsBatch5.fog(useDarkTheme)
    ThemePreset.INK -> ThemePresetColorsBatch5.ink()
    ThemePreset.CITRUS -> ThemePresetColorsBatch5.citrus(useDarkTheme)
    ThemePreset.MOONLIGHT -> ThemePresetColorsBatch5.moonlight()
    ThemePreset.PORCELAIN -> ThemePresetColorsBatch5.porcelain(useDarkTheme)
    ThemePreset.HAZELNUT -> ThemePresetColorsBatch5.hazelnut(useDarkTheme)
    ThemePreset.AQUAMARINE -> ThemePresetColorsBatch5.aquamarine(useDarkTheme)
    ThemePreset.RUST -> ThemePresetColorsBatch5.rust(useDarkTheme)
    ThemePreset.FROST -> ThemePresetColorsBatch5.frost(useDarkTheme)
    ThemePreset.MIDNIGHT_ROSE -> ThemePresetColorsBatch5.midnightRose()
    ThemePreset.GOLDEN_HOUR -> ThemePresetColorsBatch5.goldenHour(useDarkTheme)
    ThemePreset.VOID -> ThemePresetColorsBatch5.voidTheme()
    ThemePreset.MEADOW -> ThemePresetColorsBatch5.meadow(useDarkTheme)
}

fun ThemePreset.isDarkByDefault(): Boolean = when (this) {
    ThemePreset.MIDNIGHT, ThemePreset.NEON, ThemePreset.RETRO, ThemePreset.LUXURY,
    ThemePreset.VOLCANIC, ThemePreset.CYBER, ThemePreset.INDIGO_NIGHT,
    ThemePreset.OBSIDIAN, ThemePreset.SKYLINE, ThemePreset.MIDNIGHT_BLUE,
    ThemePreset.CHARCOAL, ThemePreset.GRAPHITE,
    ThemePreset.ONYX, ThemePreset.IRON, ThemePreset.SLATE_NIGHT,
    ThemePreset.FLAME, ThemePreset.POLAR_NIGHT,
    ThemePreset.INK, ThemePreset.MOONLIGHT, ThemePreset.MIDNIGHT_ROSE, ThemePreset.VOID,
    -> true
    else -> false
}

private fun scheme(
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
    val builder = if (dark) {
        darkColorScheme(
            primary = primary,
            onPrimary = onPrimary,
            primaryContainer = primaryContainer,
            onPrimaryContainer = onPrimaryContainer,
            secondary = secondary,
            onSecondary = onSecondary,
            secondaryContainer = secondaryContainer,
            onSecondaryContainer = onSecondaryContainer,
            tertiary = tertiary,
            onTertiary = onTertiary,
            background = background,
            onBackground = onBackground,
            surface = surface,
            onSurface = onSurface,
            surfaceVariant = surfaceVariant,
            onSurfaceVariant = onSurfaceVariant,
            outline = outline,
        )
    } else {
        lightColorScheme(
            primary = primary,
            onPrimary = onPrimary,
            primaryContainer = primaryContainer,
            onPrimaryContainer = onPrimaryContainer,
            secondary = secondary,
            onSecondary = onSecondary,
            secondaryContainer = secondaryContainer,
            onSecondaryContainer = onSecondaryContainer,
            tertiary = tertiary,
            onTertiary = onTertiary,
            background = background,
            onBackground = onBackground,
            surface = surface,
            onSurface = onSurface,
            surfaceVariant = surfaceVariant,
            onSurfaceVariant = onSurfaceVariant,
            outline = outline,
        )
    }
    return builder
}

private fun defaultLight() = scheme(
    primary = Color(0xFF4F46E5), onPrimary = Color.White,
    primaryContainer = Color(0xFFE0E7FF), onPrimaryContainer = Color(0xFF312E81),
    secondary = Color(0xFF14B8A6), onSecondary = Color.White,
    secondaryContainer = Color(0xFFCCFBF1), onSecondaryContainer = Color(0xFF134E4A),
    tertiary = Color(0xFFF43F5E), onTertiary = Color.White,
    background = Color(0xFFF8FAFC), onBackground = Color(0xFF0F172A),
    surface = Color.White, onSurface = Color(0xFF0F172A),
    surfaceVariant = Color(0xFFF1F5F9), onSurfaceVariant = Color(0xFF475569),
    outline = Color(0xFFCBD5E1), dark = false,
)

private fun defaultDark() = scheme(
    primary = Color(0xFFA5B4FC), onPrimary = Color(0xFF312E81),
    primaryContainer = Color(0xFF3730A3), onPrimaryContainer = Color(0xFFE0E7FF),
    secondary = Color(0xFF5EEAD4), onSecondary = Color(0xFF134E4A),
    secondaryContainer = Color(0xFF115E59), onSecondaryContainer = Color(0xFFCCFBF1),
    tertiary = Color(0xFFFDA4AF), onTertiary = Color(0xFF881337),
    background = Color(0xFF020617), onBackground = Color(0xFFF1F5F9),
    surface = Color(0xFF0F172A), onSurface = Color(0xFFF1F5F9),
    surfaceVariant = Color(0xFF1E293B), onSurfaceVariant = Color(0xFF94A3B8),
    outline = Color(0xFF334155), dark = true,
)

private fun midnight() = scheme(
    primary = Color(0xFF818CF8), onPrimary = Color(0xFF1E1B4B),
    primaryContainer = Color(0xFF312E81), onPrimaryContainer = Color(0xFFE0E7FF),
    secondary = Color(0xFF22D3EE), onSecondary = Color(0xFF083344),
    secondaryContainer = Color(0xFF164E63), onSecondaryContainer = Color(0xFFCFFAFE),
    tertiary = Color(0xFFF472B6), onTertiary = Color(0xFF500724),
    background = Color(0xFF000000), onBackground = Color(0xFFF8FAFC),
    surface = Color(0xFF0A0A0A), onSurface = Color(0xFFF8FAFC),
    surfaceVariant = Color(0xFF171717), onSurfaceVariant = Color(0xFFA3A3A3),
    outline = Color(0xFF262626), dark = true,
)

private fun pureWhite() = scheme(
    primary = Color(0xFF18181B), onPrimary = Color.White,
    primaryContainer = Color(0xFFF4F4F5), onPrimaryContainer = Color(0xFF18181B),
    secondary = Color(0xFF71717A), onSecondary = Color.White,
    secondaryContainer = Color(0xFFFAFAFA), onSecondaryContainer = Color(0xFF27272A),
    tertiary = Color(0xFFA1A1AA), onTertiary = Color.White,
    background = Color(0xFFFFFFFF), onBackground = Color(0xFF09090B),
    surface = Color(0xFFFFFFFF), onSurface = Color(0xFF09090B),
    surfaceVariant = Color(0xFFFAFAFA), onSurfaceVariant = Color(0xFF71717A),
    outline = Color(0xFFE4E4E7), dark = false,
)

private fun minimalGray(dark: Boolean) = if (dark) {
    scheme(
        primary = Color(0xFFE4E4E7), onPrimary = Color(0xFF18181B),
        primaryContainer = Color(0xFF3F3F46), onPrimaryContainer = Color(0xFFFAFAFA),
        secondary = Color(0xFFA1A1AA), onSecondary = Color(0xFF27272A),
        secondaryContainer = Color(0xFF52525B), onSecondaryContainer = Color(0xFFF4F4F5),
        tertiary = Color(0xFFD4D4D8), onTertiary = Color(0xFF27272A),
        background = Color(0xFF18181B), onBackground = Color(0xFFFAFAFA),
        surface = Color(0xFF27272A), onSurface = Color(0xFFFAFAFA),
        surfaceVariant = Color(0xFF3F3F46), onSurfaceVariant = Color(0xFFD4D4D8),
        outline = Color(0xFF52525B), dark = true,
    )
} else {
    scheme(
        primary = Color(0xFF52525B), onPrimary = Color.White,
        primaryContainer = Color(0xFFE4E4E7), onPrimaryContainer = Color(0xFF27272A),
        secondary = Color(0xFF71717A), onSecondary = Color.White,
        secondaryContainer = Color(0xFFF4F4F5), onSecondaryContainer = Color(0xFF3F3F46),
        tertiary = Color(0xFFA1A1AA), onTertiary = Color(0xFF27272A),
        background = Color(0xFFFAFAFA), onBackground = Color(0xFF18181B),
        surface = Color(0xFFFFFFFF), onSurface = Color(0xFF18181B),
        surfaceVariant = Color(0xFFF4F4F5), onSurfaceVariant = Color(0xFF71717A),
        outline = Color(0xFFD4D4D8), dark = false,
    )
}

private fun flowery(dark: Boolean) = if (dark) {
    scheme(
        primary = Color(0xFFF0ABFC), onPrimary = Color(0xFF581C87),
        primaryContainer = Color(0xFF86198F), onPrimaryContainer = Color(0xFFFAE8FF),
        secondary = Color(0xFF86EFAC), onSecondary = Color(0xFF14532D),
        secondaryContainer = Color(0xFF166534), onSecondaryContainer = Color(0xFFDCFCE7),
        tertiary = Color(0xFFFDA4AF), onTertiary = Color(0xFF881337),
        background = Color(0xFF1A0A2E), onBackground = Color(0xFFFAE8FF),
        surface = Color(0xFF2D1B4E), onSurface = Color(0xFFFAE8FF),
        surfaceVariant = Color(0xFF3B2667), onSurfaceVariant = Color(0xFFE9D5FF),
        outline = Color(0xFF6B21A8), dark = true,
    )
} else {
    scheme(
        primary = Color(0xFFC026D3), onPrimary = Color.White,
        primaryContainer = Color(0xFFFAE8FF), onPrimaryContainer = Color(0xFF701A75),
        secondary = Color(0xFF16A34A), onSecondary = Color.White,
        secondaryContainer = Color(0xFFDCFCE7), onSecondaryContainer = Color(0xFF14532D),
        tertiary = Color(0xFFFB7185), onTertiary = Color.White,
        background = Color(0xFFFFF7ED), onBackground = Color(0xFF581C87),
        surface = Color(0xFFFFFBFF), onSurface = Color(0xFF4A044E),
        surfaceVariant = Color(0xFFFCE7F3), onSurfaceVariant = Color(0xFF86198F),
        outline = Color(0xFFF0ABFC), dark = false,
    )
}

private fun boho(dark: Boolean) = if (dark) {
    scheme(
        primary = Color(0xFFFB923C), onPrimary = Color(0xFF431407),
        primaryContainer = Color(0xFF9A3412), onPrimaryContainer = Color(0xFFFFEDD5),
        secondary = Color(0xFF84CC16), onSecondary = Color(0xFF1A2E05),
        secondaryContainer = Color(0xFF365314), onSecondaryContainer = Color(0xFFECFCCB),
        tertiary = Color(0xFFD97706), onTertiary = Color(0xFF451A03),
        background = Color(0xFF1C1410), onBackground = Color(0xFFFEF3C7),
        surface = Color(0xFF292018), onSurface = Color(0xFFFEF3C7),
        surfaceVariant = Color(0xFF3D2E1F), onSurfaceVariant = Color(0xFFFDE68A),
        outline = Color(0xFF78350F), dark = true,
    )
} else {
    scheme(
        primary = Color(0xFFEA580C), onPrimary = Color.White,
        primaryContainer = Color(0xFFFFEDD5), onPrimaryContainer = Color(0xFF7C2D12),
        secondary = Color(0xFF65A30D), onSecondary = Color.White,
        secondaryContainer = Color(0xFFECFCCB), onSecondaryContainer = Color(0xFF365314),
        tertiary = Color(0xFFB45309), onTertiary = Color.White,
        background = Color(0xFFFFFBEB), onBackground = Color(0xFF431407),
        surface = Color(0xFFFFF7ED), onSurface = Color(0xFF431407),
        surfaceVariant = Color(0xFFFEF3C7), onSurfaceVariant = Color(0xFF78350F),
        outline = Color(0xFFFDBA74), dark = false,
    )
}

private fun maximalist(dark: Boolean) = if (dark) {
    scheme(
        primary = Color(0xFFFF006E), onPrimary = Color(0xFF3D0033),
        primaryContainer = Color(0xFF9D0208), onPrimaryContainer = Color(0xFFFFD60A),
        secondary = Color(0xFF00F5FF), onSecondary = Color(0xFF003033),
        secondaryContainer = Color(0xFF0077B6), onSecondaryContainer = Color(0xFFCAF0F8),
        tertiary = Color(0xFFFFBE0B), onTertiary = Color(0xFF3D2800),
        background = Color(0xFF1A0033), onBackground = Color(0xFFFFE66D),
        surface = Color(0xFF2D0066), onSurface = Color(0xFFFFFADE),
        surfaceVariant = Color(0xFF4A0080), onSurfaceVariant = Color(0xFFFF99C8),
        outline = Color(0xFFFF006E), dark = true,
    )
} else {
    scheme(
        primary = Color(0xFFE63946), onPrimary = Color.White,
        primaryContainer = Color(0xFFFFCCD5), onPrimaryContainer = Color(0xFF9D0208),
        secondary = Color(0xFF0077B6), onSecondary = Color.White,
        secondaryContainer = Color(0xFFCAF0F8), onSecondaryContainer = Color(0xFF03045E),
        tertiary = Color(0xFFFFBE0B), onTertiary = Color(0xFF3D2800),
        background = Color(0xFFFFF3B0), onBackground = Color(0xFF1A0033),
        surface = Color(0xFFFFE8F0), onSurface = Color(0xFF2D0066),
        surfaceVariant = Color(0xFFE0AAFF), onSurfaceVariant = Color(0xFF5A189A),
        outline = Color(0xFFFF006E), dark = false,
    )
}

private fun neon() = scheme(
    primary = Color(0xFF00FF41), onPrimary = Color(0xFF001A06),
    primaryContainer = Color(0xFF003311), onPrimaryContainer = Color(0xFF00FF41),
    secondary = Color(0xFFFF00FF), onSecondary = Color(0xFF1A001A),
    secondaryContainer = Color(0xFF330033), onSecondaryContainer = Color(0xFFFF66FF),
    tertiary = Color(0xFF00FFFF), onTertiary = Color(0xFF001A1A),
    background = Color(0xFF0D0D0D), onBackground = Color(0xFF00FF41),
    surface = Color(0xFF141414), onSurface = Color(0xFFE0FFE0),
    surfaceVariant = Color(0xFF1F1F1F), onSurfaceVariant = Color(0xFFFF66FF),
    outline = Color(0xFF00FF41), dark = true,
)

private fun ocean(dark: Boolean) = if (dark) {
    scheme(
        primary = Color(0xFF38BDF8), onPrimary = Color(0xFF082F49),
        primaryContainer = Color(0xFF0369A1), onPrimaryContainer = Color(0xFFE0F2FE),
        secondary = Color(0xFF2DD4BF), onSecondary = Color(0xFF042F2E),
        secondaryContainer = Color(0xFF0F766E), onSecondaryContainer = Color(0xFFCCFBF1),
        tertiary = Color(0xFF60A5FA), onTertiary = Color(0xFF1E3A8A),
        background = Color(0xFF020617), onBackground = Color(0xFFE0F2FE),
        surface = Color(0xFF0C1929), onSurface = Color(0xFFE0F2FE),
        surfaceVariant = Color(0xFF1E3A5F), onSurfaceVariant = Color(0xFFBAE6FD),
        outline = Color(0xFF0284C7), dark = true,
    )
} else {
    scheme(
        primary = Color(0xFF0284C7), onPrimary = Color.White,
        primaryContainer = Color(0xFFE0F2FE), onPrimaryContainer = Color(0xFF075985),
        secondary = Color(0xFF0D9488), onSecondary = Color.White,
        secondaryContainer = Color(0xFFCCFBF1), onSecondaryContainer = Color(0xFF115E59),
        tertiary = Color(0xFF2563EB), onTertiary = Color.White,
        background = Color(0xFFF0F9FF), onBackground = Color(0xFF082F49),
        surface = Color.White, onSurface = Color(0xFF0C4A6E),
        surfaceVariant = Color(0xFFE0F2FE), onSurfaceVariant = Color(0xFF0369A1),
        outline = Color(0xFF7DD3FC), dark = false,
    )
}

private fun forest(d: Boolean) = if (d) {
    scheme(
        primary = Color(0xFF4ADE80), onPrimary = Color(0xFF052E16),
        primaryContainer = Color(0xFF166534), onPrimaryContainer = Color(0xFFDCFCE7),
        secondary = Color(0xFFA3E635), onSecondary = Color(0xFF1A2E05),
        secondaryContainer = Color(0xFF365314), onSecondaryContainer = Color(0xFFECFCCB),
        tertiary = Color(0xFF86EFAC), onTertiary = Color(0xFF14532D),
        background = Color(0xFF0A1F0A), onBackground = Color(0xFFDCFCE7),
        surface = Color(0xFF142814), onSurface = Color(0xFFDCFCE7),
        surfaceVariant = Color(0xFF1E3A1E), onSurfaceVariant = Color(0xFFBBF7D0),
        outline = Color(0xFF15803D), dark = true,
    )
} else {
    scheme(
        primary = Color(0xFF15803D), onPrimary = Color.White,
        primaryContainer = Color(0xFFDCFCE7), onPrimaryContainer = Color(0xFF14532D),
        secondary = Color(0xFF65A30D), onSecondary = Color.White,
        secondaryContainer = Color(0xFFECFCCB), onSecondaryContainer = Color(0xFF365314),
        tertiary = Color(0xFF22C55E), onTertiary = Color.White,
        background = Color(0xFFF0FDF4), onBackground = Color(0xFF052E16),
        surface = Color(0xFFF7FEE7), onSurface = Color(0xFF14532D),
        surfaceVariant = Color(0xFFDCFCE7), onSurfaceVariant = Color(0xFF166534),
        outline = Color(0xFF86EFAC), dark = false,
    )
}

private fun sunset(d: Boolean) = if (d) {
    scheme(
        primary = Color(0xFFFB923C), onPrimary = Color(0xFF431407),
        primaryContainer = Color(0xFF9A3412), onPrimaryContainer = Color(0xFFFFEDD5),
        secondary = Color(0xFFF472B6), onSecondary = Color(0xFF500724),
        secondaryContainer = Color(0xFF9D174D), onSecondaryContainer = Color(0xFFFCE7F3),
        tertiary = Color(0xFFFBBF24), onTertiary = Color(0xFF451A03),
        background = Color(0xFF1A0A00), onBackground = Color(0xFFFFEDD5),
        surface = Color(0xFF2D1505), onSurface = Color(0xFFFFEDD5),
        surfaceVariant = Color(0xFF4A2010), onSurfaceVariant = Color(0xFFFED7AA),
        outline = Color(0xFFEA580C), dark = true,
    )
} else {
    scheme(
        primary = Color(0xFFEA580C), onPrimary = Color.White,
        primaryContainer = Color(0xFFFFEDD5), onPrimaryContainer = Color(0xFF7C2D12),
        secondary = Color(0xFFDB2777), onSecondary = Color.White,
        secondaryContainer = Color(0xFFFCE7F3), onSecondaryContainer = Color(0xFF831843),
        tertiary = Color(0xFFF59E0B), onTertiary = Color.White,
        background = Color(0xFFFFF7ED), onBackground = Color(0xFF431407),
        surface = Color(0xFFFFFBEB), onSurface = Color(0xFF431407),
        surfaceVariant = Color(0xFFFFEDD5), onSurfaceVariant = Color(0xFF9A3412),
        outline = Color(0xFFFDBA74), dark = false,
    )
}

private fun desert(d: Boolean) = if (d) {
    scheme(
        primary = Color(0xFFFCD34D), onPrimary = Color(0xFF422006),
        primaryContainer = Color(0xFF92400E), onPrimaryContainer = Color(0xFFFEF3C7),
        secondary = Color(0xFFF87171), onSecondary = Color(0xFF450A0A),
        secondaryContainer = Color(0xFF991B1B), onSecondaryContainer = Color(0xFFFEE2E2),
        tertiary = Color(0xFFD97706), onTertiary = Color(0xFF451A03),
        background = Color(0xFF1C1008), onBackground = Color(0xFFFEF3C7),
        surface = Color(0xFF2D1A0A), onSurface = Color(0xFFFEF3C7),
        surfaceVariant = Color(0xFF422006), onSurfaceVariant = Color(0xFFFDE68A),
        outline = Color(0xFFB45309), dark = true,
    )
} else {
    scheme(
        primary = Color(0xFFD97706), onPrimary = Color.White,
        primaryContainer = Color(0xFFFEF3C7), onPrimaryContainer = Color(0xFF78350F),
        secondary = Color(0xFFDC2626), onSecondary = Color.White,
        secondaryContainer = Color(0xFFFEE2E2), onSecondaryContainer = Color(0xFF991B1B),
        tertiary = Color(0xFFF59E0B), onTertiary = Color.White,
        background = Color(0xFFFFFBEB), onBackground = Color(0xFF422006),
        surface = Color(0xFFFFF7ED), onSurface = Color(0xFF422006),
        surfaceVariant = Color(0xFFFEF3C7), onSurfaceVariant = Color(0xFF92400E),
        outline = Color(0xFFFCD34D), dark = false,
    )
}

private fun arctic(d: Boolean) = if (d) {
    scheme(
        primary = Color(0xFF7DD3FC), onPrimary = Color(0xFF082F49),
        primaryContainer = Color(0xFF0C4A6E), onPrimaryContainer = Color(0xFFE0F2FE),
        secondary = Color(0xFFBAE6FD), onSecondary = Color(0xFF0C4A6E),
        secondaryContainer = Color(0xFF0369A1), onSecondaryContainer = Color(0xFFF0F9FF),
        tertiary = Color(0xFFE0F2FE), onTertiary = Color(0xFF075985),
        background = Color(0xFF0A1628), onBackground = Color(0xFFF0F9FF),
        surface = Color(0xFF0F1F35), onSurface = Color(0xFFF0F9FF),
        surfaceVariant = Color(0xFF1E3A5F), onSurfaceVariant = Color(0xFFBAE6FD),
        outline = Color(0xFF38BDF8), dark = true,
    )
} else {
    scheme(
        primary = Color(0xFF0284C7), onPrimary = Color.White,
        primaryContainer = Color(0xFFE0F2FE), onPrimaryContainer = Color(0xFF075985),
        secondary = Color(0xFF38BDF8), onSecondary = Color(0xFF082F49),
        secondaryContainer = Color(0xFFF0F9FF), onSecondaryContainer = Color(0xFF0369A1),
        tertiary = Color(0xFFBAE6FD), onTertiary = Color(0xFF0C4A6E),
        background = Color(0xFFF8FAFC), onBackground = Color(0xFF0C4A6E),
        surface = Color.White, onSurface = Color(0xFF082F49),
        surfaceVariant = Color(0xFFF0F9FF), onSurfaceVariant = Color(0xFF0369A1),
        outline = Color(0xFFBAE6FD), dark = false,
    )
}

private fun sakura(d: Boolean) = if (d) {
    scheme(
        primary = Color(0xFFF9A8D4), onPrimary = Color(0xFF500724),
        primaryContainer = Color(0xFF9D174D), onPrimaryContainer = Color(0xFFFCE7F3),
        secondary = Color(0xFFFBCFE8), onSecondary = Color(0xFF831843),
        secondaryContainer = Color(0xFFBE185D), onSecondaryContainer = Color(0xFFFDF2F8),
        tertiary = Color(0xFFFDA4AF), onTertiary = Color(0xFF881337),
        background = Color(0xFF1A0510), onBackground = Color(0xFFFDF2F8),
        surface = Color(0xFF2D0A1A), onSurface = Color(0xFFFDF2F8),
        surfaceVariant = Color(0xFF4A1030), onSurfaceVariant = Color(0xFFFBCFE8),
        outline = Color(0xFFDB2777), dark = true,
    )
} else {
    scheme(
        primary = Color(0xFFDB2777), onPrimary = Color.White,
        primaryContainer = Color(0xFFFCE7F3), onPrimaryContainer = Color(0xFF831843),
        secondary = Color(0xFFEC4899), onSecondary = Color.White,
        secondaryContainer = Color(0xFFFDF2F8), onSecondaryContainer = Color(0xFF9D174D),
        tertiary = Color(0xFFF472B6), onTertiary = Color.White,
        background = Color(0xFFFFF1F2), onBackground = Color(0xFF500724),
        surface = Color(0xFFFFFBFF), onSurface = Color(0xFF500724),
        surfaceVariant = Color(0xFFFCE7F3), onSurfaceVariant = Color(0xFF9D174D),
        outline = Color(0xFFF9A8D4), dark = false,
    )
}

private fun candy(d: Boolean) = if (d) {
    scheme(
        primary = Color(0xFF818CF8), onPrimary = Color(0xFF1E1B4B),
        primaryContainer = Color(0xFF4338CA), onPrimaryContainer = Color(0xFFE0E7FF),
        secondary = Color(0xFFF472B6), onSecondary = Color(0xFF500724),
        secondaryContainer = Color(0xFFBE185D), onSecondaryContainer = Color(0xFFFCE7F3),
        tertiary = Color(0xFF4ADE80), onTertiary = Color(0xFF052E16),
        background = Color(0xFF1E1033), onBackground = Color(0xFFFAE8FF),
        surface = Color(0xFF2D1B4E), onSurface = Color(0xFFFAE8FF),
        surfaceVariant = Color(0xFF3D2667), onSurfaceVariant = Color(0xFFE9D5FF),
        outline = Color(0xFFA78BFA), dark = true,
    )
} else {
    scheme(
        primary = Color(0xFF6366F1), onPrimary = Color.White,
        primaryContainer = Color(0xFFE0E7FF), onPrimaryContainer = Color(0xFF3730A3),
        secondary = Color(0xFFEC4899), onSecondary = Color.White,
        secondaryContainer = Color(0xFFFCE7F3), onSecondaryContainer = Color(0xFF9D174D),
        tertiary = Color(0xFF22C55E), onTertiary = Color.White,
        background = Color(0xFFFFF0F5), onBackground = Color(0xFF3730A3),
        surface = Color(0xFFFFFAFF), onSurface = Color(0xFF3730A3),
        surfaceVariant = Color(0xFFE0E7FF), onSurfaceVariant = Color(0xFF6366F1),
        outline = Color(0xFFC4B5FD), dark = false,
    )
}

private fun royal(d: Boolean) = if (d) {
    scheme(
        primary = Color(0xFFC4B5FD), onPrimary = Color(0xFF2E1065),
        primaryContainer = Color(0xFF5B21B6), onPrimaryContainer = Color(0xFFEDE9FE),
        secondary = Color(0xFFFBBF24), onSecondary = Color(0xFF422006),
        secondaryContainer = Color(0xFF92400E), onSecondaryContainer = Color(0xFFFEF3C7),
        tertiary = Color(0xFFA78BFA), onTertiary = Color(0xFF3B0764),
        background = Color(0xFF0F0520), onBackground = Color(0xFFEDE9FE),
        surface = Color(0xFF1A0A33), onSurface = Color(0xFFEDE9FE),
        surfaceVariant = Color(0xFF2E1065), onSurfaceVariant = Color(0xFFDDD6FE),
        outline = Color(0xFF7C3AED), dark = true,
    )
} else {
    scheme(
        primary = Color(0xFF7C3AED), onPrimary = Color.White,
        primaryContainer = Color(0xFFEDE9FE), onPrimaryContainer = Color(0xFF4C1D95),
        secondary = Color(0xFFD97706), onSecondary = Color.White,
        secondaryContainer = Color(0xFFFEF3C7), onSecondaryContainer = Color(0xFF78350F),
        tertiary = Color(0xFF8B5CF6), onTertiary = Color.White,
        background = Color(0xFFFAF5FF), onBackground = Color(0xFF2E1065),
        surface = Color.White, onSurface = Color(0xFF2E1065),
        surfaceVariant = Color(0xFFEDE9FE), onSurfaceVariant = Color(0xFF5B21B6),
        outline = Color(0xFFC4B5FD), dark = false,
    )
}

private fun luxury(d: Boolean) = if (d) {
    scheme(
        primary = Color(0xFFD4AF37), onPrimary = Color(0xFF1A1400),
        primaryContainer = Color(0xFF3D3200), onPrimaryContainer = Color(0xFFFEF3C7),
        secondary = Color(0xFFE5E5E5), onSecondary = Color(0xFF0A0A0A),
        secondaryContainer = Color(0xFF262626), onSecondaryContainer = Color(0xFFFAFAFA),
        tertiary = Color(0xFFF5F5DC), onTertiary = Color(0xFF1A1A1A),
        background = Color(0xFF0A0A0A), onBackground = Color(0xFFD4AF37),
        surface = Color(0xFF141414), onSurface = Color(0xFFF5F5DC),
        surfaceVariant = Color(0xFF1F1F1F), onSurfaceVariant = Color(0xFFD4AF37),
        outline = Color(0xFFD4AF37), dark = true,
    )
} else {
    scheme(
        primary = Color(0xFFB8860B), onPrimary = Color.White,
        primaryContainer = Color(0xFFFEF3C7), onPrimaryContainer = Color(0xFF422006),
        secondary = Color(0xFF171717), onSecondary = Color.White,
        secondaryContainer = Color(0xFFF5F5F5), onSecondaryContainer = Color(0xFF262626),
        tertiary = Color(0xFFD4AF37), onTertiary = Color(0xFF1A1400),
        background = Color(0xFFFFFAF0), onBackground = Color(0xFF171717),
        surface = Color.White, onSurface = Color(0xFF171717),
        surfaceVariant = Color(0xFFF5F5F5), onSurfaceVariant = Color(0xFF525252),
        outline = Color(0xFFD4AF37), dark = false,
    )
}

private fun corporate(d: Boolean) = if (d) {
    scheme(
        primary = Color(0xFF93C5FD), onPrimary = Color(0xFF1E3A8A),
        primaryContainer = Color(0xFF1E40AF), onPrimaryContainer = Color(0xFFDBEAFE),
        secondary = Color(0xFF94A3B8), onSecondary = Color(0xFF1E293B),
        secondaryContainer = Color(0xFF334155), onSecondaryContainer = Color(0xFFF1F5F9),
        tertiary = Color(0xFF60A5FA), onTertiary = Color(0xFF1E3A8A),
        background = Color(0xFF0F172A), onBackground = Color(0xFFF1F5F9),
        surface = Color(0xFF1E293B), onSurface = Color(0xFFF1F5F9),
        surfaceVariant = Color(0xFF334155), onSurfaceVariant = Color(0xFFCBD5E1),
        outline = Color(0xFF475569), dark = true,
    )
} else {
    scheme(
        primary = Color(0xFF1E40AF), onPrimary = Color.White,
        primaryContainer = Color(0xFFDBEAFE), onPrimaryContainer = Color(0xFF1E3A8A),
        secondary = Color(0xFF475569), onSecondary = Color.White,
        secondaryContainer = Color(0xFFF1F5F9), onSecondaryContainer = Color(0xFF334155),
        tertiary = Color(0xFF2563EB), onTertiary = Color.White,
        background = Color(0xFFF8FAFC), onBackground = Color(0xFF0F172A),
        surface = Color.White, onSurface = Color(0xFF0F172A),
        surfaceVariant = Color(0xFFF1F5F9), onSurfaceVariant = Color(0xFF475569),
        outline = Color(0xFFCBD5E1), dark = false,
    )
}

private fun vintage(d: Boolean) = if (d) {
    scheme(
        primary = Color(0xFFD4A574), onPrimary = Color(0xFF292018),
        primaryContainer = Color(0xFF5C4033), onPrimaryContainer = Color(0xFFF5E6D3),
        secondary = Color(0xFF8B7355), onSecondary = Color(0xFF1A1408),
        secondaryContainer = Color(0xFF3D2E1F), onSecondaryContainer = Color(0xFFEDE0D4),
        tertiary = Color(0xFFA0522D), onTertiary = Color(0xFF2D1810),
        background = Color(0xFF1A1408), onBackground = Color(0xFFF5E6D3),
        surface = Color(0xFF292018), onSurface = Color(0xFFF5E6D3),
        surfaceVariant = Color(0xFF3D2E1F), onSurfaceVariant = Color(0xFFD4A574),
        outline = Color(0xFF8B7355), dark = true,
    )
} else {
    scheme(
        primary = Color(0xFF8B4513), onPrimary = Color.White,
        primaryContainer = Color(0xFFF5E6D3), onPrimaryContainer = Color(0xFF5C4033),
        secondary = Color(0xFF6B5344), onSecondary = Color.White,
        secondaryContainer = Color(0xFFEDE0D4), onSecondaryContainer = Color(0xFF3D2E1F),
        tertiary = Color(0xFFA0522D), onTertiary = Color.White,
        background = Color(0xFFFAF0E6), onBackground = Color(0xFF292018),
        surface = Color(0xFFFFF8F0), onSurface = Color(0xFF292018),
        surfaceVariant = Color(0xFFF5E6D3), onSurfaceVariant = Color(0xFF6B5344),
        outline = Color(0xFFD4A574), dark = false,
    )
}

private fun monochrome(d: Boolean) = if (d) {
    scheme(
        primary = Color.White, onPrimary = Color.Black,
        primaryContainer = Color(0xFF404040), onPrimaryContainer = Color.White,
        secondary = Color(0xFFB0B0B0), onSecondary = Color.Black,
        secondaryContainer = Color(0xFF303030), onSecondaryContainer = Color.White,
        tertiary = Color(0xFF808080), onTertiary = Color.Black,
        background = Color.Black, onBackground = Color.White,
        surface = Color(0xFF0A0A0A), onSurface = Color.White,
        surfaceVariant = Color(0xFF1A1A1A), onSurfaceVariant = Color(0xFFB0B0B0),
        outline = Color(0xFF505050), dark = true,
    )
} else {
    scheme(
        primary = Color.Black, onPrimary = Color.White,
        primaryContainer = Color(0xFFE5E5E5), onPrimaryContainer = Color.Black,
        secondary = Color(0xFF404040), onSecondary = Color.White,
        secondaryContainer = Color(0xFFF0F0F0), onSecondaryContainer = Color.Black,
        tertiary = Color(0xFF606060), onTertiary = Color.White,
        background = Color.White, onBackground = Color.Black,
        surface = Color.White, onSurface = Color.Black,
        surfaceVariant = Color(0xFFF5F5F5), onSurfaceVariant = Color(0xFF404040),
        outline = Color(0xFFD0D0D0), dark = false,
    )
}

private fun playful(d: Boolean) = if (d) {
    scheme(
        primary = Color(0xFFFF6B6B), onPrimary = Color(0xFF3D0000),
        primaryContainer = Color(0xFF9B2222), onPrimaryContainer = Color(0xFFFFE0E0),
        secondary = Color(0xFF4ECDC4), onSecondary = Color(0xFF003833),
        secondaryContainer = Color(0xFF0D7377), onSecondaryContainer = Color(0xFFE0FFFE),
        tertiary = Color(0xFFFFE66D), onTertiary = Color(0xFF3D3200),
        background = Color(0xFF1A1A2E), onBackground = Color(0xFFFFE66D),
        surface = Color(0xFF16213E), onSurface = Color(0xFFE0FFFE),
        surfaceVariant = Color(0xFF0F3460), onSurfaceVariant = Color(0xFF4ECDC4),
        outline = Color(0xFFFF6B6B), dark = true,
    )
} else {
    scheme(
        primary = Color(0xFFE63946), onPrimary = Color.White,
        primaryContainer = Color(0xFFFFE0E0), onPrimaryContainer = Color(0xFF9B2222),
        secondary = Color(0xFF2A9D8F), onSecondary = Color.White,
        secondaryContainer = Color(0xFFE0FFFE), onSecondaryContainer = Color(0xFF0D7377),
        tertiary = Color(0xFFF4A261), onTertiary = Color.White,
        background = Color(0xFFFFF8E7), onBackground = Color(0xFF1A1A2E),
        surface = Color(0xFFFFFBF0), onSurface = Color(0xFF16213E),
        surfaceVariant = Color(0xFFE0FFFE), onSurfaceVariant = Color(0xFF0D7377),
        outline = Color(0xFF4ECDC4), dark = false,
    )
}

private fun retro() = scheme(
    primary = Color(0xFFFF006E), onPrimary = Color(0xFF1A0022),
    primaryContainer = Color(0xFF3A015C), onPrimaryContainer = Color(0xFFFF99C8),
    secondary = Color(0xFF00F5D4), onSecondary = Color(0xFF002B24),
    secondaryContainer = Color(0xFF004E42), onSecondaryContainer = Color(0xFF99FFF0),
    tertiary = Color(0xFFFFBE0B), onTertiary = Color(0xFF2D2000),
    background = Color(0xFF10002B), onBackground = Color(0xFFFF99C8),
    surface = Color(0xFF240046), onSurface = Color(0xFF00F5D4),
    surfaceVariant = Color(0xFF3C096C), onSurfaceVariant = Color(0xFFFFBE0B),
    outline = Color(0xFFFF006E), dark = true,
)

private fun matcha(d: Boolean) = if (d) {
    scheme(
        primary = Color(0xFF86EFAC), onPrimary = Color(0xFF052E16),
        primaryContainer = Color(0xFF166534), onPrimaryContainer = Color(0xFFDCFCE7),
        secondary = Color(0xFFD9F99D), onSecondary = Color(0xFF1A2E05),
        secondaryContainer = Color(0xFF365314), onSecondaryContainer = Color(0xFFECFCCB),
        tertiary = Color(0xFFBBF7D0), onTertiary = Color(0xFF14532D),
        background = Color(0xFF0A1A0A), onBackground = Color(0xFFECFCCB),
        surface = Color(0xFF142814), onSurface = Color(0xFFECFCCB),
        surfaceVariant = Color(0xFF1E3A1E), onSurfaceVariant = Color(0xFFD9F99D),
        outline = Color(0xFF4ADE80), dark = true,
    )
} else {
    scheme(
        primary = Color(0xFF4D7C0F), onPrimary = Color.White,
        primaryContainer = Color(0xFFECFCCB), onPrimaryContainer = Color(0xFF365314),
        secondary = Color(0xFF65A30D), onSecondary = Color.White,
        secondaryContainer = Color(0xFFF7FEE7), onSecondaryContainer = Color(0xFF3F6212),
        tertiary = Color(0xFF84CC16), onTertiary = Color.White,
        background = Color(0xFFF7FEE7), onBackground = Color(0xFF1A2E05),
        surface = Color(0xFFFEFFFE), onSurface = Color(0xFF365314),
        surfaceVariant = Color(0xFFECFCCB), onSurfaceVariant = Color(0xFF4D7C0F),
        outline = Color(0xFFBEF264), dark = false,
    )
}

private fun aurora(d: Boolean) = if (d) {
    scheme(
        primary = Color(0xFF2DD4BF), onPrimary = Color(0xFF042F2E),
        primaryContainer = Color(0xFF0F766E), onPrimaryContainer = Color(0xFFCCFBF1),
        secondary = Color(0xFFA78BFA), onSecondary = Color(0xFF2E1065),
        secondaryContainer = Color(0xFF5B21B6), onSecondaryContainer = Color(0xFFEDE9FE),
        tertiary = Color(0xFF34D399), onTertiary = Color(0xFF052E16),
        background = Color(0xFF030712), onBackground = Color(0xFFCCFBF1),
        surface = Color(0xFF0A1628), onSurface = Color(0xFFEDE9FE),
        surfaceVariant = Color(0xFF1E1B4B), onSurfaceVariant = Color(0xFFA78BFA),
        outline = Color(0xFF2DD4BF), dark = true,
    )
} else {
    scheme(
        primary = Color(0xFF0D9488), onPrimary = Color.White,
        primaryContainer = Color(0xFFCCFBF1), onPrimaryContainer = Color(0xFF115E59),
        secondary = Color(0xFF7C3AED), onSecondary = Color.White,
        secondaryContainer = Color(0xFFEDE9FE), onSecondaryContainer = Color(0xFF4C1D95),
        tertiary = Color(0xFF059669), onTertiary = Color.White,
        background = Color(0xFFF0FDFA), onBackground = Color(0xFF042F2E),
        surface = Color.White, onSurface = Color(0xFF0F172A),
        surfaceVariant = Color(0xFFCCFBF1), onSurfaceVariant = Color(0xFF0D9488),
        outline = Color(0xFF5EEAD4), dark = false,
    )
}
