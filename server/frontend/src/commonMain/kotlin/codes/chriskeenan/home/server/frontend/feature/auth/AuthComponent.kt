package codes.chriskeenan.home.server.frontend.feature.auth

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import codes.chriskeenan.home.server.frontend.di.FrontendApplicationComponent
import codes.chriskeenan.home.server.frontend.di.FrontendFeatureComponent
import codes.chriskeenan.home.server.frontend.di.FrontendFeatureScoped
import codes.chriskeenan.home.server.frontend.di.LocalFrontendApplicationComponent
import me.tatarka.inject.annotations.Component
import me.tatarka.inject.annotations.Provides

@Component
@FrontendFeatureScoped
internal abstract class AuthComponent internal constructor(
    @Component val applicationComponent: FrontendApplicationComponent,
    @get:Provides val navController: NavHostController
) : FrontendFeatureComponent<AuthViewModel.Factory>() {

    companion object
}

internal expect fun AuthComponent.Companion.create(
    applicationComponent: FrontendApplicationComponent,
    navController: NavHostController
): AuthComponent

@Composable
internal fun rememberAuthComponent(
    navController: NavHostController,
): AuthComponent {
    val applicationComponent = LocalFrontendApplicationComponent.current

    return remember(applicationComponent, navController) {
        AuthComponent.create(
            applicationComponent = applicationComponent,
            navController = navController,
        )
    }
}