package codes.chriskeenan.home.client.app.shared.feature.list.composable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import codes.chriskeenan.home.client.app.shared.feature.list.data.network.model.NetworkListStyle
import home.client.app.shared.generated.resources.Res
import home.client.app.shared.generated.resources.list_board_style_checklist
import home.client.app.shared.generated.resources.list_board_style_kanban
import home.client.app.shared.generated.resources.list_board_style_shopping
import home.client.app.shared.generated.resources.list_create_action_create
import home.client.app.shared.generated.resources.list_create_action_creating
import home.client.app.shared.generated.resources.list_create_hint_description
import home.client.app.shared.generated.resources.list_create_hint_icon
import home.client.app.shared.generated.resources.list_create_hint_title
import home.client.app.shared.generated.resources.list_create_hint_uri
import home.client.app.shared.generated.resources.list_create_label_description
import home.client.app.shared.generated.resources.list_create_label_icon
import home.client.app.shared.generated.resources.list_create_label_style
import home.client.app.shared.generated.resources.list_create_label_title
import home.client.app.shared.generated.resources.list_create_label_uri
import home.client.app.shared.generated.resources.list_create_title
import home.client.app.shared.generated.resources.list_create_validation_title_required
import org.jetbrains.compose.resources.stringResource

/**
 * Stateless, hoisted-state form to create a ListBoard.
 * - Beautiful Material 3 layout consistent with app theme.
 * - Title required; style selector; optional description, icon URL, and link URI.
 * - Loading state disables inputs and shows a progress indicator.
 */
@Composable
public fun ListBoardCreateForm(
    state: ListBoardCreateState,
    onStateChange: (ListBoardCreateState) -> Unit,
    onSubmit: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val cs = MaterialTheme.colorScheme

    val isValid = state.title.isNotBlank()

    Box(modifier = modifier) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = stringResource(Res.string.list_create_title),
                style = MaterialTheme.typography.headlineSmall,
                color = cs.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )

            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = state.title,
                enabled = !state.loading,
                onValueChange = { onStateChange(state.copy(title = it)) },
                label = { Text(stringResource(Res.string.list_create_label_title)) },
                placeholder = { Text(stringResource(Res.string.list_create_hint_title)) },
                singleLine = true,
                supportingText = {
                    if (!isValid) Text(stringResource(Res.string.list_create_validation_title_required))
                },
                isError = !isValid,
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Sentences,
                    keyboardType = KeyboardType.Text
                )
            )

            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = state.description,
                enabled = !state.loading,
                onValueChange = { onStateChange(state.copy(description = it)) },
                label = { Text(stringResource(Res.string.list_create_label_description)) },
                placeholder = { Text(stringResource(Res.string.list_create_hint_description)) },
                minLines = 3,
                maxLines = 5,
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Sentences,
                    keyboardType = KeyboardType.Text
                )
            )

            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = state.icon,
                enabled = !state.loading,
                onValueChange = { onStateChange(state.copy(icon = it)) },
                label = { Text(stringResource(Res.string.list_create_label_icon)) },
                placeholder = { Text(stringResource(Res.string.list_create_hint_icon)) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.None,
                    keyboardType = KeyboardType.Uri
                )
            )

            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = state.uri,
                enabled = !state.loading,
                onValueChange = { onStateChange(state.copy(uri = it)) },
                label = { Text(stringResource(Res.string.list_create_label_uri)) },
                placeholder = { Text(stringResource(Res.string.list_create_hint_uri)) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.None,
                    keyboardType = KeyboardType.Uri
                )
            )

            Spacer(Modifier.height(16.dp))

            Text(
                text = stringResource(Res.string.list_create_label_style),
                style = MaterialTheme.typography.titleSmall,
                color = cs.onSurfaceVariant,
            )

            Spacer(Modifier.height(8.dp))

            StyleChoicesRow(
                selected = state.style,
                enabled = !state.loading,
                onSelect = { onStateChange(state.copy(style = it)) }
            )

            Spacer(Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Spacer(Modifier.weight(1f))
                TextButton(
                    enabled = !state.loading,
                    onClick = { onStateChange(ListBoardCreateState()) }
                ) { Text("Reset") }

                Button(
                    enabled = isValid && !state.loading,
                    onClick = onSubmit
                ) {
                    if (state.loading) {
                        CircularProgressIndicator(
                            modifier = Modifier.height(18.dp),
                            strokeWidth = 2.dp,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                        Spacer(Modifier.height(0.dp))
                        Text(
                            modifier = Modifier.padding(start = 8.dp),
                            text = stringResource(Res.string.list_create_action_creating)
                        )
                    } else {
                        Text(stringResource(Res.string.list_create_action_create))
                    }
                }
            }
        }

        if (state.loading) {
            // Subtle blocking overlay
            Box(
                modifier = Modifier
                    .matchParentSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
    }
}

@Composable
private fun StyleChoicesRow(
    selected: NetworkListStyle,
    onSelect: (NetworkListStyle) -> Unit,
    enabled: Boolean,
) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        StyleChipChoice(style = NetworkListStyle.CHECKLIST, selected = selected == NetworkListStyle.CHECKLIST, onSelect = onSelect, enabled = enabled)
        StyleChipChoice(style = NetworkListStyle.SHOPPING, selected = selected == NetworkListStyle.SHOPPING, onSelect = onSelect, enabled = enabled)
        StyleChipChoice(style = NetworkListStyle.KANBAN, selected = selected == NetworkListStyle.KANBAN, onSelect = onSelect, enabled = enabled)
    }
}

@Composable
private fun StyleChipChoice(
    style: NetworkListStyle,
    selected: Boolean,
    onSelect: (NetworkListStyle) -> Unit,
    enabled: Boolean,
) {
    val container = if (selected) style.containerColor() else MaterialTheme.colorScheme.surfaceVariant
    val content = if (selected) style.contentColor() else MaterialTheme.colorScheme.onSurfaceVariant
    AssistChip(
        onClick = { onSelect(style) },
        enabled = enabled,
        label = { Text(text = style.labelText()) },
        colors = AssistChipDefaults.assistChipColors(
            containerColor = container,
            labelColor = content,
        ),
        border = null
    )
}

@Immutable
public data class ListBoardCreateState(
    val title: String = "",
    val description: String = "",
    val icon: String = "",
    val uri: String = "",
    val style: NetworkListStyle = NetworkListStyle.CHECKLIST,
    val loading: Boolean = false,
)

/**
 * Convenience overload that manages its own state. You can use this directly in simple screens.
 */
@Composable
public fun ListBoardCreateForm(
    modifier: Modifier = Modifier,
    onSubmit: (ListBoardCreateState) -> Unit,
) {
    var state by remember { mutableStateOf(ListBoardCreateState()) }

    ListBoardCreateForm(
        state = state,
        onStateChange = { state = it },
        onSubmit = { onSubmit(state) },
        modifier = modifier
    )
}

// Local copies of helpers to avoid cross-file private access
@Composable
private fun NetworkListStyle.labelText(): String = when (this) {
    NetworkListStyle.SHOPPING -> stringResource(Res.string.list_board_style_shopping)
    NetworkListStyle.CHECKLIST -> stringResource(Res.string.list_board_style_checklist)
    NetworkListStyle.KANBAN -> stringResource(Res.string.list_board_style_kanban)
}

@Composable
private fun NetworkListStyle.containerColor() = when (this) {
    NetworkListStyle.SHOPPING -> MaterialTheme.colorScheme.tertiary
    NetworkListStyle.CHECKLIST -> MaterialTheme.colorScheme.primary
    NetworkListStyle.KANBAN -> MaterialTheme.colorScheme.secondary
}

@Composable
private fun NetworkListStyle.contentColor() = when (this) {
    NetworkListStyle.SHOPPING -> MaterialTheme.colorScheme.onTertiary
    NetworkListStyle.CHECKLIST -> MaterialTheme.colorScheme.onPrimary
    NetworkListStyle.KANBAN -> MaterialTheme.colorScheme.onSecondary
}
