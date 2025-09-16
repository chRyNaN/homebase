package codes.chriskeenan.home.server.backend.feature.sticky.domain.model

import codes.chriskeenan.home.server.backend.core.api.model.HexColor
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
public data class StickyNote public constructor(
    public val id: String,
    public val createdBy: String,
    public val updatedBy: String? = null,
    public val text: String,             // Enforce max length (e.g., <= 280)
    public val importance: StickyNoteImportance = StickyNoteImportance.NORMAL,
    public val pinned: Boolean = false,
    public val backgroundColor: HexColor? = null,
    public val textColor: HexColor? = null,
    public val createdAt: Instant,
    public val updatedAt: Instant? = null,
    public val startsAt: Instant? = null,
    public val expiresAt: Instant? = null,
)