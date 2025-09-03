package codes.chriskeenan.home.server.frontend.feature.auth.ui.signin

import androidx.navigation.NavHostController
import codes.chriskeenan.home.server.frontend.di.FrontendApplicationComponent

internal actual fun SignInComponent.Companion.create(
    applicationComponent: FrontendApplicationComponent,
    navController: NavHostController
): SignInComponent = SignInComponent::class.create(
    applicationComponent = applicationComponent,
    navController = navController,
)