package codes.chriskeenan.home.server.backend.feature.authorization

import codes.chriskeenan.home.server.backend.app.config.feature.BackendFeatureConfig
import codes.chriskeenan.home.server.backend.core.api.model.ApiVersion
import codes.chriskeenan.home.server.backend.feature.BackendFeature
import codes.chriskeenan.home.server.backend.feature.authorization.domain.service.AuthorizationService
import io.ktor.server.routing.Routing
import me.tatarka.inject.annotations.Inject
import kotlin.reflect.KClass

internal class AuthorizationFeature @Inject internal constructor(
    internal val authorizationService: AuthorizationService,
) : BackendFeature {

    override val name: String = "Authorization"

    override fun <Config : BackendFeatureConfig> supportsConfiguration(configurationClass: KClass<Config>): Boolean =
        false

    override fun Routing.installApi(version: ApiVersion) {
    }
}