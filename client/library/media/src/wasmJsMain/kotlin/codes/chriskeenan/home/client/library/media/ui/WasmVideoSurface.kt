package codes.chriskeenan.home.client.library.media.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.client.library.media.player.LocalMediaPlayer

@Composable
internal actual fun InternalVideoSurface(
    player: LocalMediaPlayer,
    modifier: Modifier
) {
    TODO()
}

public actual fun isVideoSurfaceOverlaySupported(): Boolean = false