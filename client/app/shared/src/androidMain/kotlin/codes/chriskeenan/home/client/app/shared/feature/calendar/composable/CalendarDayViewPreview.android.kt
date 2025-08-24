package codes.chriskeenan.home.client.app.shared.feature.calendar.composable

import android.content.res.Configuration
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import codes.chriskeenan.home.client.app.shared.feature.calendar.api.CalendarDayEvent
import codes.chriskeenan.home.client.app.shared.theme.HomeTheme

@Preview(name = "Calendar Day View (Light)", showBackground = true)
@Preview(name = "Calendar Day View (Dark)", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun CalendarDayViewPreview() {
    HomeTheme {
        val demo = listOf(
            CalendarDayEvent(id = "1", title = "Breakfast", startMinute = 8*60 + 0, endMinute = 8*60 + 30, color = Color(0xFF4285F4)),
            CalendarDayEvent(id = "2", title = "Daily Standup", startMinute = 9*60 + 0, endMinute = 9*60 + 30, color = Color(0xFF0F9D58)),
            CalendarDayEvent(id = "3", title = "Design Review", startMinute = 9*60 + 15, endMinute = 10*60 + 0, color = Color(0xFFDB4437)),
            CalendarDayEvent(id = "4", title = "Code", startMinute = 9*60 + 15, endMinute = 11*60 + 0, color = Color(0xFFF4B400)),
            CalendarDayEvent(id = "5", title = "Lunch", startMinute = 12*60, endMinute = 13*60, color = Color(0xFFAB47BC)),
            CalendarDayEvent(id = "6", title = "1:1", startMinute = 14*60 + 30, endMinute = 15*60 + 30, color = Color(0xFF26A69A)),
            CalendarDayEvent(id = "7", title = "Team Sync", startMinute = 14*60 + 45, endMinute = 15*60 + 15, color = Color(0xFF78909C)),
            // Large overlap cluster to show +N more
            CalendarDayEvent(id = "8", title = "Cluster A", startMinute = 16*60, endMinute = 17*60, color = Color(0xFF8E24AA)),
            CalendarDayEvent(id = "9", title = "Cluster B", startMinute = 16*60 + 10, endMinute = 17*60, color = Color(0xFF5E35B1)),
            CalendarDayEvent(id = "10", title = "Cluster C", startMinute = 16*60 + 20, endMinute = 17*60, color = Color(0xFF3949AB)),
            CalendarDayEvent(id = "11", title = "Cluster D", startMinute = 16*60 + 30, endMinute = 17*60, color = Color(0xFF1E88E5)),
            CalendarDayEvent(id = "12", title = "Cluster E", startMinute = 16*60 + 40, endMinute = 17*60, color = Color(0xFF039BE5)),
        )

        CalendarDayView(
            events = demo,
            onEventClick = {},
            modifier = Modifier.fillMaxSize(),
            startHour = 7,
            endHour = 20,
            hourHeight = 56.dp,
            maxColumns = 3,
        )
    }
}
