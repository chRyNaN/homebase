package codes.chriskeenan.home.client.library.media.player

import android.view.SurfaceView
import android.view.TextureView
import android.view.View
import androidx.media3.common.Player
import codes.chriskeenan.home.client.library.media.controller.AndroidCaptionsController
import codes.chriskeenan.home.client.library.media.controller.AndroidContentPositionController
import codes.chriskeenan.home.client.library.media.controller.AndroidFullscreenController
import codes.chriskeenan.home.client.library.media.controller.AndroidPictureInPictureModeController
import codes.chriskeenan.home.client.library.media.controller.AndroidPlaybackController
import codes.chriskeenan.home.client.library.media.controller.AndroidPlaybackParameterController
import codes.chriskeenan.home.client.library.media.controller.AndroidPlaylistController
import codes.chriskeenan.home.client.library.media.controller.AndroidTimelineController
import codes.chriskeenan.home.client.library.media.controller.AndroidVolumeController
import codes.chriskeenan.home.client.library.media.controller.CaptionsController
import codes.chriskeenan.home.client.library.media.controller.ContentPositionController
import codes.chriskeenan.home.client.library.media.controller.FullscreenController
import codes.chriskeenan.home.client.library.media.controller.PictureInPictureModeController
import codes.chriskeenan.home.client.library.media.controller.PlaybackController
import codes.chriskeenan.home.client.library.media.controller.PlaybackParameterController
import codes.chriskeenan.home.client.library.media.controller.PlaylistController
import codes.chriskeenan.home.client.library.media.controller.TimelineController
import codes.chriskeenan.home.client.library.media.controller.VolumeController
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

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

    public suspend fun attach(view: SurfaceView)

    public suspend fun attach(view: TextureView)

    public suspend fun detach(view: View?)

    public suspend fun detach()

    public actual companion object
}

internal class AndroidLocalMediaPlayer internal constructor(
    private val captionsController: AndroidCaptionsController,
    private val contentPositionController: AndroidContentPositionController,
    private val playbackController: AndroidPlaybackController,
    private val playbackParameterController: AndroidPlaybackParameterController,
    private val playlistController: AndroidPlaylistController,
    private val timelineController: AndroidTimelineController,
    private val volumeController: AndroidVolumeController,
    private val pictureInPictureModeController: AndroidPictureInPictureModeController,
    private val fullscreenController: AndroidFullscreenController,
    private val player: Player,
    private val mutex: Mutex,
) : LocalMediaPlayer,
    CaptionsController by captionsController,
    ContentPositionController by contentPositionController,
    PlaybackController by playbackController,
    PlaybackParameterController by playbackParameterController,
    PlaylistController by playlistController,
    TimelineController by timelineController,
    VolumeController by volumeController,
    PictureInPictureModeController by pictureInPictureModeController,
    FullscreenController by fullscreenController {

    override val isBound: StateFlow<Boolean>
        get() = mutableIsBound

    private val mutableIsBound = MutableStateFlow(false)

    private var attachedView: View? = null

    override suspend fun prepare() {
        mutex.withLock {
            player.prepare()
        }
    }

    override fun close() {
        captionsController.close()
        contentPositionController.close()
        playbackController.close()
        playbackParameterController.close()
        playlistController.close()
        timelineController.close()
        volumeController.close()
        pictureInPictureModeController.close()
        fullscreenController.close()

        player.stop()

        player.setVideoSurfaceView(null)
        player.setVideoTextureView(null)
        mutableIsBound.value = false

        player.release()
    }

    override suspend fun attach(view: SurfaceView) {
        mutex.withLock {
            detach(attachedView)

            player.setVideoSurfaceView(view)
            attachedView = view
            mutableIsBound.value = true
        }
    }

    override suspend fun attach(view: TextureView) {
        mutex.withLock {
            // First, clear out the previous surfaces if there was one
            player.setVideoSurfaceView(null)
            player.setVideoTextureView(null)

            player.setVideoTextureView(view)
            attachedView = view
            mutableIsBound.value = true
        }
    }

    override suspend fun detach(view: View?) {
        mutex.withLock {
            if (view == attachedView) {
                player.setVideoSurfaceView(null)
                player.setVideoTextureView(null)

                mutableIsBound.value = false
            }
        }
    }

    override suspend fun detach() {
        mutex.withLock {
            player.setVideoSurfaceView(null)
            player.setVideoTextureView(null)

            mutableIsBound.value = false
        }
    }
}