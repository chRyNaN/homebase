package codes.chriskeenan.home.server.backend.feature.users.domain.model

import codes.chriskeenan.home.shared.contract.pagination.Page
import codes.chriskeenan.home.shared.contract.pagination.PageInfo

public data class UserInvitationPage public constructor(
    public val invitations: List<UserInvitation> = emptyList(),
    public val info: PageInfo = PageInfo(),
) : Page<UserInvitation> {

    override suspend fun get(): List<UserInvitation> = invitations
}