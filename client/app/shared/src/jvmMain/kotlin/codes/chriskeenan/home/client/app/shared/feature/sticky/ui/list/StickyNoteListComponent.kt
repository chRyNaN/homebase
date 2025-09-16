package codes.chriskeenan.home.client.app.shared.feature.sticky.ui.list

import androidx.navigation.NavHostController
import codes.chriskeenan.home.client.app.shared.di.ApplicationComponent
import codes.chriskeenan.home.client.app.shared.di.PresentationComponent

internal actual fun StickyNoteListComponent.Companion.create(
    applicationComponent: ApplicationComponent,
    presentationComponent: PresentationComponent,
    navController: NavHostController
): StickyNoteListComponent = StickyNoteListComponent::class.create(
    applicationComponent = applicationComponent,
    presentationComponent = presentationComponent,
    navController = navController
)