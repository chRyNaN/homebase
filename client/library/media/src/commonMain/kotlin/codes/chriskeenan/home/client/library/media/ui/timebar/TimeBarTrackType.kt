package codes.chriskeenan.home.client.library.media.ui.timebar

/**
 * Represents the type of track portion. Typically, the [Active], [Buffered], and [Default]
 * portion of the track will be colored differently to easily be able to visually differentiate
 * them.
 */
public enum class TimeBarTrackType {

    Active,
    Buffered,
    Default
}