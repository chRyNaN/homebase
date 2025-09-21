package codes.chriskeenan.home.client.library.media.controller

import codes.chriskeenan.home.client.library.media.model.Playback
import kotlinx.coroutines.flow.StateFlow

/**
 * Represents a component that can control playback of media content.
 */
public interface PlaybackController : Controller {

    /**
     * The current [Playback] [State].
     */
    public val playback: StateFlow<Playback>

    /**
     * Resumes playback of the current content at the last position before the content was at
     * before it was paused, or the default position if this is the first playback.
     */
    public suspend fun play()

    /**
     * Pauses playback of the current content.
     */
    public suspend fun pause()

    /**
     * Stops playback of the current content. This will cause the state, including position,
     * related to the current content to be reset.
     */
    public suspend fun stop()

    public companion object
}