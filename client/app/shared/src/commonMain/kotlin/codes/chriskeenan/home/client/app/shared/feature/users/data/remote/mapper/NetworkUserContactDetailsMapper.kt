package codes.chriskeenan.home.client.app.shared.feature.users.data.remote.mapper

import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserContactDetails
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkUserContactDetails

public fun NetworkUserContactDetails.toUserContactDetails(): UserContactDetails = UserContactDetails(
    email = this.email,
    phoneNumber = this.phoneNumber
)
