package codes.chriskeenan.home.client.app.shared.api.list

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import com.mooncloak.kodetools.compose.serialization.AnnotatedStringSerializer
import com.mooncloak.kodetools.compose.serialization.ColorAsRgbaObjectSerializer
import kotlinx.datetime.Instant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import kotlin.time.Duration

/**
 * List domain models to support flexible use cases (checklist, Kanban/Jira-like).
 * - Uses a stable lexicographic order key for sorting that allows reordering between items.
 * - Supports metadata, sharing, assignment, and rich text descriptions.
 */

@Serializable
public enum class ListStyle {
    @SerialName("shopping")
    SHOPPING,

    @SerialName("checklist")
    CHECKLIST,

    @SerialName("kanban")
    KANBAN
}

@Serializable
public data class ListBoard(
    @SerialName("id") val id: String,
    @SerialName("title") val title: String,
    @SerialName("description") @Serializable(with = AnnotatedStringSerializer::class) val description: AnnotatedString? = null,
    @SerialName("icon") val icon: String? = null,
    @SerialName("style") val style: ListStyle = ListStyle.CHECKLIST,
    @SerialName("columns") val columns: List<ListColumn> = emptyList(),
    @SerialName("owned_by") val ownerUserId: String? = null,
    @SerialName("members") val members: List<ListMember> = emptyList(),
    @SerialName("created_at") val created: Instant? = null,
    @SerialName("updated_at") val updated: Instant? = null,
    @SerialName("metadata") val metadata: Map<String, JsonElement>? = null,
)

@Serializable
public data class ListColumn(
    @SerialName("id") val id: String,
    @SerialName("board_id") val boardId: String,
    @SerialName("name") val name: String,
    @SerialName("description") @Serializable(with = AnnotatedStringSerializer::class) val description: AnnotatedString? = null,
    // Jira-like lexicographic order key. Clients can compute new keys or use the move API.
    @SerialName("order_key") val orderKey: String,
    @SerialName("wip_limit") val wipLimit: Int? = null,
    @SerialName("visibility") val visibility: ListColumnVisibility = ListColumnVisibility.ALWAYS_VISIBLE,
    @SerialName("metadata") val metadata: Map<String, JsonElement>? = null
)

@Serializable
public enum class ListColumnVisibility {
    @SerialName("always_visible")
    ALWAYS_VISIBLE,

    @SerialName("hidden_by_default")
    HIDDEN_BY_DEFAULT,
}

@Serializable
public enum class MemberRole {
    @SerialName("owner")
    OWNER,

    @SerialName("editor")
    EDITOR,

    @SerialName("viewer")
    VIEWER
}

@Serializable
public data class ListMember(
    @SerialName("user_id") val userId: String,
    @SerialName("role") val role: MemberRole = MemberRole.EDITOR
)

@Serializable
public data class ListItem(
    @SerialName("id") val id: String,
    @SerialName("board_id") val boardId: String,
    @SerialName("column_id") val columnId: String,
    // Lexicographic order key within the column (or within the list for checklist style).
    @SerialName("order_key") val orderKey: String,
    @SerialName("status") val status: ListItemStatus,
    @SerialName("title") val title: String,
    @SerialName("subtitle") val subtitle: String? = null,
    // Mobile-friendly rich text description (optional).
    @SerialName("description") @Serializable(with = AnnotatedStringSerializer::class) val description: AnnotatedString? = null,
    @SerialName("uri") val uri: String? = null,
    @SerialName("images") val images: ListItemImages? = null,
    @SerialName("created_by") val createdById: String? = null,
    @SerialName("assigned_to") val assigneeIds: List<String> = emptyList(),
    @SerialName("category") val category: String? = null,
    @SerialName("labels") val labels: List<String> = emptyList(),
    @SerialName("effort") val effortEstimate: EffortEstimate? = null,
    @SerialName("priority") val priority: ListItemPriority? = null,
    @SerialName("created_at") val createdAt: Instant? = null,
    @SerialName("updated_at") val updatedAt: Instant? = null,
    @SerialName("due_at") val dueAt: Instant? = null,
    @SerialName("expires_at") val expiresAt: Instant? = null,
    @SerialName("scheduled_at") val scheduledAt: Instant? = null,
    @SerialName("attachments") val attachments: List<ListItemAttachment> = emptyList(),
    @SerialName("quantity") val quantity: Int? = null,
    @SerialName("metadata") val metadata: Map<String, JsonElement>? = null,
)

@Serializable
public data class ListItemAttachment public constructor(
    @SerialName("uri") val uri: String,
    @SerialName("mime_type") val mimeType: String,
    @SerialName("name") val name: String? = null,
)

@Serializable
public data class ListItemImages public constructor(
    @SerialName("icon") val icon: String? = null,
    @SerialName("banner") val banner: String? = null,
)

@Serializable
public enum class ListItemPriority {
    @SerialName("low")
    LOW,

    @SerialName("medium")
    MEDIUM,

    @SerialName("high")
    HIGH,

    @SerialName("critical")
    CRITICAL,

    @SerialName("none")
    NONE,
}

@Serializable
public enum class ListItemPhase {
    @SerialName("not_started")
    NOT_STARTED,

    @SerialName("in_progress")
    IN_PROGRESS,

    @SerialName("paused")
    PAUSED,

    @SerialName("completed")
    COMPLETED,
}

@Serializable
public enum class ListItemResolution {
    @SerialName("success")
    SUCCESS,

    @SerialName("canceled")
    CANCELED,

    @SerialName("failed")
    FAILED,

    @SerialName("duplicate")
    DUPLICATE,

    @SerialName("wont_do")
    WONT_DO,

    @SerialName("rejected")
    REJECTED,

    @SerialName("unresolved")
    UNRESOLVED,

    @SerialName("unknown")
    UNKNOWN,
}

@Serializable
public data class ListItemStatus public constructor(
    // Stable machine key, e.g., "waiting_for_pr". Suitable for programmatic routing/rules.
    @SerialName("key") val key: String,
    // Human-facing label, e.g., "Waiting for PR".
    @SerialName("label") val label: String,
    // The lifecycle phase this status maps to.
    @SerialName("phase") val phase: ListItemPhase,
    // Optional UI hints.
    @SerialName("color") @Serializable(with = ColorAsRgbaObjectSerializer::class) val color: Color? = null,
    @SerialName("icon") val icon: String? = null,
    // Optional extra payloads.
    @SerialName("note") val note: String? = null,
    @SerialName("error") val error: String? = null,
    @SerialName("metadata") val metadata: Map<String, JsonElement>? = null,
    // Audit-ish fields.
    @SerialName("set_by") val setById: String? = null,
    @SerialName("updated_at") val setAt: Instant? = null,
)

@Serializable
public sealed interface EffortEstimate {

    // Optional confidence from 0.0 to 1.0; null if not provided.
    public val confidence: Double?
    public val note: String?

    @Serializable
    @SerialName("points")
    public data class PointsEstimate(
        @SerialName("confidence") override val confidence: Double? = null,
        @SerialName("note") override val note: String? = null,
        @SerialName("points") val points: Double,
    ) : EffortEstimate

    @Serializable
    @SerialName("time")
    public data class TimeEstimate(
        @SerialName("confidence") override val confidence: Double? = null,
        @SerialName("note") override val note: String? = null,
        @SerialName("duration") val duration: Duration,
    ) : EffortEstimate

    @Serializable
    @SerialName("tier")
    public data class TierEstimate(
        @SerialName("confidence") override val confidence: Double? = null,
        @SerialName("note") override val note: String? = null,
        @SerialName("tier") val tier: EffortTier,
    ) : EffortEstimate
}

@Serializable
public enum class EffortTier {
    @SerialName("easy")
    EASY,

    @SerialName("medium")
    MEDIUM,

    @SerialName("hard")
    HARD
}
