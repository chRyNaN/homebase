package codes.chriskeenan.home.client.app.shared.feature.search.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class SearchProviderDetails public constructor(
    @SerialName(value = "template") public val template: SearchUriTemplate,
    @SerialName(value = "uri") public val uri: String,
    @SerialName(value = "name") public val name: String? = null,
    @SerialName(value = "image") public val image: String? = null,
    @SerialName(value = "attribution") public val attribution: String? = null
)