package codes.chriskeenan.home.client.app.shared

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import codes.chriskeenan.home.client.app.shared.di.ApplicationComponent
import codes.chriskeenan.home.client.app.shared.di.LocalApplicationComponent
import codes.chriskeenan.home.client.app.shared.di.LocalPresentationComponent
import codes.chriskeenan.home.client.app.shared.di.PresentationComponent
import codes.chriskeenan.home.client.app.shared.feature.root.ApplicationRoot

@Composable
public fun App(
    applicationComponent: ApplicationComponent,
    presentationComponent: PresentationComponent,
    modifier: Modifier = Modifier
) {
    CompositionLocalProvider(
        LocalApplicationComponent provides applicationComponent,
        LocalPresentationComponent provides presentationComponent,
    ) {
        ApplicationRoot(
            modifier = Modifier.fillMaxSize(),
        )
    }
}