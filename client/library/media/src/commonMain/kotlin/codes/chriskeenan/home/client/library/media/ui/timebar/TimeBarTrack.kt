package codes.chriskeenan.home.client.library.media.ui.timebar

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.LayoutDirection
import kotlin.math.floor
import kotlin.math.max
import kotlin.math.min
import kotlin.math.round

@Composable
@Suppress("SameParameterValue")
internal fun TimeBarTrack(
    modifier: Modifier,
    defaultColor: Color,
    activeColor: Color,
    bufferedColor: Color,
    positionFractionStart: Float,
    positionFractionEnd: Float,
    bufferedPositionEnd: Float,
    thumbPx: Float,
    trackStrokeWidthPx: Float,
    bufferedStrokeWidthPx: Float = trackStrokeWidthPx,
) {
    Canvas(modifier) {
        val isRtl = layoutDirection == LayoutDirection.Rtl
        val left = Offset(thumbPx, center.y)
        val right = Offset(size.width - thumbPx, center.y)
        val start = if (isRtl) right else left
        val end = if (isRtl) left else right

        val trackLen = end.x - start.x
        if (trackLen <= 0f) return@Canvas

        // Clamp inputs to [0, 1] and ensure ordering
        val clampedStart = positionFractionStart.coerceIn(0f, 1f)
        val clampedActiveEnd = positionFractionEnd.coerceIn(0f, 1f)
        val clampedBufferedEnd = bufferedPositionEnd.coerceIn(0f, 1f)

        val activeStartX = start.x + trackLen * min(clampedStart, clampedActiveEnd)
        val activeEndX = start.x + trackLen * max(clampedStart, clampedActiveEnd)

        val bufferedEndX = start.x + trackLen * max(clampedStart, clampedBufferedEnd)

        val yDefault = snapY(center.y, trackStrokeWidthPx)
        val yBuffered = snapY(center.y, bufferedStrokeWidthPx)
        val yActive = yDefault // keep the same baseline for overlap

        // Default track
        drawLine(
            color = defaultColor,
            start = Offset(start.x, yDefault),
            end = Offset(end.x, yDefault),
            strokeWidth = trackStrokeWidthPx,
            cap = StrokeCap.Round
        )

        // Buffered track (from active start to buffered end)
        if (bufferedEndX > activeStartX) {
            drawLine(
                color = bufferedColor,
                start = Offset(activeStartX, yBuffered),
                end = Offset(bufferedEndX, yBuffered),
                strokeWidth = bufferedStrokeWidthPx,
                cap = StrokeCap.Round
            )
        }

        // Active track
        if (activeEndX > activeStartX) {
            drawLine(
                color = activeColor,
                start = Offset(activeStartX, yActive),
                end = Offset(activeEndX, yActive),
                strokeWidth = trackStrokeWidthPx,
                cap = StrokeCap.Round
            )
        }
    }
}

private fun snapY(y: Float, strokeWidthPx: Float): Float {
    // For crisp lines: if stroke width is odd-ish, snap to half-pixel
    val isOdd = (strokeWidthPx % 2f) != 0f

    return if (isOdd) floor(y) + 0.5f else round(y)
}