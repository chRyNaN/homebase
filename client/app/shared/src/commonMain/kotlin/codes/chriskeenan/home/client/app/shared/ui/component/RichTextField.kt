package codes.chriskeenan.home.client.app.shared.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp

/**
 * A rich text input field with a simple formatting toolbar (Bold, Italic, Link).
 *
 * It accepts and emits TextFieldValue like standard TextField composables, but the emitted
 * value contains an AnnotatedString with span styling applied according to a small subset of
 * CommonMark:
 * - **bold**
 * - *italic* or _italic_
 * - [text](url) links (adds a StringRange annotation with tag = "URL" and the url as value)
 *
 * Externally, you can treat it like any other TextField that deals with TextFieldValue.
 */
@Composable
public fun RichTextField(
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    label: (@Composable (() -> Unit))? = null,
    placeholder: (@Composable (() -> Unit))? = null,
) {
    // Parse the raw text (markdown) into an AnnotatedString with spans for visual styling while editing.
    val linkColor = MaterialTheme.colorScheme.primary
        val parsedAnnotated = remember(value.text, linkColor) { parseMarkdownToAnnotatedString(value.text, linkColor) }

    Column(modifier = modifier) {
        Toolbar(
            onBold = {
                onValueChange(applyWrapper(value, prefix = "**", suffix = "**", placeholder = "bold"))
            },
            onItalic = {
                onValueChange(applyWrapper(value, prefix = "*", suffix = "*", placeholder = "italic"))
            },
            onLink = {
                // If selection has text, wrap with [text](https://). If not, insert [text](https://)
                val updated = applyLink(value)
                onValueChange(updated)
            },
            enabled = enabled
        )

        OutlinedTextField(
            value = TextFieldValue(
                // Keep the markdown source as text so user edits markers directly, but display with spans.
                annotatedString = parsedAnnotated,
                selection = value.selection,
                composition = value.composition
            ),
            onValueChange = { newValue ->
                // The underlying source of truth is the plain text containing markdown markers.
                val rawText = newValue.text
                onValueChange(
                    TextFieldValue(
                        text = rawText,
                        selection = newValue.selection,
                        composition = newValue.composition
                    )
                )
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = enabled,
            label = label,
            placeholder = placeholder,
            textStyle = MaterialTheme.typography.bodyLarge
        )
    }
}

@Composable
private fun Toolbar(onBold: () -> Unit, onItalic: () -> Unit, onLink: () -> Unit, enabled: Boolean) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TextButton(onClick = onBold, enabled = enabled, colors = ButtonDefaults.textButtonColors()) {
            Text("B", style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold))
        }
        TextButton(onClick = onItalic, enabled = enabled) {
            Text("I", style = MaterialTheme.typography.labelLarge.copy(fontStyle = FontStyle.Italic))
        }
        TextButton(onClick = onLink, enabled = enabled) {
            Text("Link", style = MaterialTheme.typography.labelLarge)
        }
    }
}

/**
 * Wraps the current selection with prefix/suffix. If nothing selected, inserts prefix + placeholder + suffix
 * and places the cursor selecting the placeholder for quick replacement.
 */
private fun applyWrapper(
    value: TextFieldValue,
    prefix: String,
    suffix: String,
    placeholder: String
): TextFieldValue {
    val text = value.text
    val start = value.selection.start.coerceIn(0, text.length)
    val end = value.selection.end.coerceIn(0, text.length)

    return if (start != end) {
        val before = text.substring(0, start)
        val selected = text.substring(start, end)
        val after = text.substring(end)
        val newText = buildString(before.length + prefix.length + selected.length + suffix.length + after.length) {
            append(before)
            append(prefix)
            append(selected)
            append(suffix)
            append(after)
        }
        val newCursor = end + prefix.length + suffix.length
        TextFieldValue(text = newText, selection = androidx.compose.ui.text.TextRange(newCursor, newCursor))
    } else {
        val insertion = prefix + placeholder + suffix
        val before = text.substring(0, start)
        val after = text.substring(start)
        val newText = before + insertion + after
        // Select the placeholder so user can immediately type over it.
        val selStart = start + prefix.length
        val selEnd = selStart + placeholder.length
        TextFieldValue(text = newText, selection = androidx.compose.ui.text.TextRange(selStart, selEnd))
    }
}

private fun applyLink(value: TextFieldValue): TextFieldValue {
    val text = value.text
    val start = value.selection.start.coerceIn(0, text.length)
    val end = value.selection.end.coerceIn(0, text.length)
    return if (start != end) {
        val before = text.substring(0, start)
        val selected = text.substring(start, end)
        val after = text.substring(end)
        val urlPlaceholder = "https://"
        val insertion = "[" + selected + "](\n)" // temp placeholder for building then replace
        val newTextTemp = before + insertion + after
        val urlStartIndex = (before + "[" + selected + "](").length
        val newText = before + "[" + selected + "](https://)" + after
        // Select the URL placeholder for quick edit
        val selStart = urlStartIndex
        val selEnd = urlStartIndex + urlPlaceholder.length
        TextFieldValue(text = newText, selection = androidx.compose.ui.text.TextRange(selStart, selEnd))
    } else {
        val urlPlaceholder = "https://"
        val insertion = "[text]($urlPlaceholder)"
        val before = text.substring(0, start)
        val after = text.substring(start)
        val newText = before + insertion + after
        val selStart = (before + "[text](").length
        val selEnd = selStart + urlPlaceholder.length
        TextFieldValue(text = newText, selection = androidx.compose.ui.text.TextRange(selStart, selEnd))
    }
}

/**
 * Very small, dependency-free markdown subset to AnnotatedString converter.
 * It retains the raw text (with markers) but adds SpanStyles over the ranges.
 */
private fun parseMarkdownToAnnotatedString(text: String, linkColor: Color): AnnotatedString {
    if (text.isEmpty()) return AnnotatedString("")

    // We'll scan and apply spans for **bold**, *italic* or _italic_, and [text](url)
    val builder = AnnotatedString.Builder()
    builder.append(text)

    // Helper to apply span if indices are valid.
    fun applySpan(rangeStart: Int, rangeEnd: Int, style: SpanStyle) {
        if (rangeStart >= 0 && rangeEnd <= text.length && rangeStart < rangeEnd) {
            builder.addStyle(style, rangeStart, rangeEnd)
        }
    }

    // Bold: **text**
    run {
        var idx = 0
        while (idx < text.length) {
            val open = text.indexOf("**", idx)
            if (open == -1) break
            val close = text.indexOf("**", open + 2)
            if (close == -1) break
            applySpan(open + 2, close, SpanStyle(fontWeight = FontWeight.Bold))
            idx = close + 2
        }
    }

    // Italic: *text* or _text_
    run {
        var idx = 0
        while (idx < text.length) {
            val open = text.indexOf('*', idx)
            if (open == -1) break
            // avoid matching bold markers (skip if next char is also '*')
            if (open + 1 < text.length && text[open + 1] == '*') {
                idx = open + 2
                continue
            }
            val close = text.indexOf('*', open + 1)
            if (close == -1) break
            applySpan(open + 1, close, SpanStyle(fontStyle = FontStyle.Italic))
            idx = close + 1
        }
        idx = 0
        while (idx < text.length) {
            val open = text.indexOf('_', idx)
            if (open == -1) break
            val close = text.indexOf('_', open + 1)
            if (close == -1) break
            applySpan(open + 1, close, SpanStyle(fontStyle = FontStyle.Italic))
            idx = close + 1
        }
    }

    // Links: [text](url) -> add style to text portion, and addStringAnnotation("URL", url, range)
    run {
        var idx = 0
        while (idx < text.length) {
            val openBracket = text.indexOf('[', idx)
            if (openBracket == -1) break
            val closeBracket = text.indexOf(']', openBracket + 1)
            if (closeBracket == -1) break
            val openParen = if (closeBracket + 1 < text.length && text[closeBracket + 1] == '(') closeBracket + 1 else -1
            if (openParen == -1) {
                idx = closeBracket + 1
                continue
            }
            val closeParen = text.indexOf(')', openParen + 1)
            if (closeParen == -1) break

            val displayStart = openBracket + 1
            val displayEnd = closeBracket
            val url = text.substring(openParen + 1, closeParen)
            applySpan(displayStart, displayEnd, SpanStyle(color = linkColor))
            builder.addStringAnnotation(tag = "URL", annotation = url, start = displayStart, end = displayEnd)
            idx = closeParen + 1
        }
    }

    return builder.toAnnotatedString()
}
