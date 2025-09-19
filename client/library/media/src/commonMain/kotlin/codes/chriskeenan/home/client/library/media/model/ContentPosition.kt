package codes.chriskeenan.home.client.library.media.model

import kotlin.time.Duration

/**
 * Represents position values of [Content] that is being played. As the position of content
 * being played changes, new [ContentPosition] instances will have to be obtained (see
 * [LocalMediaPlayer.position]). These position values are time-based, to convert the position
 * values to fractional or percentage based values, use the associated [Content]'s
 * [Content.duration] value if it is available.
 *
 * > [!Note]
 * > These values are relative to the [Content] item and are NOT absolute values on a timeline. For
 * > instance, the [current] value represents the [Duration] in the [Content] where playback is
 * > currently at, relative to the start of the content or window in the timeline. These are NOT
 * > absolute timestamp values. For more detailed timestamp values, use a more advanced timeline
 * > component.
 *
 * @property [current] The time, typically with millisecond precision, representing the current
 * point of playback within the [Content]. This value is relative to the start of the [Content] or
 * window in the timeline. For instance, for an on-demand video, the [current] value would be the
 * time elapsed since the start of the content to the point playback is currently at. However, with
 * a live stream, the start of the content stream might not be known, and thus, the [current] value
 * indicates the time elapsed since the start of the window (when we joined the content stream) to
 * the point playback is currently at.
 *
 * @property [buffered] An estimate of the position in the content up to which data is buffered,
 * typically with millisecond precision.
 *
 * @property [liveOffset] The offset of the [current] playback position from the live edge (the
 * "now" timestamp), typically with millisecond precision, or `null` if the content isn't live or
 * the offset is unknown. The offset is calculated as `currentTime - playbackPosition`, so it
 * should usually be positive. Note that this offset may rely on an accurate local time, so this
 * method may return an incorrect value if the difference between system clock and server clock is
 * unknown.
 */
public data class ContentPosition public constructor(
    public val current: Duration,
    public val buffered: Duration,
    public val liveOffset: Duration? = null
)

/**
 * The time, typically with millisecond precision, representing the furthest point of content that
 * can be played. For instance, this could represent the [ContentPosition.buffered] value or the
 * live edge. This value is derived using the [ContentPosition.liveOffset],
 * [ContentPosition.current], and [ContentPosition.buffered] values.
 */
public val ContentPosition.edge: Duration
    inline get() = liveOffset?.let { current + it } ?: buffered