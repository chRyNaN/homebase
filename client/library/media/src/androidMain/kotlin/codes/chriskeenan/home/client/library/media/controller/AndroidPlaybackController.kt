package codes.chriskeenan.home.client.library.media.controller

import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import codes.chriskeenan.home.client.library.media.model.Playback
import codes.chriskeenan.home.client.library.media.model.PlaybackError
import codes.chriskeenan.home.client.library.media.model.PlaybackErrorCode
import codes.chriskeenan.home.client.library.media.model.PlaybackSource
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import kotlin.time.Duration.Companion.milliseconds

internal class AndroidPlaybackController internal constructor(
    private val player: Player,
    private val mutex: Mutex = Mutex(locked = false),
    private val dispatcher: CoroutineDispatcher = Dispatchers.Main,
) : PlaybackController,
    Player.Listener {

    init {
        player.addListener(this)
    }

    override val playback: StateFlow<Playback>
        get() = mutablePlayback

    private val mutablePlayback = MutableStateFlow(player.toPlayback())

    override suspend fun play() {
        runThenUpdate {
            player.play()
        }
    }

    override suspend fun pause() {
        runThenUpdate {
            player.pause()
        }
    }

    override suspend fun stop() {
        runThenUpdate {
            player.stop()
        }
    }

    override fun onPlaybackStateChanged(playbackState: Int) {
        val updated = player.toPlayback()

        if (updated != this.playback.value) {
            mutablePlayback.value = updated
        }
    }

    override fun onPlayWhenReadyChanged(playWhenReady: Boolean, reason: Int) {
        // TODO:
    }

    override fun close() {
        player.removeListener(this)
    }

    private fun Player.toPlayback(): Playback =
        Playback(
            source = PlaybackSource.Local,
            status = null, // TODO
            isPlaying = this.isPlaying,
            isLoading = this.isLoading,
            isBuffering = false, // TODO
            error = this.playerError?.toPlaybackError()
        )

    private suspend fun <R> runThenUpdate(block: suspend () -> R): R =
        mutex.withLock {
            val current = this.playback.value

            withContext(dispatcher) {
                val result = block.invoke()

                val updated = player.toPlayback()

                if (current != updated) {
                    mutablePlayback.value = updated
                }

                return@withContext result
            }
        }

    private fun PlaybackException.toPlaybackError(): PlaybackError =
        PlaybackError(
            message = this.message,
            cause = this.cause,
            timestamp = this.timestampMs.milliseconds,
            code = PlaybackErrorCode.fromAndroidValue(value = this.errorCode)
        )

    private fun PlaybackErrorCode.Companion.fromAndroidValue(value: Int): PlaybackErrorCode? =
        when (value) {
            PlaybackException.ERROR_CODE_INVALID_STATE -> PlaybackErrorCode.InvalidState
            PlaybackException.ERROR_CODE_BAD_VALUE -> PlaybackErrorCode.BadValue
            PlaybackException.ERROR_CODE_PERMISSION_DENIED -> PlaybackErrorCode.PermissionDenied
            PlaybackException.ERROR_CODE_NOT_SUPPORTED -> PlaybackErrorCode.NotSupported
            PlaybackException.ERROR_CODE_DISCONNECTED -> PlaybackErrorCode.Disconnected
            PlaybackException.ERROR_CODE_AUTHENTICATION_EXPIRED -> PlaybackErrorCode.AuthenticationExpired
            PlaybackException.ERROR_CODE_PREMIUM_ACCOUNT_REQUIRED -> PlaybackErrorCode.PremiumAccountRequired
            PlaybackException.ERROR_CODE_CONCURRENT_STREAM_LIMIT -> PlaybackErrorCode.ConcurrentStreamLimit
            PlaybackException.ERROR_CODE_PARENTAL_CONTROL_RESTRICTED -> PlaybackErrorCode.ParentalControlRestricted
            PlaybackException.ERROR_CODE_NOT_AVAILABLE_IN_REGION -> PlaybackErrorCode.NotAvailableInRegion
            PlaybackException.ERROR_CODE_SKIP_LIMIT_REACHED -> PlaybackErrorCode.SkipLimitReached
            PlaybackException.ERROR_CODE_SETUP_REQUIRED -> PlaybackErrorCode.SetupRequired
            PlaybackException.ERROR_CODE_END_OF_PLAYLIST -> PlaybackErrorCode.EndOfPlaylist
            PlaybackException.ERROR_CODE_CONTENT_ALREADY_PLAYING -> PlaybackErrorCode.ContentAlreadyPlaying
            PlaybackException.ERROR_CODE_UNSPECIFIED -> PlaybackErrorCode.Unspecified
            PlaybackException.ERROR_CODE_REMOTE_ERROR -> PlaybackErrorCode.RemoteError
            PlaybackException.ERROR_CODE_BEHIND_LIVE_WINDOW -> PlaybackErrorCode.BehindLiveWindow
            PlaybackException.ERROR_CODE_TIMEOUT -> PlaybackErrorCode.Timeout
            PlaybackException.ERROR_CODE_FAILED_RUNTIME_CHECK -> PlaybackErrorCode.FailedRuntimeCheck
            PlaybackException.ERROR_CODE_IO_UNSPECIFIED -> PlaybackErrorCode.IOUnspecified
            PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED -> PlaybackErrorCode.IONetworkConnectionFailed
            PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT -> PlaybackErrorCode.IONetworkConnectionTimeout
            PlaybackException.ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE -> PlaybackErrorCode.IOInvalidHTTPContentType
            PlaybackException.ERROR_CODE_IO_BAD_HTTP_STATUS -> PlaybackErrorCode.IOBadHTTPStatus
            PlaybackException.ERROR_CODE_IO_FILE_NOT_FOUND -> PlaybackErrorCode.IOFileNotFound
            PlaybackException.ERROR_CODE_IO_NO_PERMISSION -> PlaybackErrorCode.IONoPermission
            PlaybackException.ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED -> PlaybackErrorCode.IOClearTextNotPermitted
            PlaybackException.ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE -> PlaybackErrorCode.IOReadPositionOutOfRange
            PlaybackException.ERROR_CODE_PARSING_CONTAINER_MALFORMED -> PlaybackErrorCode.ParsingContainerMalformed
            PlaybackException.ERROR_CODE_PARSING_MANIFEST_MALFORMED -> PlaybackErrorCode.ParsingManifestMalformed
            PlaybackException.ERROR_CODE_PARSING_CONTAINER_UNSUPPORTED -> PlaybackErrorCode.ParsingContainerUnsupported
            PlaybackException.ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED -> PlaybackErrorCode.ParsingManifestUnsupported
            PlaybackException.ERROR_CODE_DECODER_INIT_FAILED -> PlaybackErrorCode.DecoderInitFailed
            PlaybackException.ERROR_CODE_DECODER_QUERY_FAILED -> PlaybackErrorCode.DecoderQueryFailed
            PlaybackException.ERROR_CODE_DECODING_FAILED -> PlaybackErrorCode.DecodingFailed
            PlaybackException.ERROR_CODE_DECODING_FORMAT_EXCEEDS_CAPABILITIES -> PlaybackErrorCode.DecodingFormatExceedsCapabilities
            PlaybackException.ERROR_CODE_DECODING_FORMAT_UNSUPPORTED -> PlaybackErrorCode.DecodingFormatUnsupported
            PlaybackException.ERROR_CODE_AUDIO_TRACK_INIT_FAILED -> PlaybackErrorCode.AudioTrackInitFailed
            PlaybackException.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED -> PlaybackErrorCode.AudioTrackInitFailed
            PlaybackException.ERROR_CODE_AUDIO_TRACK_OFFLOAD_INIT_FAILED -> PlaybackErrorCode.AudioTrackOffloadInitFailed
            PlaybackException.ERROR_CODE_AUDIO_TRACK_OFFLOAD_WRITE_FAILED -> PlaybackErrorCode.AudioTrackOffloadWriteFailed
            PlaybackException.ERROR_CODE_DRM_UNSPECIFIED -> PlaybackErrorCode.DRMUnspecified
            PlaybackException.ERROR_CODE_DRM_SCHEME_UNSUPPORTED -> PlaybackErrorCode.DRMSchemeUnsupported
            PlaybackException.ERROR_CODE_DRM_PROVISIONING_FAILED -> PlaybackErrorCode.DRMProvisioningFailed
            PlaybackException.ERROR_CODE_DRM_CONTENT_ERROR -> PlaybackErrorCode.DRMContentError
            PlaybackException.ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED -> PlaybackErrorCode.DRMLicenseAcquisitionFailed
            PlaybackException.ERROR_CODE_DRM_DISALLOWED_OPERATION -> PlaybackErrorCode.DRMDisallowedOperation
            PlaybackException.ERROR_CODE_DRM_SYSTEM_ERROR -> PlaybackErrorCode.DRMSystemError
            PlaybackException.ERROR_CODE_DRM_DEVICE_REVOKED -> PlaybackErrorCode.DRMDeviceRevoked
            PlaybackException.ERROR_CODE_DRM_LICENSE_EXPIRED -> PlaybackErrorCode.DRMLicenseExpired
            else -> null
        }
}