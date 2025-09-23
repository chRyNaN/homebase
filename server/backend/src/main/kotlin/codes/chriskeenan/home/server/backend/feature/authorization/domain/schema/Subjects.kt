package codes.chriskeenan.home.server.backend.feature.authorization.domain.schema

import codes.chriskeenan.home.server.backend.feature.authentication.api.plugin.HomeBasePrincipal
import codes.chriskeenan.home.server.backend.feature.authorization.domain.exception.UnauthorizedException
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.ObjectId
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.Subject
import io.ktor.server.auth.principal
import io.ktor.server.routing.RoutingContext

@Throws(UnauthorizedException::class)
public fun RoutingContext.currentUser(): Subject.Concrete {
    val principal = this.call.principal<HomeBasePrincipal>()
        ?: throw UnauthorizedException("No principal found for current user.")

    val userId = principal.userId
        ?: throw UnauthorizedException("No user identifier found for current user.")

    return Subject(
        namespace = User,
        objectId = ObjectId(value = userId),
    )
}