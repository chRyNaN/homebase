package codes.chriskeenan.home.client.app.shared.ui.component

import android.content.res.Configuration
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import codes.chriskeenan.home.client.app.shared.theme.HomeTheme

@Preview(name = "RichTextField - Basic (Light)", showBackground = true)
@Preview(name = "RichTextField - Basic (Dark)", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun RichTextFieldPreview_Basic() {
    HomeTheme {
        var value by remember {
            mutableStateOf(
                TextFieldValue(
                    text = "This is **bold**, this is *italic*, and here is a [link](https://example.com)."
                )
            )
        }
        Column(modifier = Modifier.padding(16.dp)) {
            RichTextField(
                value = value,
                onValueChange = { value = it },
                modifier = Modifier.fillMaxWidth(),
                label = { androidx.compose.material3.Text("Description") },
                placeholder = { androidx.compose.material3.Text("Type markdown…") }
            )
        }
    }
}

@Preview(name = "RichTextField - Empty (Light)", showBackground = true)
@Preview(name = "RichTextField - Empty (Dark)", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun RichTextFieldPreview_Empty() {
    HomeTheme {
        var value by remember { mutableStateOf(TextFieldValue(text = "")) }
        Column(modifier = Modifier.padding(16.dp)) {
            RichTextField(
                value = value,
                onValueChange = { value = it },
                modifier = Modifier.fillMaxWidth(),
                label = { androidx.compose.material3.Text("Notes") },
                placeholder = { androidx.compose.material3.Text("Write something…") }
            )
        }
    }
}
