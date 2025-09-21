package codes.chriskeenan.home.client.library.media.ui.timebar

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds

@Composable
public fun rememberTimeBarState(
    initialStart: Duration = Duration.ZERO,
    initialEnd: Duration,
    initialPosition: Duration = initialStart,
    initialEdge: Duration = initialPosition,
    initialIsLive: Boolean = false,
    constraints: TimeBarConstraints = TimeBarDefaults.constraints()
): TimeBarStateHolder {
    val density = LocalDensity.current
    return remember(
        initialStart,
        initialEnd,
        initialPosition,
        initialEdge,
        initialIsLive,
        constraints,
        density
    ) {
        TimeBarStateHolder(
            initialPosition = initialPosition,
            initialEdge = initialEdge,
            initialStart = initialStart,
            initialEnd = initialEnd,
            initialIsLive = initialIsLive,
            constraints = constraints,
            density = density
        )
    }
}

/**
 * Minimal state holder for a slider-driven TimeBar:
 * - Maps time values to [fraction] and [offset] based on current layout bounds
 * - No drag/gesture logic (handled by Slider)
 */
@Stable
public class TimeBarStateHolder internal constructor(
    initialPosition: Duration,
    initialEdge: Duration = initialPosition,
    initialStart: Duration,
    initialEnd: Duration,
    initialIsLive: Boolean,
    public val constraints: TimeBarConstraints,
    private val density: Density
) {
    // Exposed state
    public val position: androidx.compose.runtime.State<TimeBarPosition> get() = mutablePosition
    public val edge: androidx.compose.runtime.State<TimeBarPosition> get() = mutableEdge
    public val start: androidx.compose.runtime.State<TimeBarPosition> get() = mutableStart
    public val end: androidx.compose.runtime.State<TimeBarPosition> get() = mutableEnd
    public val isLive: androidx.compose.runtime.State<Boolean> get() = mutableIsLive

    // Internal layout state
    private val minContainerWidth = mutableStateOf(1.dp)
    private val maxContainerWidth = mutableStateOf(1.dp)
    private val contentPadding = mutableStateOf(PaddingValues())
    private val mutableTrackWidth = mutableStateOf(1.dp)

    private val mutableIsLive = mutableStateOf(initialIsLive)

    // Backing state for positions
    private val mutablePosition = mutableStateOf(
        calculatePosition(
            value = initialPosition,
            start = initialStart,
            end = initialEnd
        )
    )
    private val mutableEdge = mutableStateOf(
        calculatePosition(
            value = initialEdge,
            start = initialStart,
            end = initialEnd
        )
    )
    private val mutableStart = mutableStateOf(
        calculatePosition(
            value = initialStart,
            start = initialStart,
            end = initialEnd
        )
    )
    private val mutableEnd = mutableStateOf(
        calculatePosition(
            value = initialEnd,
            start = initialStart,
            end = initialEnd
        )
    )

    /**
     * Update the state values. All inputs are clamped to the current start..end window.
     */
    public fun change(
        position: Duration = this.position.value.duration,
        edge: Duration = this.edge.value.duration,
        start: Duration = this.start.value.duration,
        end: Duration = this.end.value.duration,
        isLive: Boolean = this.isLive.value
    ) {
        // Work in milliseconds to avoid min/max for Duration
        val sMs0 = start.inWholeMilliseconds
        val eMs0 = end.inWholeMilliseconds
        val sMs = minOf(sMs0, eMs0)
        val eMs = maxOf(sMs0, eMs0)

        val pMs = position.inWholeMilliseconds.coerceIn(sMs, eMs)
        val edMs = edge.inWholeMilliseconds.coerceIn(sMs, eMs)

        val s = sMs.milliseconds
        val e = eMs.milliseconds
        val p = pMs.milliseconds
        val ed = edMs.milliseconds

        val newStart = calculatePosition(value = s, start = s, end = e)
        val newEnd = calculatePosition(value = e, start = s, end = e)
        val newPos = calculatePosition(value = p, start = s, end = e)
        val newEdge = calculatePosition(value = ed, start = s, end = e)

        mutableStart.value = newStart
        mutableEnd.value = newEnd
        mutablePosition.value = newPos
        mutableEdge.value = newEdge
        mutableIsLive.value = isLive
    }

    /**
     * Should be called by the layout container whenever size/padding changes.
     * Recomputes track width and re-syncs pixel offsets for all positions.
     */
    internal fun updateBounds(
        layoutDirection: LayoutDirection,
        minContainerWidth: Dp = this.minContainerWidth.value,
        maxContainerWidth: Dp = this.maxContainerWidth.value,
        contentPadding: PaddingValues = this.contentPadding.value
    ) {
        this.minContainerWidth.value = minContainerWidth
        this.maxContainerWidth.value = maxContainerWidth
        this.contentPadding.value = contentPadding

        val totalHorizontalPadding = contentPadding.calculateStartPadding(layoutDirection) + contentPadding.calculateRightPadding(layoutDirection)
        val available = maxContainerWidth - totalHorizontalPadding
        val width = (available - (constraints.thumbRadius * 2)).coerceAtLeast(0.dp)
        mutableTrackWidth.value = width.coerceAtLeast(constraints.minTrackWidth)

        // Recompute offsets based on same time-domain values
        change(
            position = position.value.duration,
            edge = edge.value.duration,
            start = start.value.duration,
            end = end.value.duration,
            isLive = isLive.value
        )
    }

    // Convenience APIs

    public fun setWindow(start: Duration, end: Duration) {
        val sMs0 = start.inWholeMilliseconds
        val eMs0 = end.inWholeMilliseconds
        val sMs = minOf(sMs0, eMs0)
        val eMs = maxOf(sMs0, eMs0)
        val s = sMs.milliseconds
        val e = eMs.milliseconds

        change(
            position = position.value.duration.coerceIn(s, e),
            edge = edge.value.duration.coerceIn(s, e),
            start = s,
            end = e,
            isLive = isLive.value
        )
    }

    public fun setPosition(position: Duration) {
        val s = start.value.duration
        val e = end.value.duration
        val pMs = position.inWholeMilliseconds.coerceIn(s.inWholeMilliseconds, e.inWholeMilliseconds)
        change(position = pMs.milliseconds)
    }

    public fun setEdge(edge: Duration) {
        val s = start.value.duration
        val e = end.value.duration
        val edMs = edge.inWholeMilliseconds.coerceIn(s.inWholeMilliseconds, e.inWholeMilliseconds)
        change(edge = edMs.milliseconds)
    }

    public fun setLive(isLive: Boolean) {
        change(isLive = isLive)
    }

    /**
     * Seek using a fraction in [0f, 1f] relative to the current window start..end.
     */
    public fun seekToFraction(fraction: Float) {
        val f = fraction.coerceIn(0f, 1f)
        val sMs = start.value.duration.inWholeMilliseconds
        val eMs = end.value.duration.inWholeMilliseconds
        val posMs = (sMs + (eMs - sMs) * f).toLong()
        change(position = posMs.milliseconds)
    }

    // Map a time value to fraction and pixel offset
    private fun calculatePosition(
        value: Duration,
        start: Duration = this.start.value.duration,
        end: Duration = this.end.value.duration
    ): TimeBarPosition {
        val fraction = calculatePositionFraction(start = start, end = end, position = value)
        val startPadding = contentPadding.value.calculateStartPadding(LayoutDirection.Ltr)
        val dpOffset = startPadding + (mutableTrackWidth.value * fraction)

        return TimeBarPosition(
            duration = value,
            fraction = fraction,
            offset = OneDimensionOffsets(
                dp = dpOffset,
                pixel = with(density) { dpOffset.toPx().toInt() }
            )
        )
    }
}

/* ---------- Helper models and math ---------- */

private fun calculatePositionFraction(
    start: Duration,
    end: Duration,
    position: Duration
): Float {
    val a = start.inWholeMilliseconds
    val b = end.inWholeMilliseconds
    val pos = position.inWholeMilliseconds
    val min = minOf(a, b)
    val max = maxOf(a, b)
    if (max == min) return 0f
    return ((pos - min).toFloat() / (max - min).toFloat()).coerceIn(0f, 1f)
}