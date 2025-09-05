package codes.chriskeenan.home.server.backend.feature.users.data.api.mapper

import codes.chriskeenan.home.server.backend.feature.users.data.api.model.UserProfileDto
import codes.chriskeenan.home.server.backend.feature.users.data.model.UserProfile

public fun UserProfileDto.toUserProfile(): UserProfile = UserProfile(
    tagline = this.tagline,
    bio = this.bio,
    links = this.links.map { it.toUserLink() },
    fields = this.fields
)

public fun UserProfile.toUserProfileDto(): UserProfileDto = UserProfileDto(
    tagline = this.tagline,
    bio = this.bio,
    links = this.links.map { it.UserLinkDto() },
    fields = this.fields
)