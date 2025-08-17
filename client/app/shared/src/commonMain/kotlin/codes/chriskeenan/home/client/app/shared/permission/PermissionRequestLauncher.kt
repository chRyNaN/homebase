package codes.chriskeenan.home.client.app.shared.permission

public fun interface PermissionRequestLauncher {

    public suspend fun launch(permissions: List<Permission>): PermissionRequestLauncherResult

    public companion object Companion
}

public suspend inline fun PermissionRequestLauncher.launch(vararg permissions: Permission): PermissionRequestLauncherResult =
    this.launch(permissions.toList())