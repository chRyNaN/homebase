package codes.chriskeenan.home.server.backend.feature.users.data.source

import codes.chriskeenan.home.server.backend.feature.users.data.db.UsersDatabaseManager
import codes.chriskeenan.home.server.backend.feature.users.domain.model.UserAccessRequest
import codes.chriskeenan.home.server.backend.feature.users.domain.model.UserAccessRequestPage
import codes.chriskeenan.home.server.backend.feature.users.domain.repository.UserAccessRequestRepository
import codes.chriskeenan.home.shared.contract.pagination.Cursor
import codes.chriskeenan.home.shared.contract.pagination.Direction
import me.tatarka.inject.annotations.Inject

internal class UserAccessRequestDatabaseSource @Inject internal constructor(
    private val usersDatabaseManager: UsersDatabaseManager,
) : UserAccessRequestRepository {

    override suspend fun count(): Long {
        TODO("Not yet implemented")
    }

    override suspend fun get(id: String): UserAccessRequest? {
        TODO("Not yet implemented")
    }

    override suspend fun getPage(
        cursor: Cursor?,
        direction: Direction,
        count: UInt
    ): UserAccessRequestPage {
        TODO("Not yet implemented")
    }

    override suspend fun create(request: UserAccessRequest): UserAccessRequest {
        TODO("Not yet implemented")
    }

    override suspend fun update(request: UserAccessRequest): UserAccessRequest? {
        TODO("Not yet implemented")
    }

    override suspend fun delete(id: String): Boolean {
        TODO("Not yet implemented")
    }
}