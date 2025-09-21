package codes.chriskeenan.home.client.library.media.controller

import codes.chriskeenan.home.client.library.media.model.PlaybackParameters
import kotlinx.coroutines.flow.StateFlow

/**
 * Represents a component that can control the [PlaybackParameters], such as the speed and pitch,
 * of media playback.
 */
public interface PlaybackParameterController : Controller {

    /**
     * The current [PlaybackParameters] [State].
     */
    public val playbackParameters: StateFlow<PlaybackParameters>

    /**
     * Changes the playback speed and pitch to the provided values.
     */
    public suspend fun playback(
        speed: Float = this.playbackParameters.value.speed,
        pitch: Float = this.playbackParameters.value.pitch
    )

    public companion object
}