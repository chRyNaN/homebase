package codes.chriskeenan.home.server.backend.feature.users.domain.model

import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
public data class UserStatus public constructor(
    public val status: String,
    public val emoji: String? = null,
    public val updatedAt: Instant? = null,
    public val startsAt: Instant? = null,
    public val endsAt: Instant? = null,
)
