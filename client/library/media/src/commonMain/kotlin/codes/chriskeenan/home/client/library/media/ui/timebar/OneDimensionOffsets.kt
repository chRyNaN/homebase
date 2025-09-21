package codes.chriskeenan.home.client.library.media.ui.timebar

import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.Dp

/**
 * Represents associated [Dp] and [Int] pixel offset values for a single dimension.
 */
@Immutable
public data class OneDimensionOffsets public constructor(
    public val pixel: Int,
    public val dp: Dp
)