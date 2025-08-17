package codes.chriskeenan.home.client.app.shared.permission

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.ComponentActivity
import androidx.core.content.ContextCompat

public operator fun PermissionManager.Companion.invoke(
    activity: ComponentActivity,
    requester: PermissionRequestLauncher
): PermissionManager = AndroidDefaultPermissionManager(
    activity = activity,
    requester = requester,
)

internal class AndroidDefaultPermissionManager internal constructor(
    private val activity: ComponentActivity,
    private val requester: PermissionRequestLauncher,
) : PermissionManager {

    override suspend fun contains(permissions: List<Permission>): Boolean =
        permissions.all { permission ->
            val value = permission.value

            when {
                value.isBlank() -> true
                value == Manifest.permission.POST_NOTIFICATIONS && Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU -> true
                else -> ContextCompat.checkSelfPermission(
                    activity,
                    value
                ) == PackageManager.PERMISSION_GRANTED
            }
        }

    override suspend fun get(permissions: List<Permission>): List<PermissionInfo> =
        permissions.map { permission ->
            val value = permission.value

            PermissionInfo(
                permission = permission,
                granted = value.isNotBlank() && contains(listOf(permission)),
                shouldShowRationale = when {
                    value.isBlank() -> false
                    else -> activity.shouldShowRequestPermissionRationale(value)
                },
                previouslyRequested = false, // TODO
                permanentlyDeclined = false, // TODO
            )
        }

    override suspend fun request(permissions: List<Permission>): PermissionResult {
        if (permissions.isEmpty()) return PermissionResult()

        val infos = requester.launch(permissions).permissions.map { entry ->
            PermissionInfo(
                permission = entry.key,
                granted = entry.value,
                shouldShowRationale = when {
                    entry.key.value.isBlank() -> false
                    else -> activity.shouldShowRequestPermissionRationale(entry.key.value)
                },
                previouslyRequested = false, // TODO
                permanentlyDeclined = false, // TODO
            )
        }

        return PermissionResult(
            permissions = infos,
        )
    }
}