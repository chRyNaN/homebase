package codes.chriskeenan.home.server.backend.feature.users.domain.service

import codes.chriskeenan.home.server.backend.feature.users.domain.model.User
import codes.chriskeenan.home.server.backend.feature.users.domain.model.UserInclude
import codes.chriskeenan.home.server.backend.feature.users.domain.repository.UserAccessRequestRepository
import codes.chriskeenan.home.server.backend.feature.users.domain.repository.UserAliasRepository
import codes.chriskeenan.home.server.backend.feature.users.domain.repository.UserImportantEventRepository
import codes.chriskeenan.home.server.backend.feature.users.domain.repository.UserInvitationRepository
import codes.chriskeenan.home.server.backend.feature.users.domain.repository.UserProfileRepository
import codes.chriskeenan.home.server.backend.feature.users.domain.repository.UserRelationshipRepository
import codes.chriskeenan.home.server.backend.feature.users.domain.repository.UserRepository
import codes.chriskeenan.home.server.backend.feature.users.domain.repository.UserStatusRepository
import codes.chriskeenan.home.server.backend.feature.users.domain.repository.UsernameBlockRuleRepository
import me.tatarka.inject.annotations.Inject

internal class DefaultUserService @Inject internal constructor(
    private val userAccessRequestRepository: UserAccessRequestRepository,
    private val userAliasRepository: UserAliasRepository,
    private val userImportantEventRepository: UserImportantEventRepository,
    private val userInvitationRepository: UserInvitationRepository,
    private val usernameBlockRuleRepository: UsernameBlockRuleRepository,
    private val userProfileRepository: UserProfileRepository,
    private val userRelationshipRepository: UserRelationshipRepository,
    private val userRepository: UserRepository,
    private val userStatusRepository: UserStatusRepository,
) : UserService {

    override suspend fun get(
        id: String,
        includes: Set<UserInclude>
    ): User? {
        TODO("Not yet implemented")
    }
}