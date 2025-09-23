package codes.chriskeenan.home.server.backend.feature.authorization

import codes.chriskeenan.home.server.backend.core.api.model.ApiVersion
import codes.chriskeenan.home.server.backend.feature.BackendFeature
import io.ktor.server.routing.Routing
import me.tatarka.inject.annotations.Inject

internal class AuthorizationFeature @Inject internal constructor(

) : BackendFeature {

    override val name: String = "Authorization"

    override fun Routing.installApi(version: ApiVersion) {
    }
}