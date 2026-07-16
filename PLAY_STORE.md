# Play Store — Catalog app

The `:catalog` module is the ComposeCraft browse app suitable for Play Store distribution.

## Release checklist

1. Bump `versionCode` and `versionName` in `catalog/build.gradle.kts`
2. Create release keystore and configure signing in `catalog/build.gradle.kts`
3. Build: `./gradlew :catalog:bundleRelease`
4. Upload `catalog/build/outputs/bundle/release/catalog-release.aab`

## Store listing copy

**Title:** ComposeCraft — Compose UI Catalog

**Short description:** Browse 100+ themes, 117 components, 180 utilities, and 24 screen templates.

**Full description:** ComposeCraft Catalog lets Android developers preview Jetpack Compose components, core utilities, and full screen templates with copy-paste snippets. Switch between 100 theme presets live.

**Category:** Tools / Developer Tools

## Screenshots

Capture from: Home, Search, Theme Gallery, Component Detail, Template Preview.
