package codes.chriskeenan.home.server.backend.integration.adguard.data.model

import kotlinx.serialization.Serializable

@JvmInline
@Serializable
public value class FilterReason public constructor(
    public val value: String
) {

    public companion object {

        public val FilteredBlackList: codes.chriskeenan.home.server.backend.integration.adguard.data.model.FilterReason =
            codes.chriskeenan.home.server.backend.integration.adguard.data.model.FilterReason(value = "FilteredBlackList")
        public val FilteredSafeBrowsing: codes.chriskeenan.home.server.backend.integration.adguard.data.model.FilterReason =
            codes.chriskeenan.home.server.backend.integration.adguard.data.model.FilterReason(value = "FilteredSafeBrowsing")
        public val FilteredParental: codes.chriskeenan.home.server.backend.integration.adguard.data.model.FilterReason =
            codes.chriskeenan.home.server.backend.integration.adguard.data.model.FilterReason(value = "FilteredParental")
        public val FilteredBlockedService: codes.chriskeenan.home.server.backend.integration.adguard.data.model.FilterReason =
            codes.chriskeenan.home.server.backend.integration.adguard.data.model.FilterReason(value = "FilteredBlockedService")
        public val FilteredInvalid: codes.chriskeenan.home.server.backend.integration.adguard.data.model.FilterReason =
            codes.chriskeenan.home.server.backend.integration.adguard.data.model.FilterReason(value = "FilteredInvalid")
        public val NotFilteredNotFound: codes.chriskeenan.home.server.backend.integration.adguard.data.model.FilterReason =
            codes.chriskeenan.home.server.backend.integration.adguard.data.model.FilterReason(value = "NotFilteredNotFound")
        public val NotFilteredWhiteList: codes.chriskeenan.home.server.backend.integration.adguard.data.model.FilterReason =
            codes.chriskeenan.home.server.backend.integration.adguard.data.model.FilterReason(value = "NotFilteredWhiteList")
        public val NotFilteredError: codes.chriskeenan.home.server.backend.integration.adguard.data.model.FilterReason =
            codes.chriskeenan.home.server.backend.integration.adguard.data.model.FilterReason(value = "NotFilteredError")
    }
}