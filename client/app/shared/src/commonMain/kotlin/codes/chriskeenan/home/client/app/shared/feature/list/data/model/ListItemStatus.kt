package codes.chriskeenan.home.client.app.shared.feature.list.data.model

import androidx.compose.ui.graphics.Color
import kotlinx.datetime.Instant
import kotlinx.serialization.json.JsonElement

public data class ListItemStatus public constructor(
    public val key: String,
    public val label: String,
    public val phase: ListItemPhase,
    public val color: Color? = null,
    public val icon: String? = null,
    public val note: String? = null,
    public val error: String? = null,
    public val metadata: Map<String, JsonElement>? = null,
    public val setById: String? = null,
    public val setAt: Instant? = null,
)