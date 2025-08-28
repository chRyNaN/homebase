package codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
public data class NetworkSmartHomeArea public constructor(
    @SerialName(value = "id") public val id: String,
    @SerialName(value = "name") public val name: String,
    @SerialName(value = "level_id") public val levelId: String? = null,
    @SerialName(value = "icon") public val icon: String? = null,
    @SerialName(value = "metadata") public val metadata: Map<String, JsonElement>? = null
)