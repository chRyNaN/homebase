package codes.chriskeenan.home.client.app.shared.feature.butler

import androidx.navigation.NavHostController
import codes.chriskeenan.home.client.app.shared.di.ApplicationComponent
import codes.chriskeenan.home.client.app.shared.di.PresentationComponent
import codes.chriskeenan.home.client.app.shared.feature.auth.create

internal actual fun ButlerComponent.Companion.create(
    applicationComponent: ApplicationComponent,
    presentationComponent: PresentationComponent,
    navController: NavHostController
): ButlerComponent = ButlerComponent::class.create(
    applicationComponent = applicationComponent,
    presentationComponent = presentationComponent,
    navController = navController
)