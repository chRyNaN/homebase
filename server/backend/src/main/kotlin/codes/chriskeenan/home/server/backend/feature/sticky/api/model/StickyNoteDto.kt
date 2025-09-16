package codes.chriskeenan.home.server.backend.feature.sticky.api.model

import codes.chriskeenan.home.server.backend.core.api.model.HexColor
import codes.chriskeenan.home.server.backend.feature.users.api.model.UserDto
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@Serializable
@OptIn(ExperimentalTime::class)
public data class StickyNote public constructor(
    @SerialName(value = "id") public val id: String,
    @SerialName(value = "creator") public val creator: UserDto,
    @SerialName(value = "updater") public val updater: UserDto? = null,
    @SerialName(value = "text") public val text: String,             // Enforce max length (e.g., <= 280)
    @SerialName(value = "importance") public val importance: StickyNoteImportanceDto = StickyNoteImportanceDto.NORMAL,
    @SerialName(value = "pinned") public val pinned: Boolean = false,
    @SerialName(value = "background_color") public val backgroundColor: HexColor? = null,
    @SerialName(value = "text_color") public val textColor: HexColor? = null,
    @SerialName(value = "created_at") public val createdAt: Instant,
    @SerialName(value = "updated_at") public val updatedAt: Instant? = null,
    @SerialName(value = "starts_at") public val startsAt: Instant? = null,
    @SerialName(value = "expires_at") public val expiresAt: Instant? = null,
)