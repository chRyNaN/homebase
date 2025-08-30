package codes.chriskeenan.home.server.backend.feature.adguard.data.model

import kotlinx.serialization.Serializable

@JvmInline
@Serializable
public value class FilterReason public constructor(
    public val value: String
) {

    public companion object {

        public val FilteredBlackList: FilterReason = FilterReason(value = "FilteredBlackList")
        public val FilteredSafeBrowsing: FilterReason = FilterReason(value = "FilteredSafeBrowsing")
        public val FilteredParental: FilterReason = FilterReason(value = "FilteredParental")
        public val FilteredBlockedService: FilterReason = FilterReason(value = "FilteredBlockedService")
        public val FilteredInvalid: FilterReason = FilterReason(value = "FilteredInvalid")
        public val NotFilteredNotFound: FilterReason = FilterReason(value = "NotFilteredNotFound")
        public val NotFilteredWhiteList: FilterReason = FilterReason(value = "NotFilteredWhiteList")
        public val NotFilteredError: FilterReason = FilterReason(value = "NotFilteredError")
    }
}