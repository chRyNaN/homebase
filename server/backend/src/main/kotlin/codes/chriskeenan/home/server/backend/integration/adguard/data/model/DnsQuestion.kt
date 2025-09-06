package codes.chriskeenan.home.server.backend.integration.adguard.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class DnsQuestion public constructor(
    @SerialName(value = "host") public val host: String? = null,
    @SerialName(value = "type") public val type: String? = null,
    @SerialName(value = "class") val propertyClass: String? = null,
    @SerialName(value = "name") val name: String? = null,
    @SerialName(value = "unicode_name") val unicodeName: String? = null
)