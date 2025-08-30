package codes.chriskeenan.home.server.frontend.feature.landing

import androidx.navigation.NavHostController
import codes.chriskeenan.home.server.frontend.di.FrontendApplicationComponent

internal actual fun LandingComponent.Companion.create(
    applicationComponent: FrontendApplicationComponent,
    navController: NavHostController
): LandingComponent = LandingComponent::class.create(
    applicationComponent = applicationComponent,
    navController = navController,
)