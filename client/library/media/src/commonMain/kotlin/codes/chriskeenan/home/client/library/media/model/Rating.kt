package codes.chriskeenan.home.client.library.media.model

import kotlin.jvm.JvmInline

/**
 * Represents a rating of media content.
 */
public sealed interface Rating {

    /**
     * The actual rating value. This value can have different meanings depending on the [Rating]
     * type.
     */
    public val value: Any

    /**
     * A [Rating] that can be expressed as a binary value, such as, a "thumbs up" or "heart" for a
     * value of `true`, and a "thumbs down" or "no heart" for a value of `false`.
     *
     * @property [value] If `true`, the content is considered "liked", or positively rated, if
     * `false`, the content is considered "disliked", or negatively rated.
     */
    @JvmInline
    public value class BinaryRating public constructor(
        public override val value: Boolean = false
    ) : Rating

    /**
     * A [Rating] that can be expressed as a floating point percentage value.
     *
     * @property [value] The floating point percentage value representing the rating. This value
     * must be within the range of `0f` to `1f`, inclusive. A value of `0f` indicates a dislike,
     * while a value of `1f` indicates a strong like.
     */
    @JvmInline
    public value class PercentRating public constructor(
        public override val value: Float
    ) : Rating {

        init {
            require(value in (0f..1f)) { "Percentage rating must be within '0f' and '1f', inclusive. Rating was '$value'." }
        }
    }

    /**
     * A [Rating] that can be expressed as a amount of stars. The content is considered more liked
     * for a higher amount of stars.
     *
     * @property [minStars] The minimum amount of stars the content can be rated, inclusive.
     *
     * @property [maxStars] The maximum amount of stars the content can be rated, inclusive.
     *
     * @property [value] The star rating given to the content. This value must be within the range
     * defined by the [minStars] and [maxStars] values.
     */
    public data class StarRating public constructor(
        public val minStars: Int,
        public val maxStars: Int,
        public override val value: Float
    ) : Rating {

        init {
            require(value in (minStars.toFloat()..maxStars.toFloat())) {
                "Star rating must be within '$minStars' and '$maxStars', inclusive. Rating was '$value'."
            }
        }
    }
}