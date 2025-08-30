package codes.chriskeenan.home.client.app.shared.feature.users.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.time.Instant

@Serializable
public data class NetworkUserStatus public constructor(
    @SerialName(value = "status") public val status: String,
    @SerialName(value = "emoji") public val emoji: String? = null,
    @SerialName(value = "updated_at") public val updatedAt: Instant? = null,
    @SerialName(value = "starts_at") public val startsAt: Instant? = null,
    @SerialName(value = "ends_at") public val endsAt: Instant? = null,
)
