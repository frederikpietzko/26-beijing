---
layout: intro
class: section-intro
---

# Coming next

## On the roadmap

---
class: code-slide code-large
---

# Rich errors

````md magic-move
```kotlin no-compile
sealed interface UserResult
data class Found(val user: User) : UserResult
data object NotFound : UserResult
data object PermissionDenied : UserResult

fun loadUser(id: Long): UserResult
```
```kotlin no-compile
error object NotFound
error class PermissionDenied(val reason: String)

fun loadUser(id: Long): User | NotFound | PermissionDenied
```
````

<div v-click="1" class="flag-block reveal-below">

```kts gradle no-compile
kotlin {
    compilerOptions.freeCompilerArgs.add("-Xrich-errors")
}
```

</div>

---
class: code-slide code-dense
---

# Handling rich errors

<SmartCast text="user" :line="3" :until="1">
<InlineCompilerError text="when" :line="2" message="'when' expression must be exhaustive. Add the 'NotFound' branch or an 'else' branch." :on="1">

````md magic-move
```kotlin no-compile
fun profileState(id: Long): ProfileState =
    when (val user = loadUser(id)) {
        is User -> ProfileState.Content(user)
        is NotFound -> ProfileState.Empty
        is PermissionDenied -> ProfileState.SignIn
    }
```
```kotlin no-compile
fun profileState(id: Long): ProfileState =
    when (val user = loadUser(id)) {
        is User -> ProfileState.Content(user)
        is PermissionDenied -> ProfileState.SignIn
    }
```
```kotlin no-compile
fun emailOf(id: Long): String | NotFound | PermissionDenied =
    loadUser(id)|.email
```
````

</InlineCompilerError>
</SmartCast>

---
class: code-slide
---

# inline value class

````md magic-move
```kotlin no-compile
@JvmInline
value class UserId(val raw: Long)

fun findUser(id: UserId): User?
```
```kotlin no-compile
inline value class UserId(val raw: Long)

fun findUser(id: UserId): User?
```
```kotlin no-compile
inline value class UserId(val raw: Long)

value class Price(val cents: Long, val currency: String)
```
````

<div v-click="1" class="flag-block reveal-below">

```kts gradle no-compile
kotlin {
    compilerOptions.freeCompilerArgs.add("-XXLanguage:+ExplicitInlineValueClassesSyntax")
}
```

</div>

---
class: code-slide code-dense
---

# Full value classes

<InlineCompilerError text="a === b" message="Identity equality for arguments of types 'Price' and 'Price' is prohibited." :on="1">
<InlineCompilerError text="a.copy(cents = 100)" message="Unresolved reference 'copy' on receiver of type 'Price'." :on="1">

````md magic-move
```kotlin no-compile
data class Price(val cents: Long, val currency: String)

a == b
a === b
a.copy(cents = 100)
```
```kotlin no-compile
value class Price(val cents: Long, val currency: String)

a == b
a === b
a.copy(cents = 100)
```
```kotlin no-compile
sealed interface LoadState
value class Loaded(val items: List<Item>) : LoadState
value object Loading : LoadState
```
````

</InlineCompilerError>
</InlineCompilerError>

<div v-click="1" class="flag-block reveal-below">

```kts gradle no-compile
kotlin {
    compilerOptions.freeCompilerArgs.add("-Xfull-value-classes")
}
```

</div>

---
class: code-slide
---

# Companion blocks

````md magic-move
```kotlin no-compile
data class Price(val cents: Long, val currency: String) {
    companion object {
        val Free = Price(0, "CNY")
        fun yuan(amount: Long) = Price(amount * 100, "CNY")
    }
}
```
```kotlin no-compile
data class Price(val cents: Long, val currency: String) {
    companion {
        val Free = Price(0, "CNY")
        fun yuan(amount: Long) = Price(amount * 100, "CNY")
    }
}
```
```kotlin no-compile
companion fun Intent.share(text: String): Intent =
    Intent(Intent.ACTION_SEND)
        .setType("text/plain")
        .putExtra(Intent.EXTRA_TEXT, text)

startActivity(Intent.share("Look at this!"))
```
````

<div v-click="1" class="flag-block reveal-below">

```kts gradle no-compile
kotlin {
    compilerOptions.freeCompilerArgs.add("-Xcompanion-blocks-and-extensions")
}
```

</div>

---
class: code-slide
kodee: false
---

# lateinit val

````md magic-move
```kotlin no-compile
@AndroidEntryPoint
class FeedActivity : ComponentActivity() {
    @Inject
    lateinit var analytics: Analytics

    override fun onResume() {
        super.onResume()
        analytics.track("feed_opened")
    }
}
```
```kotlin no-compile
@AndroidEntryPoint
class FeedActivity : ComponentActivity() {
    @set:Inject
    lateinit val analytics: Analytics

    override fun onResume() {
        super.onResume()
        analytics.track("feed_opened")
    }
}
```
````

<div v-click="1" class="flag-block reveal-below">

```kts gradle no-compile
kotlin {
    compilerOptions.freeCompilerArgs.add("-XXLanguage:+LateinitVals")
}
```

</div>

---
class: diagram-slide
kodee: false
---

# What lands when

<ReleasePlan :scale="1.3" :releases="[
  { version: '2.5.0', when: 'Released', items: [
    { name: 'Name-based destructuring', level: 'stable' },
    { name: 'Unused return value checker', level: 'stable' },
    { name: 'Compile-time constants', level: 'stable' },
    { name: 'Companion blocks', level: 'experimental' },
    { name: 'Full value classes', level: 'experimental' },
    { name: 'Strict equality', level: 'experimental' },
  ] },
  { version: 'Next', when: 'Planned', items: [
    { name: 'Companion blocks', level: 'beta' },
    { name: 'Inline value classes', level: 'beta' },
    { name: 'lateinit val', level: 'alpha' },
    { name: 'Rich errors', level: 'experimental' },
  ] },
  { version: 'Later', when: 'Planned', items: [
    { name: 'Explicit context arguments', level: 'stable' },
    { name: 'Companion blocks', level: 'stable' },
    { name: 'Inline value classes', level: 'stable' },
    { name: 'Collection literals', level: 'beta' },
    { name: 'Full value classes', level: 'beta' },
  ] },
]" />
