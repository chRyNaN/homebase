package codes.chriskeenan.home.client.app.shared.feature.member.detail

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import codes.chriskeenan.home.client.app.shared.di.LocalFeatureComponent
import codes.chriskeenan.home.client.app.shared.navigation.LocalNavController

public fun NavGraphBuilder.memberDetail() {
    composable<MemberDetailDestination> {
        val navController = LocalNavController.current
        val featureComponent = rememberMemberDetailComponent(
            navController = navController,
        )

        CompositionLocalProvider(LocalFeatureComponent provides featureComponent) {
            MemberDetailRoute(
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}