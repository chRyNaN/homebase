package codes.chriskeenan.home.server.backend.feature.users.api.mapper

import codes.chriskeenan.home.server.backend.feature.users.data.api.model.UserContactDetailsDto
import codes.chriskeenan.home.server.backend.feature.users.domain.model.UserContactDetails

public fun UserContactDetailsDto.toUserContactDetails(): UserContactDetails = UserContactDetails(
    email = this.email,
    phoneNumber = this.phoneNumber,
)

public fun UserContactDetails.toUserContactDetailsDto(): UserContactDetailsDto = UserContactDetailsDto(
    email = this.email,
    phoneNumber = this.phoneNumber,
)