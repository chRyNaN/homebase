package codes.chriskeenan.home.server.backend.feature.users.domain.model

import codes.chriskeenan.home.shared.contract.HexColor
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
public data class UserStatus public constructor(
    public val status: String,
    public val emoji: String? = null,
    public val iconUri: String? = null,
    public val color: HexColor? = null,
    public val doNotDisturb: DoNotDisturb = DoNotDisturb(),
    public val updatedAt: Instant? = null,
    public val startsAt: Instant? = null,
    public val endsAt: Instant? = null,
)