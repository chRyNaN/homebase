package codes.chriskeenan.home.client.app.shared.feature.settings

import androidx.navigation.NavHostController
import codes.chriskeenan.home.client.app.shared.di.ApplicationComponent
import codes.chriskeenan.home.client.app.shared.di.PresentationComponent
import codes.chriskeenan.home.client.app.shared.feature.auth.create

internal actual fun SettingsComponent.Companion.create(
    applicationComponent: ApplicationComponent,
    presentationComponent: PresentationComponent,
    navController: NavHostController
): SettingsComponent = SettingsComponent::class.create(
    applicationComponent = applicationComponent,
    presentationComponent = presentationComponent,
    navController = navController
)