package codes.chriskeenan.home.client.library.media.ui.timebar

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.State
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.graphics.Color

/**
 * Represents the colors for a [TimeBar].
 */
@Stable
public sealed interface TimeBarColors {

    /**
     * Represents the color used for the TimeBar's thumb, depending on [enabled].
     *
     * @param enabled whether the [TimeBar] is enabled or not
     */
    @Composable
    public fun thumbColor(enabled: Boolean): State<Color>

    /**
     * Represents the color used for the TimeBar's track, depending on [enabled] and [type].
     *
     * Active part is filled with progress, so if sliders progress is 30% out of 100%, left (or
     * right in RTL) 30% of the track will be active, the rest is not active.
     *
     * @param [enabled] whether the [TimeBar] is enabled or not
     * @param [type] The [TrackType] the color will represent
     */
    @Composable
    public fun trackColor(enabled: Boolean, type: TimeBarTrackType): State<Color>

    public companion object
}

@Stable
internal class TimeBarColorsImpl internal constructor(
    private val thumbColor: Color,
    private val disabledThumbColor: Color,
    private val activeTrackColor: Color,
    private val defaultTrackColor: Color,
    private val bufferedTrackColor: Color,
    private val disabledActiveTrackColor: Color,
    private val disabledDefaultTrackColor: Color,
    private val disabledBufferedTrackColor: Color
) : TimeBarColors {

    @Composable
    override fun thumbColor(enabled: Boolean): State<Color> =
        rememberUpdatedState(if (enabled) thumbColor else disabledThumbColor)

    @Composable
    override fun trackColor(enabled: Boolean, type: TimeBarTrackType): State<Color> =
        rememberUpdatedState(
            if (enabled) {
                when (type) {
                    TimeBarTrackType.Active -> activeTrackColor
                    TimeBarTrackType.Default -> defaultTrackColor
                    TimeBarTrackType.Buffered -> bufferedTrackColor
                }
            } else {
                when (type) {
                    TimeBarTrackType.Active -> disabledActiveTrackColor
                    TimeBarTrackType.Default -> disabledDefaultTrackColor
                    TimeBarTrackType.Buffered -> disabledBufferedTrackColor
                }
            }
        )
}