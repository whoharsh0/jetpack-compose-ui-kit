# ComposeCraft — The Complete Learning Course

> **What this is:** A long, blunt, beginner-friendly walkthrough of *everything* we built in this repo — from “what even is Android?” to “how does JitPack publish my library?”  
> **Who it’s for:** You, if you barely know Compose/Android and need to understand this project cold (or explain it in an interview).  
> **Also public-friendly:** Safe to keep in the repo. No secrets. Just teaching.

Repo: https://github.com/whoharsh0/jetpack-compose-ui-kit  
Companion lists: [CATALOGUE.md](CATALOGUE.md) · [README.md](README.md) · [PUBLISHING.md](PUBLISHING.md)

---

## How to use this document

Read it in order the first time. Then treat later chapters as a reference.

Suggested path:

1. Chapters 1–4 → vocabulary  
2. Chapters 5–8 → how the project is wired  
3. Chapters 9–14 → what we actually shipped (UI, themes, icons, utils)  
4. Chapters 15–18 → apps, tests, CI  
5. Chapters 19–21 → shipping to the world (JitPack / Maven)  
6. Chapter 22 → interview-style Q&A  

When you see a path like `composecraft/.../PrimaryGradientButton.kt`, open it in the IDE and read it while you read this.

---

# Chapter 1 — What the hell did we build?

**ComposeCraft** is a **Jetpack Compose UI kit** for Android.

In plain English:

- It’s a **library** (reusable code), not “one finished consumer app.”
- It gives you **ready-made UI pieces**: buttons, cards, inputs, chat bubbles, etc.
- It gives you **full screens** (login, shop, chat…) so you can assemble apps faster.
- It gives you **100 visual themes** you can switch with one enum value.
- It gives you **134 SVG icons** as Android vector drawables + a Compose helper.
- It gives you **180 utility functions** (validation, formatting, networking helpers…).
- It includes two **apps** so humans can *see* the kit:
  - `:catalog` — browse / search / copy snippets / SVG gallery  
  - `:sample` — a demo flow (onboarding → auth → home/shop)

### Numbers (v3.1.0)

| Thing | Count |
|-------|------:|
| UI components | 119 |
| SVG icons | 134 |
| Screen templates | 24 |
| Theme presets | 100 |
| Core utilities | 180 |
| Gradle modules | 5 main (+ optional extras) |

### Why build a UI kit at all?

Without a kit, every Android app reinvents:

- the same login screen  
- the same settings rows  
- the same “empty state”  
- the same theme colors  

A UI kit is **shared design system + code**. You depend on it once, then call composables.

### What ComposeCraft is *not*

- Not a full product like Instagram  
- Not Flutter / React Native (those are different UI stacks)  
- Not “XML layouts” era Android (Compose replaces most of that for new UI)  
- Not magic — everything is normal Kotlin + Compose code you can read

---

# Chapter 2 — Absolute basics (assume you know nothing)

## 2.1 What is Android?

Android is Google’s mobile OS. Apps are packages (APK/AAB) installed on phones/emulators.

An Android app typically has:

- **Activities** — entry screens / windows hosted by the OS  
- **UI** — what the user sees  
- **Logic** — network, database, validation  
- **Resources** — images, strings, drawables, themes  

## 2.2 What is Kotlin?

Kotlin is the language we write Android apps in (Java still works; Kotlin is standard now).

Things you’ll see constantly:

```kotlin
fun greet(name: String): String {
    return "Hello, $name"
}

data class User(val id: String, val name: String)

val users = listOf(User("1", "Ada"), User("2", "Lin"))
```

**If we didn’t use Kotlin:** we’d use Java (more verbose) or another stack entirely (Flutter/Dart, RN/JS).

## 2.3 What is Jetpack Compose?

**Compose** is Android’s modern UI toolkit.

Old way (simplified):

1. Write XML layout files  
2. Find views by ID in Kotlin/Java  
3. Mutate them (`textView.text = "..."`)

Compose way:

1. Write **functions** annotated `@Composable`  
2. UI is a function of **state**  
3. When state changes, Compose **recomposition** redraws what needs updating  

```kotlin
@Composable
fun Hello(name: String) {
    Text(text = "Hello, $name")
}
```

**If we didn’t use Compose:** XML + Views, or Flutter, or Compose Multiplatform for multi-OS (we’re Android-first here).

## 2.4 What is Material 3?

**Material Design 3** is Google’s design system (colors, typography, shapes, components).

Compose’s `material3` library gives you `Button`, `TextField`, `Scaffold`, `ColorScheme`, etc.

ComposeCraft **builds on Material 3**, then adds styled wrappers and themes on top.

**Alternatives:** custom design from scratch, Material 2, Cupertino-like clones, totally bespoke tokens.

## 2.5 What is a library module vs an app module?

| Type | Plugin | Output | Purpose |
|------|--------|--------|---------|
| Application | `com.android.application` | APK you install | `:catalog`, `:sample` |
| Library | `com.android.library` | AAR others depend on | `:composecraft`, `:composecraft-core`, `:composecraft-theme` |

Users of ComposeCraft usually depend on the **library** AARs.  
*We* also ship apps so the library is demonstrable.

---

# Chapter 3 — The mental model of *this* repo

Think of five boxes:

```
┌─────────────────── apps (installable) ───────────────────┐
│  :catalog  (browse kit)     :sample  (demo product flow) │
└──────────────────────────────▲───────────────────────────┘
                               │ depends on
┌──────────────────────────────┴───────────────────────────┐
│  :composecraft  (UI components + templates + SVG icons)  │
└───────────────▲──────────────────────────▲───────────────┘
                │ api()                    │ api()
┌───────────────┴──────────┐  ┌────────────┴───────────────┐
│ :composecraft-core       │  │ :composecraft-theme        │
│ utilities, Room, net…    │  │ 100 ThemePreset + tokens   │
└──────────────────────────┘  └────────────────────────────┘
```

### Why split into modules?

1. **Smaller downloads** — someone may want *only* utilities or *only* themes.  
2. **Faster builds** — Gradle can compile modules independently.  
3. **Clear boundaries** — core shouldn’t depend on fancy buttons.  
4. **Publishing** — Maven/JitPack can publish three artifacts.

**If we didn’t modularize:** one giant module. Simpler at first, uglier as it grows, harder for consumers who want “just themes.”

See also: [MODULAR.md](MODULAR.md).

---

# Chapter 4 — Tools we used (and why)

## 4.1 JDK 17

Android Gradle Plugin modern versions expect a recent JDK. We use **Java 17**.

- Local: install Temurin/Oracle JDK 17  
- CI: `actions/setup-java` with `java-version: "17"`  
- JitPack: `jitpack.yml` pins OpenJDK 17  

**If we used JDK 11:** older AGP only; current AGP 8.x wants 17.  
**Alternative:** JDK 21 often works too, but we standardized on 17 for widest CI compatibility.

## 4.2 Gradle + Gradle Wrapper

**Gradle** builds the project.  
**Wrapper** (`gradlew` / `gradlew.bat`) downloads the right Gradle version so everyone builds the same way.

```bash
./gradlew :catalog:assembleDebug
./gradlew.bat :catalog:assembleDebug   # Windows
```

**If we didn’t use the wrapper:** “works on my machine” hell.  
**Alternatives:** Bazel, Buck (rare for indie Android libs).

## 4.3 Android Gradle Plugin (AGP)

Version in this repo: **8.13.2** (`gradle/libs.versions.toml`).

AGP teaches Gradle how to compile Android modules, package resources, produce APK/AAR.

## 4.4 Kotlin Gradle plugin + Compose compiler plugin

```kotlin
alias(libs.plugins.kotlin.android)
alias(libs.plugins.kotlin.compose)
```

Compose used to need a separate compiler option; Kotlin 2.0 uses the **Compose compiler plugin**.

## 4.5 Version catalog (`libs.versions.toml`)

Central place for dependency versions:

```toml
[versions]
kotlin = "2.0.21"
composeBom = "2024.12.01"

[libraries]
androidx-material3 = { group = "androidx.compose.material3", name = "material3" }
```

Then in modules:

```kotlin
implementation(libs.androidx.material3)
```

**Why:** one bump updates many modules.  
**If we didn’t:** copy-paste version strings everywhere (drift + pain).  
**Alternatives:** `buildSrc`, convention plugins, hardcoding.

## 4.6 Git + GitHub

Source of truth. Public repo name chosen for search:

`whoharsh0/jetpack-compose-ui-kit`

Topics: `jetpack-compose`, `ui-kit`, `material3`, etc.

## 4.7 GitHub Actions (CI)

File: `.github/workflows/ci.yml`

On every push/PR to main:

1. Build all modules  
2. Run unit tests  
3. Verify Paparazzi screenshots  

On version tags `v*`:

4. Smoke-test publishing to Maven Local  

**If we didn’t have CI:** regressions sneak in; screenshots drift unnoticed.

## 4.8 Paparazzi

Screenshot testing **without an emulator** — renders Compose on the JVM and compares PNGs.

```bash
./gradlew :composecraft:recordPaparazziRelease   # create/update goldens
./gradlew :composecraft:verifyPaparazziRelease   # CI checks
```

**If we didn’t:** visual bugs only found by human eyes / slow emulator tests.  
**Alternatives:** Roborazzi, screenshot tests on device, manual QA only.

## 4.9 KSP (Kotlin Symbol Processing)

Used for **Room** database code generation in `:composecraft-core`.

```kotlin
ksp(libs.androidx.room.compiler)
```

**If we didn’t:** write SQL boilerplate by hand, or use another DB layer.  
**Alternatives:** kapt (older), SQLDelight, Realm, etc.

---

# Chapter 5 — Project layout (walk the folders)

```
ComposeCraft/
├── settings.gradle.kts      # which modules exist
├── build.gradle.kts         # root plugins (apply false)
├── gradle/
│   ├── libs.versions.toml   # versions + deps
│   └── wrapper/             # Gradle version pin
├── gradle.properties        # COMPOSECRAFT_VERSION=3.1.0
├── jitpack.yml              # how JitPack builds us
├── .github/workflows/ci.yml
├── composecraft-core/       # utilities + data helpers
├── composecraft-theme/      # ThemePreset + theme wrapper
├── composecraft/            # UI kit + templates + SVG/drawables
├── catalog/                 # browse app
├── sample/                  # demo app
├── tools/                   # generators (components, SVG)
├── docs/screenshots/        # README images
├── CATALOGUE.md             # full inventory
└── LEARNING.md              # this course
```

### Important indexes (search these in IDE)

| Object | Job |
|--------|-----|
| `ComposeCraftIndex` | Counts + version |
| `ComposeCraftSvgIndex` | All 134 icons → drawable res |
| `ComposeCraftUtilitiesIndex` | Utility function count/map |
| `CatalogRepository` | Catalog app’s list of components/templates |

---

# Chapter 6 — Gradle wiring (how modules depend)

### Root `settings.gradle.kts`

```kotlin
include(":composecraft-core")
include(":composecraft-theme")
include(":composecraft")
include(":catalog")
include(":sample")
```

Repositories: Google Maven + Maven Central (AndroidX lives on Google’s repo).

### `:composecraft` depends with `api()`

```kotlin
api(project(":composecraft-core"))
api(project(":composecraft-theme"))
```

**`api` vs `implementation`:**

- `implementation` — dependency is internal; consumers of *this* module don’t automatically get it  
- `api` — dependency is part of the public surface; consumers of `:composecraft` also see core + theme types  

We used `api` so one dependency:

```kotlin
implementation("…:composecraft:3.1.0")
```

gives you UI **and** `ThemePreset` **and** core utils without three lines.

**If we used only `implementation`:** consumers would need to add core/theme manually to use those types. Sometimes that’s desired (stricter API). We chose convenience.

---

# Chapter 7 — Compose fundamentals (using *our* code)

## 7.1 `@Composable`

Marks a UI function. Can only be called from other composables (or `setContent`).

## 7.2 `Modifier`

The Swiss-army knife for size, padding, click, background, clip, etc.

```kotlin
Modifier
    .fillMaxWidth()
    .height(56.dp)
    .clip(ComposeCraftShapes.Large)
```

Order matters. Think of modifiers as a pipeline.

## 7.3 State & recomposition (tiny taste)

```kotlin
var loading by remember { mutableStateOf(false) }
PrimaryGradientButton(
    text = "Pay",
    loading = loading,
    onClick = { loading = true },
)
```

When `loading` flips, Compose recomposes the button and shows a spinner.

**If we ignored state:** UI wouldn’t update; you’d fight the framework.

## 7.4 Theming via `MaterialTheme`

```kotlin
ComposeCraftTheme(preset = ThemePreset.SAPPHIRE) {
    // Inside here, MaterialTheme.colorScheme / typography come from the preset
    Text("Hi", color = MaterialTheme.colorScheme.primary)
}
```

Our theme wrapper lives in `:composecraft-theme` → `ComposeCraftTheme.kt`.  
Presets live in `ThemePreset` enum (100 values).

**If we didn’t wrap MaterialTheme:** every screen hardcodes colors; dark mode and brand swaps become nightmares.

## 7.5 Previews

```kotlin
@Preview(showBackground = true)
@Composable
private fun PreviewPrimaryGradientButton() {
    ComposeCraftTheme {
        PrimaryGradientButton(text = "Get Started", onClick = {})
    }
}
```

Android Studio can render this **without running the app**.

---

# Chapter 8 — Anatomy of a real component

Open: `composecraft/src/main/java/com/composecraft/ui/buttons/PrimaryGradientButton.kt`

### What it does

Full-width gradient CTA with optional loading spinner.

### Code walkthrough (concepts)

1. **Function signature** — `text`, `onClick`, `enabled`, `loading`, `modifier`  
2. **Brush.horizontalGradient** — draws a color gradient  
3. **Material3 `Button`** — accessibility, press handling, enabled state  
4. **Transparent container color** — so the gradient background shows through  
5. **`CircularProgressIndicator`** when `loading`  
6. **Design tokens** — `ComposeCraftColors`, `ComposeCraftShapes` for consistency  

### Usage

```kotlin
PrimaryGradientButton(
    text = "Get Started",
    onClick = { /* navigate or API call */ },
    loading = viewModel.isSubmitting,
)
```

### What if we didn’t build this wrapper?

You’d rewrite gradient + loading boilerplate on every screen.  
**Alternatives:** use stock `Button` only; use a third-party UI kit; copy-paste from StackOverflow forever.

### Pattern used across the kit

Almost every component follows:

1. `@Composable` public function  
2. Sensible defaults  
3. `modifier` parameter first-class  
4. Uses `MaterialTheme` / ComposeCraft tokens  
5. Often a `@Preview`  
6. Registered in `CatalogRepository` for the catalog app  

---

# Chapter 9 — Themes (100 presets)

### What is a `ThemePreset`?

An enum entry with:

- `displayName`  
- `description`  
- `category` (STANDARD, DARK, MINIMAL, ARTISTIC, NATURE, LUXURY, PLAYFUL)  
- mapping to a Material3 `ColorScheme` (light/dark)

Switching themes:

```kotlin
ComposeCraftTheme(preset = ThemePreset.NEON) {
    MyScreen()
}
```

Every Material-aware component adapts — because they read `MaterialTheme.colorScheme`, not hardcoded hex values (when written correctly).

### Browse them

Catalog app → **Theme Gallery**.

### What if we had one theme only?

Fine for a single product brand. Bad for a **UI kit** meant to demo versatility and be reusable across apps.

### Alternatives

- XML themes (`themes.xml`)  
- Manual `lightColorScheme(...)` in each app  
- External design-token JSON pipelines  

---

# Chapter 10 — SVG icons (134)

### Problem

Apps need icons. Options:

1. PNG/WebP assets per density (messy)  
2. Material Icons Extended (great, but not custom set)  
3. SVG → Android Vector Drawable  

We did **#3 at scale**.

### Pipeline

1. Precise 24×24 stroke SVGs in `composecraft/src/main/assets/svg/{category}/`  
2. Matching vector drawables `res/drawable/cc_ic_{name}.xml`  
3. Generated index `ComposeCraftSvgIndex`  
4. Compose API:

```kotlin
CraftSvgIcon(iconId = "home", contentDescription = "Home")
// or
CraftSvgIcon(resId = R.drawable.cc_ic_home, contentDescription = "Home")
```

### Generator

```bash
node tools/generate-svg-icons.mjs
```

Definitions live in `tools/generate-svg-icons.py` (source of truth for paths).  
Preview sheet for README: `tools/generate-svg-preview-sheet.mjs`.

### Why both assets/svg *and* drawables?

- **Drawables** → tintable, efficient in Android UI (`painterResource`)  
- **Raw SVG** → portable for web/docs/design handoff  

### What if we skipped icons?

Users pull Material Icons only, or ship random PNGs.  
**Alternatives:** Coil loading remote SVGs, Icon packs, Compose Multiplatform vector libs.

### Categories (12)

actions, commerce, communication, data, files, media, navigation, social, status, system, tools, user — full list in [CATALOGUE.md](CATALOGUE.md).

---

# Chapter 11 — Core utilities (180)

Module: `:composecraft-core`  
Package root: `com.composecraft.core.*`

### Why utilities in a UI kit?

Real apps need more than pretty buttons:

- validate email/phone  
- format currency / relative time  
- debounce search input  
- model `Result` / loading states  
- talk to APIs  
- store prefs  
- cache with Room  

### Major stacks inside core

| Library | What it is | Used for | If we didn’t / alternatives |
|---------|------------|----------|-----------------------------|
| **Kotlin Coroutines** | async on JVM/Android | background work, Flows | callbacks, RxJava |
| **Retrofit** | HTTP API client | typed REST calls | Ktor, Volley, raw OkHttp |
| **OkHttp** | HTTP engine | networking + logging interceptor | HttpURLConnection |
| **Gson** | JSON parse | Retrofit converter | kotlinx.serialization, Moshi |
| **DataStore** | modern prefs | key-value settings | SharedPreferences |
| **Room** | SQLite ORM | local DB entities/DAOs | SQLDelight, Realm, raw SQLite |
| **Lifecycle ViewModel** | UI-related state holders | survive config changes | manual state, presenters |
| **Compose runtime (light)** | for a few compose helpers | debounce, etc. | keep core pure Kotlin only |

### Architecture helpers you should know

- `FormStateHolder` — form fields + validation state  
- `PaginationViewModel` — paging list patterns  
- `OptimisticUiHelper` — update UI before server confirms  
- `OfflineQueue` — queue work while offline  
- `DeepLinkHandler` — parse/route deep links  
- `A11yUtilities` / `minimumTouchTarget` — accessibility basics  

### Index

`ComposeCraftUtilitiesIndex` — search it; don’t memorize all 180.

---

# Chapter 12 — Screen templates & flows

Templates live in `composecraft/.../ui/templates/`.

These are **composed screens** made from kit components — not separate products.

Examples:

- `LoginScreen`, `SignUpScreen`, `ForgotPasswordScreen`  
- `ShopScreen`, `CheckoutScreen`  
- `ChatThreadScreen`, `SocialFeedScreen`  
- `MasterAppFlowHost` — wires onboarding → auth → home/shop/search  

### Hosts vs screens

- **Screen** — one destination UI  
- **Host / Flow** — `NavHost`-style wiring between screens  

Example idea:

```kotlin
MasterAppFlowHost(
    onAuthenticated = { /* ... */ },
    onOrderPlaced = { /* ... */ },
)
```

### What if we shipped only atoms (buttons) and no templates?

Still useful, but slower for beginners. Templates sell the kit and teach composition.

### Navigation library

We use **Navigation Compose**:

```kotlin
implementation(libs.androidx.navigation.compose)
```

**Alternatives:** manual back stack, Voyager, Decompose, Appyx.

---

# Chapter 13 — The catalog app (how humans browse the kit)

Module: `:catalog`  
Entry: `MainActivity` → `setContent { CatalogApp() }`

### Responsibilities

1. List categories (`CatalogRepository.categories`)  
2. Show components with descriptions + file paths + usage snippets  
3. **Search** across components/utilities/templates  
4. **Theme gallery**  
5. **SVG gallery** + icon detail (copy usage)  
6. **Copy snippet** to clipboard  
7. Preview templates  

### Why a catalog app matters

Libraries without a visual browser get ignored. Docs alone aren’t enough.

### Data model (simplified)

```kotlin
data class CatalogComponent(
    val id: String,
    val categoryId: String,
    val name: String,
    val description: String,
    val filePath: String,
    val usageSnippet: String,
)
```

When you add a component:

1. Write the composable  
2. Register in `CatalogRepository` (or feature batch catalogs)  
3. Add preview wiring if needed  
4. Bump counts in `ComposeCraftIndex`  

Agent rules: [AGENTS.md](AGENTS.md).

### How to run

```bash
./gradlew :catalog:installDebug
```

---

# Chapter 14 — The sample app

Module: `:sample`

Purpose: prove the kit builds a believable product flow end-to-end.

```bash
./gradlew :sample:installDebug
```

Uses templates like `MasterAppFlowHost`.

**If we only had catalog:** people see atoms, not journeys.  
**If we only had sample:** hard to find one component quickly.

---

# Chapter 15 — Generators (don’t hand-type everything)

### Component generator

```powershell
./tools/generate-component.ps1 -Name MyWidget -Category layout
```

Scaffolds file + reminds you to register in catalog/index.

### SVG generators

- `tools/generate-svg-icons.mjs` — SVG + vector drawable + indexes  
- `tools/generate-svg-preview-sheet.mjs` — README sheet  
- `tools/generate-readme-previews.mjs` — overview graphics  

**Why:** consistency + scale (100+ icons). Humans mess up viewBoxes.

---

# Chapter 16 — Testing strategy

## 16.1 Unit tests (`composecraft-core`)

Pure Kotlin/JVM tests for utilities (validation, formatting, etc.).

```bash
./gradlew :composecraft-core:testReleaseUnitTest
```

**Framework:** JUnit 4 in this repo.

**Alternatives:** JUnit 5, Kotest, Truth assertions.

## 16.2 Paparazzi (UI screenshots)

File: `composecraft/src/test/java/com/composecraft/ui/ComponentScreenshots.kt`

Records PNGs under `composecraft/src/test/snapshots/`.

CI runs `verifyPaparazziRelease`. If a button’s padding changes, CI fails — that’s good.

## 16.3 Instrumented tests (optional path)

`androidTest` dependencies exist (Espresso / Compose UI Test). Heavier (needs device/emulator). We lean on unit + Paparazzi for speed.

---

# Chapter 17 — CI/CD in plain English

File: `.github/workflows/ci.yml`

### Job: `build`

- Checkout code  
- Setup JDK 17  
- Assemble libraries + apps  
- Run unit tests  

### Job: `screenshots`

- Verify Paparazzi goldens  
- Upload failure images as artifacts if broken  

### Job: `publish-check` (tags only)

- On `v1.2.3` style tags, publish to **Maven Local** inside CI as a smoke test  
- Does **not** automatically publish to Maven Central (that needs secrets/signing)

### What is a tag?

```bash
git tag v3.1.0
git push origin v3.1.0
```

Tags mark releases. JitPack often builds from tags.

---

# Chapter 18 — Consuming ComposeCraft in *another* app

Three ways (also in [PUBLISHING.md](PUBLISHING.md)):

## A) JitPack (easiest public path)

1. Repo is on GitHub (done)  
2. Tag a version  
3. Consumer adds:

```kotlin
// settings.gradle.kts
maven(url = "https://jitpack.io")

// app/build.gradle.kts
implementation("com.github.whoharsh0:jetpack-compose-ui-kit:3.1.0")
```

### What is JitPack?

A service that **clones your GitHub repo and builds it with Gradle**, then hosts the AAR.

Pros: zero Maven Central paperwork.  
Cons: first build slow; you depend on JitPack’s builders; multi-module configs need care.

`jitpack.yml` tells it to use JDK 17.

## B) Maven Local (dev)

```bash
./gradlew :composecraft:publishReleasePublicationToMavenLocal
```

Installs into `~/.m2/repository`. Great for testing publish config on your machine.

## C) Composite / module include

Copy modules into another repo or use `includeBuild`. Power-user move.

## D) Maven Central (pro path)

Documented in [MAVEN_CENTRAL.md](MAVEN_CENTRAL.md).

Needs:

- Sonatype account  
- GPG signing  
- CI secrets (`OSSRH_*`, `SIGNING_*`)  
- Proper groupId ownership (`com.composecraft` needs to be claimable)

Coordinates we aim for:

- `com.composecraft:composecraft:3.1.0`  
- `com.composecraft:composecraft-core:3.1.0`  
- `com.composecraft:composecraft-theme:3.1.0`  

**If we never publish:** people can still clone and `include(":composecraft")`, or copy-paste files. Publishing is distribution, not the core invention.

---

# Chapter 19 — `maven-publish` plugin (how an AAR becomes consumable)

In `composecraft/build.gradle.kts`:

```kotlin
plugins {
    `maven-publish`
}

android {
    publishing {
        singleVariant("release") {
            withSourcesJar()
        }
    }
}

afterEvaluate {
    publishing {
        publications {
            create<MavenPublication>("release") {
                from(components["release"])
                groupId = "com.composecraft"
                artifactId = "composecraft"
                version = "3.1.0"
            }
        }
    }
}
```

### Vocabulary

| Term | Meaning |
|------|---------|
| **groupId** | Organization namespace (`com.composecraft`) |
| **artifactId** | Library name (`composecraft`) |
| **version** | Semver-ish string (`3.1.0`) |
| **AAR** | Android Archive (classes + resources) |
| **POM** | Maven metadata XML (deps, license) |
| **sources jar** | Uploaded source for IDE navigation |

Version source of truth: `COMPOSECRAFT_VERSION` in `gradle.properties`.

---

# Chapter 20 — Design decisions & alternatives (cheat sheet)

| Decision | We chose | Alternatives | Tradeoff |
|----------|----------|--------------|----------|
| UI toolkit | Jetpack Compose | XML Views, Flutter | Native Android modern standard |
| Design system | Material 3 + presets | Fully custom | Faster + familiar |
| Language | Kotlin | Java | Concise, coroutines |
| Modules | core / theme / ui | Monolith | Flexibility vs complexity |
| Icons | SVG → VectorDrawable | PNG, Material Icons only | Crisp + tintable |
| Catalog | Dedicated app | Docs only | Discoverability |
| Screenshot tests | Paparazzi | Roborazzi / none | Fast visual CI |
| HTTP | Retrofit+OkHttp | Ktor | Ecosystem default |
| JSON | Gson | kotlinx.serialization | Simple, Retrofit-native |
| Local DB | Room | SQLDelight | Official AndroidX |
| Prefs | DataStore | SharedPreferences | Modern, async |
| Public distribute | JitPack first | Maven Central first | Speed to share |
| minSdk | 26 | Lower (21+) | Drops ancient devices, less pain |
| compileSdk | 35 | Older | Access latest APIs |

### minSdk 26 — what it means

App/library won’t install on Android versions below 8.0 (API 26).  
Raising minSdk = fewer `if (SDK_INT)` branches, less legacy junk.

---

# Chapter 21 — How we *built* it (process story)

Not a git archaeology lecture — the engineering sequence that makes sense:

1. **Skeleton Gradle multi-module project** with Compose BOM  
2. **Theme system** early — so components don’t hardcode colors  
3. **Core atoms** — buttons, inputs, cards  
4. **Catalog app** — otherwise you can’t see what you built  
5. **More categories** — lists, nav, feedback, chat, gestures  
6. **Templates** — prove composition  
7. **Utilities explosion** — make it “batteries included”  
8. **Modular split** — core/theme/ui artifacts  
9. **SVG icon pack + generators** — scale without handmade XML hell  
10. **Tests + Paparazzi + CI** — keep it from rotting  
11. **Docs** — README, CATALOGUE, PUBLISHING, this course  
12. **GitHub public + topics** — discoverability  

### Generators as a force multiplier

Once you hit ~50 components / 100 icons, generators + indexes beat memory.

---

# Chapter 22 — Interview / “explain this repo” Q&A

Use these as flashcards.

### Q1. What is ComposeCraft?
**A:** An Android Jetpack Compose UI library with components, templates, themes, icons, utilities, plus catalog/sample apps.

### Q2. What’s the difference between `:composecraft` and `:catalog`?
**A:** `composecraft` is the publishable library (AAR). `catalog` is an application that *showcases* the library.

### Q3. Why `api(project(":composecraft-theme"))`?
**A:** So consumers depending on `composecraft` transitively get theme APIs like `ThemePreset` without a second dependency.

### Q4. What is a `@Composable`?
**A:** A function that emits UI; Compose runtime tracks it and recomposes when related state changes.

### Q5. What is recomposition?
**A:** Re-running composable functions when their inputs/state change — ideally only dirty subtrees.

### Q6. What is MaterialTheme?
**A:** Ambient design values (colors, typography, shapes) provided higher in the tree; children read them.

### Q7. How do themes work here?
**A:** `ComposeCraftTheme(preset = …)` maps a `ThemePreset` to a Material3 `ColorScheme` and wraps content.

### Q8. How do SVG icons reach Compose?
**A:** SVG paths converted to `VectorDrawable` XML → `painterResource` → `Icon`/`CraftSvgIcon`; indexed by `ComposeCraftSvgIndex`.

### Q9. What is a VectorDrawable?
**A:** Android XML resource describing vector paths; scales without blur; often tintable.

### Q10. What is the Compose BOM?
**A:** Bill of Materials — aligns versions of Compose libraries so they match.

```kotlin
implementation(platform(libs.androidx.compose.bom))
implementation(libs.androidx.ui)
```

### Q11. What does Paparazzi do?
**A:** Renders UI on JVM, stores PNG goldens, fails CI on visual diffs.

### Q12. What is KSP used for?
**A:** Generate Room DAO/DB implementation code at compile time.

### Q13. Retrofit vs OkHttp?
**A:** OkHttp is the HTTP client. Retrofit sits on top and turns interfaces into API calls.

### Q14. What is JitPack?
**A:** Builds GitHub repos into Maven artifacts on demand.

### Q15. How do you release a JitPack version?
**A:** Push code, create/push git tag (`v3.1.0`), consume `com.github.USER:REPO:TAG`.

### Q16. Maven Local vs Maven Central?
**A:** Local = your machine’s `~/.m2`. Central = public global repo with stricter requirements (signing, namespace).

### Q17. What is `minSdk`?
**A:** Lowest Android API level supported by the library/app.

### Q18. Why Navigation Compose?
**A:** Official back-stack + deep link friendly navigation for composable destinations.

### Q19. What is edge-to-edge?
**A:** Drawing behind system bars; `enableEdgeToEdge()` in catalog `MainActivity`.

### Q20. How do you add a new component “the ComposeCraft way”?
**A:** Generate/create composable → use theme tokens → add `@Preview` → register in `CatalogRepository` → update indexes → (optional) Paparazzi test.

### Q21. What’s the risk of hardcoded colors in components?
**A:** Theme presets won’t restyle them; dark mode breaks; brand swaps become find-replace hell.

### Q22. `implementation` vs `api` again?
**A:** `implementation` hides deps; `api` exposes them to consumers.

### Q23. What is an AAR?
**A:** Android library package containing classes.jar + Android resources (layouts/drawables/… ).

### Q24. Why version catalogs?
**A:** Single source of dependency versions across modules.

### Q25. What breaks if CI skips Paparazzi?
**A:** Accidental UI regressions ship silently.

### Q26. DataStore vs SharedPreferences?
**A:** DataStore is async, safer APIs, fewer concurrency footguns; Prefs are legacy-simple.

### Q27. What is a screen template here?
**A:** A prebuilt full-screen composable assembled from kit parts for common app flows.

### Q28. How does the catalog search work (conceptually)?
**A:** Filters in-memory lists from `CatalogRepository` / templates by query + chip filters.

### Q29. What’s `consumerProguardFiles`?
**A:** Rules shipped with the AAR so consumer apps keep needed library classes when minifying.

### Q30. How would you publish to Maven Central tomorrow?
**A:** Claim group, set signing + Sonatype creds, wire `maven-publish` + `signing`, publish release variants, close/release staging (or Central Portal flow). Details in `MAVEN_CENTRAL.md`.

---

# Chapter 23 — Hands-on labs (do these)

### Lab 1 — Run the catalog
```bash
./gradlew :catalog:installDebug
```
Find `PrimaryGradientButton`, copy snippet, change theme in Theme Gallery.

### Lab 2 — Use an icon
In any preview/screen:
```kotlin
CraftSvgIcon(iconId = "shopping_cart", contentDescription = null)
```

### Lab 3 — Switch theme
Wrap content in `ComposeCraftTheme(preset = ThemePreset.BOHO)`.

### Lab 4 — Record screenshots
```bash
./gradlew :composecraft:recordPaparazziRelease
```

### Lab 5 — Publish locally
```bash
./gradlew :composecraft:publishReleasePublicationToMavenLocal
```
Confirm artifacts under `~/.m2/repository/com/composecraft/`.

### Lab 6 — Add a dummy component
Run generator → register in catalog → install catalog → see it listed.

### Lab 7 — Explain the module graph
Draw core → theme → ui → catalog on paper from memory.

---

# Chapter 24 — Glossary

| Term | One-liner |
|------|-----------|
| Activity | Android entry/window that hosts UI |
| APK | Installable app package |
| AAR | Android library package |
| AGP | Android Gradle Plugin |
| BOM | Bill of Materials for aligned versions |
| Composable | UI function for Compose |
| Recomposition | Rewinding UI functions on state change |
| Material 3 | Google’s current design system |
| ColorScheme | Set of semantic colors for a theme |
| VectorDrawable | XML vector image resource |
| Navigation | Back stack manager for screens |
| ViewModel | State holder tied to lifecycle |
| Coroutine | Lightweight async computation |
| Flow | Cold/hot async stream (Kotlin) |
| Retrofit | REST interface → HTTP calls |
| Room | SQLite object mapping |
| DataStore | Modern key-value storage |
| KSP | Kotlin annotation processor replacement |
| Paparazzi | JVM screenshot tests |
| JitPack | Build-from-GitHub Maven hosting |
| minSdk | Lowest supported API level |
| compileSdk | SDK used to compile against |
| ProGuard/R8 | Shrink/obfuscate code |
| CI | Automated build/test on each push |

---

# Chapter 25 — “If someone asks me anything” checklist

You should be able to open the repo and talk about:

- [ ] What problem ComposeCraft solves  
- [ ] Module graph and why `api`  
- [ ] How Compose + Material3 interact with `ThemePreset`  
- [ ] How a component is structured (`PrimaryGradientButton`)  
- [ ] How icons go SVG → drawable → `CraftSvgIcon`  
- [ ] What catalog vs sample are for  
- [ ] What Retrofit/OkHttp/Room/DataStore do in core  
- [ ] How Paparazzi + GitHub Actions protect UI  
- [ ] How JitPack consumption works end-to-end  
- [ ] What Maven Central would add beyond JitPack  
- [ ] How to add a new component without breaking conventions  

If you can tick those, you don’t just “have a repo” — you can **defend** it.

---

# Appendix A — Commands you’ll actually use

```bash
# Apps
./gradlew :catalog:installDebug
./gradlew :sample:installDebug

# Libraries
./gradlew :composecraft:assembleRelease
./gradlew :composecraft-core:assembleRelease
./gradlew :composecraft-theme:assembleRelease

# Tests
./gradlew :composecraft-core:testReleaseUnitTest
./gradlew :composecraft:verifyPaparazziRelease
./gradlew :composecraft:recordPaparazziRelease

# Publish local
./gradlew :composecraft-core:publishReleasePublicationToMavenLocal
./gradlew :composecraft-theme:publishReleasePublicationToMavenLocal
./gradlew :composecraft:publishReleasePublicationToMavenLocal
```

Windows: replace `./gradlew` with `.\gradlew.bat`.

---

# Appendix B — Where to look in code (quick map)

| Topic | Start here |
|-------|------------|
| Theme wrapper | `composecraft-theme/.../ComposeCraftTheme.kt` |
| Presets | `composecraft-theme/.../presets/ThemePreset.kt` |
| Example button | `composecraft/.../buttons/PrimaryGradientButton.kt` |
| SVG compose API | `composecraft/.../icons/CraftSvgIcon.kt` |
| SVG index | `composecraft/.../ComposeCraftSvgIndex.kt` |
| Catalog nav | `catalog/.../CatalogApp.kt` |
| Catalog data | `catalog/.../data/CatalogRepository.kt` |
| Paparazzi | `composecraft/src/test/.../ComponentScreenshots.kt` |
| CI | `.github/workflows/ci.yml` |
| Versions | `gradle/libs.versions.toml` |
| JitPack JDK | `jitpack.yml` |

---

# Appendix C — Further reading (official)

- Jetpack Compose docs: https://developer.android.com/jetpack/compose  
- Material 3 Compose: https://developer.android.com/jetpack/compose/designsystems/material3  
- Gradle version catalogs: https://docs.gradle.org/current/userguide/platforms.html  
- JitPack docs: https://docs.jitpack.io/  
- Paparazzi: https://github.com/cashapp/paparazzi  
- Room: https://developer.android.com/training/data-storage/room  
- Navigation Compose: https://developer.android.com/jetpack/compose/navigation  

---

## Final pep talk

You didn’t just “dump components in a folder.” You built:

1. a **design system** (themes + tokens),  
2. a **component library**,  
3. an **icon system**,  
4. a **utility layer**,  
5. **discoverability** (catalog + docs),  
6. **quality gates** (tests + screenshots + CI),  
7. a **distribution story** (Gradle publish + JitPack path).  

That’s a real Android library engineering package — not a tutorial toy.

When you forget something, come back to the chapter, open the file path, and re-read the code. The document is the map; the repo is the territory.

— End of course —
