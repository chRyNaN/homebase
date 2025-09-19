package codes.chriskeenan.home.client.library.media.model

/**
 * Represents a [Content] playback timeline.
 *
 * @property [currentPeriod] The current [TimelinePeriod] that is being played, or `null` if there
 * is none.
 */
public data class Timeline public constructor(
    public val currentPeriod: TimelinePeriod? = null
)