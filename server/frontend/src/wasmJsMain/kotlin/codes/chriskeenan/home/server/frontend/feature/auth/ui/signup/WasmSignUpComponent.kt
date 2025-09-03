package codes.chriskeenan.home.server.frontend.feature.auth.ui.signup

import androidx.navigation.NavHostController
import codes.chriskeenan.home.server.frontend.di.FrontendApplicationComponent

internal actual fun SignUpComponent.Companion.create(
    applicationComponent: FrontendApplicationComponent,
    navController: NavHostController
): SignUpComponent = SignUpComponent::class.create(
    applicationComponent = applicationComponent,
    navController = navController,
)