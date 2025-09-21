package codes.chriskeenan.home.server.backend.feature.users.domain.repository

import codes.chriskeenan.home.server.backend.feature.users.domain.model.UserInvitation
import codes.chriskeenan.home.server.backend.feature.users.domain.model.UserInvitationPage
import codes.chriskeenan.home.shared.contract.pagination.Cursor
import codes.chriskeenan.home.shared.contract.pagination.Direction

public interface UserInvitationRepository {

    public suspend fun count(): Long

    public suspend fun get(id: String): UserInvitation?

    public suspend fun getPage(
        cursor: Cursor? = null,
        direction: Direction = Direction.After,
        count: UInt = 25u,
    ): UserInvitationPage

    public suspend fun create(invitation: UserInvitation): UserInvitation

    public suspend fun update(invitation: UserInvitation): UserInvitation?

    public suspend fun delete(id: String): Boolean

    public companion object
}