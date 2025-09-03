package codes.chriskeenan.home.client.core.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable

public object HomeBaseTheme {
    /**
     * Retrieves the current [ColorScheme] at the call site's position in the hierarchy.
     *
     * @sample androidx.compose.material3.samples.ThemeColorSample
     */
    public val colorScheme: ColorScheme
        @Composable @ReadOnlyComposable
        get() = MaterialTheme.colorScheme

    /**
     * Retrieves the current [Typography] at the call site's position in the hierarchy.
     *
     * @sample androidx.compose.material3.samples.ThemeTextStyleSample
     */
    public val typography: Typography
        @Composable @ReadOnlyComposable
        get() = MaterialTheme.typography

    /**
     * Retrieves the current [Shapes] at the call site's position in the hierarchy.
     *
     * @sample androidx.compose.material3.samples.ThemeShapeSample
     */
    public val shapes: Shapes
        @Composable @ReadOnlyComposable
        get() = MaterialTheme.shapes

    /**
     * Represents the current theme preference of the application (e.g., Dark, Light, or System Default).
     *
     * This property is provided as a composable, read-only value using the `LocalThemePreference` context.
     * Consumers can use it to determine the active theme preference and adapt UI components accordingly.
     *
     * The `ThemePreference` is an immutable enum ensuring stability across recompositions.
     */
    public val preference: ThemePreference
        @Composable @ReadOnlyComposable
        get() = LocalThemePreference.current

    /**
     * Provides access to the current `Gradients` instance from the Compose CompositionLocal.
     *
     * This is used to obtain application-specific gradient resources, which define gradient colors and utilities
     * for theming and visual effects across the app.
     *
     * The gradients are designed to align with the app's current color scheme and theme, adapting based on whether
     * the theme is light or dark. Composable components can use this property to apply consistent gradient styling.
     *
     * @return The current `Gradients` instance from the `LocalGradients` CompositionLocal.
     */
    public val gradients: Gradients
        @Composable @ReadOnlyComposable
        get() = LocalGradients.current
}

@Suppress("NOTHING_TO_INLINE")
@Composable
public inline fun HomeBaseTheme.isInDarkTheme(): Boolean =
    preference.isInDarkTheme()

/**
 * App theme that mirrors your HTML brand:
 * - Dark: #0B1220 background, white text, blue→purple primary gradient
 * - Light: neutral white/cool surfaces with the same brand gradient
 */
@Composable
public fun HomeTheme(
    preference: ThemePreference = LocalThemePreference.current,
    content: @Composable () -> Unit
) {
    val colorScheme = if (preference.isInDarkTheme()) DarkColors else LightColors
    val gradients = Gradients(colorScheme = colorScheme)

    CompositionLocalProvider(
        LocalThemePreference provides preference,
        LocalGradients provides gradients,
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = MaterialTheme.typography,
            shapes = MaterialTheme.shapes,
            content = content
        )
    }
}

/* ---------------------------------------------------------------
   Examples (usage)
   ---------------------------------------------------------------

@Composable
fun ExampleScreen() {
    val cs = MaterialTheme.colorScheme
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .ambientBrandBackground(darkTheme = isSystemInDarkTheme())
    ) {
        // Gradient button background:
        Box(
            modifier = Modifier
                .background(cs.primaryLinearGradient())
        )
    }
}

For gradient text, use SpanStyle with a Brush:
Text(
    text = buildAnnotatedString {
        withStyle(SpanStyle(brush = MaterialTheme.colorScheme.accentLinearGradient())) {
            append("Home")
        }
    }
)
*/