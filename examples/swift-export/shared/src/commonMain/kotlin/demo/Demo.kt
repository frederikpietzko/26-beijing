package demo

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

enum class Tab { HOME, FRIENDS, INBOX }

sealed interface Screen {
    class Home : Screen
    class Profile(val id: Long) : Screen
    class Settings : Screen
}

class Post(val title: String)

class FeedRepository {
    suspend fun load(): List<Post> = listOf(Post("hello"))

    fun updates(): Flow<Post> = flowOf(Post("live"))
}

fun current(): Screen = Screen.Home()

fun limit(value: Int?): Int = value ?: 20
