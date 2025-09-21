package codes.chriskeenan.home.client.library.media.controller

import codes.chriskeenan.home.client.library.media.model.ContentPosition
import kotlinx.coroutines.flow.StateFlow
import kotlin.time.Duration

/**
 * Represents a component that can control the timeline position of media content being played.
 */
public interface ContentPositionController : Controller {

    /**
     * The position of the current content being played.
     */
    public val position: StateFlow<ContentPosition?>

    /**
     * Moves to the provided [position] within the current content for playback.
     */
    public suspend fun seekTo(position: Duration)

    /**
     * Moves to the default position within the current content for playback. The default position
     * is dependent on the type of content being played. For example, for live streams, the default
     * position will be the live edge, whereas, for video files, the default position will be the
     * start of the content.
     */
    public suspend fun seekToDefaultPosition()

    /**
     * Rewinds the currently playing content by the provided [duration]. This function calls the
     * [ContentPositionController.seekTo] function with the current content's position subtracted
     * by the provided [duration].
     *
     * **Note:** Consider the following scenarios:
     * - If the current content is `null`, then this function will do nothing.
     * - If the current content [ContentPositionController.isSeekable] property returns `false`,
     *   then this function will do nothing.
     * - If the current content [ContentPosition.current] value minus the provided [duration] is
     *   less than zero, then the [ContentPositionController.seekTo] function will be called with
     *   the value of [Duration.ZERO].
     *
     * @see [ContentPositionController.seekTo]
     */
    public suspend fun rewindBy(duration: Duration)

    /**
     * Fast forwards the currently playing content by the provided [duration]. This function calls
     * the [ContentPositionController.seekTo] function with the current content's position plus the
     * provided [duration].
     *
     * **Note:** Consider the following scenarios:
     * - If the current content is `null`, then this function will do nothing.
     * - If the current content [Content.isSeekable] property returns `false`, then this function
     *   will do nothing.
     * - If the current content's [Content.duration] is `null`, then this function will do nothing.
     * - If the current content [ContentPosition.current] value plus the provided [duration] is
     *   less than zero, then the [ContentPositionController.seekTo] function will be called with a
     *   value of [Duration.ZERO].
     * - If the current content [ContentPosition.current] value plus the provided [duration] is
     *   greater than or equal to the current content's [Content.duration], the
     *   [ContentPositionController.seekTo] function will be called with a value of the current
     *   content's [Content.duration].
     *
     * @see [ContentPositionController.seekTo]
     */
    public suspend fun forwardBy(duration: Duration)

    public companion object
}