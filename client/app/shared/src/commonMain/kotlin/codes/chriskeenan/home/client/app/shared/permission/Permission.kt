package codes.chriskeenan.home.client.app.shared.permission

public expect class Permission {

    public companion object
}

public expect val Permission.Companion.PostNotification: Permission
public expect val Permission.Companion.Camera: Permission