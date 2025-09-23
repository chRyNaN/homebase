package codes.chriskeenan.home.client.core.ui.text

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.LinkInteractionListener
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.fromHtml

public actual fun AnnotatedString.Companion.parseHtml(
    htmlString: String,
    linkStyles: TextLinkStyles?,
    linkInteractionListener: LinkInteractionListener?,
): AnnotatedString = AnnotatedString.fromHtml(
    htmlString = htmlString,
    linkStyles = linkStyles,
    linkInteractionListener = linkInteractionListener,
)