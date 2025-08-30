package codes.chriskeenan.home.client.app.shared.feature.users.data.network.mapper

import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserRelationship
import codes.chriskeenan.home.client.app.shared.feature.users.data.network.model.NetworkUserRelationship

public fun NetworkUserRelationship.toUserRelationship(): UserRelationship = UserRelationship(
    toId = this.toId,
    value = this.value,
    details = this.details
)
