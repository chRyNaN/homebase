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
import codes.chriskeenan.home.client.library.media.model.Content
import codes.chriskeenan.home.client.library.media.model.currentContent
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map

/**
 * Represents a local [MediaPlayer] that plays the media content on this device. The underlying
 * media player component is platform specific and this is designed as a wrapper component to be
 * used from a common source set.
 */
@Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")
public expect interface LocalMediaPlayer : MediaPlayer,
    PlaybackController,
    VolumeController,
    ContentPositionController,
    PlaybackParameterController,
    CaptionsController,
    TimelineController,
    PlaylistController,
    PictureInPictureModeController,
    FullscreenController {

    /**
     * Whether this [LocalMediaPlayer] instance is currently bound to a platform-specific view
     * composable that will display the video content. Returns `true` if this [LocalMediaPlayer] is
     * currently bound to a view, otherwise `false`.
     *
     * The actual binding and unbinding to a view is platform-specific and is not exposed via the
     * common source set.
     *
     * Note that a single [LocalMediaPlayer] may be used with multiple views, but only bound to one
     * at a time. For instance, consider a list of video items where the preview of a video will
     * play for a single item while the others display their poster image. Scrolling through such a
     * list will cause the media player to unbind from one view and bind to another. So there are
     * two different, yet related, concepts of "binding" that differ based on perspective: whether
     * the [LocalMediaPlayer] is bound to any view and whether a particular view is bound to a
     * [LocalMediaPlayer].
     *
     * @see [MediaPlayer.isBound]
     */
    public override val isBound: StateFlow<Boolean>

    public companion object
}

/**
 * Retrieves the [Content] for the current item in the playlist or `null` if there is no current
 * item. This is a convenience property for accessing the [Playlist.currentContent] value
 * for the [LocalMediaPlayer.playlist] value.
 */
public val LocalMediaPlayer.currentContent: Flow<Content?>
    inline get() = playlist.map { it.currentContent }

@Composable
public expect fun rememberDefaultLocalMediaPlayer(): LocalMediaPlayer