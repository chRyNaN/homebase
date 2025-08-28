package codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class NetworkSmartHomeZone public constructor(
    @SerialName(value = "id") public val id: String,
    @SerialName(value = "name") public val name: String,
    @SerialName(value = "latitude") public val latitude: Double,
    @SerialName(value = "longitude") public val longitude: Double,
    @SerialName(value = "radius_m") public val radiusMeters: Double = 100.0,
    @SerialName(value = "passive") public val passive: Boolean = false,
    @SerialName(value = "icon") public val icon: String? = null,
    @SerialName(value = "color") public val color: String? = null,
    @SerialName(value = "metadata") public val metadata: Map<String, String>? = null
)