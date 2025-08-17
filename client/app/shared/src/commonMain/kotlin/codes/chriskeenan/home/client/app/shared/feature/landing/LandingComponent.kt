package codes.chriskeenan.home.client.app.shared.feature.landing

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import codes.chriskeenan.home.client.app.shared.di.ApplicationComponent
import codes.chriskeenan.home.client.app.shared.di.FeatureComponent
import codes.chriskeenan.home.client.app.shared.di.LocalApplicationComponent
import codes.chriskeenan.home.client.app.shared.di.LocalPresentationComponent
import codes.chriskeenan.home.client.app.shared.di.PresentationComponent
import me.tatarka.inject.annotations.Component
import me.tatarka.inject.annotations.Provides

@Component
internal abstract class LandingComponent internal constructor(
    @Component val applicationComponent: ApplicationComponent,
    @Component val presentationComponent: PresentationComponent,
    @get:Provides val navController: NavHostController
) : FeatureComponent<LandingViewModel.Factory>() {

    companion object
}

internal expect fun LandingComponent.Companion.create(
    applicationComponent: ApplicationComponent,
    presentationComponent: PresentationComponent,
    navController: NavHostController
): LandingComponent

@Composable
internal fun rememberLandingComponent(
    navController: NavHostController,
): LandingComponent {
    val applicationComponent = LocalApplicationComponent.current
    val presentationComponent = LocalPresentationComponent.current

    return remember(applicationComponent, presentationComponent, navController) {
        LandingComponent.create(
            applicationComponent = applicationComponent,
            presentationComponent = presentationComponent,
            navController = navController,
        )
    }
}