# ComposeCraft — Jetpack Compose UI Kit

**Production-grade Jetpack Compose UI library for Android** — 119 components, 134 SVG icons, 24 screen templates, 180 core utilities, and 100 theme presets.

Keywords: Jetpack Compose · Material 3 · Android UI Kit · Kotlin · Compose Components · Theme Presets · SVG Icons

[![Version](https://img.shields.io/badge/version-3.1.0-blue)](gradle.properties)
[![Components](https://img.shields.io/badge/components-119-indigo)](composecraft/src/main/java/com/composecraft/ui)
[![SVG Icons](https://img.shields.io/badge/SVG%20icons-134-teal)](composecraft/src/main/assets/svg)
[![Templates](https://img.shields.io/badge/templates-24-blue)](composecraft/src/main/java/com/composecraft/ui/templates)
[![Utilities](https://img.shields.io/badge/utilities-180-orange)](composecraft-core/src/main/java/com/composecraft/core)
[![Themes](https://img.shields.io/badge/themes-100-purple)](composecraft-theme/src/main/java/com/composecraft/ui/theme)
[![Kotlin](https://img.shields.io/badge/kotlin-2.0.21-purple)](https://kotlinlang.org)
[![License](https://img.shields.io/badge/license-MIT-green)](LICENSE)

---

## Why ComposeCraft?

A complete **Jetpack Compose UI kit** you can drop into production apps: buttons, inputs, cards, navigation, chat, gestures, screen templates, 100 Material 3 themes, and 134 precise SVG icons with Android vector drawables.

---

## Modules (v3)

| Module | Artifact | Use when |
|--------|----------|----------|
| `composecraft` | `com.composecraft:composecraft` | Full UI kit (default) |
| `composecraft-core` | `com.composecraft:composecraft-core` | Utilities & data layer only |
| `composecraft-theme` | `com.composecraft:composecraft-theme` | 100 theme presets only |
| `catalog` | — | Browse app (Play Store ready) |
| `sample` | — | End-to-end demo app |

See [MODULAR.md](MODULAR.md) for dependency examples.

---

## Quick start

```kotlin
dependencies {
    implementation("com.composecraft:composecraft:3.1.0")
}
```

```kotlin
ComposeCraftTheme(preset = ThemePreset.SAPPHIRE) {
    PrimaryGradientButton(text = "Get Started", onClick = {})
    CraftSvgIcon(iconId = "home", contentDescription = "Home")
}
```

### Run apps

```bash
./gradlew :catalog:installDebug    # Component catalog with search + SVG gallery
./gradlew :sample:installDebug      # Full MasterAppFlowHost demo
```

---

## What's in v3.1

- **134 SVG icons** — precise 24×24 stroke icons (navigation, actions, media, commerce, …) as SVG + vector drawables
- **CraftSvgIcon** — tintable Compose icon component + `ComposeCraftSvgIndex`
- **SVG gallery** in the catalog app

### Also in v3.0

- **Catalog search** — global search + filters across 300+ entries
- **Copy snippet** — one-tap copy on component detail
- **5 templates** — Media Player, Social Feed, Booking, Finance, Chat Thread
- **Architecture helpers** — FormStateHolder, PaginationViewModel, OptimisticUiHelper, OfflineQueue
- **Platform UI** — BiometricPromptHost, ShareSheetRow, InAppUpdateBanner, DeepLinkHandler
- **A11y + tokens** — A11yUtilities, ComposeCraftTokens, minimumTouchTarget
- **Modular publish** — core / theme / ui artifacts
- **Unit tests** + **Paparazzi** visual regression
- **Component generator** — `tools/generate-component.ps1`

---

## Project structure

```
ComposeCraft/
├── composecraft-core/     # Utilities, network, Room, ViewModels
├── composecraft-theme/    # 100 ThemePreset + tokens
├── composecraft/          # UI components, templates, SVG icons
├── catalog/               # Browse app
├── sample/                # Demo app
├── tools/                 # Generators (components, SVG icons)
└── .github/workflows/     # CI + Paparazzi + publish
```

---

## Publishing

- JitPack: tag `v3.1.0`
- Maven Local: `./gradlew publishReleasePublicationToMavenLocal`
- Maven Central: see [MAVEN_CENTRAL.md](MAVEN_CENTRAL.md)

---

## Agent / Cursor usage

See [AGENTS.md](AGENTS.md) for rules when using AI assistants with this library.

Search indexes: `ComposeCraftIndex`, `ComposeCraftSvgIndex`, `ComposeCraftUtilitiesIndex`, `CatalogRepository`.
