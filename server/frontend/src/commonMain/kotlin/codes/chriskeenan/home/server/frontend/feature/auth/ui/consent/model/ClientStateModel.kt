package codes.chriskeenan.home.server.frontend.feature.auth.ui.consent.model

import androidx.compose.runtime.Immutable

@Immutable
internal data class ClientStateModel(
    val id: String,
    val name: String? = null,
    val logoUri: String? = null,
    val termsAndConditionsUri: String? = null,
    val privacyPolicyUri: String? = null
)

internal val ClientStateModel.title: String
    inline get() = this.name ?: this.id