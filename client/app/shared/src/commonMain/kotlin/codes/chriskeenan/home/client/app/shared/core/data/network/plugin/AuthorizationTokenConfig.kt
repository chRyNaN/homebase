package codes.chriskeenan.home.client.app.shared.core.data.network.plugin

import codes.chriskeenan.home.client.app.shared.core.data.network.AuthorizationTokenProvider
import codes.chriskeenan.home.client.app.shared.core.data.network.annotation.AuthRequired
import de.jensklingenberg.ktorfit.annotations
import io.ktor.client.plugins.api.ClientPlugin
import io.ktor.client.plugins.api.createClientPlugin

public val AuthorizationToken: ClientPlugin<AuthorizationTokenConfig> =
    createClientPlugin("AuthorizationToken", ::AuthorizationTokenConfig) {
        onRequest { request, _ ->
            val auth = request.annotations.filterIsInstance<AuthRequired>().firstOrNull() ?: return@onRequest
            val token = this@createClientPlugin.pluginConfig.provider.get()

            if (!auth.optional && token.isNullOrBlank()) {
                throw IllegalStateException("Unauthorized")
            }

            if (!token.isNullOrBlank()) {
                request.headers.append("Authorization", "Bearer $token")
            }
        }
    }

public class AuthorizationTokenConfig {

    public lateinit var provider: AuthorizationTokenProvider
}