package codes.chriskeenan.home.client.library.media.model

/**
 * Defines how a playlist will repeat playing its content once the last item has been played.
 */
public enum class RepeatMode {

    /**
     * The playlist isn’t repeated, and the player will transition to Player.STATE_ENDED once the last item in the
     * playlist has been played.
     */
    Off,

    /**
     * The current item is repeated in an endless loop. Methods like Player.seekToNextMediaItem will ignore this and
     * seek to the next item in the list, which will then be repeated in an endless loop.
     */
    One,

    /**
     * The entire playlist is repeated in an endless loop.
     */
    All;

    public companion object
}