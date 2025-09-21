package codes.chriskeenan.home.client.library.media.model

/**
 * Represents the volume state and its properties.
 *
 * @property min The minimum volume level that can be set. Represented as a floating point value.
 * @property max The maximum volume level that can be set. Represented as a floating point value.
 * @property value The current volume level. This value must be within the range defined by [min]
 * and [max].
 * @property isMuted Indicates whether the volume is currently muted. If `true`, the audio is
 * muted, otherwise it is unmuted.
 */
public data class Volume public constructor(
    public val min: Float,
    public val max: Float,
    public val value: Float,
    public val isMuted: Boolean,
)