package codes.chriskeenan.home.client.app.shared.feature.users.data.model

import kotlin.time.Instant

public data class UserStatus public constructor(
    public val status: String,
    public val emoji: String? = null,
    public val updatedAt: Instant? = null,
    public val startsAt: Instant? = null,
    public val endsAt: Instant? = null,
)
