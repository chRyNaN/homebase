package codes.chriskeenan.home.client.app.shared.permission

public data class PermissionResult public constructor(
    public val permissions: List<PermissionInfo> = emptyList()
) : Map<Permission, PermissionInfo> by permissions.associateBy(PermissionInfo::permission)