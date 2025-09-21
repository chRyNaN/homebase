package codes.chriskeenan.home.client.library.media.ui.timebar

import androidx.compose.runtime.Immutable
import kotlin.time.Duration

/**
 * Represents the position of an item within the [TimeBar] component.
 *
 * @property [duration] The [Duration] position value of the item in the [TimeBar] range.
 * @property [fraction] The percentage fraction value of the item in the [TimeBar] range.
 * @property [offset] The [OneDimensionOffsets] value of the item in the [TimeBar] range.
 */
@Immutable
public data class TimeBarPosition public constructor(
    public val duration: Duration,
    public val fraction: Float,
    public val offset: OneDimensionOffsets
)