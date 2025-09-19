package codes.chriskeenan.home.client.library.media.model

import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds

/**
 * Represents an [Advertisement], within an [AdvertisementGroup], that can be played for a
 * [Content] item.
 *
 * @property [id] The unique identifier for this advertisement.
 *
 * @property [content] The [Content] item for this advertisement, or `null` if not yet known.
 *
 * @property [status] The [AdvertisementStatus] for this content within its [AdvertisementGroup].
 *
 * @property [canBeSkipped] Whether this advertisement can be skipped. If this returns `true`, then
 * the advertisement can be skipped after the [minimumPlayDuration] of playback has passed. Note
 * that this information may not be available and may require custom implementations of ad-loading
 * components to provide this information. How to perform this logic is out of scope of this
 * library.
 *
 * @property [minimumPlayDuration] The minimum [Duration] that the advertisement must play before
 * it can be skipped if it [canBeSkipped]. Note that this information may not be available and may
 * require custom implementations of ad-loading components to provide this information. How to
 * perform this logic is out of scope of this library.
 *
 * @property [uri] The URI [String] pointing to additional information about the advertisement, or
 * `null` if it is not available or known. Note that this information may not be available and may
 * require custom implementations of ad-loading components to provide this information. How to
 * perform this logic is out of scope of this library.
 *
 * @property [position] The current [ContentPosition] of this [Advertisement] item, or `null` if it
 * is unknown.
 *
 * @property [duration] The [Duration] of this [Advertisement] item, or `null` if it is unknown.
 */
public data class Advertisement public constructor(
    public val id: Any,
    public val content: Content? = null,
    public val status: AdvertisementStatus = AdvertisementStatus.Unavailable,
    public val canBeSkipped: Boolean = true,
    public val minimumPlayDuration: Duration = 0.milliseconds,
    public val uri: String? = null,
    public val position: ContentPosition? = null,
    public val duration: Duration? = null
)