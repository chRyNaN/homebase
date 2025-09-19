package codes.chriskeenan.home.client.library.media.model

import kotlin.time.Duration

/**
 * Represents a region of [Content], within a [Timeline], currently available for playback.
 * Playback of a [Content] item can be represented by one or more [TimelinePeriod]s within a
 * [Timeline]. And the portion of that [Content] that is viewed or viewable can be represented by a
 * [TimelineWindow]. For example, consider a live-stream [Content] item, where we join late to view
 * the stream. The [TimelineWindow] represents the time since we started viewing the live-stream.
 * Whereas, the [TimelinePeriod] represents the [Content] since it started streaming (which its
 * start time may be unknown).
 *
 * @property [id] The unique identifier for this [TimelineWindow] within the [Timeline].
 *
 * @property [windowStartTime] The window's start time in milliseconds since the Unix epoch, or
 * `null` if unknown or not applicable.
 *
 * @property [contentId] The [Content.id] value of the [Content] item this [TimelineWindow]
 * represents.
 *
 * @property [positionInFirstPeriod] The position of the start of this window relative to the start
 * of the first period belonging to it, or `null` if unknown.
 *
 * @property [firstPeriodIndex] The index of the first period in the [Timeline] that belongs to
 * this window.
 *
 * @property [lastPeriodIndex] The index of the last period in the [Timeline] that belongs to this
 * window.
 *
 * @property [defaultPosition] The default position relative to the start of the window at which to
 * begin playback. May be `null` if and only if the window was populated with a non-zero default
 * position projection, and if the specified projection cannot be performed whilst remaining within
 * the bounds of the window.
 */
public data class TimelineWindow public constructor(
    public val id: Any,
    public val windowStartTime: Duration? = null,
    public val contentId: Any,
    public val positionInFirstPeriod: Duration? = null,
    public val firstPeriodIndex: Int,
    public val lastPeriodIndex: Int,
    public val defaultPosition: Duration? = null
)