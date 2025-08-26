package codes.chriskeenan.home.client.app.shared.feature.users.data.local.mapper

import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserRelationship
import users.codes.chriskeenan.home.client.app.shared.feature.users.data.local.db.User_relationship

public fun User_relationship.toUserRelationship(): UserRelationship = UserRelationship(
    toId = this.to_id,
    value = this.value_,
    details = this.details
)
