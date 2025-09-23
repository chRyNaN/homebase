package codes.chriskeenan.home.server.backend.feature.users.di

import codes.chriskeenan.home.server.backend.app.di.component.BackendFeatureComponent
import codes.chriskeenan.home.server.backend.app.di.dependency.BackendApplicationDependencies
import codes.chriskeenan.home.server.backend.app.plugin.applicationDependencies
import codes.chriskeenan.home.server.backend.feature.authorization.di.AuthorizationFeatureComponent
import codes.chriskeenan.home.server.backend.feature.users.UsersFeature
import codes.chriskeenan.home.server.backend.feature.users.data.source.UserAccessRequestDatabaseSource
import codes.chriskeenan.home.server.backend.feature.users.data.source.UserAliasDatabaseSource
import codes.chriskeenan.home.server.backend.feature.users.data.source.UserDatabaseSource
import codes.chriskeenan.home.server.backend.feature.users.data.source.UserImportantEventDatabaseSource
import codes.chriskeenan.home.server.backend.feature.users.data.source.UserProfileDatabaseSource
import codes.chriskeenan.home.server.backend.feature.users.data.source.UserRelationshipDatabaseSource
import codes.chriskeenan.home.server.backend.feature.users.data.source.UserStatusDatabaseSource
import codes.chriskeenan.home.server.backend.feature.users.data.source.UsernameBlockRuleDatabaseSource
import codes.chriskeenan.home.server.backend.feature.users.domain.repository.UserAccessRequestRepository
import codes.chriskeenan.home.server.backend.feature.users.domain.repository.UserAliasRepository
import codes.chriskeenan.home.server.backend.feature.users.domain.repository.UserImportantEventRepository
import codes.chriskeenan.home.server.backend.feature.users.domain.repository.UserProfileRepository
import codes.chriskeenan.home.server.backend.feature.users.domain.repository.UserRelationshipRepository
import codes.chriskeenan.home.server.backend.feature.users.domain.repository.UserRepository
import codes.chriskeenan.home.server.backend.feature.users.domain.repository.UserStatusRepository
import codes.chriskeenan.home.server.backend.feature.users.domain.repository.UsernameBlockRuleRepository
import codes.chriskeenan.home.server.backend.feature.users.domain.service.DefaultUserService
import codes.chriskeenan.home.server.backend.feature.users.domain.service.UserService
import io.ktor.server.application.Application
import me.tatarka.inject.annotations.Component
import me.tatarka.inject.annotations.Provides

@Component
@UsersFeatureScoped
internal abstract class UsersFeatureComponent internal constructor(
    @Component internal val applicationDependencies: BackendApplicationDependencies,
    @Component internal val authorizationFeatureComponent: AuthorizationFeatureComponent,
) : BackendFeatureComponent<UsersFeature>() {

    abstract override val feature: UsersFeature

    @Provides
    @UsersFeatureScoped
    internal fun provideUserAccessRequestRepository(source: UserAccessRequestDatabaseSource): UserAccessRequestRepository =
        source

    @Provides
    @UsersFeatureScoped
    internal fun provideUserAliasRepository(source: UserAliasDatabaseSource): UserAliasRepository =
        source

    @Provides
    @UsersFeatureScoped
    internal fun provideUserRepository(source: UserDatabaseSource): UserRepository =
        source

    @Provides
    @UsersFeatureScoped
    internal fun provideImportantEventRepository(source: UserImportantEventDatabaseSource): UserImportantEventRepository =
        source

    @Provides
    @UsersFeatureScoped
    internal fun provideUsernameBlockRuleRepository(source: UsernameBlockRuleDatabaseSource): UsernameBlockRuleRepository =
        source

    @Provides
    @UsersFeatureScoped
    internal fun provideUserProfileRepository(source: UserProfileDatabaseSource): UserProfileRepository =
        source

    @Provides
    @UsersFeatureScoped
    internal fun provideUserRelationshipRepository(source: UserRelationshipDatabaseSource): UserRelationshipRepository =
        source

    @Provides
    @UsersFeatureScoped
    internal fun provideUserStatusRepository(source: UserStatusDatabaseSource): UserStatusRepository =
        source

    @Provides
    @UsersFeatureScoped
    internal fun provideUserService(service: DefaultUserService): UserService = service

    internal companion object
}

internal fun UsersFeatureComponent.Companion.create(
    application: Application,
    authorizationFeatureComponent: AuthorizationFeatureComponent,
): UsersFeatureComponent = UsersFeatureComponent::class.create(
    applicationDependencies = application.applicationDependencies,
    authorizationFeatureComponent = authorizationFeatureComponent,
)