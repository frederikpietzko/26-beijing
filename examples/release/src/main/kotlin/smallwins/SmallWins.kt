package smallwins

enum class Tab { HOME, FRIENDS, INBOX }

fun title(tab: Tab): String {
    if (tab == Tab.INBOX) return "Inbox"
    return when (tab) {
        Tab.HOME -> "Home"
        Tab.FRIENDS -> "Friends"
    }
}

class User(val name: String)

object userDao {
    private val all = mapOf(1L to User("alice"))
    fun find(id: Long): User? = all[id]
}

fun userFromLinkBefore(id: String?): User? =
    id?.toLongOrNull()?.let { userDao.find(it) }

fun userFromLink(id: String?): User? =
    userDao.find(id?.toLongOrNull() ?: return null)

class Post(val title: String)

class FeedCache {
    typealias Entries = MutableMap<Long, Post>

    private val entries: Entries = mutableMapOf()

    fun put(id: Long, post: Post) {
        entries[id] = post
    }
}

fun main() {
    println(title(Tab.FRIENDS))
    println(userFromLinkBefore("1")?.name + " " + userFromLinkBefore("x"))
    println(userFromLink("1")?.name + " " + userFromLink("x"))
}
