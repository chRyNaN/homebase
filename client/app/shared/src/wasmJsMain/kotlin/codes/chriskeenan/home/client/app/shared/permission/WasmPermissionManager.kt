package codes.chriskeenan.home.client.app.shared.permission

public actual interface PermissionManager {

    public actual suspend fun contains(permissions: List<Permission>): Boolean

    public actual suspend fun get(permissions: List<Permission>): List<PermissionInfo>

    public actual suspend fun request(permissions: List<Permission>): PermissionResult

    public actual companion object
}