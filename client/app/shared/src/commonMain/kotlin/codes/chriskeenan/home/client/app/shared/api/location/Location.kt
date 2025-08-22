package codes.chriskeenan.home.client.app.shared.api.location

import kotlinx.datetime.TimeZone
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class Location(
    @SerialName("address") val address: Address? = null,
    @SerialName("timezone") val timezone: TimeZone? = null,               // e.g., "America/Los_Angeles"
    @SerialName("locale") val locale: LanguageTag? = null,                   // e.g., "en-US"
    @SerialName("latitude") val latitude: Double? = null,
    @SerialName("longitude") val longitude: Double? = null,
    @SerialName("altitude") val altitude: Double? = null,
)