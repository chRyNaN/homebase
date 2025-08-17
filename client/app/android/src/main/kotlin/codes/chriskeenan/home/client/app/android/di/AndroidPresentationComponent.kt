package codes.chriskeenan.home.client.app.android.di

import androidx.activity.ComponentActivity
import androidx.compose.ui.platform.UriHandler
import codes.chriskeenan.home.client.app.shared.di.PresentationComponent
import codes.chriskeenan.home.client.app.shared.di.PresentationScoped
import codes.chriskeenan.home.client.app.shared.permission.PermissionManager
import codes.chriskeenan.home.client.app.shared.permission.PermissionRequestLauncher
import codes.chriskeenan.home.client.app.shared.permission.invoke
import codes.chriskeenan.home.client.app.shared.util.ActivityContext
import codes.chriskeenan.home.client.app.shared.util.PresentationCoroutineScope
import me.tatarka.inject.annotations.Component
import me.tatarka.inject.annotations.Provides

@Component
@PresentationScoped
internal abstract class AndroidPresentationComponent internal constructor(
    @get:Provides override val activity: ComponentActivity,
    @get:Provides override val presentationCoroutineScope: PresentationCoroutineScope,
    @get:Provides override val uriHandler: UriHandler,
    @get:Provides internal val permissionRequester: PermissionRequestLauncher,
) : PresentationComponent() {

    @Provides
    @PresentationScoped
    internal fun provideContext(): ActivityContext = activity

    @Provides
    @PresentationScoped
    internal fun providePermissionManager(): PermissionManager = PermissionManager(
        activity = activity,
        requester = permissionRequester
    )
}

internal fun PresentationComponent.Companion.create(
    activity: ComponentActivity,
    presentationCoroutineScope: PresentationCoroutineScope,
    uriHandler: UriHandler,
    permissionRequester: PermissionRequestLauncher
): AndroidPresentationComponent = AndroidPresentationComponent::class.create(
    activity = activity,
    presentationCoroutineScope = presentationCoroutineScope,
    uriHandler = uriHandler,
    permissionRequester = permissionRequester,
)