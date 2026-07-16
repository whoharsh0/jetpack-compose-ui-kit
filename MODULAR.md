# Modular artifacts

ComposeCraft v3 publishes three Gradle modules:

| Module | Artifact ID | Contents |
|--------|-------------|----------|
| `:composecraft-core` | `composecraft-core` | Utilities, state, network, Room, ViewModels |
| `:composecraft-theme` | `composecraft-theme` | Theme presets, tokens, typography |
| `:composecraft` | `composecraft` | Full UI kit (depends on core + theme) |

## Consumer dependencies

```kotlin
// Utilities only
implementation("com.composecraft:composecraft-core:3.0.0")

// Themes only
implementation("com.composecraft:composecraft-theme:3.0.0")

// Full library (recommended)
implementation("com.composecraft:composecraft:3.0.0")
```

## Publish all modules

```bash
./gradlew :composecraft-core:publishReleasePublicationToMavenLocal
./gradlew :composecraft-theme:publishReleasePublicationToMavenLocal
./gradlew :composecraft:publishReleasePublicationToMavenLocal
```
