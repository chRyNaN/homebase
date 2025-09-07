package codes.chriskeenan.home.server.frontend.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController

public interface FrontendDestination {

    public companion object
}

public expect fun FrontendDestination.Companion.startDestination(): FrontendDestination

@Composable
public expect fun ObserveDestinationChangesForPlatform(
    navController: NavHostController,
)