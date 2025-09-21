package codes.chriskeenan.home.client.library.media.controller

import codes.chriskeenan.home.client.library.media.model.Captions
import kotlinx.coroutines.flow.StateFlow

/**
 * Represents a component that can control captions for a media content.
 */
public interface CaptionsController : Controller {

    /**
     * The current [Captions] [State].
     */
    public val captions: StateFlow<Captions>

    /**
     * Enables or disables captions for this [CaptionsController] depending on the provided
     * [enabled] value.
     *
     * **Note:** That this doesn't explicitly state which captions should be displayed or not.
     * Rather it maintains a [Boolean] state, via the [Captions.enabled] property, which the
     * VideoContainer [Composable] functions use to determine if any available captions should be
     * displayed. Currently, choosing which captions should be displayed, or if there are captions
     * available, is not supported from the common source set. For that more advanced usage, see
     * the libraries used by the different platforms.
     *
     * @see [Captions.enabled]
     * @see [Captions.cues]
     */
    public suspend fun captions(enabled: Boolean)

    public companion object
}

/**
 * Toggles the captions to be the opposite of the current [Captions.enabled] value. If captions are
 * currently enabled, then this will disable them, otherwise, this will enable captions.
 *
 * @see [CaptionsController.captions]
 * @see [Captions]
 */
public suspend fun CaptionsController.toggleCaptions(): Unit =
    captions(enabled = !captions.value.enabled)