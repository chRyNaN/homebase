package codes.chriskeenan.home.client.core.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas

public class Gradients(
    public val primary: Brush = Brush.linearGradient(
        colors = listOf(
            HomePalette.Primary1,
            HomePalette.Primary2
        ),
    ),
    public val secondary: Brush = Brush.linearGradient(
        colors = listOf(
            HomePalette.Primary1,
            HomePalette.Accent1
        )
    ),
)

public fun Gradients(
    colorScheme: ColorScheme
): Gradients = Gradients(
    primary = Brush.linearGradient(
        colors = listOf(
            colorScheme.primary,
            colorScheme.tertiary
        ),
    ),
    secondary = Brush.linearGradient(
        colors = listOf(
            colorScheme.primary,
            colorScheme.secondary
        ),
    ),
)

public val LocalGradients: ProvidableCompositionLocal<Gradients> =
    staticCompositionLocalOf { Gradients() }

/**
 * Ambient background similar to the HTML’s subtle radial glows:
 * - One bluish glow from top-left
 * - One purplish glow from bottom-right
 *
 * Use behind top-level screens.
 */
public fun Modifier.ambientBrandBackground(
    darkTheme: Boolean,
    intensity: Float = if (darkTheme) 0.18f else 0.12f
): Modifier = drawBehind {
    // Base fill is provided by MaterialTheme.colorScheme.background via parent
    val c1 = HomePalette.Primary1.copy(alpha = intensity)
    val c2 = HomePalette.Primary2.copy(alpha = intensity)

    // First radial (approx: large, anchored beyond top-left corner)
    drawRect(color = Color.Transparent) // explicit for clarity
    drawIntoCanvas {
        // Radial 1
        drawRectWithRadial(
            topLeft = Offset(-size.width * 0.35f, -size.height * 0.25f),
            radius = maxOf(size.width, size.height) * 0.9f,
            color = c1
        )
        // Radial 2
        drawRectWithRadial(
            topLeft = Offset(size.width * 0.45f, size.height * 0.55f),
            radius = maxOf(size.width, size.height) * 0.8f,
            color = c2
        )
    }
}

// Minimal radial helper using Brush.radialGradient over a rect
private fun DrawScope.drawRectWithRadial(
    topLeft: Offset,
    radius: Float,
    color: Color
) {
    val center = Offset(topLeft.x + radius, topLeft.y + radius * 0.67f)
    drawRect(
        brush = Brush.radialGradient(
            colors = listOf(color, Color.Transparent),
            center = center,
            radius = radius
        ),
        topLeft = Offset.Zero,
        size = Size(width = size.width, height = size.height)
    )
}