package codes.chriskeenan.home.server.backend.feature.users.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

// --- WebFinger JRD DTOs (RFC 7033) ---

@Serializable
public data class WebFingerDto public constructor(
    @SerialName(value = "subject") public val subject: String,
    @SerialName(value = "aliases") public val aliases: List<String>? = null,
    @SerialName(value = "properties") public val properties: Map<String, JsonElement>? = null,
    @SerialName(value = "links") public val links: List<WebFingerLinkDto> = emptyList()
)

@Serializable
public data class WebFingerLinkDto public constructor(
    @SerialName(value = "rel") public val rel: String,
    @SerialName(value = "type") public val type: String? = null,
    @SerialName(value = "href") public val href: String? = null,
    @SerialName(value = "titles") public val titles: Map<String, String>? = null
)