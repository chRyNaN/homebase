package codes.chriskeenan.home.client.app.shared.feature.users.data.network.mapper

import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserProfile
import codes.chriskeenan.home.client.app.shared.feature.users.data.network.model.NetworkUserProfile

public fun NetworkUserProfile.toUserProfile(): UserProfile = UserProfile(
    tagline = this.tagline,
    bio = this.bio,
    links = this.links.map { it.toUserLink() },
    fields = this.fields
)
