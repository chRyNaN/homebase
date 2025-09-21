package codes.chriskeenan.home.client.library.media.model

public enum class PlaybackErrorCode {

    /**
     * Caused by a command that cannot be completed because the current state is not valid.
     */
    InvalidState,

    /**
     * Caused by an argument that is illegal.
     */
    BadValue,

    /**
     * Caused by a command that is not allowed.
     */
    PermissionDenied,

    /**
     * Caused by a command that is not supported.
     */
    NotSupported,

    /**
     * Caused by a disconnected component.
     */
    Disconnected,

    /**
     * Caused by expired authentication.
     */
    AuthenticationExpired,

    /**
     * Caused by a premium account that is required but the user is not subscribed.
     */
    PremiumAccountRequired,

    /**
     * Caused by too many concurrent streams.
     */
    ConcurrentStreamLimit,

    /**
     * Caused by the content being blocked due to parental controls.
     */
    ParentalControlRestricted,

    /**
     * Caused by the content being blocked due to being regionally unavailable.
     */
    NotAvailableInRegion,

    /**
     * Caused by the skip limit that is exhausted.
     */
    SkipLimitReached,

    /**
     * Caused by playback that needs manual user intervention.
     */
    SetupRequired,

    /**
     * Caused by navigation that failed because the playlist was exhausted.
     */
    EndOfPlaylist,

    /**
     * Caused by a request for content that was already playing.
     */
    ContentAlreadyPlaying,

    /**
     * Caused by an error whose cause could not be identified.
     */
    Unspecified,

    /**
     * Caused by an unidentified error in a remote Player, which is a Player that runs on a
     * different host or process.
     */
    RemoteError,

    /**
     * Caused by the loading position falling behind the sliding window of available live content.
     */
    BehindLiveWindow,

    /**
     * Caused by a generic timeout.
     */
    Timeout,

    /**
     * Caused by a failed runtime check.
     *
     *
     * This can happen when the application fails to comply with the player's API requirements (for
     * example, by passing invalid arguments), or when the player reaches an invalid state.
     */
    FailedRuntimeCheck,

    /**
     * Caused by an Input/Output error which could not be identified.
     */
    IOUnspecified,

    /**
     * Caused by a network connection failure.
     *
     *
     * The following is a non-exhaustive list of possible reasons:
     *
     *
     *  * There is no network connectivity (you can check this by querying
     *  [][ConnectivityManager.getActiveNetwork]).
     *  * The URL's domain is misspelled or does not exist.
     *  * The target host is unreachable.
     *  * The server unexpectedly closes the connection.
     */
    IONetworkConnectionFailed,

    /**
     * Caused by a network timeout, meaning the server is taking too long to fulfill a request.
     */
    IONetworkConnectionTimeout,

    /**
     * Caused by a server returning a resource with an invalid "Content-Type" HTTP header value.
     *
     *
     * For example, this can happen when the player is expecting a piece of media, but the server
     * returns a paywall HTML page, with content type "text/html".
     */
    IOInvalidHTTPContentType,

    /**
     * Caused by an HTTP server returning an unexpected HTTP response status code.
     */
    IOBadHTTPStatus,

    /**
     * Caused by a non-existent file.
     */
    IOFileNotFound,

    /**
     * Caused by lack of permission to perform an IO operation. For example, lack of permission to
     * access internet or external storage.
     */
    IONoPermission,

    /**
     * Caused by the player trying to access cleartext HTTP traffic (meaning http:// rather than
     * https://) when the app's Network Security Configuration does not permit it.
     *
     *
     * See [this corresponding troubleshooting topic](https://developer.android.com/guide/topics/media/issues/cleartext-not-permitted).
     */
    IOClearTextNotPermitted,

    /**
     * Caused by reading data out of the data bound.
     */
    IOReadPositionOutOfRange,

    /**
     * Caused by a parsing error associated with a media container format bitstream.
     */
    ParsingContainerMalformed,

    /**
     * Caused by a parsing error associated with a media manifest. Examples of a media manifest are
     * a DASH or a SmoothStreaming manifest, or an HLS playlist.
     */
    ParsingManifestMalformed,

    /**
     * Caused by attempting to extract a file with an unsupported media container format, or an
     * unsupported media container feature.
     */
    ParsingContainerUnsupported,

    /**
     * Caused by an unsupported feature in a media manifest. Examples of a media manifest are a
     * DASH or a SmoothStreaming manifest, or an HLS playlist.
     */
    ParsingManifestUnsupported,

    /**
     * Caused by a decoder initialization failure.
     */
    DecoderInitFailed,

    /**
     * Caused by a decoder query failure.
     */
    DecoderQueryFailed,

    /**
     * Caused by a failure while trying to decode media samples.
     */
    DecodingFailed,

    /**
     * Caused by trying to decode content whose format exceeds the capabilities of the device.
     */
    DecodingFormatExceedsCapabilities,

    /**
     * Caused by trying to decode content whose format is not supported.
     */
    DecodingFormatUnsupported,

    /**
     * Caused by higher priority task reclaiming resources needed for decoding.
     */
    DecodingResourcesReclaimed,

    /**
     * Caused by an AudioTrack initialization failure.
     */
    AudioTrackInitFailed,

    /**
     * Caused by an AudioTrack write operation failure.
     */
    AudioTrackWriteFailed,

    /**
     * Caused by an AudioTrack write operation failure in offload mode.
     */
    AudioTrackOffloadWriteFailed,

    /**
     * Caused by an AudioTrack init operation failure in offload mode.
     */
    AudioTrackOffloadInitFailed,

    /**
     * Caused by an unspecified error related to DRM protection.
     */
    DRMUnspecified,

    /**
     * Caused by a chosen DRM protection scheme not being supported by the device. Examples of DRM
     * protection schemes are ClearKey and Widevine.
     */
    DRMSchemeUnsupported,

    /**
     * Caused by a failure while provisioning the device.
     */
    DRMProvisioningFailed,

    /**
     * Caused by attempting to play incompatible DRM-protected content.
     *
     *
     * For example, this can happen when attempting to play a DRM protected stream using a scheme
     * (like Widevine) for which there is no corresponding license acquisition data (like a pssh
     * box).
     */
    DRMContentError,

    /**
     * Caused by a failure while trying to obtain a license.
     */
    DRMLicenseAcquisitionFailed,

    /**
     * Caused by an operation being disallowed by a license policy.
     */
    DRMDisallowedOperation,

    /**
     * Caused by an error in the DRM system.
     */
    DRMSystemError,

    /**
     * Caused by the device having revoked DRM privileges.
     */
    DRMDeviceRevoked,

    /**
     * Caused by an expired DRM license being loaded into an open DRM session.
     */
    DRMLicenseExpired,

    /**
     * Caused by a failure when initializing a [VideoFrameProcessor].
     */
    VideoFrameProcessorInitFailed,

    /**
     * Caused by a failure when processing a video frame.
     */
    VideoFrameProcessingFailed;

    public companion object
}