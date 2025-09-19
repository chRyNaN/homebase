package codes.chriskeenan.home.client.library.media.model

import androidx.compose.ui.unit.IntSize
import kotlin.time.Duration

/**
 * Represents media content that can be played by a [MediaPlayer] component.
 *
 * @property [isPartial] Whether this model is only partially populated with data. It sometimes is
 * useful to not retrieve all the data for a particular media item, as that would require loading
 * information from the source and would take time. In those cases, only the bare minimum amount of
 * information could be retrieved and used to create a [Content] item. Returns `true` if this
 * [Content] item is only partially populated with data, `false` if this [Content] item is fully
 * populated with data, or `null` if it is unknown.
 *
 * @property [duration] The duration of this [Content], or `null` if the duration of the [Content]
 * is unknown. Note that this represents the duration of the [Content] and NOT the window duration,
 * or duration of how much of the [Content] can be viewed (ex: Consider a live stream of content 30
 * minutes long, but we only started viewing at the 20 minute mark. In that scenario, the viewable
 * content duration will only be 10 minutes, but the content duration will be 30 minutes).
 *
 * @property [isSeekable] Whether the current content is capable of performing
 * [ContentPositionController.seekTo] function calls.
 */
public data class Content public constructor(
    public val id: Any? = null,
    public val tag: Any? = null,
    public val uri: String? = null,
    public val mimeType: String? = null,
    public val metadata: Metadata? = null,
    public val duration: Duration? = null,
    public val isLive: Boolean? = null,
    public val isDynamic: Boolean? = null,
    public val isSeekable: Boolean? = null,
    public val isPartial: Boolean? = null,
    public val size: IntSize? = null
)

/**
 * Determines whether the content can be played, meaning that the [Content.uri] value is not null.
 * This does not determine the validity of the [Content.uri] value or whether the content can be
 * loaded without error.
 */
public val Content.isPlayable: Boolean
    get() = uri != null