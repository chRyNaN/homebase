package codes.chriskeenan.home.client.library.media.model

import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds

/**
 * Represents a group of advertisements.
 *
 * @property [count] The amount of advertisements in this [AdvertisementGroup], or `null` if it is
 * not currently known.
 *
 * @property [originalCount] The original number of ads in the ad group in case the ad group is
 * only partially available, or `null` if unknown. An ad can be partially available when a server
 * side inserted ad live stream is joined while an ad is already playing and some ad information is
 * missing.
 *
 * @property [isFinished] Returns whether all ads in this [AdvertisementGroup] have been played,
 * skipped, or failed.
 *
 * @property [isRemoved] Returns whether this [AdvertisementGroup] has been removed from its
 * container.
 *
 * @property [isServerSideInserted] Whether this ad group is server-side inserted and part of the
 * content stream.
 *
 * @property [contentResumeOffset] The offset which should be added to the content stream when
 * resuming playback after the ad group.
 *
 * @property [time] The time of the ad group in the Timeline Period, in microseconds, or `null` to
 * indicate a post-roll advertisement.
 *
 * @property [totalDuration] The total duration of every known and computed advertisement within
 * this [AdvertisementGroup], or `null` if not yet known.
 *
 * @property [advertisements] The [Advertisement] instances for each advertisement in this
 * [AdvertisementGroup], or `null` if not yet known.
 */
public data class AdvertisementGroup public constructor(
    public override val time: Duration? = null,
    public val count: Int? = null,
    public val originalCount: Int? = null,
    public val isFinished: Boolean = false,
    public val isRemoved: Boolean = false,
    public val isServerSideInserted: Boolean = false,
    public val contentResumeOffset: Duration = 0.milliseconds,
    public val totalDuration: Duration? = null,
    public val advertisements: List<Advertisement>? = null
) : TimeMarked