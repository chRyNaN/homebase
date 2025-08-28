package codes.chriskeenan.home.client.app.shared.feature.media.data.network.service

import codes.chriskeenan.home.client.app.shared.core.data.network.annotation.AuthRequired
import codes.chriskeenan.home.client.app.shared.feature.media.data.network.model.NetworkMediaImageSet
import codes.chriskeenan.home.client.app.shared.feature.media.data.network.model.NetworkMediaItem
import codes.chriskeenan.home.client.app.shared.feature.media.data.network.model.NetworkMediaLibrary
import codes.chriskeenan.home.client.app.shared.feature.media.data.network.model.NetworkMediaPage
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.Path
import de.jensklingenberg.ktorfit.http.Query

/**
 * Media API surface modeled after Jellyfin features but simplified for this client.
 * The backend should map these to corresponding Jellyfin endpoints.
 */
public interface NetworkMediaService {
    /**
     * List top-level libraries (Jellyfin: GET /Users/{userId}/Views)
     */
    @AuthRequired
    @GET("media/libraries")
    public suspend fun listLibraries(): List<NetworkMediaLibrary>

    /**
     * Browse items under a parent container (folder/library/series/season).
     * - Supports type filtering and pagination.
     * - Mirrors common Jellyfin query params.
     */
    @AuthRequired
    @GET("media/items")
    public suspend fun listItems(
        @Query("parent_id") parentId: String? = null,
        @Query("include_item_types") includeItemTypes: String? = null, // comma-separated MediaItemType values
        @Query("sort_by") sortBy: String? = null, // e.g., "SortName", "PremiereDate"
        @Query("sort_order") sortOrder: String? = null, // "Ascending" | "Descending"
        @Query("start_index") startIndex: Int? = null,
        @Query("limit") limit: Int? = null,
        @Query("search_term") searchTerm: String? = null
    ): NetworkMediaPage<NetworkMediaItem>

    /** Get item details by id. */
    @AuthRequired
    @GET("media/item/{item_id}")
    public suspend fun getItem(
        @Path("item_id") itemId: String
    ): NetworkMediaItem

    /**
     * List images (URLs) available for an item.
     * Implemented server-side to produce already-resolved absolute URLs.
     */
    @AuthRequired
    @GET("media/item/{item_id}/images")
    public suspend fun listItemImages(
        @Path("item_id") itemId: String
    ): NetworkMediaImageSet

    /** Next Up (e.g., next episode or next suggested item within a series). */
    @AuthRequired
    @GET("media/item/next_up")
    public suspend fun listNextUp(
        @Query("series_id") seriesId: String? = null,
        @Query("start_index") startIndex: Int? = null,
        @Query("limit") limit: Int? = null
    ): NetworkMediaPage<NetworkMediaItem>

    /** Items similar/related to the given item. */
    @AuthRequired
    @GET("media/item/{item_id}/similar")
    public suspend fun listSimilarItems(
        @Path("item_id") itemId: String,
        @Query("start_index") startIndex: Int? = null,
        @Query("limit") limit: Int? = null
    ): NetworkMediaPage<NetworkMediaItem>

    /** Continue Watching / Resume items for current user context. */
    @AuthRequired
    @GET("media/items/resume")
    public suspend fun listResume(
        @Query("start_index") startIndex: Int? = null,
        @Query("limit") limit: Int? = null
    ): NetworkMediaPage<NetworkMediaItem>
}