# ComposeCraft Resource Index

## Quick stats (v3.0.0)

| Category | Count |
|----------|-------|
| Theme presets | 100 |
| UI components | 119 |
| Screen templates | 24 |
| Core utility functions | 180 |
| Gradle modules | 5 |
| Unit test suites | 6 |
| Paparazzi tests | 8 |

Browse live: `./gradlew :catalog:installDebug`  
Sample app: `./gradlew :sample:installDebug`

## Modules

| Module | Path |
|--------|------|
| composecraft-core | Utilities, state, network, Room |
| composecraft-theme | 100 presets + ComposeCraftTokens |
| composecraft | UI components + templates |
| catalog | Browse app with search |
| sample | MasterAppFlowHost demo |

## New in v3.0.0

- Catalog **search + filters**
- **Copy snippet** button on component detail
- Templates: MediaPlayer, SocialFeed, Booking, Finance, ChatThread
- Architecture: FormStateHolder, PaginationViewModel, OptimisticUiHelper, OfflineQueue
- Platform: BiometricPromptHost, ShareSheetRow, InAppUpdateBanner, DeepLinkHandler
- A11y: A11yUtilities, minimumTouchTarget
- Design tokens: ComposeCraftTokens
- Navigation: CraftNavHost, TypedRoute
- Widget card: HomeScreenWidgetCard
- Component generator: `tools/generate-component.ps1`
- Docs: MODULAR.md, MAVEN_CENTRAL.md, PLAY_STORE.md, AGENTS.md
