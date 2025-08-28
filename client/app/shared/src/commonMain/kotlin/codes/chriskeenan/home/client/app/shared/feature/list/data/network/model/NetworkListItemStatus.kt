package codes.chriskeenan.home.client.app.shared.feature.list.data.network.model

import androidx.compose.ui.graphics.Color
import com.mooncloak.kodetools.compose.serialization.ColorAsRgbaObjectSerializer
import kotlinx.datetime.Instant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
public data class NetworkListItemStatus public constructor(
    // Stable machine key, e.g., "waiting_for_pr". Suitable for programmatic routing/rules.
    @SerialName("key") public val key: String,
    // Human-facing label, e.g., "Waiting for PR".
    @SerialName("label") public val label: String,
    // The lifecycle phase this status maps to.
    @SerialName("phase") public val phase: NetworkListItemPhase,
    // Optional UI hints.
    @SerialName("color") @Serializable(with = ColorAsRgbaObjectSerializer::class) public val color: Color? = null,
    @SerialName("icon") public val icon: String? = null,
    // Optional extra payloads.
    @SerialName("note") public val note: String? = null,
    @SerialName("error") public val error: String? = null,
    @SerialName("metadata") public val metadata: Map<String, JsonElement>? = null,
    // Audit-ish fields.
    @SerialName("set_by") public val setById: String? = null,
    @SerialName("updated_at") public val setAt: Instant? = null,
)