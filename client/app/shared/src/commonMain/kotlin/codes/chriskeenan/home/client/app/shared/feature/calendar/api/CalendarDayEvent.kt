package codes.chriskeenan.home.client.app.shared.feature.calendar.api

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/**
 * Minimal event model for a single-day timeline UI.
 * Time is represented as minutes from midnight [0, 1440].
 */
@Immutable
public data class CalendarDayEvent(
    val id: String,
    val title: String,
    val subtitle: String? = null,
    val startMinute: Int, // inclusive, 0..1439
    val endMinute: Int,   // exclusive, 1..1440, must be > startMinute
    val color: Color = Color(0xFF4285F4),
)

internal fun CalendarDayEvent.durationMinutes(): Int = (endMinute - startMinute).coerceAtLeast(0)
