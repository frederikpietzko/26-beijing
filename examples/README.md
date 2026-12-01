# Examples

Real compiler output for the snippets on the slides (house rule: every warning, error or
result shown on a slide is reproduced here first).

| Build | Kotlin | What it covers |
|-------|--------|----------------|
| `release/` | 2.5.0-RC2 | the language features, with mobile-flavoured examples (StateFlow, state reducers, Room-style DAO) |
| `complete/` | 2.5.0-RC2 | `-Xname-based-destructuring=complete`: `val (a, b)` matches by name |
| `swift-export/` | 2.5.0-RC2 | Swift export: the Swift API generated for the Multiplatform slides (enum, nested sealed types, suspend, Flow, `Int?`) |
| `legacy/` | 2.3.21 | "before" behaviour: compile-time constants |

`src/main` compiles (warnings are expected and are what the slides show);
`legacy/src/broken` holds code that is broken on purpose and is compiled on demand to read its errors.

```bash
./gradlew -p release build
./gradlew -p release runExample -Pmain=backingfields.FeedKt
```

Swift export generates its Swift API on Linux too, from cross-compiled iOS klibs. The task only exists
with Xcode's environment variables set, so pass a fake set:

```bash
O=$PWD/swift-export/build/xcode
CONFIGURATION=Debug SDK_NAME=iphonesimulator ARCHS=arm64 PLATFORM_NAME=iphonesimulator \
  TARGET_BUILD_DIR=$O BUILT_PRODUCTS_DIR=$O FRAMEWORKS_FOLDER_PATH=Frameworks \
  ENABLE_USER_SCRIPT_SANDBOXING=NO IPHONEOS_DEPLOYMENT_TARGET=18.0 \
  ./gradlew -p swift-export :shared:iosSimulatorArm64SwiftExport
```

The result is `swift-export/shared/build/SwiftExport/iosSimulatorArm64/files/Shared/Shared.swift`:
`sealedType()` returns `Screen_SealedType` with `.home`, `.profile`, `.settings`; `load()` is
`async throws`; `updates()` is a `KotlinTypedFlow<Post>` with `asAsyncSequence()`; `Int?` is `Int32?`.
Top-level extensions become Swift extensions: `extension Swift.String { func isValidEmail() }`,
`extension Post { var isLong }`, `extension Tab { func next() }`.
Compiling and linking the Swift side still needs a Mac with Xcode. Compose Multiplatform snippets are
taken from the official documentation.
