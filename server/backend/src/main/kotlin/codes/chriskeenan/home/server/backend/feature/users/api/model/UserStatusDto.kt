package codes.chriskeenan.home.server.backend.feature.users.api.model

import codes.chriskeenan.home.shared.contract.HexColor
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
@Serializable
public data class UserStatusDto public constructor(
    @SerialName(value = "status") public val status: String,
    @SerialName(value = "emoji") public val emoji: String? = null,
    @SerialName(value = "icon_uri") public val iconUri: String? = null,
    @SerialName(value = "color") public val color: HexColor? = null,
    @SerialName(value = "dnd") public val doNotDisturb: DoNotDisturbDto = DoNotDisturbDto(),
    @SerialName(value = "updated_at") public val updatedAt: Instant? = null,
    @SerialName(value = "starts_at") public val startsAt: Instant? = null,
    @SerialName(value = "ends_at") public val endsAt: Instant? = null,
)