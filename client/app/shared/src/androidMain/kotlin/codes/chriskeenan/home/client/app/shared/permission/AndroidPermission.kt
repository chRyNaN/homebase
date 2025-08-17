package codes.chriskeenan.home.client.app.shared.permission

import android.Manifest
import android.os.Build

public actual class Permission public constructor(
    public val value: String
) {

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Permission) return false

        return value == other.value
    }

    override fun hashCode(): Int = value.hashCode()

    override fun toString(): String = "Permission(value='$value')"

    public actual companion object
}

public actual val Permission.Companion.PostNotification: Permission
    get() = postNotificationSingleton

public actual val Permission.Companion.Camera: Permission
    get() = cameraSingleton

private val postNotificationSingleton = Permission(
    value = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        Manifest.permission.POST_NOTIFICATIONS
    } else {
        ""
    }
)

private val cameraSingleton = Permission(
    value = Manifest.permission.CAMERA
)