package codes.chriskeenan.home.client.app.shared.feature.search.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Represents the providers for search suggestions or results. Note that [search] and [data] may be different, for
 * instance, consider that the provider of the search API (ex: mooncloak) delegates to an external search API itself
 * (ex: brave) which actually presents the data.
 *
 * @property [search] The details of the search API provider.
 *
 * @property [data] The details of the data provider.
 */
@Serializable
public data class SearchProviders public constructor(
    @SerialName(value = "search") public val search: SearchProviderDetails? = null,
    @SerialName(value = "data") public val data: SearchProviderDetails? = null,
)