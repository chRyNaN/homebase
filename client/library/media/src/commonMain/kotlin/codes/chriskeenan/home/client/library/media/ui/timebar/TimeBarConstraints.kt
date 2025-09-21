package codes.chriskeenan.home.client.library.media.ui.timebar

import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.Dp

@Immutable
public sealed interface TimeBarConstraints {

    public val trackHeight: Dp

    public val minTrackWidth: Dp

    public val thumbRadius: Dp

    public val thumbRippleRadius: Dp

    public companion object
}

@Immutable
internal class TimeBarConstraintsImpl internal constructor(
    override val minTrackWidth: Dp,
    override val trackHeight: Dp,
    override val thumbRadius: Dp,
    override val thumbRippleRadius: Dp
) : TimeBarConstraints