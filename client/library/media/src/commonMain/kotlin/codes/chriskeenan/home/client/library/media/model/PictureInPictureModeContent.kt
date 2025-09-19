package codes.chriskeenan.home.client.library.media.model

import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntSize

/**
 * Represents information about content that is to be shown in a PIP Mode window.
 *
 * > [!Note]
 * > Not all platforms support all properties; In the case a platform does not support a property,
 * > that value will be ignored.
 *
 * @property [isInPlayState] Whether this content is in a play state. This includes whether the
 * content is currently playing or is temporarily paused as buffering is being performed and will
 * continue playing when more of the content has loaded. This is used in the determination of
 * whether to enabled PIP Mode.
 *
 * @property [isSeamlessResizeEnabled] Whether the platform can seamlessly resize the window while
 * in PIP Mode. Typically, this is to `true` for video content.
 *
 * @property [size] The [IntSize] of the content in PIP Mode. This may be used to determine the
 * aspect ratio.
 *
 * @property [expandedSize] The [IntSize] of the content in an expanded PIP Mode. This may be used
 * to determine the aspect ratio of the expanded state.
 *
 * @property [title] An optional title [String] for the content.
 *
 * @property [subtitle] An optional subtitle [String] for the content.
 *
 * @property [sourceRectHint] Optional [IntRect] bounds of the fullscreen window that will still be
 * visible in PIP Mode. This helps the system perform appropriate transitions between PIP Mode. For
 * the best effect, these bounds should also match the [size] in the arguments.
 */
public data class PictureInPictureModeContent public constructor(
    public val isInPlayState: Boolean = false,
    public val isSeamlessResizeEnabled: Boolean = true,
    public val size: IntSize? = null,
    public val expandedSize: IntSize? = null,
    public val title: String? = null,
    public val subtitle: String? = null,
    public val sourceRectHint: IntRect? = null
)