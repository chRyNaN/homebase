package codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
public data class NetworkSmartHomeLevel public constructor(
    @SerialName(value = "id") public val id: String,
    @SerialName(value = "name") public val name: String,
    @SerialName(value = "sort") public val sort: Int? = null,
    @SerialName(value = "icon") public val icon: String? = null,
    @SerialName(value = "metadata") public val metadata: Map<String, JsonElement>? = null
)