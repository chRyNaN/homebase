package codes.chriskeenan.home.client.app.shared.feature.auth.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
public data class NetworkAuthPasskeyRegistrationsOptionsResponseBody public constructor(
    @SerialName("options") public val options: JsonElement,
    @SerialName("state") public val state: String? = null
)