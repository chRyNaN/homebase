package codes.chriskeenan.home.client.app.shared.feature.sticky.ui.detail

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import codes.chriskeenan.home.client.app.shared.di.LocalFeatureComponent
import codes.chriskeenan.home.client.app.shared.navigation.LocalNavController

public fun NavGraphBuilder.stickyNoteDetail() {
    composable<StickyNoteDetailDestination> {
        val navController = LocalNavController.current
        val featureComponent = rememberStickyNoteDetailComponent(
            navController = navController,
        )

        CompositionLocalProvider(LocalFeatureComponent provides featureComponent) {
            StickyNoteDetailRoute(
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}