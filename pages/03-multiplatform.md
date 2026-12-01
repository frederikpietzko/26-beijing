---
layout: intro
class: section-intro
---

# Swift export

## Kotlin as a Swift API, Beta in 2.5

---
class: diagram-slide
clicks: 1
kodee: false
---

# Objective-C in the middle

<ExportPath :step="$clicks" />

---
class: code-slide pair-large
clicks: 1
---

# Sealed types

<div class="code-pair">
<div>
<span class="lang-label">Kotlin</span>

```kotlin no-compile
sealed interface Screen {
    class Home : Screen
    class Profile(val id: Long) : Screen
    class Settings : Screen
}
```

</div>
<div>
<span class="lang-label">{{ $clicks === 0 ? 'Swift · Objective-C export' : 'Swift · Swift export' }}</span>

````md magic-move
```swift
switch screen {
case is Screen.Home: showHome()
case is Screen.Profile: showProfile()
case is Screen.Settings: showSettings()
default: fatalError()
}
```
```swift
switch screen.sealedType() {
case .home: showHome()
case .profile: showProfile()
case .settings: showSettings()
}
```
````

</div>
</div>

---
class: diagram-slide
---

# Swift export roadmap

<Timeline :items="[
  { when: '2.2.20', title: 'Experimental', sub: 'on by default' },
  { when: '2.4.0', title: 'Alpha', sub: 'async, AsyncSequence' },
  { when: '2.4.20', title: 'Sealed types', sub: 'Swift subclasses' },
  { when: '2.5.0', title: 'Beta', sub: 'new DSL, publishable config', accent: true },
  { when: 'Planned', title: 'Stable', sub: 'no date yet' },
]" :scale="1.5" :offset="8" />

---
class: diagram-slide
---

# Roadmap: UI and tools

<CardGrid :columns="3" :scale="1.4" :cards="[
  { title: 'Native text input', body: 'the default in Compose for iOS', icon: 'edit', tag: 'new' },
  { title: 'Graphite in Skiko', body: 'more reliable rendering, future GPU support', icon: 'view', tag: 'new' },
  { title: 'Wasm stable', body: 'Kotlin/Wasm and Compose for web out of Beta', icon: 'cloud', tag: 'new' },
  { title: 'Native debugger', body: 'faster, more reliable Kotlin/Native debugging', icon: 'debug' },
  { title: 'Agentic tooling', body: 'Kotlin LSP, IntelliJ LSP and the IDE CLI', icon: 'bot' },
  { title: 'Kotlin Toolchain', body: 'a single entry point into Kotlin', icon: 'tool', tag: 'new' },
]" />
