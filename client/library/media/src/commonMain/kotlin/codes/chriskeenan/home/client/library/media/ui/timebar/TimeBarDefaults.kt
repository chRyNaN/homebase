package codes.chriskeenan.home.client.library.media.ui.timebar

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Default values associated with the [TimeBar] composable.
 */
@Suppress("ConstPropertyName")
@Stable
public object TimeBarDefaults {

    public val contentPadding: PaddingValues = PaddingValues(horizontal = 8.dp, vertical = 0.dp)

    private const val DefaultTrackAlpha = 0.24f

    private const val DisabledActiveTrackAlpha = 0.32f

    private const val DisabledDefaultTrackAlpha = 0.12f

    private const val DisabledBufferedTrackAlpha = 0.12f

    private val minTrackWidth = 144.dp
    private val trackHeight = 4.dp
    private val thumbRadius = 10.dp
    private val thumbRippleRadius = 24.dp

    @Composable
    public fun colors(
        thumbColor: Color = MaterialTheme.colorScheme.primary,
        disabledThumbColor: Color = MaterialTheme.colorScheme.secondary
            .copy(alpha = 0.38f)
            .compositeOver(Color.Black),
        activeTrackColor: Color = MaterialTheme.colorScheme.primary,
        defaultTrackColor: Color = MaterialTheme.colorScheme.primary.copy(alpha = DefaultTrackAlpha),
        bufferedTrackColor: Color = MaterialTheme.colorScheme.secondary,
        disabledActiveTrackColor: Color = activeTrackColor.copy(alpha = DisabledActiveTrackAlpha),
        disabledDefaultTrackColor: Color = defaultTrackColor.copy(alpha = DisabledDefaultTrackAlpha),
        disabledBufferedTrackColor: Color = bufferedTrackColor.copy(DisabledBufferedTrackAlpha)
    ): TimeBarColors = TimeBarColorsImpl(
        thumbColor = thumbColor,
        disabledThumbColor = disabledThumbColor,
        activeTrackColor = activeTrackColor,
        defaultTrackColor = defaultTrackColor,
        bufferedTrackColor = bufferedTrackColor,
        disabledActiveTrackColor = disabledActiveTrackColor,
        disabledDefaultTrackColor = disabledDefaultTrackColor,
        disabledBufferedTrackColor = disabledBufferedTrackColor
    )

    @Composable
    public fun constraints(
        minTrackWidth: Dp = TimeBarDefaults.minTrackWidth,
        trackHeight: Dp = TimeBarDefaults.trackHeight,
        thumbRadius: Dp = TimeBarDefaults.thumbRadius,
        thumbRippleRadius: Dp = TimeBarDefaults.thumbRippleRadius
    ): TimeBarConstraints = TimeBarConstraintsImpl(
        minTrackWidth = minTrackWidth,
        trackHeight = trackHeight,
        thumbRadius = thumbRadius,
        thumbRippleRadius = thumbRippleRadius
    )
}