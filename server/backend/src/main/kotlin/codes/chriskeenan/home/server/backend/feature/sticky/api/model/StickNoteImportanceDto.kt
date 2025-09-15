package codes.chriskeenan.home.server.backend.feature.sticky.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public enum class StickyNoteImportanceDto {

    @SerialName(value = "normal")
    NORMAL,

    @SerialName(value = "important")
    IMPORTANT
}