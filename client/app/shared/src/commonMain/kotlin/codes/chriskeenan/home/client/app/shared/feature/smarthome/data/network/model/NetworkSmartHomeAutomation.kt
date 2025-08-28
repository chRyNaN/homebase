package codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model

import kotlinx.datetime.Instant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject

// ---- Automation core ----

@Serializable
public data class NetworkAutomation public constructor(
    @SerialName(value = "id") public val id: String,
    @SerialName(value = "alias") public val alias: String,
    @SerialName(value = "description") public val description: String? = null,
    @SerialName(value = "mode") public val mode: NetworkAutomationMode = NetworkAutomationMode.SINGLE,
    @SerialName(value = "trace_enabled") public val traceEnabled: Boolean = false,
    @SerialName(value = "enabled") public val enabled: Boolean = true,

    @SerialName(value = "metadata") public val metadata: NetworkAutomationMetadata? = null,

    // Variables injected into templates
    @SerialName(value = "variables") public val variables: JsonObject? = null,

    // HA-shaped structures
    @SerialName(value = "trigger") public val trigger: List<NetworkAutomationTrigger> = emptyList(),
    @SerialName(value = "condition") public val condition: NetworkAutomationConditions? = null,
    @SerialName(value = "action") public val action: List<NetworkAutomationAction> = emptyList(),

    // Creation source (raw vs blueprint)
    @SerialName(value = "source") public val source: NetworkAutomationSource = NetworkAutomationSource.Raw,

    // HA binding and raw passthrough
    @SerialName(value = "ha") public val ha: NetworkAutomationHaInfo? = null,

    // Bookkeeping
    @SerialName(value = "version") public val version: String? = null,
    @SerialName(value = "created_at") public val createdAt: Instant? = null,
    @SerialName(value = "updated_at") public val updatedAt: Instant? = null
)

@Serializable
public enum class NetworkAutomationMode {
    @SerialName("single")
    SINGLE,

    @SerialName("restart")
    RESTART,

    @SerialName("queued")
    QUEUED,

    @SerialName("parallel")
    PARALLEL
}

@Serializable
public data class NetworkAutomationMetadata public constructor(
    @SerialName(value = "area_id") public val areaId: String? = null,
    @SerialName(value = "level_id") public val levelId: String? = null,
    @SerialName(value = "zone_id") public val zoneId: String? = null,
    @SerialName(value = "tags") public val tags: List<String>? = null,
    // Free-form extensions
    @SerialName(value = "extras") public val extras: Map<String, JsonElement>? = null
)

@Serializable
public sealed interface NetworkAutomationSource {
    @Serializable
    @SerialName("raw")
    public data object Raw : NetworkAutomationSource

    @Serializable
    @SerialName("blueprint")
    public data class Blueprint public constructor(
        @SerialName(value = "blueprint") public val blueprint: NetworkBlueprintRef
    ) : NetworkAutomationSource
}

@Serializable
public data class NetworkBlueprintRef public constructor(
    // e.g. "homeassistant/notify-on-door-open"
    @SerialName(value = "path") public val path: String,
    // Blueprint input mapping (user-provided variables)
    @SerialName(value = "input") public val input: JsonObject
)

@Serializable
public data class NetworkAutomationHaInfo public constructor(
    @SerialName(value = "id") public val id: String? = null, // HA internal id if different
    @SerialName(value = "storage") public val storage: NetworkHaStorage? = null,
    // The original HA JSON/YAML rendered config as parsed JSON, for round-trip stability
    @SerialName(value = "raw") public val raw: JsonObject? = null
)

@Serializable
public enum class NetworkHaStorage {
    @SerialName("yaml")
    YAML,

    @SerialName("storage")
    STORAGE
}

// ---- Triggers ----

@Serializable
public sealed interface NetworkAutomationTrigger {
    // Fallback for unknown trigger types (forward compat)
    @Serializable
    @SerialName("unknown")
    public data class Unknown public constructor(
        @SerialName(value = "platform") public val platform: String? = null,
        @SerialName(value = "raw") public val raw: JsonObject
    ) : NetworkAutomationTrigger

    @Serializable
    @SerialName("state")
    public data class State public constructor(
        @SerialName(value = "platform") val platform: String = "state",
        @SerialName(value = "entity_id") val entityId: JsonElement, // string or array
        @SerialName(value = "from") val from: String? = null,
        @SerialName(value = "to") val to: String? = null,
        @SerialName(value = "for") val forDuration: JsonElement? = null // "HH:MM:SS" or {hours,minutes,seconds}
    ) : NetworkAutomationTrigger

    @Serializable
    @SerialName("device")
    public data class Device public constructor(
        @SerialName(value = "platform") public val platform: String = "device",
        @SerialName(value = "device_id") public val deviceId: String,
        @SerialName(value = "domain") public val domain: String? = null,
        @SerialName(value = "entity_id") public val entityId: String? = null,
        @SerialName(value = "type") public val type: String? = null,
        @SerialName(value = "subtype") public val subtype: String? = null,
        @SerialName(value = "metadata") public val metadata: JsonObject? = null
    ) : NetworkAutomationTrigger

    @Serializable
    @SerialName("time")
    public data class TimeAt public constructor(
        @SerialName(value = "platform") public val platform: String = "time",
        @SerialName(value = "at") public val at: JsonElement // "HH:MM:SS" or list
    ) : NetworkAutomationTrigger

    @Serializable
    @SerialName("time_pattern")
    public data class TimePattern public constructor(
        @SerialName(value = "platform") public val platform: String = "time_pattern",
        @SerialName(value = "hours") public val hours: String? = null,
        @SerialName(value = "minutes") public val minutes: String? = null,
        @SerialName(value = "seconds") public val seconds: String? = null
    ) : NetworkAutomationTrigger

    @Serializable
    @SerialName("event")
    public data class Event public constructor(
        @SerialName(value = "platform") public val platform: String = "event",
        @SerialName(value = "event_type") public val eventType: String,
        @SerialName(value = "event_data") public val eventData: JsonObject? = null
    ) : NetworkAutomationTrigger

    @Serializable
    @SerialName("numeric_state")
    public data class NumericState public constructor(
        @SerialName(value = "platform") public val platform: String = "numeric_state",
        @SerialName(value = "entity_id") public val entityId: String,
        @SerialName(value = "above") public val above: Double? = null,
        @SerialName(value = "below") public val below: Double? = null,
        @SerialName(value = "value_template") public val valueTemplate: String? = null
    ) : NetworkAutomationTrigger

    @Serializable
    @SerialName("template")
    public data class Template public constructor(
        @SerialName(value = "platform") public val platform: String = "template",
        @SerialName(value = "value_template") public val valueTemplate: String
    ) : NetworkAutomationTrigger
}

// ---- Conditions ----

@Serializable
public sealed interface NetworkAutomationCondition {
    @Serializable
    @SerialName("unknown")
    public data class Unknown public constructor(
        @SerialName(value = "condition") public val condition: String? = null,
        @SerialName(value = "raw") public val raw: JsonObject
    ) : NetworkAutomationCondition

    @Serializable
    @SerialName("state")
    public data class State public constructor(
        @SerialName(value = "condition") public val condition: String = "state",
        @SerialName(value = "entity_id") public val entityId: String,
        @SerialName(value = "state") public val state: JsonElement, // string or list
        @SerialName(value = "for") public val forDuration: JsonElement? = null
    ) : NetworkAutomationCondition

    @Serializable
    @SerialName("numeric_state")
    public data class NumericState public constructor(
        @SerialName(value = "condition") public val condition: String = "numeric_state",
        @SerialName(value = "entity_id") public val entityId: String,
        @SerialName(value = "above") public val above: Double? = null,
        @SerialName(value = "below") public val below: Double? = null,
        @SerialName(value = "value_template") public val valueTemplate: String? = null
    ) : NetworkAutomationCondition

    @Serializable
    @SerialName("time")
    public data class Time public constructor(
        @SerialName(value = "condition") public val condition: String = "time",
        @SerialName(value = "after") public val after: String? = null,   // "HH:MM:SS"
        @SerialName(value = "before") public val before: String? = null, // "HH:MM:SS"
        @SerialName(value = "weekday") public val weekday: List<String>? = null
    ) : NetworkAutomationCondition

    @Serializable
    @SerialName("template")
    public data class Template public constructor(
        @SerialName(value = "condition") public val condition: String = "template",
        @SerialName(value = "value_template") public val valueTemplate: String
    ) : NetworkAutomationCondition

    @Serializable
    @SerialName("and")
    public data class And public constructor(
        @SerialName(value = "condition") public val condition: String = "and",
        @SerialName(value = "conditions") public val conditions: List<NetworkAutomationCondition>
    ) : NetworkAutomationCondition

    @Serializable
    @SerialName("or")
    public data class Or public constructor(
        @SerialName(value = "condition") public val condition: String = "or",
        @SerialName(value = "conditions") public val conditions: List<NetworkAutomationCondition>
    ) : NetworkAutomationCondition

    @Serializable
    @SerialName("not")
    public data class Not public constructor(
        @SerialName(value = "condition") public val condition: String = "not",
        @SerialName(value = "conditions") public val conditions: List<NetworkAutomationCondition>
    ) : NetworkAutomationCondition
}

// HA lets "condition" be either a single object or an array
@Serializable
public sealed interface NetworkAutomationConditions {
    @Serializable
    @SerialName("single")
    public data class Single public constructor(
        @SerialName(value = "value") public val value: NetworkAutomationCondition
    ) : NetworkAutomationConditions

    @Serializable
    @SerialName("list")
    public data class ListConditions public constructor(
        @SerialName(value = "value") public val value: List<NetworkAutomationCondition>
    ) : NetworkAutomationConditions
}

// ---- Actions ----

@Serializable
public sealed interface NetworkAutomationAction {
    @Serializable
    @SerialName("unknown")
    public data class Unknown public constructor(
        @SerialName(value = "raw") public val raw: JsonObject
    ) : NetworkAutomationAction

    @Serializable
    @SerialName("service")
    public data class CallService public constructor(
        @SerialName(value = "service") public val service: String, // "domain.service"
        @SerialName(value = "target") public val target: NetworkAutomationTarget? = null,
        @SerialName(value = "data") public val data: JsonObject? = null,
        @SerialName(value = "entity_id") public val entityId: JsonElement? = null // HA sometimes allows this directly
    ) : NetworkAutomationAction

    @Serializable
    @SerialName("delay")
    public data class Delay public constructor(
        @SerialName(value = "delay") val delay: JsonElement // "00:00:10" or {hours,minutes,seconds}
    ) : NetworkAutomationAction

    @Serializable
    @SerialName("wait_for_trigger")
    public data class WaitForTrigger public constructor(
        @SerialName(value = "wait_for_trigger") public val waitForTrigger: JsonElement // trigger or list of triggers
    ) : NetworkAutomationAction

    @Serializable
    @SerialName("choose")
    public data class Choose public constructor(
        @SerialName(value = "choose") public val choose: List<NetworkAutomationChooseBranch>,
        @SerialName(value = "default") public val default: List<NetworkAutomationAction>? = null
    ) : NetworkAutomationAction

    @Serializable
    @SerialName("variables")
    public data class Variables public constructor(
        @SerialName(value = "variables") public val variables: JsonObject
    ) : NetworkAutomationAction

    @Serializable
    @SerialName("repeat")
    public data class Repeat public constructor(
        @SerialName(value = "repeat") public val repeat: NetworkAutomationRepeat
    ) : NetworkAutomationAction
}

@Serializable
public data class NetworkAutomationTarget public constructor(
    @SerialName(value = "area_id") public val areaId: JsonElement? = null,   // string or list
    @SerialName(value = "device_id") public val deviceId: JsonElement? = null, // string or list
    @SerialName(value = "entity_id") public val entityId: JsonElement? = null  // string or list
)

@Serializable
public data class NetworkAutomationChooseBranch public constructor(
    @SerialName(value = "conditions") public val conditions: JsonElement? = null, // condition or list
    @SerialName(value = "sequence") public val sequence: List<NetworkAutomationAction> = emptyList()
)

@Serializable
public data class NetworkAutomationRepeat public constructor(
    @SerialName(value = "count") public val count: JsonElement? = null, // number or template
    @SerialName(value = "while") public val `while`: List<NetworkAutomationCondition>? = null,
    @SerialName(value = "until") public val until: List<NetworkAutomationCondition>? = null,
    @SerialName(value = "sequence") public val sequence: List<NetworkAutomationAction> = emptyList()
)

// ---- Requests / Responses ----

@Serializable
public data class CreateAutomationRequest public constructor(
    @SerialName(value = "alias") public val alias: String,
    @SerialName(value = "description") public val description: String? = null,
    @SerialName(value = "mode") public val mode: NetworkAutomationMode = NetworkAutomationMode.SINGLE,
    @SerialName(value = "trace_enabled") public val traceEnabled: Boolean = false,
    @SerialName(value = "enabled") public val enabled: Boolean = true,
    @SerialName(value = "metadata") public val metadata: NetworkAutomationMetadata? = null,
    @SerialName(value = "variables") public val variables: JsonObject? = null,
    @SerialName(value = "trigger") public val trigger: List<NetworkAutomationTrigger> = emptyList(),
    @SerialName(value = "condition") public val condition: NetworkAutomationConditions? = null,
    @SerialName(value = "action") public val action: List<NetworkAutomationAction> = emptyList(),
    @SerialName(value = "source") public val source: NetworkAutomationSource = NetworkAutomationSource.Raw
)

@Serializable
public data class UpdateAutomationRequest public constructor(
    @SerialName(value = "alias") public val alias: String? = null,
    @SerialName(value = "description") public val description: String? = null,
    @SerialName(value = "mode") public val mode: NetworkAutomationMode? = null,
    @SerialName(value = "trace_enabled") public val traceEnabled: Boolean? = null,
    @SerialName(value = "enabled") public val enabled: Boolean? = null,
    @SerialName(value = "metadata") public val metadata: NetworkAutomationMetadata? = null,
    @SerialName(value = "variables") public val variables: JsonObject? = null,
    @SerialName(value = "trigger") public val trigger: List<NetworkAutomationTrigger>? = null,
    @SerialName(value = "condition") public val condition: NetworkAutomationConditions? = null,
    @SerialName(value = "action") public val action: List<NetworkAutomationAction>? = null,
    @SerialName(value = "source") public val source: NetworkAutomationSource? = null,
    // Optional optimistic concurrency
    @SerialName(value = "if_match_version") public val ifMatchVersion: String? = null
)

@Serializable
public data class ValidateAutomationRequest public constructor(
    // validate without saving; same shape as create
    @SerialName(value = "automation") public val automation: CreateAutomationRequest
)

@Serializable
public data class ValidateAutomationResult public constructor(
    @SerialName(value = "valid") public val valid: Boolean,
    @SerialName(value = "errors") public val errors: List<String> = emptyList(),
    @SerialName(value = "warnings") public val warnings: List<String> = emptyList()
)

@Serializable
public data class SimulateAutomationRequest public constructor(
    // Optional inputs for template evaluation and fake state/time context
    @SerialName(value = "context") public val context: JsonObject? = null
)

@Serializable
public data class SimulateAutomationResult public constructor(
    // Best-effort trace
    @SerialName(value = "supported") public val supported: Boolean,
    @SerialName(value = "trace") public val trace: JsonObject? = null,
    @SerialName(value = "message") public val message: String? = null
)

// ---- Blueprints ----

@Serializable
public data class NetworkAutomationBlueprintSummary public constructor(
    @SerialName(value = "path") public val path: String, // "namespace/name"
    @SerialName(value = "name") public val name: String? = null,
    @SerialName(value = "description") public val description: String? = null,
    @SerialName(value = "domain") public val domain: String? = null,
    @SerialName(value = "source_url") public val sourceUrl: String? = null
)

@Serializable
public data class NetworkAutomationBlueprintDetails public constructor(
    @SerialName(value = "path") public val path: String,
    @SerialName(value = "name") public val name: String? = null,
    @SerialName(value = "description") public val description: String? = null,
    // Full blueprint YAML/JSON parsed as JSON for portability
    @SerialName(value = "raw") public val raw: JsonObject? = null
)

@Serializable
public data class CreateAutomationFromBlueprintRequest public constructor(
    @SerialName(value = "blueprint_path") public val blueprintPath: String,
    @SerialName(value = "input") public val input: JsonObject,
    @SerialName(value = "alias") public val alias: String? = null,
    @SerialName(value = "enabled") public val enabled: Boolean? = null,
    @SerialName(value = "metadata") public val metadata: NetworkAutomationMetadata? = null
)

// ---- Scripts (optional but common) ----

@Serializable
public data class NetworkScript public constructor(
    @SerialName(value = "id") public val id: String,
    @SerialName(value = "alias") public val alias: String,
    @SerialName(value = "description") public val description: String? = null,
    @SerialName(value = "sequence") public val sequence: List<NetworkAutomationAction> = emptyList(),
    @SerialName(value = "variables") public val variables: JsonObject? = null,
    @SerialName(value = "ha") public val ha: NetworkAutomationHaInfo? = null,
    @SerialName(value = "created_at") public val createdAt: Instant? = null,
    @SerialName(value = "updated_at") public val updatedAt: Instant? = null
)

@Serializable
public data class CreateScriptRequest public constructor(
    @SerialName(value = "alias") public val alias: String,
    @SerialName(value = "description") public val description: String? = null,
    @SerialName(value = "sequence") public val sequence: List<NetworkAutomationAction> = emptyList(),
    @SerialName(value = "variables") public val variables: JsonObject? = null
)

@Serializable
public data class UpdateScriptRequest public constructor(
    @SerialName(value = "alias") public val alias: String? = null,
    @SerialName(value = "sequence") public val sequence: List<NetworkAutomationAction>? = null,
    @SerialName(value = "variables") public val variables: JsonObject? = null
)