package codes.chriskeenan.home.client.app.shared.feature.search.api.suggestion

import codes.chriskeenan.home.client.app.shared.feature.search.api.model.DataSource
import codes.chriskeenan.home.client.app.shared.feature.search.api.model.SearchProviders
import kotlinx.datetime.Instant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * A sealed interface representing search suggestions (typeahead) for the search feature.
 * This interface encapsulates all supported types of search suggestions that can be
 * displayed to the user during search interactions.
 */
@Serializable
public sealed interface SearchSuggestion {

    /**
     * Unique identifier for the search suggestion.
     */
    public val id: String

    /**
     * Optional URI associated with the search suggestion, typically used for navigation.
     */
    public val uri: String?

    /**
     * Optional search query text associated with this suggestion.
     */
    public val query: String?

    /**
     * Optional information about the search providers that generated this suggestion.
     */
    public val providers: SearchProviders?

    /**
     * Optional source of the data for this search suggestion.
     */
    public val dataSource: DataSource?

    /**
     * Optional title text for the search suggestion.
     */
    public val title: String?

    /**
     * Optional description text for the search suggestion.
     */
    public val description: String?

    /**
     * Optional language code for the content of this search suggestion.
     */
    public val language: String?

    /**
     * Optional metadata associated with this search suggestion.
     */
    public val metadata: SearchSuggestionMetadata?

    /**
     * List of tags associated with this search suggestion.
     */
    public val tags: List<String>

    /**
     * Optional images associated with this search suggestion.
     */
    public val images: SearchSuggestionImages?

    public companion object
}

/**
 * The default implementation of [SearchSuggestion] that is returned from the API.
 * This class provides the standard search suggestion functionality without any specialized features.
 *
 * @property id Unique identifier for the search suggestion.
 * @property uri Optional URI associated with the search suggestion.
 * @property query The search query text associated with this suggestion.
 * @property providers Optional information about the search providers.
 * @property dataSource Optional source of the data for this search suggestion.
 * @property title Optional title text for the search suggestion.
 * @property language Optional language code for the content.
 * @property metadata Optional metadata associated with this search suggestion.
 * @property tags List of tags associated with this search suggestion.
 * @property images Optional images associated with this search suggestion.
 */
@Serializable
@SerialName(value = "default")
public data class DefaultSearchSuggestion public constructor(
    @SerialName(value = "id") override val id: String,
    @SerialName(value = "uri") override val uri: String? = null,
    @SerialName(value = "query") override val query: String,
    @SerialName(value = "providers") override val providers: SearchProviders? = null,
    @SerialName(value = "source") override val dataSource: DataSource? = null,
    @SerialName(value = "title") override val title: String? = null,
    @SerialName(value = "description") override val description: String? = null,
    @SerialName(value = "language") override val language: String? = null,
    @SerialName(value = "metadata") override val metadata: SearchSuggestionMetadata? = null,
    @SerialName(value = "tags") override val tags: List<String> = emptyList(),
    @SerialName(value = "images") override val images: SearchSuggestionImages? = null
) : SearchSuggestion


/**
 * A search suggestion based on the user's search history.
 * This implementation extends the standard search suggestion with history-specific properties
 * such as timestamp and visit count.
 *
 * @property timestamp Timestamp when this search history entry was created or last accessed.
 * @property visitCount Number of times this search query has been visited by the user.
 */
@Serializable
@SerialName(value = "history")
public data class HistorySearchSuggestion public constructor(
    @SerialName(value = "id") override val id: String,
    @SerialName(value = "uri") override val uri: String? = null,
    @SerialName(value = "query") override val query: String,
    @SerialName(value = "providers") override val providers: SearchProviders? = null,
    @SerialName(value = "source") override val dataSource: DataSource? = null,
    @SerialName(value = "title") override val title: String? = null,
    @SerialName(value = "description") override val description: String? = null,
    @SerialName(value = "language") override val language: String? = null,
    @SerialName(value = "metadata") override val metadata: SearchSuggestionMetadata? = null,
    @SerialName(value = "tags") override val tags: List<String> = emptyList(),
    @SerialName(value = "images") override val images: SearchSuggestionImages? = null,
    @SerialName(value = "timestamp") public val timestamp: Instant,
    @SerialName(value = "visit_count") public val visitCount: Int = 1
) : SearchSuggestion