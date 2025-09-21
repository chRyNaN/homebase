package codes.chriskeenan.home.client.library.media.controller

import codes.chriskeenan.home.client.library.media.model.FullscreenMode
import kotlinx.coroutines.flow.StateFlow

/**
 * A component that can toggle between fullscreen mode for a platform.
 *
 * > [!Note]
 * > Some platforms may not fully support all of the fullscreen functionality, and in that case,
 * > the operations are effectively a no-op.
 *
 * > [!Note]
 * > This does not directly change the UI for any media player component.
 */
public interface FullscreenController : Controller {

    /**
     * The current [FullscreenMode] [State].
     */
    public val fullscreenMode: StateFlow<FullscreenMode>

    /**
     * Attempts to enter fullscreen mode for the platform.
     */
    public suspend fun enterFullscreen()

    /**
     * Attempts to exit fullscreen mode for the platform.
     */
    public suspend fun exitFullscreen()

    /**
     * Attempts to toggle between fullscreen mode for the platform.
     *
     * This function is provided because some platforms may not support explicitly entering or
     * exiting fullscreen and may only support toggling between the fullscreen mode.
     */
    public suspend fun toggleFullscreen() {
        if (fullscreenMode.value.isActive) {
            exitFullscreen()
        } else {
            enterFullscreen()
        }
    }

    public companion object
}