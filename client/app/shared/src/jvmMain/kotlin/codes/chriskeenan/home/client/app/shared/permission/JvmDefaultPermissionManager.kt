package codes.chriskeenan.home.client.app.shared.permission

public operator fun PermissionManager.Companion.invoke(): PermissionManager =
    JvmDefaultPermissionManager()

// JVM/Desktop doesn't have the concept of OS permissions. So we always default to all permissions are granted.
internal class JvmDefaultPermissionManager internal constructor() : PermissionManager {

    override suspend fun contains(permissions: List<Permission>): Boolean = true

    override suspend fun get(permissions: List<Permission>): List<PermissionInfo> = emptyList()

    override suspend fun request(permissions: List<Permission>): PermissionResult =
        PermissionResult(permissions = permissions.map {
            PermissionInfo(
                permission = it,
                granted = true
            )
        })
}