package codes.chriskeenan.home.client.library.media.model

/**
 * Represents the state of an advertisement within an [AdvertisementGroup].
 */
public enum class AdvertisementStatus {

    /**
     * State for an ad that does not yet have a URL.
     */
    Unavailable,

    /**
     * State for an ad that has a URL but has not yet been played.
     */
    Available,

    /**
     * State for an ad that was skipped.
     */
    Skipped,

    /**
     * State for an ad that was played in full.
     */
    Played,

    /**
     * State for an ad that could not be loaded.
     */
    Error
}