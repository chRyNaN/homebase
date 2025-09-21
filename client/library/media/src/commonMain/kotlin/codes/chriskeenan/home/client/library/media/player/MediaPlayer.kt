package codes.chriskeenan.home.client.library.media.player

import codes.chriskeenan.home.client.library.media.controller.ContentPositionController
import codes.chriskeenan.home.client.library.media.controller.Controller
import codes.chriskeenan.home.client.library.media.controller.PlaybackController
import codes.chriskeenan.home.client.library.media.controller.PlaylistQueueController
import kotlinx.coroutines.flow.StateFlow

/**
 * Represents a component that can play media, such as audio and video. This interface is a base
 * interface for all media players. For more specific [MediaPlayer] instances with extra
 * functionality, use the [LocalMediaPlayer] or [RemoteMediaPlayer] classes.
 */
public interface MediaPlayer : Controller,
    PlaybackController,
    PlaylistQueueController,
    ContentPositionController {

    /**
     * Whether this [MediaPlayer] instance is currently bound to the underlying source that will
     * play the media content. For instance, this indicates that this [MediaPlayer] is bound to a
     * platform-specific composable that will display the video content, bound to the media service
     * that will handle the media playback, or bound to the remote playback session that
     * coordinates the playback on a remote device. When this value is `true`, then it is safe to
     * perform playback controls on this [MediaPlayer].
     */
    public val isBound: StateFlow<Boolean>

    /**
     * Prepares this [MediaPlayer] for playback. This will set up the [MediaPlayer], start loading
     * media, and acquire resources needed for playback.
     *
     * > [!Warning]
     * > This function must be called before interacting with this [MediaPlayer] via other
     * > functions. Failure to [prepare] a [MediaPlayer] before use will cause errors and/or
     * > undefined behavior.
     *
     * > [!Warning]
     * > Invoking the [prepare] function after invoking the [release] function will result in
     * > undefined behavior. Prefer creating a new [LocalMediaPlayer] instance.
     *
     * > [!Note]
     * > It is safe to invoke the [prepare] function numerous times.
     */
    public suspend fun prepare()

    /**
     * Releases this [MediaPlayer] and cleans up any required resources.
     *
     * > [!Warning]
     * > This must be called when the [MediaPlayer] is no longer used. Once this function is called
     * > on a [MediaPlayer], that [MediaPlayer] can no longer be used. Attempting to use a
     * > [MediaPlayer] that was released will cause errors and/or undefined behavior.
     *
     * > [!Note]
     * > It is safe to invoke the [release] function numerous times.
     */
    public fun release() {
        close()
    }

    public companion object
}