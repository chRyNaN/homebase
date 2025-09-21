package codes.chriskeenan.home.client.library.media.model

import codes.chriskeenan.home.client.library.media.controller.FullscreenController
import codes.chriskeenan.home.client.library.media.player.LocalMediaPlayer

/**
 * Information about fullscreen for a [FullscreenController].
 *
 * @property [isSupported] Whether the current platform and [LocalMediaPlayer] supports fullscreen
 * mode.
 *
 * @property [isActive] Whether the [FullscreenController] is currently in fullscreen mode.
 */
public data class FullscreenMode public constructor(
    public val isSupported: Boolean = false,
    public val isActive: Boolean = false,
)