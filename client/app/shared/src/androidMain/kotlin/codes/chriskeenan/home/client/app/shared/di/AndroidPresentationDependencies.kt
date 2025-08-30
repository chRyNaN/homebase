package codes.chriskeenan.home.client.app.shared.di

import androidx.activity.ComponentActivity
import androidx.compose.ui.platform.UriHandler
import codes.chriskeenan.home.client.app.shared.permission.PermissionManager
import codes.chriskeenan.home.client.app.shared.util.ActivityContext
import codes.chriskeenan.home.client.app.shared.util.PresentationCoroutineScope

public actual interface PresentationDependencies : Dependencies {

    public actual val uriHandler: UriHandler
    public actual val presentationCoroutineScope: PresentationCoroutineScope
    public actual val permissionManager: PermissionManager

    public val activityContext: ActivityContext
    public val activity: ComponentActivity

    public actual companion object
}