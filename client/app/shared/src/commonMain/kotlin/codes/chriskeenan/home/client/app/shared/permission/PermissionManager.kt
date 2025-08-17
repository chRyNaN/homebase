package codes.chriskeenan.home.client.app.shared.permission

public expect interface PermissionManager {

    public suspend fun contains(permissions: List<Permission>): Boolean

    public suspend fun get(permissions: List<Permission>): List<PermissionInfo>

    public suspend fun request(permissions: List<Permission>): PermissionResult

    public companion object
}

public suspend inline fun PermissionManager.contains(vararg permissions: Permission): Boolean =
    this.contains(permissions.toList())

public suspend inline fun PermissionManager.get(vararg permissions: Permission): List<PermissionInfo> =
    this.get(permissions.toList())

public suspend inline fun PermissionManager.request(vararg permissions: Permission): PermissionResult =
    this.request(permissions.toList())