# ComposeCraft — Jetpack Compose UI Kit

**Production-grade Jetpack Compose UI library for Android**

119 components · 134 SVG icons · 24 screen templates · 180 utilities · 100 themes

[![Version](https://img.shields.io/badge/version-3.1.0-blue)](gradle.properties)
[![License](https://img.shields.io/badge/license-MIT-green)](LICENSE)
[![Catalogue](https://img.shields.io/badge/catalogue-full%20list-orange)](CATALOGUE.md)
[![Kotlin](https://img.shields.io/badge/kotlin-2.0.21-purple)](https://kotlinlang.org)

**→ Full inventory:** [CATALOGUE.md](CATALOGUE.md)  
**→ Learn how we built it (course):** [LEARNING.md](LEARNING.md)  
**→ Interactive app:** clone → `./gradlew :catalog:installDebug`  
**→ Demo flow:** `./gradlew :sample:installDebug`

---

## Previews

[![Catalogue overview](docs/screenshots/catalogue-overview.svg)](CATALOGUE.md)

| PrimaryGradientButton | ProfileCard |
|:---------------------:|:-----------:|
| ![PrimaryGradientButton](docs/screenshots/primary-gradient-button.png) | ![ProfileCard](docs/screenshots/profile-card.png) |

| MetricCard | RatingBar |
|:----------:|:---------:|
| ![MetricCard](docs/screenshots/metric-card.png) | ![RatingBar](docs/screenshots/rating-bar.png) |

| OfflineBanner | Boho theme CTA |
|:-------------:|:--------------:|
| ![OfflineBanner](docs/screenshots/offline-banner.png) | ![Boho button](docs/screenshots/boho-theme-button.png) |

| Widget card | Skeleton |
|:-----------:|:--------:|
| ![WidgetCard](docs/screenshots/widget-card.png) | ![SkeletonBox](docs/screenshots/skeleton-box.png) |

### Featured SVG icons

![Featured SVG icons](docs/screenshots/svg-icons-featured.svg)

### All 134 SVG icons

[![ComposeCraft SVG icons sheet](docs/screenshots/svg-icons-sheet.svg)](docs/screenshots/svg-icons-sheet.svg)

---

## How do I actually use / browse this?

### 1. Interactive catalogue app (recommended)

The **`catalog`** module is a browseable Android app: categories, search, copy-paste snippets, theme gallery, and SVG icon gallery.

```bash
git clone https://github.com/whoharsh0/jetpack-compose-ui-kit.git
cd jetpack-compose-ui-kit
./gradlew :catalog:installDebug
```

Open **ComposeCraft Catalog** on your emulator/phone.

What you’ll see inside the app:
- Home → categories (buttons, cards, inputs, …)
- **Search** across components / utilities / templates
- **Theme Gallery** (100 presets)
- **SVG Icon Library** (134 icons, filter by category)
- Component detail → live preview + **copy snippet**

### 2. End-to-end sample app

```bash
./gradlew :sample:installDebug
```

Runs `MasterAppFlowHost`: onboarding → auth → home / shop / search.

### 3. Drop into your own app (JitPack)

<a id="install"></a>

**settings.gradle.kts**
```kotlin
dependencyResolutionManagement {
    repositories {
        mavenCentral()
        maven(url = "https://jitpack.io")
    }
}
```

**build.gradle.kts**
```kotlin
dependencies {
    implementation("com.github.whoharsh0:jetpack-compose-ui-kit:3.1.0")
    // or module artifacts when published:
    // implementation("com.composecraft:composecraft:3.1.0")
}
```

```kotlin
ComposeCraftTheme(preset = ThemePreset.SAPPHIRE) {
    PrimaryGradientButton(text = "Get Started", onClick = {})
    CraftSvgIcon(iconId = "home", contentDescription = "Home")
}
```

### 4. Find things in the IDE / repo

| Need | Go here |
|------|---------|
| Master counts | `ComposeCraftIndex` |
| Every SVG | `ComposeCraftSvgIndex` + [assets/svg](composecraft/src/main/assets/svg/) |
| Drawables | `R.drawable.cc_ic_*` |
| Catalog data (names + snippets) | `CatalogRepository` |
| Utilities index | `ComposeCraftUtilitiesIndex` |
| Written list of everything | **[CATALOGUE.md](CATALOGUE.md)** |

---

## What’s included

| Area | Count | Access |
|------|------:|--------|
| UI components | **119** | `com.composecraft.ui.*` · catalog app |
| SVG icons | **134** | `CraftSvgIcon` · `assets/svg` · `cc_ic_*` |
| Screen templates | **24** | `com.composecraft.ui.templates.*` |
| Theme presets | **100** | `ThemePreset` · theme gallery |
| Core utilities | **180** | `com.composecraft.core.*` |
| Apps | **2** | `:catalog` browse · `:sample` demo |

### Components (by category)

<details>
<summary><b>Buttons</b> (15)</summary>

`PrimaryGradientButton` · `SecondaryOutlinedButton` · `IconCircleButton` · `FloatingActionPill` · `SegmentedControl` · `GhostOutlineButton` · `GlassmorphismButton` · `NeonGlowButton` · `BohoClayButton` · `MaximalElevatedButton` · `RatingBar` · `SocialLoginButton` · `LoadingIconButton` · `ToggleChip` · `LinkTextButton`
</details>

<details>
<summary><b>Inputs</b> (12)</summary>

`SearchTextField` · `LabeledTextField` · `OtpInputField` · `UnderlineTextField` · `FilledPillTextField` · `PasswordTextField` · `StepperInput` · `SwitchRow` · `SliderField` · `MultilineTextField` · `CreditCardField` · `ImagePickerRow`
</details>

<details>
<summary><b>Cards</b> (14)</summary>

`ProfileCard` · `StatsCard` · `ImageOverlayCard` · `GlassmorphismCard` · `BentoGridCard` · `NeumorphicCard` · `GradientBorderCard` · `LuxuryGoldCard` · `ProductCard` · `MetricCard` · `AlertCard` · `TestimonialCard` · `PromoBannerCard` · `ComparisonCard`
</details>

<details>
<summary><b>Lists · Layout · Navigation · Feedback · Chat · Animation · Gestures · Pagination</b></summary>

**Lists:** `SettingsListItem` · `NotificationListItem` · `SelectableListItem` · `SwipeToDismissListItem` · `TimelineItem` · `RankListItem` · `CheckboxListItem` · `ExpandableListItem`  

**Layout:** `SectionHeader` · `EmptyStateView` · `LoadingShimmerRow` · `ImageCarousel` · `FeatureGrid` · `DotPageIndicator` · `SkeletonBox` · `ChipGroup` · `CartSummaryBar` · `StepProgressBar` · …  

**Navigation:** `CraftBottomBar` · `CraftScrollableTabs` · `CraftNavigationDrawer` · `CraftNavHost`  

**Feedback:** `InfoBanner` · `ConfirmationDialog` · `OfflineBanner` · `BiometricPromptHost` · `InAppUpdateBanner` · …  

**Chat:** `ChatBubble` · `TypingIndicator` · `DateSeparator` · `MessageInputBar`  

**Animation:** `CrossfadeContent` · `FadeSlideIn` · `ScaleBounceIn` · `ShakeOnError` · `RotatingLoader` · `AnimatedCounter`  

**Gestures / paging:** `SwipeableBox` · `PinchZoomContainer` · `PaginatedLazyColumn` · `LoadMoreButton`
</details>

→ **Every name listed:** [CATALOGUE.md](CATALOGUE.md)

### Screen templates (24)

Login · Onboarding · Settings · Profile · Auth Flow · Sign Up · Forgot Password · Home Dashboard · App Flow · Shop · Checkout · E-commerce Flow · Search & Filter · **Master App Flow** · Splash · Error · Notifications · About · Edit Profile · Media Player · Social Feed · Booking · Finance · Chat Thread

### SVG icons (134 across 12 categories)

actions (19) · commerce (10) · communication (10) · data (9) · files (10) · media (12) · navigation (12) · social (8) · status (12) · system (12) · tools (10) · user (10)

```kotlin
CraftSvgIcon(iconId = "shopping_cart", contentDescription = null)
```

### Themes (100)

```kotlin
ComposeCraftTheme(preset = ThemePreset.NEON) { /* UI */ }
```

DEFAULT · MIDNIGHT · BOHO · NEON · OCEAN · FOREST · SAKURA · LUXURY · SAPPHIRE · … (+90)

---

## Modules

| Module | Artifact | Use when |
|--------|----------|----------|
| `composecraft` | full UI kit | default dependency |
| `composecraft-core` | utilities / data | logic only |
| `composecraft-theme` | 100 presets | theming only |
| `catalog` | — | **browse everything** |
| `sample` | — | full demo |

See [MODULAR.md](MODULAR.md).

---

## Project structure

```
jetpack-compose-ui-kit/
├── CATALOGUE.md              ← full list of everything
├── docs/screenshots/         ← README previews + SVG sheet
├── composecraft/             ← components, templates, SVG + drawables
├── composecraft-core/        ← 180 utilities
├── composecraft-theme/       ← 100 ThemePreset
├── catalog/                  ← interactive catalogue app
├── sample/                   ← MasterAppFlowHost demo
└── tools/                    ← generators (components, SVG icons)
```

---

## Publishing

- JitPack: `com.github.whoharsh0:jetpack-compose-ui-kit:3.1.0`
- Maven Local: `./gradlew publishReleasePublicationToMavenLocal`
- Maven Central notes: [MAVEN_CENTRAL.md](MAVEN_CENTRAL.md)

---

## License

MIT — see [LICENSE](LICENSE).
