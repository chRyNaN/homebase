package codes.chriskeenan.home.server.backend.integration.adguard.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class DnsAnswer public constructor(
    @SerialName(value = "ttl") public val ttl: Int? = null,
    @SerialName(value = "type") public val type: String? = null,
    @SerialName(value = "value") public val value: String? = null
)