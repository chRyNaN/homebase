package codes.chriskeenan.home.server.frontend.feature.auth.ui.consent

import androidx.navigation.NavHostController
import codes.chriskeenan.home.server.frontend.di.FrontendApplicationComponent

internal actual fun ConsentComponent.Companion.create(
    applicationComponent: FrontendApplicationComponent,
    navController: NavHostController
): ConsentComponent = ConsentComponent::class.create(
    applicationComponent = applicationComponent,
    navController = navController,
)