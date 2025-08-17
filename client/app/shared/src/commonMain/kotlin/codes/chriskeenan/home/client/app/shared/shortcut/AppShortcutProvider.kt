package codes.chriskeenan.home.client.app.shared.shortcut

public fun interface AppShortcutProvider {

    public suspend fun get(): List<AppShortcut>

    public companion object
}