package codes.chriskeenan.home.client.app.shared.util

import codes.chriskeenan.home.client.app.shared.di.ApplicationScoped
import codes.chriskeenan.home.client.app.shared.theme.ThemePreference
import com.mooncloak.kodetools.storagex.keyvalue.MutableKeyValueProperty
import com.mooncloak.kodetools.storagex.keyvalue.MutableKeyValueStorage
import com.mooncloak.kodetools.storagex.keyvalue.property
import me.tatarka.inject.annotations.Inject

@ApplicationScoped
public class ThemeSettings @Inject public constructor(
    storage: MutableKeyValueStorage<String>
) {

    public val themePreference: MutableKeyValueProperty<ThemePreference> by storage.property<ThemePreference>(key = "theme_preference")
}