package codes.chriskeenan.home.server.backend.feature.users.data.model

import codes.chriskeenan.home.server.backend.core.data.text.RichText

public data class UserProfile public constructor(
    public val tagline: String? = null,
    public val bio: RichText? = null,
    public val links: List<UserLink> = emptyList(),
    public val fields: Map<String, String> = emptyMap(),
)