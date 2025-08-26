package codes.chriskeenan.home.client.app.shared.feature.users.data.model

import androidx.compose.ui.text.AnnotatedString

public data class UserProfile public constructor(
    public val tagline: String? = null,
    public val bio: AnnotatedString? = null,
    public val links: List<UserLink> = emptyList(),
    public val fields: Map<String, String> = emptyMap(),
)