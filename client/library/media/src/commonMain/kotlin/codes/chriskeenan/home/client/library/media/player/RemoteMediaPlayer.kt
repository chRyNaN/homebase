package codes.chriskeenan.home.client.library.media.player

import codes.chriskeenan.home.client.library.media.controller.ContentPositionController
import codes.chriskeenan.home.client.library.media.controller.PlaybackController
import codes.chriskeenan.home.client.library.media.controller.PlaylistQueueController
import codes.chriskeenan.home.client.library.media.model.SessionStatus
import kotlinx.coroutines.flow.StateFlow

/**
 * This represents a remote [MediaPlayer] that plays the media content on a remote device. This is
 * similar to a [LocalMediaPlayer] but has limited functionality and coordinates the playback of
 * media on a remote device (ex: Chromecast). Each platform actual implementation of this class may
 * provide extra functionality specific to that platform. Also, each platform provides their own
 * way of constructing an instance of this class.
 **/
public interface RemoteMediaPlayer : MediaPlayer,
    PlaybackController,
    PlaylistQueueController,
    ContentPositionController {

    public val sessionId: StateFlow<String?>

    public val sessionStatus: StateFlow<SessionStatus?>

    public val mediaItemId: StateFlow<String?>

    public val isRemotePlaybackSupported: StateFlow<Boolean>

    public val isMessagingSupported: StateFlow<Boolean>

    public val isQueuingSupported: StateFlow<Boolean>

    public val isSessionManagementSupported: StateFlow<Boolean>

    public companion object
}