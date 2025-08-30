package codes.chriskeenan.home.client.core.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Immutable
@Serializable
public enum class ThemePreference(
    public val serialName: String
) {

    @SerialName(value = "dark")
    Dark(serialName = "dark"),

    @SerialName(value = "light")
    Light(serialName = "light"),

    @SerialName(value = "system_default")
    System(serialName = "system_default");

    public companion object {

        public operator fun get(serialName: String): ThemePreference? =
            entries.firstOrNull { preference ->
                preference.serialName.equals(
                    serialName,
                    ignoreCase = true
                )
            }
    }
}

@Suppress("NOTHING_TO_INLINE")
@Composable
@ReadOnlyComposable
public inline fun ThemePreference.isInDarkTheme(): Boolean =
    when (this) {
        ThemePreference.Dark -> true
        ThemePreference.Light -> false
        ThemePreference.System -> isSystemInDarkTheme()
    }

public val LocalThemePreference: ProvidableCompositionLocal<ThemePreference> =
    staticCompositionLocalOf { ThemePreference.System }