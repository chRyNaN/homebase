package codes.chriskeenan.home.client.library.media.ui.timebar

import androidx.compose.foundation.background
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlin.time.Duration

@Composable
public fun TimeBar(
    state: TimeBarStateHolder,
    onSeek: (Duration) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: TimeBarColors = TimeBarDefaults.colors(),
    contentPadding: PaddingValues = TimeBarDefaults.contentPadding,
    scrubbingEnabled: Boolean = true,
    lockAtLiveEdge: Boolean = true,
    showLiveBadge: Boolean = true,
    showGoLiveButton: Boolean = true,
    liveBadgeText: String = "LIVE",
    // Optional a11y description like “1:23 of 5:00”
    stateDescriptionText: String? = null,
) {
    BoxWithConstraints(
        modifier = modifier
            .padding(horizontal = 0.dp, vertical = 0.dp) // outer padding optional
    ) {
        val layoutDirection = LocalLayoutDirection.current

        // Keep state’s track width in sync with layout and padding
        LaunchedEffect(layoutDirection, minWidth, maxWidth, contentPadding) {
            state.updateBounds(
                layoutDirection = layoutDirection,
                minContainerWidth = minWidth,
                maxContainerWidth = maxWidth,
                contentPadding = contentPadding
            )
        }

        val atLiveEdge =
            state.position.value.duration.inWholeMilliseconds == state.end.value.duration.inWholeMilliseconds
        val sliderEnabled = enabled &&
                scrubbingEnabled &&
                (!lockAtLiveEdge || !state.isLive.value || !atLiveEdge)

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(contentPadding),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // Live header: badge + optional "Go live"
            if (state.isLive.value && showLiveBadge) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    LiveBadge(text = liveBadgeText)

                    if (!atLiveEdge && showGoLiveButton) {
                        Button(
                            onClick = {
                                // Seek to end of window (live edge)
                                state.setPosition(state.end.value.duration)
                                onSeek(state.end.value.duration)
                            },
                            enabled = enabled
                        ) {
                            Text("Go live")
                        }
                    }
                }
            }

            // Slider-driven time bar (transparent track + custom track under)
            TimeBarSlider(
                modifier = Modifier.fillMaxWidth(),
                positionFraction = state.position.value.fraction.coerceIn(0f, 1f),
                bufferedFraction = state.edge.value.fraction.coerceIn(0f, 1f),
                thumbRadiusDp = state.constraints.thumbRadius.value,
                trackHeightDp = state.constraints.trackHeight.value,
                colors = colors,
                enabled = sliderEnabled,
                onScrubMove = { fraction ->
                    // Update only internal state while dragging, don’t seek player yet
                    state.seekToFraction(fraction)
                },
                onScrubStop = { _ ->
                    // Commit seek to the player
                    onSeek(state.position.value.duration)
                },
                stateDescriptionText = stateDescriptionText,
                contentPadding = PaddingValues(horizontal = 0.dp) // track already respects thumb insets
            )
        }
    }
}

@Composable
private fun LiveBadge(text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Simple pill “LIVE” badge. Customize as needed.
        Box(
            modifier = Modifier
                .heightIn(min = 20.dp)
                .padding(end = 6.dp)
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onError,
                modifier = Modifier
                    .padding(horizontal = 8.dp, vertical = 2.dp)
                    .background(
                        color = MaterialTheme.colorScheme.error,
                        shape = androidx.compose.foundation.shape.CircleShape
                    )
                    .padding(horizontal = 8.dp, vertical = 2.dp)
            )
        }
    }
}