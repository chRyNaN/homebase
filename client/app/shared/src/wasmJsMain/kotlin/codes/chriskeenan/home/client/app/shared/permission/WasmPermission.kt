package codes.chriskeenan.home.client.app.shared.permission

public actual class Permission public constructor(
    public val value: String
) {

    public actual companion object
}

public actual val Permission.Companion.PostNotification: Permission
    get() = postNotificationSingleton

public actual val Permission.Companion.Camera: Permission
    get() = cameraSingleton

private val postNotificationSingleton = Permission(value = "PostNotification")
private val cameraSingleton = Permission(value = "Camera")