package codes.chriskeenan.home.client.app.shared.api.location

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class Address(
    @SerialName("value") val value: String?,
    @SerialName("line1") val line1: String? = null,
    @SerialName("line2") val line2: String? = null,
    @SerialName("city") val city: String? = null,
    @SerialName("region") val region: String? = null,           // state/province
    @SerialName("postal_code") val postalCode: String? = null,
    @SerialName("country_code") val countryCode: LocationCode? = null // ISO-3166-1 alpha-2
)