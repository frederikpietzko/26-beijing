package contextsensitive

enum class Tab { HOME, FRIENDS, INBOX }

data class AppState(val tab: Tab)

fun title(tab: Tab) = when (tab) {
    HOME -> "Home"
    FRIENDS -> "Friends"
    INBOX -> "Inbox"
}

fun openInbox(state: AppState) = state.copy(tab = INBOX)

fun isHome(state: AppState) = state.tab == HOME

fun main() {
    println(title(Tab.INBOX))
    println(openInbox(AppState(Tab.HOME)))
    println(isHome(AppState(Tab.HOME)))
}
