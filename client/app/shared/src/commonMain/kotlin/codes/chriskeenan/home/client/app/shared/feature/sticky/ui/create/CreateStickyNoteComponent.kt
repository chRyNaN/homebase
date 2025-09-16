package codes.chriskeenan.home.client.app.shared.feature.sticky.ui.create

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import codes.chriskeenan.home.client.app.shared.di.ApplicationComponent
import codes.chriskeenan.home.client.app.shared.di.FeatureComponent
import codes.chriskeenan.home.client.app.shared.di.LocalApplicationComponent
import codes.chriskeenan.home.client.app.shared.di.LocalPresentationComponent
import codes.chriskeenan.home.client.app.shared.di.PresentationComponent
import me.tatarka.inject.annotations.Component
import me.tatarka.inject.annotations.Provides

@Component
internal abstract class CreateStickyNoteComponent internal constructor(
    @Component val applicationComponent: ApplicationComponent,
    @Component val presentationComponent: PresentationComponent,
    @get:Provides val navController: NavHostController
) : FeatureComponent<CreateStickyNoteViewModel.Factory>() {

    companion object
}

internal expect fun CreateStickyNoteComponent.Companion.create(
    applicationComponent: ApplicationComponent,
    presentationComponent: PresentationComponent,
    navController: NavHostController
): CreateStickyNoteComponent

@Composable
internal fun rememberCreateStickyNoteComponent(
    navController: NavHostController,
): CreateStickyNoteComponent {
    val applicationComponent = LocalApplicationComponent.current
    val presentationComponent = LocalPresentationComponent.current

    return remember(applicationComponent, presentationComponent, navController) {
        CreateStickyNoteComponent.create(
            applicationComponent = applicationComponent,
            presentationComponent = presentationComponent,
            navController = navController,
        )
    }
}