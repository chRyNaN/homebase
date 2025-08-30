package codes.chriskeenan.home.client.app.shared.feature.users.data.network.model

import kotlinx.datetime.LocalDate
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class NetworkUserImportantEvent public constructor(
    @SerialName(value = "event_id") public val eventId: String,
    @SerialName(value = "label") public val label: String,
    @SerialName(value = "date") public val date: LocalDate,
    @SerialName(value = "note") public val note: String? = null,
    @SerialName(value = "visibility_level") public val visibilityLevel: NetworkUserImportantEventVisibilityLevel = NetworkUserImportantEventVisibilityLevel.HOME,
)

@Serializable
public enum class NetworkUserImportantEventVisibilityLevel {
    @SerialName("public")
    PUBLIC,

    @SerialName("home")
    HOME,

    @SerialName("admins")
    ADMINS,

    @SerialName("private")
    PRIVATE
}