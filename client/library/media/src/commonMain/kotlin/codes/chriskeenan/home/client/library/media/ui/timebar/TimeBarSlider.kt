package codes.chriskeenan.home.client.library.media.ui.timebar

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.dp

@Composable
public fun TimeBarSlider(
    modifier: Modifier = Modifier,
    // Fractions in [0f, 1f]
    positionFraction: Float,
    bufferedFraction: Float,
    // Visuals
    thumbRadiusDp: Float,
    trackHeightDp: Float,
    colors: TimeBarColors,
    // Interaction
    enabled: Boolean,
    onScrubStart: (() -> Unit)? = null,
    onScrubMove: ((fraction: Float) -> Unit)? = null,
    onScrubStop: ((fraction: Float) -> Unit)? = null,
    // Optional: time text for a11y like “1:23 of 5:00”
    stateDescriptionText: String? = null,
    contentPadding: PaddingValues = PaddingValues(horizontal = 0.dp, vertical = 0.dp),
) {
    val density = LocalDensity.current
    val trackHeightPx = with(density) { trackHeightDp.dp.toPx() }
    val thumbRadiusPx = with(density) { thumbRadiusDp.dp.toPx() }

    var dragging by remember { mutableStateOf(false) }
    var dragFraction by remember { mutableStateOf(positionFraction.coerceIn(0f, 1f)) }

    LaunchedEffect(positionFraction) {
        if (!dragging) dragFraction = positionFraction.coerceIn(0f, 1f)
    }

    BoxWithConstraints(
        modifier = modifier
            .padding(contentPadding)
            .semantics {
                stateDescriptionText?.let { stateDescription = it }
            }
            .heightIn(min = (thumbRadiusDp * 2).dp)
            .fillMaxWidth()
    ) {
        // Draw your custom track under the slider thumb
        TimeBarTrack(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .fillMaxWidth()
                .height(thumbRadiusDp.dp * 2), // Ensure a comfy target
            defaultColor = colors.trackColor(enabled = enabled, type = TimeBarTrackType.Default).value,
            activeColor = colors.trackColor(enabled = enabled, type = TimeBarTrackType.Active).value,
            bufferedColor = colors.trackColor(enabled = enabled, type = TimeBarTrackType.Buffered).value,
            positionFractionStart = 0f,
            positionFractionEnd = dragFraction,
            bufferedPositionEnd = maxOf(bufferedFraction, dragFraction),
            thumbPx = thumbRadiusPx,
            trackStrokeWidthPx = trackHeightPx,
            bufferedStrokeWidthPx = trackHeightPx
        )

        // Transparent-track slider that only renders the thumb and handles interactions
        Slider(
            value = dragFraction,
            onValueChange = { v ->
                if (!dragging) {
                    dragging = true
                    onScrubStart?.invoke()
                }
                dragFraction = v.coerceIn(0f, 1f)
                onScrubMove?.invoke(dragFraction)
            },
            onValueChangeFinished = {
                dragging = false
                onScrubStop?.invoke(dragFraction)
            },
            valueRange = 0f..1f,
            enabled = enabled,
            colors = SliderDefaults.colors(
                activeTrackColor = androidx.compose.ui.graphics.Color.Transparent,
                inactiveTrackColor = androidx.compose.ui.graphics.Color.Transparent,
                disabledActiveTrackColor = androidx.compose.ui.graphics.Color.Transparent,
                disabledInactiveTrackColor = androidx.compose.ui.graphics.Color.Transparent,
                thumbColor = colors.thumbColor(enabled = enabled).value
            ),
            modifier = Modifier
                .align(Alignment.CenterStart)
                .fillMaxWidth()
        )
    }
}