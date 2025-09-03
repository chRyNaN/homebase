package codes.chriskeenan.home.server.frontend.feature.auth

import androidx.navigation.NavGraphBuilder
import androidx.navigation.navigation
import codes.chriskeenan.home.server.frontend.feature.auth.ui.consent.consent
import codes.chriskeenan.home.server.frontend.feature.auth.ui.signin.signIn
import codes.chriskeenan.home.server.frontend.feature.auth.ui.signup.signUp
import codes.chriskeenan.home.server.frontend.feature.auth.ui.verify.verify

public fun NavGraphBuilder.auth() {
    navigation<AuthDestination.Graph>(
        startDestination = SignInDestination
    ) {
        signIn()
        signUp()
        verify()
        consent()
    }
}