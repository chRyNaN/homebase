package codes.chriskeenan.home.server.backend.feature.users.data.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
@Serializable
public data class UserStatusDto public constructor(
    @SerialName(value = "status") public val status: String,
    @SerialName(value = "emoji") public val emoji: String? = null,
    @SerialName(value = "updated_at") public val updatedAt: Instant? = null,
    @SerialName(value = "starts_at") public val startsAt: Instant? = null,
    @SerialName(value = "ends_at") public val endsAt: Instant? = null,
)
