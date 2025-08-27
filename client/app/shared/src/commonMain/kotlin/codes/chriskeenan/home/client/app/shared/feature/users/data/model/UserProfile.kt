package codes.chriskeenan.home.client.app.shared.feature.users.data.model

import codes.chriskeenan.home.client.app.shared.api.text.RichText

public data class UserProfile public constructor(
    public val tagline: String? = null,
    public val bio: RichText? = null,
    public val links: List<UserLink> = emptyList(),
    public val fields: Map<String, String> = emptyMap(),
)