package codes.chriskeenan.home.client.app.shared.feature.search.api.result

import kotlinx.serialization.Serializable

@Serializable
public sealed interface SearchResult {

    public val id: String

    // TODO: Add more search result types as needed

    public companion object
}