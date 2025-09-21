package codes.chriskeenan.home.client.library.media.controller

import codes.chriskeenan.home.client.library.media.model.Content
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

public interface PlaylistQueueController : Controller {

    public suspend fun enqueue(
        content: Content,
        position: Duration = 0.seconds
    )

    /**
     * Removes the content with the provided [contentId] from the playlist.
     *
     * @param [contentId] The identifier of the [Content] to remove from the playlist.
     *
     * @return `false` if the content was not removed because it did not exist in the playlist,
     * `true` if it was removed from the playlist.
     */
    public suspend fun remove(contentId: Any): Boolean

    public companion object
}