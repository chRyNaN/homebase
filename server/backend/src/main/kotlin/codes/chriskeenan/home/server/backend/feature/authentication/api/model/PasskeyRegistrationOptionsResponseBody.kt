package codes.chriskeenan.home.server.backend.feature.authentication.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
public data class PasskeyRegistrationsOptionsResponseBody public constructor(
    @SerialName("options") public val options: JsonElement,
    @SerialName("state") public val state: String? = null
)