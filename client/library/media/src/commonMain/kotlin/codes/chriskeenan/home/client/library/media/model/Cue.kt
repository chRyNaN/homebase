package codes.chriskeenan.home.client.library.media.model

import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle

public data class Cue public constructor(
    public val text: AnnotatedString? = null,
    public val alignment: Alignment? = null,
    public val textStyle: TextStyle = TextStyle(),
    public val image: Painter? = null
)