package codes.chriskeenan.home.client.app.shared.feature.list

import androidx.navigation.NavHostController
import codes.chriskeenan.home.client.app.shared.di.ApplicationComponent
import codes.chriskeenan.home.client.app.shared.di.PresentationComponent
import codes.chriskeenan.home.client.app.shared.feature.auth.create

internal actual fun ListComponent.Companion.create(
    applicationComponent: ApplicationComponent,
    presentationComponent: PresentationComponent,
    navController: NavHostController
): ListComponent = ListComponent::class.create(
    applicationComponent = applicationComponent,
    presentationComponent = presentationComponent,
    navController = navController
)