package codes.chriskeenan.home.client.app.shared.permission


/**
 * Represents the result of requesting permissions for the user via the [PermissionRequestLauncher].
 *
 * @param [permissions] A [Map] of [Permission] keys and [Boolean] values. A value of `true` indicates the permission
 * was granted, where a value of `false` indicates the permission was denied.
 */
public data class PermissionRequestLauncherResult public constructor(
    public val permissions: Map<Permission, Boolean> = emptyMap()
)

/**
 * Retrieves the [Set] of the granted [Permission]s.
 */
public val PermissionRequestLauncherResult.grantedPermissions: Set<Permission>
    inline get() = this.permissions.filter { entry -> entry.value }.keys

/**
 * Retrieves the [Set] of the denied [Permission]s.
 */
public val PermissionRequestLauncherResult.deniedPermissions: Set<Permission>
    inline get() = this.permissions.filter { entry -> !entry.value }.keys

/**
 * Determines if all the requested permissions have been granted.
 */
@Suppress("NOTHING_TO_INLINE")
public inline fun PermissionRequestLauncherResult.isGranted(): Boolean =
    this.permissions.all { entry -> entry.value }