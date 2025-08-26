package codes.chriskeenan.home.client.app.shared.feature.landing

import androidx.compose.ui.text.input.TextFieldValue
import androidx.navigation.NavHostController
import codes.chriskeenan.home.client.app.shared.camera.CameraSettings
import codes.chriskeenan.home.client.app.shared.feature.landing.domain.HostNameValidator
import codes.chriskeenan.home.client.app.shared.feature.main.MainDestination
import codes.chriskeenan.home.client.app.shared.feature.scanning.ScanningDestination
import codes.chriskeenan.home.client.app.shared.permission.Camera
import codes.chriskeenan.home.client.app.shared.permission.Permission
import codes.chriskeenan.home.client.app.shared.permission.PermissionManager
import codes.chriskeenan.home.client.app.shared.permission.PermissionRationaleDialogStateModel
import codes.chriskeenan.home.client.app.shared.permission.contains
import codes.chriskeenan.home.client.app.shared.permission.get
import codes.chriskeenan.home.client.app.shared.permission.request
import codes.chriskeenan.home.client.app.shared.ui.model.TextFieldStateModel
import codes.chriskeenan.home.client.app.shared.util.Uri
import codes.chriskeenan.home.client.app.shared.util.validation.isValid
import com.kodetools.statex.viewmodel.ViewModel
import kotlinx.coroutines.launch
import me.tatarka.inject.annotations.Inject

internal class LandingViewModel internal constructor(
    private val navController: NavHostController,
    private val permissionManager: PermissionManager,
    private val cameraSettings: CameraSettings
) : ViewModel<LandingStateModel>(
    initialStateValue = LandingStateModel(
        isLoading = true
    )
) {

    fun load() {
        viewModelScope.launch {
            // TODO: Load the default host name from either query parameters or local DNS
            uiState.mutable.update {
                it.copy(isLoading = false)
            }
        }
    }

    fun updateHost(host: TextFieldValue) {
        viewModelScope.launch {
            val isValid = HostNameValidator.isValid(host.text)
            uiState.mutable.update { current ->
                current.copy(
                    host = TextFieldStateModel(
                        value = host,
                        supporting = if (isValid) "Invalid host" else null,
                        isError = isValid,
                    )
                )
            }
        }
    }

    fun scanQrCode() {
        viewModelScope.launch {
            if (permissionManager.contains(Permission.Camera)) {
                navController.navigate(ScanningDestination)
            } else if (cameraSettings.requestedCameraPermission.get() == true) {
                uiState.mutable.update { current ->
                    // If we have already requested permission, and the should show rationale is
                    // false, then we have been permanently blocked from requesting, so in that
                    // case just show the dialog with the option to open settings.
                    current.copy(
                        cameraPermissionRationaleDialogState = PermissionRationaleDialogStateModel(
                            title = "Grant access to the camera to continue.",
                            message = "Access to the camera is required to scan your home base QR code.",
                            permanentlyDeclined = !permissionManager.get(
                                Permission.Camera
                            ).first().granted
                        )
                    )
                }
            } else {
                permissionManager.request(Permission.Camera)
                cameraSettings.requestedCameraPermission.set(true)
            }
        }
    }

    fun requestCameraPermission() {
        viewModelScope.launch {
            if (permissionManager.contains(Permission.Camera)) {
                navController.navigate(ScanningDestination)
            } else if (cameraSettings.requestedCameraPermission.get() == true && !permissionManager.get(
                    Permission.Camera
                ).first().shouldShowRationale
            ) {
                // We can't request permissions again so open settings
                // TODO: Open settings
            } else {
                permissionManager.request(Permission.Camera)
                cameraSettings.requestedCameraPermission.set(true)
            }
        }
    }

    fun login() {
        // TODO: Save host and navigate to auth screen
        navController.navigate(MainDestination)
    }

    class Factory @Inject constructor(
        private val navController: NavHostController,
        private val permissionManager: PermissionManager,
        private val cameraSettings: CameraSettings,
    ) {
        fun create(): LandingViewModel = LandingViewModel(
            navController = navController,
            permissionManager = permissionManager,
            cameraSettings = cameraSettings,
        )
    }
}