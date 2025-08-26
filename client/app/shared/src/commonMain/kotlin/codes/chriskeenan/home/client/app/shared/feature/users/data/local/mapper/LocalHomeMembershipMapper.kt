package codes.chriskeenan.home.client.app.shared.feature.users.data.local.mapper

import codes.chriskeenan.home.client.app.shared.feature.users.data.model.HomeAccessState
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.HomeMembership
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.HomeMembershipType
import kotlinx.datetime.Instant

internal fun mapHomeMembership(
    type: String?,
    startsAtMillis: Long?,
    endsAtMillis: Long?,
    accessState: String?,
    note: String?,
): HomeMembership? {
    if (type == null && startsAtMillis == null && endsAtMillis == null && accessState == null && note == null) {
        return null
    }
    val membershipType = when (type) {
        "MEMBER" -> HomeMembershipType.MEMBER
        "TEMPORARY" -> HomeMembershipType.TEMPORARY
        "REQUESTER" -> HomeMembershipType.REQUESTER
        "SERVICE" -> HomeMembershipType.SERVICE
        null -> HomeMembershipType.MEMBER
        else -> HomeMembershipType.MEMBER
    }
    val state = when (accessState) {
        "ACTIVE" -> HomeAccessState.ACTIVE
        "SUSPENDED" -> HomeAccessState.SUSPENDED
        "REVOKED" -> HomeAccessState.REVOKED
        "PENDING_INVITATION" -> HomeAccessState.PENDING_INVITATION
        "PENDING_APPROVAL" -> HomeAccessState.PENDING_APPROVAL
        "EXPIRED" -> HomeAccessState.EXPIRED
        null -> HomeAccessState.ACTIVE
        else -> HomeAccessState.ACTIVE
    }
    return HomeMembership(
        type = membershipType,
        startsAt = startsAtMillis?.let { Instant.fromEpochMilliseconds(it) },
        endsAt = endsAtMillis?.let { Instant.fromEpochMilliseconds(it) },
        accessState = state,
        note = note
    )
}
