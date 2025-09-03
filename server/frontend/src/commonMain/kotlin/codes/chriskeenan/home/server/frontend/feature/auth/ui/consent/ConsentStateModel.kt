package codes.chriskeenan.home.server.frontend.feature.auth.ui.consent

import androidx.compose.runtime.Immutable
import codes.chriskeenan.home.server.frontend.feature.auth.ui.consent.model.ClientStateModel
import codes.chriskeenan.home.server.frontend.feature.auth.ui.consent.model.MultipleAuthorizedChoiceStateModel

@Immutable
internal data class ConsentStateModel(
    val client: ClientStateModel? = null,
    val scopes: MultipleAuthorizedChoiceStateModel<String> = MultipleAuthorizedChoiceStateModel(),
    val resources: MultipleAuthorizedChoiceStateModel<String> = MultipleAuthorizedChoiceStateModel(),
    val isLoading: Boolean = false,
    val isConsenting: Boolean = false,
    val errorMessage: String? = null
)

internal val ConsentStateModel.isAccountActionsEnabled: Boolean
    inline get() = !this.isLoading && !this.isConsenting

internal val ConsentStateModel.isConsentActionEnabled: Boolean
    inline get() = !this.isLoading && !this.isConsenting

internal val ConsentStateModel.showLoadingIndicator: Boolean
    inline get() = isLoading || isConsenting