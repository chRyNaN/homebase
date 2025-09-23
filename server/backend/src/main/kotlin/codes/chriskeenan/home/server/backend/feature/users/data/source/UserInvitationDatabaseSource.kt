package codes.chriskeenan.home.server.backend.feature.users.data.source

import codes.chriskeenan.home.server.backend.feature.users.data.db.UsersDatabaseManager
import codes.chriskeenan.home.server.backend.feature.users.domain.model.UserInvitation
import codes.chriskeenan.home.server.backend.feature.users.domain.model.UserInvitationPage
import codes.chriskeenan.home.server.backend.feature.users.domain.repository.UserInvitationRepository
import codes.chriskeenan.home.shared.contract.pagination.Cursor
import codes.chriskeenan.home.shared.contract.pagination.Direction
import me.tatarka.inject.annotations.Inject

internal class UserInvitationDatabaseSource @Inject internal constructor(
    private val usersDatabaseManager: UsersDatabaseManager,
) : UserInvitationRepository {

    override suspend fun count(): Long {
        TODO("Not yet implemented")
    }

    override suspend fun get(id: String): UserInvitation? {
        TODO("Not yet implemented")
    }

    override suspend fun getPage(
        cursor: Cursor?,
        direction: Direction,
        count: UInt
    ): UserInvitationPage {
        TODO("Not yet implemented")
    }

    override suspend fun create(invitation: UserInvitation): UserInvitation {
        TODO("Not yet implemented")
    }

    override suspend fun update(invitation: UserInvitation): UserInvitation? {
        TODO("Not yet implemented")
    }

    override suspend fun delete(id: String): Boolean {
        TODO("Not yet implemented")
    }
}