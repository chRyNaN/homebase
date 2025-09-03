package codes.chriskeenan.home.server.frontend.feature.auth.ui.verify

import androidx.navigation.NavHostController
import codes.chriskeenan.home.server.frontend.di.FrontendApplicationComponent

internal actual fun VerifyComponent.Companion.create(
    applicationComponent: FrontendApplicationComponent,
    navController: NavHostController
): VerifyComponent = VerifyComponent::class.create(
    applicationComponent = applicationComponent,
    navController = navController,
)