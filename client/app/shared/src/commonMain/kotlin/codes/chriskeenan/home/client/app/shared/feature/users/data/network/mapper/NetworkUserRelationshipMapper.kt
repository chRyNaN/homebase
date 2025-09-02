package codes.chriskeenan.home.client.app.shared.feature.users.data.network.mapper

import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserRelationship
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserRelationshipVisibilityLevel
import codes.chriskeenan.home.client.app.shared.feature.users.data.network.model.NetworkUserRelationship
import codes.chriskeenan.home.client.app.shared.feature.users.data.network.model.NetworkUserRelationshipVisibilityLevel

public fun NetworkUserRelationship.toUserRelationship(): UserRelationship = UserRelationship(
    toId = this.toId,
    value = this.value,
    details = this.details
)

public fun NetworkUserRelationshipVisibilityLevel.toUserRelationshipVisibilityLevel(): UserRelationshipVisibilityLevel =
    when (this) {
        NetworkUserRelationshipVisibilityLevel.PUBLIC -> UserRelationshipVisibilityLevel.PUBLIC
        NetworkUserRelationshipVisibilityLevel.HOME -> UserRelationshipVisibilityLevel.HOME
        NetworkUserRelationshipVisibilityLevel.ADMINS -> UserRelationshipVisibilityLevel.ADMINS
        NetworkUserRelationshipVisibilityLevel.PRIVATE -> UserRelationshipVisibilityLevel.PRIVATE
    }