package codes.chriskeenan.home.client.app.shared.feature.settings.composable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import home.client.app.shared.generated.resources.Res
import home.client.app.shared.generated.resources.settings_action_view_details
import home.client.app.shared.generated.resources.settings_section_appearance
import home.client.app.shared.generated.resources.settings_section_home
import home.client.app.shared.generated.resources.settings_theme_label
import home.client.app.shared.generated.resources.settings_title
import home.client.app.shared.generated.resources.theme_preference_dark
import home.client.app.shared.generated.resources.theme_preference_light
import home.client.app.shared.generated.resources.theme_preference_system
import org.jetbrains.compose.resources.stringResource

@Immutable
internal data class SettingsHomeSummary(
    val homeName: String,
    val subtitle: String? = null,
    val membersSummary: String? = null,
    val leadingIcon: ImageVector? = null,
)

@Immutable
internal enum class ThemePreference { LIGHT, DARK, SYSTEM }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun SettingsContent(
    home: SettingsHomeSummary,
    theme: ThemePreference,
    onOpenHomeDetails: () -> Unit,
    onThemeChange: (ThemePreference) -> Unit,
    modifier: Modifier = Modifier,
    title: String? = null,
    contentMaxWidth: Dp = 900.dp,
) {
    val cs = MaterialTheme.colorScheme

    Scaffold(
        topBar = {
            TopAppBar(title = { Text(title ?: stringResource(Res.string.settings_title)) })
        }
    ) { padding ->
        Box(
            modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
                    .widthIn(max = contentMaxWidth)
                    .align(Alignment.TopCenter)
            ) {
                LazyColumn(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 32.dp, top = 8.dp)
                ) {
                    // Home section
                    item {
                        SectionHeader(text = stringResource(Res.string.settings_section_home))
                        Card(colors = CardDefaults.cardColors(containerColor = cs.surface)) {
                            ListItem(
                                headlineContent = { Text(home.homeName, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                                supportingContent = {
                                    val subtitle = remember(home.subtitle, home.membersSummary) {
                                        listOfNotNull(home.subtitle, home.membersSummary).joinToString(" • ")
                                    }
                                    if (subtitle.isNotBlank()) {
                                        Text(subtitle, maxLines = 2, overflow = TextOverflow.Ellipsis)
                                    }
                                },
                                leadingContent = home.leadingIcon?.let { icon ->
                                    { Icon(imageVector = icon, contentDescription = null) }
                                },
                                trailingContent = {
                                    TextButton(onClick = onOpenHomeDetails) {
                                        Text(stringResource(Res.string.settings_action_view_details))
                                    }
                                },
                                colors = ListItemDefaults.colors(containerColor = cs.surface)
                            )
                        }
                    }

                    // Appearance / Theme section
                    item {
                        SectionHeader(text = stringResource(Res.string.settings_section_appearance))
                        Card(colors = CardDefaults.cardColors(containerColor = cs.surface)) {
                            Text(
                                text = stringResource(Res.string.settings_theme_label),
                                style = MaterialTheme.typography.titleSmall,
                                color = cs.onSurface,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                            )
                            HorizontalDivider(color = cs.surfaceVariant)

                            SingleChoiceRow(
                                label = stringResource(Res.string.theme_preference_system),
                                selected = theme == ThemePreference.SYSTEM,
                                onClick = { onThemeChange(ThemePreference.SYSTEM) }
                            )
                            SingleChoiceRow(
                                label = stringResource(Res.string.theme_preference_light),
                                selected = theme == ThemePreference.LIGHT,
                                onClick = { onThemeChange(ThemePreference.LIGHT) }
                            )
                            SingleChoiceRow(
                                label = stringResource(Res.string.theme_preference_dark),
                                selected = theme == ThemePreference.DARK,
                                onClick = { onThemeChange(ThemePreference.DARK) }
                            )
                            androidx.compose.foundation.layout.Spacer(Modifier.height(4.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SectionHeader(text: String) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
        )
        HorizontalDivider(color = MaterialTheme.colorScheme.surfaceVariant)
    }
}

@Composable
private fun SingleChoiceRow(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
) {
    ListItem(
        headlineContent = { Text(label) },
        trailingContent = { RadioButton(selected = selected, onClick = onClick) },
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 0.dp),
        colors = ListItemDefaults.colors(containerColor = MaterialTheme.colorScheme.surface)
    )
}