package codes.chriskeenan.home.client.app.android.activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.FragmentActivity
import codes.chriskeenan.home.client.app.android.HomeApplication
import codes.chriskeenan.home.client.app.shared.di.ApplicationComponent
import codes.chriskeenan.home.client.app.shared.permission.Permission
import codes.chriskeenan.home.client.app.shared.permission.PermissionRequestLauncher
import codes.chriskeenan.home.client.app.shared.permission.PermissionRequestLauncherResult
import kotlinx.coroutines.CancellableContinuation
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

public abstract class BaseActivity : FragmentActivity(),
    PermissionRequestLauncher {

    protected val applicationComponent: ApplicationComponent
        get() = (this.applicationContext as HomeApplication).applicationComponent

    protected open val isEdgeToEdgeEnabled: Boolean = false

    private var permissionContinuation: CancellableContinuation<PermissionRequestLauncherResult>? = null

    private val launcher: ActivityResultLauncher<Array<String>> =
        registerForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions()
        ) { permissionResultMap ->
            val result = PermissionRequestLauncherResult(
                permissions = permissionResultMap.mapKeys { entry -> Permission(value = entry.key) }
            )

            permissionContinuation?.resume(result)
            permissionContinuation = null
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        if (isEdgeToEdgeEnabled) {
            // According to the documentation, this should be enabled here to set up edge-to-edge with the default style.
            enableEdgeToEdge()
        }

        super.onCreate(savedInstanceState)
    }

    override suspend fun launch(permissions: List<Permission>): PermissionRequestLauncherResult {
        if (permissions.isEmpty()) return PermissionRequestLauncherResult()

        return suspendCancellableCoroutine { continuation ->
            permissionContinuation = continuation

            launcher.launch(permissions.map { it.value }.toTypedArray())

            continuation.invokeOnCancellation {
                permissionContinuation = null
            }
        }
    }
}