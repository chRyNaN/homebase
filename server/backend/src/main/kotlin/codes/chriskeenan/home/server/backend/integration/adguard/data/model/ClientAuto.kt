package codes.chriskeenan.home.server.backend.integration.adguard.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class ClientAuto public constructor(
    @SerialName(value = "ip") public val ip: String? = null,
    @SerialName(value = "name") public val name: String? = null,
    @SerialName(value = "source") public val source: String? = null,
    @SerialName(value = "whois_info") public val whoisInfo: Map<String, String>? = null
)