package codes.chriskeenan.home.client.app.shared.feature.landing

import androidx.navigation.NavHostController
import codes.chriskeenan.home.client.app.shared.di.ApplicationComponent
import codes.chriskeenan.home.client.app.shared.di.PresentationComponent

internal actual fun LandingComponent.Companion.create(
    applicationComponent: ApplicationComponent,
    presentationComponent: PresentationComponent,
    navController: NavHostController
): LandingComponent = LandingComponent::class.create(
    applicationComponent = applicationComponent,
    presentationComponent = presentationComponent,
    navController = navController
)