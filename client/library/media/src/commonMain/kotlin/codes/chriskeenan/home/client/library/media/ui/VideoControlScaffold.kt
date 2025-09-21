package codes.chriskeenan.home.client.library.media.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.BoxWithConstraintsScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
public fun VideoControlScaffold(
    modifier: Modifier = Modifier,
    actions: (@Composable ColumnScope.() -> Unit)? = null,
    settings: (@Composable ColumnScope.() -> Unit)? = null,
    timeBar: (@Composable ColumnScope.() -> Unit)? = null,
    caption: (@Composable ColumnScope.() -> Unit)? = null,
    frame: (@Composable BoxWithConstraintsScope.() -> Unit)? = null,
    scrim: (@Composable BoxScope.() -> Unit)? = {
        DefaultControlsScrim(
            modifier = Modifier.matchParentSize()
        )
    },
) {
    BoxWithConstraints(
        modifier = modifier
    ) {
        if (scrim != null) {
            Box(
                modifier = Modifier
                    .matchParentSize()
            ) {
                scrim.invoke(this)
            }
        }

        Column(
            modifier = Modifier.matchParentSize()
        ) {
            settings?.invoke(this)

            Spacer(modifier = Modifier.weight(1f))

            actions?.invoke(this)

            Spacer(modifier = Modifier.weight(1f))

            caption?.invoke(this)

            timeBar?.invoke(this)
        }

        frame?.invoke(this)
    }
}

@Composable
private fun DefaultControlsScrim(
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.scrim.copy(alpha = 0.55f),
    topColor: Color = Color.Transparent
) {
    Box(
        modifier = modifier
            .background(
                Brush.verticalGradient(
                    colors = listOf(topColor, color)
                )
            )
            .heightIn(min = 1.dp) // ensure it draws even with small content
    )
}