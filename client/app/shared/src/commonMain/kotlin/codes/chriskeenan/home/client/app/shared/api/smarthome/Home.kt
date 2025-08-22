package codes.chriskeenan.home.client.app.shared.api.smarthome

import codes.chriskeenan.home.client.app.shared.api.location.Location
import codes.chriskeenan.home.client.app.shared.api.units.HomeUnits
import kotlinx.datetime.Instant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class Home(
    @SerialName("domain") val domain: String,                   // e.g., home.example.com
    @SerialName("name") val name: String? = null,
    @SerialName("description") val description: String? = null,
    @SerialName("location") val location: Location? = null,
    @SerialName("units") val units: HomeUnits = HomeUnits(),
    @SerialName("version") val version: String? = null,         // optional platform/app version
    @SerialName("created") val created: Instant? = null,    // ISO-8601
    @SerialName("updated") val updated: Instant? = null     // ISO-8601
)