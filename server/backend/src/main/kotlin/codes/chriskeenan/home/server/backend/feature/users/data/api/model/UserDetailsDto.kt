package codes.chriskeenan.home.server.backend.feature.users.data.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class UserDetailsDto public constructor(
    @SerialName(value = "user") public val user: UserDto,
    @SerialName(value = "profile") public val profile: UserProfileDto,
    @SerialName(value = "status") public val status: UserStatusDto? = null,
    @SerialName(value = "important_events") public val importantEvents: List<UserImportantEventDto> = emptyList(),
)