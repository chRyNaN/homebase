package codes.chriskeenan.home.client.app.shared.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// HTML palette, mapped to Compose Colors
internal object HomePalette {
    // Primary gradient endpoints
    val Primary1 = Color(0xFF6D8CFF) // blue
    val Primary2 = Color(0xFF9B59FF) // purple

    // Accent
    val Accent1 = Color(0xFFA5B4FC)

    // Text + background (dark-first from HTML)
    val BgDark = Color(0xFF0B1220)
    val TextOnDark = Color(0xFFFFFFFF)

    // Panel and borders
    val PanelDark = Color(0xFF111827) // opaque base of the glassy panel
    val BorderLightOnDark = Color(0x14FFFFFF) // 8% white (0x14 alpha)

    // Muted text (HTML: #a3adc2)
    val MutedOnDark = Color(0xFFA3ADC2)

    // Light counterparts (designed for good contrast)
    val BgLight = Color(0xFFFFFFFF)
    val SurfaceLight = Color(0xFFF7F9FF) // subtle cool-tinted surface
    val TextOnLight = Color(0xFF0B1220)
    val MutedOnLight = Color(0xFF5B6475) // adjusted for light readability
}

// Dark color scheme (faithful to the HTML “dark-first” design)
internal val DarkColors = darkColorScheme(
    primary = HomePalette.Primary1,
    onPrimary = Color.White,
    primaryContainer = HomePalette.Primary2,
    onPrimaryContainer = Color.White,

    secondary = HomePalette.Accent1,
    onSecondary = Color(0xFF0E1320),
    secondaryContainer = HomePalette.PanelDark,
    onSecondaryContainer = Color.White,

    tertiary = HomePalette.Primary2,
    onTertiary = Color.White,
    tertiaryContainer = HomePalette.PanelDark,
    onTertiaryContainer = Color.White,

    background = HomePalette.BgDark,
    onBackground = HomePalette.TextOnDark,

    surface = HomePalette.PanelDark, // opaque base; use alpha in components if needed
    surfaceContainer = Color(0xFF18203A),
    onSurface = HomePalette.TextOnDark,
    surfaceVariant = Color(0xFF1A2334),         // a touch lighter than surface for variants
    onSurfaceVariant = HomePalette.MutedOnDark,

    outline = HomePalette.BorderLightOnDark,
    outlineVariant = Color(0x22FFFFFF),

    error = Color(0xFFFF6B6B),
    onError = Color(0xFF260000),
    errorContainer = Color(0xFF3A0C0C),
    onErrorContainer = Color(0xFFFFEDEC)
)

// Light color scheme (keeps brand gradient; ensures contrast on light bg)
internal val LightColors = lightColorScheme(
    primary = HomePalette.Primary1,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE7EBFF),
    onPrimaryContainer = HomePalette.TextOnLight,

    secondary = HomePalette.Accent1,
    onSecondary = HomePalette.TextOnLight,
    secondaryContainer = Color(0xFFE9EDFF),
    onSecondaryContainer = HomePalette.TextOnLight,

    tertiary = HomePalette.Primary2,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFF0E7FF),
    onTertiaryContainer = HomePalette.TextOnLight,

    background = HomePalette.BgLight,
    onBackground = HomePalette.TextOnLight,

    surface = HomePalette.SurfaceLight,
    surfaceContainer = Color(0xFFF7F0FF),
    onSurface = HomePalette.TextOnLight,
    surfaceVariant = Color(0xFFE6EAF5),
    onSurfaceVariant = HomePalette.MutedOnLight,

    outline = Color(0x220B1220),
    outlineVariant = Color(0x330B1220),

    error = Color(0xFFB00020),
    onError = Color.White,
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002)
)