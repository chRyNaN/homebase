package codes.chriskeenan.home.client.core.ui.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.unit.dp
import codes.chriskeenan.home.client.core.ui.theme.HomeBaseTheme

@Composable
public fun GradientButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(12.dp),
    enabled: Boolean = true,
    content: @Composable RowScope.() -> Unit = {}
) {
    val brush: Brush =
        // In preview, ensure we still paint a visible gradient
        if (LocalInspectionMode.current) {
            Brush.linearGradient(listOf(Color(0xFF6D8CFF), Color(0xFF9B59FF)))
        } else {
            HomeBaseTheme.gradients.primary
        }

    Button(
        onClick = onClick,
        modifier = modifier
            .shadow(
                elevation = 16.dp,
                shape = shape,
                clip = false,
                ambientColor = Color(0x5C764BA2), // matches HTML-ish glow
                spotColor = Color(0x40667EEA)
            )
            .then(
                if (enabled) {
                    Modifier.background(
                        brush = brush,
                        shape = shape
                    )
                } else {
                    Modifier
                }
            )
            .clip(shape),
        shape = shape,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            contentColor = Color.White
        ),
        contentPadding = PaddingValues(horizontal = 22.dp, vertical = 12.dp),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 0.dp,
            pressedElevation = 0.dp
        ),
        enabled = enabled,
        content = content,
    )
}