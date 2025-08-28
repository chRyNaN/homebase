package codes.chriskeenan.home.client.app.shared.feature.smarthome.data.model

import kotlinx.serialization.json.JsonElement

public data class SmartHomeArea public constructor(
    public val id: String,
    public val name: String,
    public val levelId: String? = null,
    public val icon: String? = null,
    public val metadata: Map<String, JsonElement>? = null
)