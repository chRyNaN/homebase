package codes.chriskeenan.home.client.app.shared.feature.landing

import androidx.compose.runtime.Immutable
import codes.chriskeenan.home.client.app.shared.permission.PermissionRationaleDialogStateModel
import codes.chriskeenan.home.client.app.shared.ui.model.TextFieldStateModel
import codes.chriskeenan.home.client.app.shared.ui.model.isValid

@Immutable
internal data class LandingStateModel(
    val host: TextFieldStateModel = TextFieldStateModel(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val cameraPermissionRationaleDialogState: PermissionRationaleDialogStateModel? = null
)

internal val LandingStateModel.isLogInButtonEnabled: Boolean
    get() = host.isValid && !isLoading

internal val LandingStateModel.isQrButtonEnabled: Boolean
    get() = !isLoading