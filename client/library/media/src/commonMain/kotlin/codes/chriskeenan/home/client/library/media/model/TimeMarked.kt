package codes.chriskeenan.home.client.library.media.model

import kotlin.time.Duration

/**
 * Represents a component that is marked at a specific time within a [TimelinePeriod]. This could
 * be content that is supposed to play at a specific time, such as advertisements, metadata about a
 * scene, or any other time-based item.
 *
 * Other than a few pre-defined [TimeMarked] implementations, such as [AdvertisementGroup],
 * implementations of this interface, and how the implementations are handled, is application
 * specific.
 */
public interface TimeMarked {

    /**
     * The time [Duration] within the [TimelinePeriod], where this item should be played. This
     * value may be `null` if the time is not currently known, the value was removed, or to
     * indicate that it should be played after the timeline period has finished.
     */
    public val time: Duration?

    public companion object
}