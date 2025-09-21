package codes.chriskeenan.home.server.backend.feature.users.domain.repository

import codes.chriskeenan.home.server.backend.feature.users.domain.model.UserAccessRequest
import codes.chriskeenan.home.server.backend.feature.users.domain.model.UserAccessRequestPage
import codes.chriskeenan.home.shared.contract.pagination.Cursor
import codes.chriskeenan.home.shared.contract.pagination.Direction

public interface UserAccessRequestRepository {

    public suspend fun count(): Long

    public suspend fun get(id: String): UserAccessRequest?

    public suspend fun getPage(
        cursor: Cursor? = null,
        direction: Direction = Direction.After,
        count: UInt = 25u,
    ): UserAccessRequestPage

    public suspend fun create(request: UserAccessRequest): UserAccessRequest

    public suspend fun update(request: UserAccessRequest): UserAccessRequest?

    public suspend fun delete(id: String): Boolean

    public companion object
}