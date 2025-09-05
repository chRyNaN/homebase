package codes.chriskeenan.home.server.backend.feature.users.data.api.mapper

import codes.chriskeenan.home.server.backend.feature.users.data.api.model.UserContactDetailsDto
import codes.chriskeenan.home.server.backend.feature.users.data.model.UserContactDetails

public fun UserContactDetailsDto.toUserContactDetails(): UserContactDetails = UserContactDetails(
    email = this.email,
    phoneNumber = this.phoneNumber,
)

public fun UserContactDetails.toUserContactDetailsDto(): UserContactDetailsDto = UserContactDetailsDto(
    email = this.email,
    phoneNumber = this.phoneNumber,
)