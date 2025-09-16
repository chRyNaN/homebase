package codes.chriskeenan.home.client.app.shared.feature.sticky.ui.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Text

@Composable
public fun StickyNote(
    text: String,
    modifier: Modifier = Modifier,
    noteColor: Color = Color(0xFFFFF176), // classic sticky yellow
    inkColor: Color = Color(0xFF212121), // dark gray/black ink
    contentPadding: PaddingValues = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
    rotationDegrees: Float = -4f,
    cornerRadius: Dp = 8.dp,
    cornerFoldSize: Dp = 18.dp,
    minWidth: Dp = 120.dp,
    maxWidth: Dp = 220.dp,
    minHeight: Dp = 90.dp,
    showTape: Boolean = true,
    showShadow: Boolean = true,
    textStyle: TextStyle = TextStyle.Default
) {
    val shape = RoundedCornerShape(cornerRadius)

    // Subtle paper gradient to avoid flat look
    val paperBrush = remember(noteColor) {
        Brush.verticalGradient(
            colors = listOf(
                noteColor.copy(alpha = 0.98f),
                noteColor,
                noteColor.copy(alpha = 0.96f)
            ),
            startY = 0f,
            endY = 800f
        )
    }

    // Slightly darker shade for the folded corner
    val foldedShade = remember(noteColor) { noteColor.copy(alpha = 0.75f) }

    val cornerFoldPx = with(LocalDensity.current) { cornerFoldSize.toPx() }

    Box(
        modifier = modifier
            .rotate(rotationDegrees)
            .then(
                if (showShadow) Modifier.shadow(
                    10.dp,
                    shape = shape,
                    ambientColor = Color.Black.copy(0.25f),
                    spotColor = Color.Black.copy(0.25f)
                )
                else Modifier
            )
            .clip(shape)
            .drawBehind {
                // background paper
                drawRect(brush = paperBrush, size = size)

                // folded corner triangle on the top-right
                val path = Path().apply {
                    moveTo(size.width, 0f)
                    lineTo(size.width - cornerFoldPx, 0f)
                    lineTo(size.width, cornerFoldPx)
                    close()
                }
                drawPath(path = path, color = foldedShade)

                // soft inner shading under fold to simulate curl
                drawIntoCanvas {
                    drawRect(
                        color = Color.Black.copy(alpha = 0.06f),
                        topLeft = Offset(size.width - cornerFoldPx, cornerFoldPx * 0.2f),
                        size = Size(cornerFoldPx * 0.85f, cornerFoldPx * 0.85f)
                    )
                }
            }
            .sizeIn(minWidth = minWidth, maxWidth = maxWidth, minHeight = minHeight)
            .background(Color.Transparent)
    ) {
        // Optional masking tape
        if (showTape) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 6.dp)
                    .width(64.dp)
                    .height(14.dp)
                    .rotate(3f)
                    .shadow(2.dp, RoundedCornerShape(2.dp))
                    .clip(RoundedCornerShape(2.dp))
                    .background(Color(0xFFFFF3E0).copy(alpha = 0.85f))
            )
        }

        // Content
        Column(
            modifier = Modifier
                .padding(contentPadding)
        ) {
            Text(
                text = text,
                style = textStyle,
                maxLines = 6 // short notes
            )
        }
    }
}