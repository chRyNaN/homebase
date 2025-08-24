package codes.chriskeenan.home.client.app.shared.feature.calendar.composable

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.rememberScrollableState
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.clickable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import codes.chriskeenan.home.client.app.shared.feature.calendar.api.CalendarDayEvent
import codes.chriskeenan.home.client.app.shared.feature.calendar.api.durationMinutes
import kotlin.math.roundToInt

/**
 * Calendar day view similar to Google/Proton Calendar day timeline.
 * - Vertical scrolling timeline for a single day.
 * - Handles overlapping events in columns.
 * - Collapses large overlaps into a "+N more" indicator.
 * - State is hoisted (scroll state and callbacks).
 */
@Composable
public fun CalendarDayView(
    events: List<CalendarDayEvent>,
    onEventClick: (CalendarDayEvent) -> Unit,
    modifier: Modifier = Modifier,
    startHour: Int = 0,
    endHour: Int = 24,
    hourHeight: Dp = 64.dp,
    gutterWidth: Dp = 48.dp,
    maxColumns: Int = 3,
    // Hoisted scroll state
    verticalScrollState: androidx.compose.foundation.ScrollState,
) {
    val hourCount = (endHour - startHour).coerceIn(1, 24)
    val totalMinutes = hourCount * 60

    // Pre-process events: clamp to visible range and compute clusters/columns
    val processed = remember(events, startHour, endHour, maxColumns) {
        layoutEvents(
            events = events,
            dayStartMin = startHour * 60,
            dayEndMin = endHour * 60,
            maxColumns = maxColumns,
        )
    }

    Row(modifier = modifier) {
        // Time gutter
        Column(
            modifier = Modifier
                .width(gutterWidth)
                .verticalScroll(verticalScrollState)
        ) {
            repeat(hourCount + 1) { index ->
                val hour = startHour + index
                Row(
                    modifier = Modifier
                        .height(if (index == hourCount) 0.dp else hourHeight)
                        .fillMaxWidth()
                        .padding(end = 4.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    if (hour < 24) {
                        Text(
                            text = formatHour(hour),
                            style = MaterialTheme.typography.labelMedium.copy(fontSize = 11.sp),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // Timeline and events overlay
        Box(
            modifier = Modifier
                .weight(1f)
        ) {
            // Grid background
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(verticalScrollState)
            ) {
                repeat(hourCount) { idx ->
                    HourRow(hourHeight)
                }
                // bottom spacer so last hour fully scrolls into view
                Spacer(modifier = Modifier.height(16.dp))
            }

            // Events overlay positioned absolutely via offsets
            Box(modifier = Modifier
                .fillMaxSize()
            ) {
                processed.items.forEach { item ->
                    EventChip(
                        item = item,
                        hourHeight = hourHeight,
                        startHour = startHour,
                        onClick = { onEventClick(item.event) },
                    )
                }
                processed.moreItems.forEach { more ->
                    MoreChip(
                        item = more,
                        hourHeight = hourHeight,
                        startHour = startHour,
                    )
                }
            }
        }
    }
}

@Composable
private fun HourRow(hourHeight: Dp) {
    val dividerColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(hourHeight)
    ) {
        Canvas(modifier = Modifier.fillMaxWidth().align(Alignment.TopStart)) {
            drawLine(
                color = dividerColor,
                start = androidx.compose.ui.geometry.Offset(0f, 0f),
                end = androidx.compose.ui.geometry.Offset(size.width, 0f),
                strokeWidth = 1f
            )
        }
    }
}

@Immutable
private data class PositionedEvent(
    val event: CalendarDayEvent,
    val topMin: Int, // minutes from day's startHour
    val bottomMin: Int,
    val columnIndex: Int,
    val totalColumnsInCluster: Int,
)

@Immutable
private data class MoreIndicator(
    val topMin: Int,
    val bottomMin: Int,
    val hiddenCount: Int,
)

@Immutable
private data class LayoutResult(
    val items: List<PositionedEvent>,
    val moreItems: List<MoreIndicator>,
)

private fun layoutEvents(
    events: List<CalendarDayEvent>,
    dayStartMin: Int,
    dayEndMin: Int,
    maxColumns: Int,
): LayoutResult {
    if (events.isEmpty()) return LayoutResult(emptyList(), emptyList())

    // Clamp and filter to visible range
    val visible = events.mapNotNull { e ->
        val s = e.startMinute.coerceIn(0, 24 * 60)
        val eMin = e.endMinute.coerceIn(0, 24 * 60)
        if (eMin <= dayStartMin || s >= dayEndMin || eMin <= s) null
        else e.copy(startMinute = maxOf(s, dayStartMin), endMinute = minOf(eMin, dayEndMin))
    }.sortedBy { it.startMinute }

    data class Ev(val e: CalendarDayEvent, var col: Int = -1)

    val positioned = mutableListOf<PositionedEvent>()
    val mores = mutableListOf<MoreIndicator>()

    // Build clusters by overlap
    var i = 0
    while (i < visible.size) {
        val cluster = mutableListOf<CalendarDayEvent>()
        var clusterEnd = visible[i].endMinute
        cluster += visible[i]
        var j = i + 1
        while (j < visible.size) {
            val next = visible[j]
            if (next.startMinute < clusterEnd) {
                cluster += next
                clusterEnd = maxOf(clusterEnd, next.endMinute)
                j++
            } else break
        }

        // Assign columns in this cluster (greedy)
        val colsEnd = mutableListOf<Int>() // endMinute per column
        val evs = cluster.map { Ev(it) }
        for (ev in evs) {
            var placed = false
            for (c in colsEnd.indices) {
                if (ev.e.startMinute >= colsEnd[c]) {
                    ev.col = c
                    colsEnd[c] = ev.e.endMinute
                    placed = true
                    break
                }
            }
            if (!placed) {
                ev.col = colsEnd.size
                colsEnd += ev.e.endMinute
            }
        }
        val totalCols = colsEnd.size

        if (totalCols <= maxColumns) {
            // All visible
            for (ev in evs) {
                positioned += PositionedEvent(
                    event = ev.e,
                    topMin = ev.e.startMinute - dayStartMin,
                    bottomMin = ev.e.endMinute - dayStartMin,
                    columnIndex = ev.col,
                    totalColumnsInCluster = totalCols
                )
            }
        } else {
            // Show first (maxColumns - 1) columns, and one "+N more" indicator spanning the cluster
            val visibleCols = maxColumns - 1
            val hiddenCount = evs.count { it.col >= visibleCols }
            val clusterTop = (cluster.minOf { it.startMinute } - dayStartMin)
            val clusterBottom = (cluster.maxOf { it.endMinute } - dayStartMin)
            for (ev in evs) {
                if (ev.col < visibleCols) {
                    positioned += PositionedEvent(
                        event = ev.e,
                        topMin = ev.e.startMinute - dayStartMin,
                        bottomMin = ev.e.endMinute - dayStartMin,
                        columnIndex = ev.col,
                        totalColumnsInCluster = maxColumns, // render with reserved last column for more
                    )
                }
            }
            mores += MoreIndicator(
                topMin = clusterTop,
                bottomMin = clusterBottom,
                hiddenCount = hiddenCount,
            )
        }

        i = j
    }

    return LayoutResult(positioned, mores)
}

@Composable
private fun BoxScope.EventChip(
    item: PositionedEvent,
    hourHeight: Dp,
    startHour: Int,
    onClick: () -> Unit,
) {
    val minutesPerHour = 60
    val colCount = item.totalColumnsInCluster.coerceAtLeast(1)

    val topDp = hourHeight * (item.topMin / minutesPerHour.toFloat())
    val heightDp = hourHeight * ((item.bottomMin - item.topMin) / minutesPerHour.toFloat())

    // Horizontal position based on column index
    val leftFraction = item.columnIndex / colCount.toFloat()
    val widthFraction = 1f / colCount.toFloat()

    val shape = MaterialTheme.shapes.medium

    androidx.compose.foundation.layout.BoxWithConstraints(
        modifier = Modifier
            .fillMaxWidth()
            .offset(y = topDp)
            .height(heightDp)
            .padding(horizontal = 4.dp, vertical = 2.dp)
            .align(Alignment.TopStart)
    ) {
        val maxW = this.maxWidth
        val leftDp = maxW * leftFraction
        val widthDp = maxW * widthFraction
        Box(
            modifier = Modifier
                .offset(x = leftDp)
                .width(widthDp)
                .height(heightDp)
                .clip(shape)
                .background(item.event.color.copy(alpha = 0.18f))
                .padding(6.dp)
                .noRippleClickable(onClick)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                Text(
                    text = item.event.title,
                    style = MaterialTheme.typography.labelLarge,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onSurface
                )
                item.event.subtitle?.let {
                    Text(
                        text = it,
                        style = MaterialTheme.typography.bodySmall,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun BoxScope.MoreChip(
    item: MoreIndicator,
    hourHeight: Dp,
    startHour: Int,
) {
    val minutesPerHour = 60
    val topDp = hourHeight * (item.topMin / minutesPerHour.toFloat())
    val heightDp = hourHeight * ((item.bottomMin - item.topMin) / minutesPerHour.toFloat())
    val shape = MaterialTheme.shapes.medium

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .offset(y = topDp)
            .height(heightDp)
            .padding(horizontal = 4.dp, vertical = 2.dp)
            .align(Alignment.TopStart)
    ) {
        // Render the "+N more" in the last column slot
        Box(
            modifier = Modifier
                .fillMaxWidth(fraction = 1f)
                .align(Alignment.TopEnd)
                .clip(shape)
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .padding(6.dp)
        ) {
            Text(
                text = "+${item.hiddenCount} more",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

/** Simple hour label formatting (0..23 -> 12 AM .. 11 PM) */
private fun formatHour(hour24: Int): String {
    val ampm = if (hour24 < 12) "AM" else "PM"
    val hour = when (val h = hour24 % 12) { 0 -> 12; else -> h }
    return "$hour $ampm"
}

// Lightweight clickable wrapper
private fun Modifier.noRippleClickable(onClick: () -> Unit): Modifier =
    this.clickable(onClick = onClick)

/**
 * Convenience wrapper that creates its own ScrollState internally when you don't want to fully hoist.
 * Prefer hoisting by passing [verticalScrollState] from the caller where possible.
 */
@Composable
public fun CalendarDayView(
    events: List<CalendarDayEvent>,
    onEventClick: (CalendarDayEvent) -> Unit,
    modifier: Modifier = Modifier,
    startHour: Int = 0,
    endHour: Int = 24,
    hourHeight: Dp = 64.dp,
    gutterWidth: Dp = 48.dp,
    maxColumns: Int = 3,
) {
    val scrollState = rememberScrollState()
    CalendarDayView(
        events = events,
        onEventClick = onEventClick,
        modifier = modifier,
        startHour = startHour,
        endHour = endHour,
        hourHeight = hourHeight,
        gutterWidth = gutterWidth,
        maxColumns = maxColumns,
        verticalScrollState = scrollState,
    )
}
