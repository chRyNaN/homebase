package codes.chriskeenan.home.client.app.shared.feature.notifications

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import codes.chriskeenan.home.client.app.shared.di.ApplicationComponent
import codes.chriskeenan.home.client.app.shared.di.FeatureComponent
import codes.chriskeenan.home.client.app.shared.di.LocalApplicationComponent
import codes.chriskeenan.home.client.app.shared.di.LocalPresentationComponent
import codes.chriskeenan.home.client.app.shared.di.PresentationComponent
import codes.chriskeenan.home.client.app.shared.feature.auth.AuthViewModel
import me.tatarka.inject.annotations.Component
import me.tatarka.inject.annotations.Provides

@Component
internal abstract class NotificationsComponent internal constructor(
    @Component val applicationComponent: ApplicationComponent,
    @Component val presentationComponent: PresentationComponent,
    @get:Provides val navController: NavHostController
) : FeatureComponent<NotificationsViewModel.Factory>() {

    companion object
}

internal expect fun NotificationsComponent.Companion.create(
    applicationComponent: ApplicationComponent,
    presentationComponent: PresentationComponent,
    navController: NavHostController
): NotificationsComponent

@Composable
internal fun rememberNotificationsComponent(
    navController: NavHostController,
): NotificationsComponent {
    val applicationComponent = LocalApplicationComponent.current
    val presentationComponent = LocalPresentationComponent.current

    return remember(applicationComponent, presentationComponent, navController) {
        NotificationsComponent.create(
            applicationComponent = applicationComponent,
            presentationComponent = presentationComponent,
            navController = navController,
        )
    }
}