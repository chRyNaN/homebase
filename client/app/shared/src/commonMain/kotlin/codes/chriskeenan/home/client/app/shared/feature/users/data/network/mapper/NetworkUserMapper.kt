package codes.chriskeenan.home.client.app.shared.feature.users.data.network.mapper

import codes.chriskeenan.home.client.app.shared.feature.users.data.model.User
import codes.chriskeenan.home.client.app.shared.feature.users.data.network.model.NetworkUser

public fun NetworkUser.toUser(): User = User(
    id = this.id,
    did = this.did,
    username = this.username,
    displayName = this.displayName,
    email = this.email,
    phoneNumber = this.phoneNumber,
    contact = this.contact?.toUserContactDetails(),
    images = this.images?.toUserImages(),
    roles = this.roles.map { it.toUserRole() },
    permissions = this.permissions.map { it.toUserPermission() },
    membership = this.membership?.toHomeMembership(),
    presence = this.presence?.toUserHomePresence(),
    relationships = this.relationships.map { it.toUserRelationship() },
    createdAt = this.createdAt,
    updatedAt = this.updatedAt,
    lastSeenAt = this.lastSeenAt,
    traits = this.traits,
    profile = this.profile?.toUserProfile(),
    status = this.status?.toUserStatus(),
    importantEvents = this.importantEvents?.map { it.toUserImportantEvent() },
)