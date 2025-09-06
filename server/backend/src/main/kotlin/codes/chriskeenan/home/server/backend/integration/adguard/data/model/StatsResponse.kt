package codes.chriskeenan.home.server.backend.integration.adguard.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class StatsResponse public constructor(
    @SerialName(value = "num_blocked_filtering") public val numBlockedFiltering: Int, // Total blocked by filters
    @SerialName(value = "num_replaced_safebrowsing") public val numReplacedSafeBrowsing: Int, // Blocked by safe browsing
    @SerialName(value = "num_replaced_parental") public val numReplacedParental: Int, // Blocked by parental control
    @SerialName(value = "top_clients") public val topClients: List<codes.chriskeenan.home.server.backend.integration.adguard.data.model.ClientStats>
)