package com.ligeia.vox.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Color

object GothicColorScheme {

    // Core gothic palette: ink-black / charcoal foundations, aged ivory text,
    // muted silver, oxblood / violet / antique-gold accents

    private fun base(
        primary: Color,
        primaryContainer: Color,
        secondary: Color,
        secondaryContainer: Color,
        tertiary: Color,
        tertiaryContainer: Color,
        error: Color
    ) = ColorScheme(
        primary = primary,
        onPrimary = Color(0xFF0A0A0B),
        primaryContainer = primaryContainer,
        onPrimaryContainer = primary,
        secondary = secondary,
        onSecondary = Color(0xFFEDE8D9),
        secondaryContainer = secondaryContainer,
        onSecondaryContainer = secondary,
        tertiary = tertiary,
        onTertiary = Color(0xFFEDE8D9),
        tertiaryContainer = tertiaryContainer,
        onTertiaryContainer = tertiary,
        error = error,
        onError = Color(0xFFEDE8D9),
        background = Color(0xFF0A0A0B),
        onBackground = Color(0xFFEDE8D9),
        surface = Color(0xFF141416),
        onSurface = Color(0xFFEDE8D9),
        surfaceVariant = Color(0xFF1E1E20),
        onSurfaceVariant = Color(0xFFBFB096),
        surfaceContainer = Color(0xFF1E1E20),
        surfaceContainerHigh = Color(0xFF2A2A2E),
        outline = Color(0xFF2A2A2E),
        outlineVariant = Color(0xFF2A2A2E),
        inverseSurface = Color(0xFFEDE8D9),
        inverseOnSurface = Color(0xFF0A0A0B),
        inversePrimary = primary,
        surfaceDisabled = Color(0xFF141416),
        onSurfaceDisabled = Color(0xFF5A5A5A),
    )

    /** Default gothic theme: antique-gold primary, violet secondary, oxblood tertiary. */
    val gothicDefault = base(
        primary = Color(0xFFB8860B),
        primaryContainer = Color(0xFF1E1E20),
        secondary = Color(0xFF5B3A8A),
        secondaryContainer = Color(0xFF1E1E20),
        tertiary = Color(0xFF4A0B14),
        tertiaryContainer = Color(0xFF1E1E20),
        error = Color(0xFF4A0B14),
    )

    /** Ink theme: muted silver primary, charcoal secondary, oxblood tertiary. */
    val gothicInk = base(
        primary = Color(0xFF9CA3AF),
        primaryContainer = Color(0xFF1A1A1C),
        secondary = Color(0xFF2A2A2E),
        secondaryContainer = Color(0xFF1A1A1C),
        tertiary = Color(0xFF4A0B14),
        tertiaryContainer = Color(0xFF1A1A1C),
        error = Color(0xFF4A0B14),
    )

    /** Oxblood theme: deep red primary, charcoal secondary, gold tertiary. */
    val gothicOxblood = base(
        primary = Color(0xFF4A0B14),
        primaryContainer = Color(0xFF1A1A1C),
        secondary = Color(0xFF2A2A2E),
        secondaryContainer = Color(0xFF1A1A1C),
        tertiary = Color(0xFFB8860B),
        tertiaryContainer = Color(0xFF1A1A1C),
        error = Color(0xFF4A0B14),
    )

    /** Violet theme: muted violet primary, charcoal secondary, gold tertiary. */
    val gothicViolet = base(
        primary = Color(0xFF5B3A8A),
        primaryContainer = Color(0xFF1A1A1C),
        secondary = Color(0xFF2A2A2E),
        secondaryContainer = Color(0xFF1A1A1C),
        tertiary = Color(0xFFB8860B),
        tertiaryContainer = Color(0xFF1A1A1C),
        error = Color(0xFF4A0B14),
    )

    /** All presets for the theme picker. */
    val allPresets = listOf(
        ThemePreset("Gothic Default", gothicDefault),
        ThemePreset("Ink", gothicInk),
        ThemePreset("Oxblood", gothicOxblood),
        ThemePreset("Violet", gothicViolet),
    )

    data class ThemePreset(val name: String, val colorScheme: ColorScheme)
}
