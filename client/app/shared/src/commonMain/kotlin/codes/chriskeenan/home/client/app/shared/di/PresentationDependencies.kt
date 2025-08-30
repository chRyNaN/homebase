package codes.chriskeenan.home.client.app.shared.di

import androidx.compose.ui.platform.UriHandler
import codes.chriskeenan.home.client.app.shared.permission.PermissionManager
import codes.chriskeenan.home.client.app.shared.util.PresentationCoroutineScope

public expect interface PresentationDependencies : Dependencies {

    public val uriHandler: UriHandler
    public val presentationCoroutineScope: PresentationCoroutineScope
    public val permissionManager: PermissionManager

    public companion object
}