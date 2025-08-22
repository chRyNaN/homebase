package codes.chriskeenan.home.client.app.shared.api.media

import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.Path
import de.jensklingenberg.ktorfit.http.Query

/**
 * Media API surface modeled after Jellyfin features but simplified for this client.
 * The backend should map these to corresponding Jellyfin endpoints.
 */
public interface MediaLibrariesApi {
    /**
     * List top-level libraries (Jellyfin: GET /Users/{userId}/Views)
     */
    @GET("media/libraries")
    public suspend fun listLibraries(): List<MediaLibrary>
}

public interface MediaItemsApi {
    /**
     * Browse items under a parent container (folder/library/series/season).
     * - Supports type filtering and pagination.
     * - Mirrors common Jellyfin query params.
     */
    @GET("media/items")
    public suspend fun listItems(
        @Query("parent_id") parentId: String? = null,
        @Query("include_item_types") includeItemTypes: String? = null, // comma-separated MediaItemType values
        @Query("sort_by") sortBy: String? = null, // e.g., "SortName", "PremiereDate"
        @Query("sort_order") sortOrder: String? = null, // "Ascending" | "Descending"
        @Query("start_index") startIndex: Int? = null,
        @Query("limit") limit: Int? = null,
        @Query("search_term") searchTerm: String? = null
    ): PagedResponse<MediaItem>

    /** Get item details by id. */
    @GET("media/items/{item_id}")
    public suspend fun getItem(
        @Path("item_id") itemId: String
    ): MediaItem

    /**
     * List images (URLs) available for an item.
     * Implemented server-side to produce already-resolved absolute URLs.
     */
    @GET("media/items/{item_id}/images")
    public suspend fun listItemImages(
        @Path("item_id") itemId: String
    ): MediaImageSet

    /** Next Up (e.g., next episode or next suggested item within a series). */
    @GET("media/items/next_up")
    public suspend fun listNextUp(
        @Query("series_id") seriesId: String? = null,
        @Query("start_index") startIndex: Int? = null,
        @Query("limit") limit: Int? = null
    ): PagedResponse<MediaItem>

    /** Items similar/related to the given item. */
    @GET("media/items/{item_id}/similar")
    public suspend fun listSimilarItems(
        @Path("item_id") itemId: String,
        @Query("start_index") startIndex: Int? = null,
        @Query("limit") limit: Int? = null
    ): PagedResponse<MediaItem>

    /** Continue Watching / Resume items for current user context. */
    @GET("media/items/resume")
    public suspend fun listResume(
        @Query("start_index") startIndex: Int? = null,
        @Query("limit") limit: Int? = null
    ): PagedResponse<MediaItem>
}
