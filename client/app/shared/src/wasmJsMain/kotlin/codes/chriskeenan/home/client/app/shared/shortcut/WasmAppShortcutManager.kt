package codes.chriskeenan.home.client.app.shared.shortcut

public operator fun AppShortcutManager.Companion.invoke(): AppShortcutManager = WasmAppShortcutManager()

internal class WasmAppShortcutManager internal constructor() : AppShortcutManager {

    override suspend fun get(id: String): AppShortcut? = null

    override suspend fun set(shortcuts: Collection<AppShortcut>) {
    }

    override suspend fun remove(id: String) {
    }

    override suspend fun clear() {
    }
}