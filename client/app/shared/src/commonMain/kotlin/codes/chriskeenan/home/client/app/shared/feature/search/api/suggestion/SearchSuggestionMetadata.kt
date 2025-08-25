package codes.chriskeenan.home.client.app.shared.feature.search.api.suggestion

import codes.chriskeenan.home.client.app.shared.feature.search.api.model.RelationalProbability
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class SearchSuggestionMetadata public constructor(
    @SerialName(value = "sponsored") public val isSponsored: Boolean = false,
    @SerialName(value = "featured") public val isFeatured: Boolean = false,
    @SerialName(value = "relational") public val relationalProbability: RelationalProbability? = null,
)