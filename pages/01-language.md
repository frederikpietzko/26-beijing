---
layout: intro
class: section-intro
---

# Language

## What changed in your code this year

---
class: code-slide
kodee: false
---

# Unused return values

<Warning text="email.trim()" message="Unused return value of 'trim'." :until="1">
<Warning text="email.lowercase()" message="Unused return value of 'lowercase'." :until="1">
<Warning text="state.copy(loading = true)" message="Unused return value of 'copy'." :at="2">

````md magic-move
```kotlin no-compile
fun normalize(email: String): String {
    email.trim()
    email.lowercase()
    return email
}
```
```kotlin no-compile
fun normalize(email: String): String =
    email.trim().lowercase()
```
```kotlin no-compile
@file:MustUseReturnValues

data class FeedState(
    val items: List<Item>,
    val loading: Boolean,
)

fun onRefresh(state: FeedState): FeedState {
    state.copy(loading = true)
    return state
}
```
````

</Warning>
</Warning>
</Warning>

<div v-click="3" class="flag-block reveal-below">

```kts gradle no-compile
kotlin {
    compilerOptions.freeCompilerArgs.add("-Xreturn-value-checker=full")
}
```

</div>

---
class: code-slide
---

# Strict equality

<Warning text="message.id == chat.id" message="Comparison is always unsuccessful because 'MessageId' and 'ChatId' are incompatible types with structural equality." :at="1" :until="2">

````md magic-move
```kotlin no-compile
data class ChatId(val value: Long)
data class MessageId(val value: Long)

if (message.id == chat.id) {
    markAsRead(message)
}
```
```kotlin no-compile
data class ChatId(val value: Long)
data class MessageId(val value: Long)

if (message.id == chat.id) {
    markAsRead(message)
}
```
```kotlin no-compile
data class ChatId(val value: Long)
data class MessageId(val value: Long)

if (message.chatId == chat.id) {
    markAsRead(message)
}
```
````

</Warning>

<div v-click="1" class="flag-block reveal-below">

```kts gradle no-compile
kotlin {
    compilerOptions.freeCompilerArgs.add("-Xstrict-equality-for-structural-classes")
}
```

</div>

---
class: code-slide code-large
---

# Explicit backing fields

<SmartCast text="state" :line="6" :at="1">

````md magic-move
```kotlin no-compile
class FeedViewModel : ViewModel() {
    private val _state = MutableStateFlow(FeedState())
    val state: StateFlow<FeedState> get() = _state

    fun refresh() {
        _state.update { it.copy(loading = true) }
    }
}
```
```kotlin no-compile
class FeedViewModel : ViewModel() {
    val state: StateFlow<FeedState>
        field = MutableStateFlow(FeedState())

    fun refresh() {
        state.update { it.copy(loading = true) }
    }
}
```
````

</SmartCast>

---
class: code-slide code-large
---

# Name-based destructuring

````md magic-move
```kotlin no-compile
data class User(val username: String, val email: String)

val (email, username) = user
println(email) // alice
```
```kotlin no-compile
data class User(val username: String, val email: String)

(val email, val username) = user
println(email) // alice@example.com
```
```kotlin no-compile
data class User(val username: String, val email: String)

(val mail = email, val name = username) = user
println(mail) // alice@example.com
```
```kotlin no-compile
data class User(val username: String, val email: String)

val [username, email] = user
println(email) // alice@example.com
```
```kotlin no-compile
data class User(val username: String, val email: String)

val (email, username) = user
println(email) // alice@example.com
```
````

<div v-click="4" class="flag-block reveal-below">

```kts gradle no-compile
kotlin {
    compilerOptions.freeCompilerArgs.add("-Xname-based-destructuring=complete")
}
```

</div>

---
class: code-slide code-dense
---

# Compile-time constants

<InlineCompilerError text="&quot;&quot;&quot;\nSELECT * FROM users\nWHERE active = 1\n&quot;&quot;&quot;.trimIndent()" message="Annotation argument must be a compile-time constant." :until="1">

```kotlin no-compile
@Dao
interface UserDao {
    @Query("""
        SELECT * FROM users
        WHERE active = 1
    """.trimIndent())
    fun findActive(): Flow<List<User>>
}
```

</InlineCompilerError>

<div v-click="1" class="punchline reveal-below">Kotlin 2.5: evaluated at compile time</div>

---
class: code-slide code-large
---

# Stable since 2.3

````md magic-move
```kotlin no-compile
fun title(tab: Tab): String {
    if (tab == Tab.INBOX) return "Inbox"
    return when (tab) {
        Tab.HOME -> "Home"
        Tab.FRIENDS -> "Friends"
    }
}
```
```kotlin no-compile
fun userFromLink(id: String?): User? =
    id?.toLongOrNull()?.let { userDao.find(it) }
```
```kotlin no-compile
fun userFromLink(id: String?): User? =
    userDao.find(id?.toLongOrNull() ?: return null)
```
```kotlin no-compile
class FeedCache {
    typealias Entries = MutableMap<Long, Post>

    private val entries: Entries = mutableMapOf()
}
```
````

---
class: code-slide
---

# Collection literals

<TypeHint :line="1" text="ids" type="List<Int>" :at="1" :until="2">

````md magic-move
```kotlin no-compile
val ids = listOf(1, 2, 3)
val tags: MutableList<String> = mutableListOf()
grant(user, setOf(Role.ADMIN, Role.USER))
```
```kotlin no-compile
val ids = [1, 2, 3]
val tags: MutableList<String> = []
grant(user, [Role.ADMIN, Role.USER])
```
```kotlin no-compile
class Route(val segments: List<String>) {
    companion object {
        operator fun of(vararg segments: String) = Route(segments.toList())
    }
}

val deepLink: Route = ["app", "feed", "42"]
```
````

</TypeHint>

<div v-click="1" class="flag-block reveal-below">

```kts gradle no-compile
kotlin {
    compilerOptions.freeCompilerArgs.add("-Xcollection-literals")
}
```

</div>

---
class: code-slide code-large
---

# Context-sensitive resolution

````md magic-move
```kotlin no-compile
fun title(tab: Tab) = when (tab) {
    Tab.HOME -> "Home"
    Tab.FRIENDS -> "Friends"
    Tab.INBOX -> "Inbox"
}
```
```kotlin no-compile
fun title(tab: Tab) = when (tab) {
    HOME -> "Home"
    FRIENDS -> "Friends"
    INBOX -> "Inbox"
}
```
```kotlin no-compile
fun openInbox(state: AppState) = state.copy(tab = INBOX)

fun isHome(state: AppState) = state.tab == HOME
```
````

<div v-click="1" class="flag-block reveal-below">

```kts gradle no-compile
kotlin {
    compilerOptions.freeCompilerArgs.add("-Xcontext-sensitive-resolution")
}
```

</div>

---
class: code-slide
---

# Context parameters

<TypeHint :line="7" context="Analytics" :until="1">

````md magic-move
```kotlin no-compile
context(analytics: Analytics)
fun checkout(cart: Cart) {
    analytics.track("checkout", "total" to cart.total)
}

fun onCheckoutClicked(analytics: Analytics, cart: Cart) =
    context(analytics) {
        checkout(cart)
    }
```
```kotlin no-compile
context(analytics: Analytics)
fun checkout(cart: Cart) {
    analytics.track("checkout", "total" to cart.total)
}

fun onCheckoutClicked(analytics: Analytics, cart: Cart) =
    checkout(cart, analytics = analytics)
```
````

</TypeHint>

<div v-click="1" class="flag-block reveal-below">

```kts gradle no-compile
kotlin {
    compilerOptions.freeCompilerArgs.add("-Xexplicit-context-arguments")
}
```

</div>
