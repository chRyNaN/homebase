package codes.chriskeenan.home.client.core.ui.composable

import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit
import codes.chriskeenan.home.client.core.ui.text.parseHtml
import codes.chriskeenan.home.shared.contract.text.AnnotatedText
import codes.chriskeenan.home.shared.contract.text.BoldAnnotation
import codes.chriskeenan.home.shared.contract.text.CodeBlockAnnotation
import codes.chriskeenan.home.shared.contract.text.HeadingAnnotation
import codes.chriskeenan.home.shared.contract.text.HtmlText
import codes.chriskeenan.home.shared.contract.text.InlineCodeAnnotation
import codes.chriskeenan.home.shared.contract.text.ItalicAnnotation
import codes.chriskeenan.home.shared.contract.text.LinkAnnotation
import codes.chriskeenan.home.shared.contract.text.ListItemAnnotation
import codes.chriskeenan.home.shared.contract.text.MarkdownText
import codes.chriskeenan.home.shared.contract.text.QuoteBlockAnnotation
import codes.chriskeenan.home.shared.contract.text.RichText
import codes.chriskeenan.home.shared.contract.text.StrikethroughAnnotation
import codes.chriskeenan.home.shared.contract.text.UnderlineAnnotation
import codes.chriskeenan.home.shared.contract.text.UserMentionAnnotation

@Composable
public fun Text(
    text: RichText,
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
    fontSize: TextUnit = TextUnit.Unspecified,
    fontStyle: FontStyle? = null,
    fontWeight: FontWeight? = null,
    fontFamily: FontFamily? = null,
    letterSpacing: TextUnit = TextUnit.Unspecified,
    textDecoration: TextDecoration? = null,
    textAlign: TextAlign? = null,
    lineHeight: TextUnit = TextUnit.Unspecified,
    overflow: TextOverflow = TextOverflow.Clip,
    softWrap: Boolean = true,
    maxLines: Int = Int.MAX_VALUE,
    minLines: Int = 1,
    onTextLayout: ((TextLayoutResult) -> Unit) = {},
    style: TextStyle = LocalTextStyle.current
) {
    when (text) {
        is HtmlText -> {
            Text(
                text = AnnotatedString.parseHtml(
                    htmlString = text.text
                ),
                modifier = modifier,
                color = color,
                fontSize = fontSize,
                fontStyle = fontStyle,
                fontWeight = fontWeight,
                fontFamily = fontFamily,
                letterSpacing = letterSpacing,
                textDecoration = textDecoration,
                textAlign = textAlign,
                lineHeight = lineHeight,
                overflow = overflow,
                softWrap = softWrap,
                maxLines = maxLines,
                minLines = minLines,
                onTextLayout = onTextLayout,
                style = style,
            )
        }

        is AnnotatedText -> {
            Text(
                text = annotatedTextToAnnotatedString(src = text),
                modifier = modifier,
                color = color,
                fontSize = fontSize,
                fontStyle = fontStyle,
                fontWeight = fontWeight,
                fontFamily = fontFamily,
                letterSpacing = letterSpacing,
                textDecoration = textDecoration,
                textAlign = textAlign,
                lineHeight = lineHeight,
                overflow = overflow,
                softWrap = softWrap,
                maxLines = maxLines,
                minLines = minLines,
                onTextLayout = onTextLayout,
                style = style,
            )
        }

        is MarkdownText -> TODO()
    }
}

// Maps your AnnotatedText ranges onto an AnnotatedString.
// Replace the generic mapping with concrete styling once your TextAnnotation hierarchy is known.
private fun annotatedTextToAnnotatedString(src: AnnotatedText): AnnotatedString {
    return buildAnnotatedString {
        append(src.text)

        // Example of where you'd translate your domain annotations into Compose styles.
        // The following is a generic mapping that preserves metadata via StringAnnotation.
        // Replace with concrete `addStyle(...)` and `addStringAnnotation(...)` calls
        // once you can match on your TextAnnotation subclasses.
        src.annotations.forEach { range ->
            val start = range.start
            val end = range.end

            when (range.item) {
                BoldAnnotation -> addStyle(
                    style = SpanStyle(fontWeight = FontWeight.Bold),
                    start = start,
                    end = end
                )

                is CodeBlockAnnotation -> addStyle(
                    style = SpanStyle(fontFamily = FontFamily.Monospace),
                    start = start,
                    end = end,
                )

                InlineCodeAnnotation -> addStyle(
                    style = SpanStyle(fontFamily = FontFamily.Monospace),
                    start = start,
                    end = end,
                )

                is HeadingAnnotation -> addStyle(
                    style = SpanStyle(fontWeight = FontWeight.Bold),
                    start = start,
                    end = end,
                )

                ItalicAnnotation -> TODO()
                is LinkAnnotation -> TODO()
                is ListItemAnnotation -> TODO()
                QuoteBlockAnnotation -> TODO()
                StrikethroughAnnotation -> TODO()
                UnderlineAnnotation -> TODO()
                is UserMentionAnnotation -> TODO()
            }
        }
    }
}