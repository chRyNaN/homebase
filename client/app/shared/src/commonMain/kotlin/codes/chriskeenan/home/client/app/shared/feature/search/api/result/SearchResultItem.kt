package codes.chriskeenan.home.client.app.shared.feature.search.api.result

import codes.chriskeenan.home.client.app.shared.feature.search.api.model.DataSource
import codes.chriskeenan.home.client.app.shared.feature.search.api.model.SearchProviders
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public sealed interface SearchResultItem {

    public val id: String

    public val uri: String?

    /**
     * Optional information about the search providers that generated this result.
     */
    public val providers: SearchProviders?

    /**
     * Optional source of the data for this search result.
     */
    public val dataSource: DataSource?

    /**
     * Optional title text for the search result.
     */
    public val title: String?

    /**
     * Optional description text for the search result.
     */
    public val description: String?

    /**
     * Optional language code for the content of this search result.
     */
    public val language: String?

    /**
     * Optional metadata associated with this search result.
     */
    public val metadata: SearchResultMetadata?

    /**
     * List of tags associated with this search result.
     */
    public val tags: List<String>

    /**
     * Optional images associated with this search result.
     */
    public val images: SearchResultImages?

    // TODO: Add more search result types as needed

    public companion object Companion
}

@Serializable
@SerialName(value = "web")
public data class WebSearchResultItem(
    @SerialName(value = "id") override val id: String,
    @SerialName(value = "uri") override val uri: String,
    @SerialName(value = "providers") override val providers: SearchProviders? = null,
    @SerialName(value = "source") override val dataSource: DataSource? = null,
    @SerialName(value = "title") override val title: String? = null,
    @SerialName(value = "description") override val description: String? = null,
    @SerialName(value = "language") override val language: String? = null,
    @SerialName(value = "metadata") override val metadata: SearchResultMetadata? = null,
    @SerialName(value = "tags") override val tags: List<String> = emptyList(),
    @SerialName(value = "images") override val images: SearchResultImages? = null
) : SearchResultItem

@Serializable
@SerialName(value = "image")
public data class ImageSearchResultItem(
    @SerialName(value = "id") override val id: String,
    @SerialName(value = "uri") override val uri: String,
    @SerialName(value = "providers") override val providers: SearchProviders? = null,
    @SerialName(value = "source") override val dataSource: DataSource? = null,
    @SerialName(value = "title") override val title: String? = null,
    @SerialName(value = "description") override val description: String? = null,
    @SerialName(value = "language") override val language: String? = null,
    @SerialName(value = "metadata") override val metadata: SearchResultMetadata? = null,
    @SerialName(value = "tags") override val tags: List<String> = emptyList(),
    @SerialName(value = "images") override val images: SearchResultImages? = null,
    @SerialName(value = "content") val content: String,
    @SerialName(value = "width") val width: Int? = null,
    @SerialName(value = "height") val height: Int? = null,
    @SerialName(value = "mime_type") val mimeType: String? = null,
) : SearchResultItem

@Serializable
@SerialName(value = "video")
public data class VideoSearchResultItem(
    @SerialName(value = "id") override val id: String,
    @SerialName(value = "uri") override val uri: String,
    @SerialName(value = "providers") override val providers: SearchProviders? = null,
    @SerialName(value = "source") override val dataSource: DataSource? = null,
    @SerialName(value = "title") override val title: String? = null,
    @SerialName(value = "description") override val description: String? = null,
    @SerialName(value = "language") override val language: String? = null,
    @SerialName(value = "metadata") override val metadata: SearchResultMetadata? = null,
    @SerialName(value = "tags") override val tags: List<String> = emptyList(),
    @SerialName(value = "images") override val images: SearchResultImages? = null,
    @SerialName(value = "content") val content: String,
    @SerialName(value = "width") val width: Int? = null,
    @SerialName(value = "height") val height: Int? = null,
    @SerialName(value = "mime_type") val mimeType: String? = null,
) : SearchResultItem