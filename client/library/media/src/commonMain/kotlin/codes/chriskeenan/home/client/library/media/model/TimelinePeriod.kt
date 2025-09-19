package codes.chriskeenan.home.client.library.media.model

import kotlin.time.Duration

/**
 * Represents a period within a [Timeline]. A period is [Content], or a portion of [Content], that
 * is played within a [Timeline]. A [TimelinePeriod] always corresponds directly to a single
 * [TimelineWindow]. However, a [TimelineWindow] may correspond to one or more [TimelinePeriod]s.
 *
 * @property [duration] The [Duration] of this period, or `null` if unknown.
 *
 * @property [positionInWindow] The position of the start of this [TimelinePeriod] relative to the
 * start of the [TimelineWindow] to which it belongs. This may be a negative value if the start of
 * the period is not within the window. This value may be `null` if unknown.
 *
 * @property [isPlaceholder] Whether this period contains placeholder information because the real
 * information has yet to be loaded.
 *
 * @property [window] The [TimelineWindow] that this [TimelinePeriod] corresponds to.
 *
 * @property [markers] The [TimeMarked] markers that occur during this [TimelinePeriod].
 */
public data class TimelinePeriod public constructor(
    public val duration: Duration? = null,
    public val positionInWindow: Duration? = null,
    public val isPlaceholder: Boolean = false,
    public val window: TimelineWindow,
    public val markers: List<TimeMarked> = emptyList()
)

/**
 * Retrieves the [List] of [AdvertisementGroup]s associated with this [TimelinePeriod].
 */
public val TimelinePeriod.advertisementGroups: List<AdvertisementGroup>
    inline get() = this.markers.filterIsInstance<AdvertisementGroup>()