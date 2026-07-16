# Publishing ComposeCraft

ComposeCraft can be consumed three ways: copy-paste, Gradle module, or published artifact.

## JitPack (recommended for open source)

1. Push this repo to GitHub (e.g. `yourusername/ComposeCraft`)
2. Create a release tag: `git tag v1.0.0 && git push origin v1.0.0`
3. Add JitPack to your project:

```kotlin
// settings.gradle.kts
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
    }
}

// app/build.gradle.kts
dependencies {
    implementation("com.github.yourusername:ComposeCraft:1.0.0")
}
```

Replace `yourusername` with your GitHub username. JitPack builds the `:composecraft` module automatically via `jitpack.yml`.

## Local Maven (`publishToMavenLocal`)

```bash
./gradlew :composecraft:publishReleasePublicationToMavenLocal
```

Then in your app:

```kotlin
repositories { mavenLocal() }

dependencies {
    implementation("com.composecraft:composecraft:1.0.0")
}
```

## Gradle module (monorepo)

Copy the `composecraft/` folder and add to `settings.gradle.kts`:

```kotlin
include(":composecraft")
```

```kotlin
dependencies {
    implementation(project(":composecraft"))
}
```

## Version bumps

Edit `COMPOSECRAFT_VERSION` in `gradle.properties`, tag the release, and JitPack will rebuild.
