package codes.chriskeenan.home.client.library.media.player

import androidx.compose.runtime.Composable
import codes.chriskeenan.home.client.library.media.controller.CaptionsController
import codes.chriskeenan.home.client.library.media.controller.ContentPositionController
import codes.chriskeenan.home.client.library.media.controller.FullscreenController
import codes.chriskeenan.home.client.library.media.controller.PictureInPictureModeController
import codes.chriskeenan.home.client.library.media.controller.PlaybackController
import codes.chriskeenan.home.client.library.media.controller.PlaybackParameterController
import codes.chriskeenan.home.client.library.media.controller.PlaylistController
import codes.chriskeenan.home.client.library.media.controller.TimelineController
import codes.chriskeenan.home.client.library.media.controller.VolumeController

public actual interface LocalMediaPlayer : MediaPlayer,
    PlaybackController,
    VolumeController,
    ContentPositionController,
    PlaybackParameterController,
    CaptionsController,
    TimelineController,
    PlaylistController,
    PictureInPictureModeController,
    FullscreenController {

    public actual companion object
}

@Composable
public actual fun rememberDefaultLocalMediaPlayer(): LocalMediaPlayer = TODO()