package codes.chriskeenan.home.client.library.media.model

/**
 * Represents the current playback speed values.
 *
 * @property [speed] The current speed of content playback.
 *
 * @property [pitch] The current pitch of content playback.
 */
public data class PlaybackParameters public constructor(
    public val speed: Float,
    public val pitch: Float
)