package codes.chriskeenan.home.server.frontend.feature.auth

import androidx.navigation.NavHostController
import codes.chriskeenan.home.server.frontend.di.FrontendApplicationComponent

internal actual fun AuthComponent.Companion.create(
    applicationComponent: FrontendApplicationComponent,
    navController: NavHostController
): AuthComponent = AuthComponent::class.create(
    applicationComponent = applicationComponent,
    navController = navController,
)