package codes.chriskeenan.home.server.backend.feature.authentication.domain.model

public data class UserRegistrationOptions public constructor(
    public val username: String,
    public val displayName: String? = null,
)