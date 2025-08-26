package codes.chriskeenan.home.client.app.shared.feature.users.data.local.mapper

import codes.chriskeenan.home.client.app.shared.feature.users.data.model.HomeMembership
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.User
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserContactDetails
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserHomePresence
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserImages
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserPermission
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserRelationship
import users.codes.chriskeenan.home.client.app.shared.feature.users.data.local.db.User as DbUser
import kotlinx.datetime.Instant
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonObject

public fun DbUser.toUser(
    roles: List<String> = emptyList(),
    permissions: List<String> = emptyList(),
    relationships: List<UserRelationship> = emptyList(),
    importantEvents: List<codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserImportantEvent> = emptyList(),
    json: Json = Json
): User {
    val contact = if (contact_email != null || contact_phone != null) {
        UserContactDetails(email = contact_email, phoneNumber = contact_phone)
    } else null

    val images = if (avatar_url != null || banner_url != null || gravatar_hash != null) {
        UserImages(avatarUrl = avatar_url, bannerUrl = banner_url, gravatarHash = gravatar_hash)
    } else null

    val membership: HomeMembership? = mapHomeMembership(
        type = membership_type,
        startsAtMillis = membership_starts_at,
        endsAtMillis = membership_ends_at,
        accessState = membership_access_state,
        note = membership_note
    )

    val presence: UserHomePresence? = mapUserHomePresence(
        status = presence_status,
        sinceMillis = presence_since,
        hint = presence_hint
    )

    val traits: Map<String, JsonElement>? = traits_json?.let {
        runCatching {
            val element = json.parseToJsonElement(it)
            if (element is JsonObject) element
            else element.jsonObject
        }.getOrNull()
    }

    return User(
        id = id,
        did = did,
        username = username,
        displayName = display_name,
        contact = contact,
        images = images,
        roles = roles.mapNotNull { runCatching { it.toUserRole() }.getOrNull() },
        permissions = permissions.map { UserPermission(it) },
        membership = membership,
        presence = presence,
        relationships = relationships,
        createdAt = created_at?.let { Instant.fromEpochMilliseconds(it) },
        updatedAt = updated_at?.let { Instant.fromEpochMilliseconds(it) },
        lastSeenAt = last_seen_at?.let { Instant.fromEpochMilliseconds(it) },
        importantEvents = importantEvents,
        traits = traits
    )
}
