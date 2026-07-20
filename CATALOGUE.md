# ComposeCraft Catalogue

Complete inventory of everything in this library. Browse interactively with the **catalog app**, or jump to source paths below.

## How to access

| What you want | How |
|---------------|-----|
| Interactive browser (search, previews, copy snippets, SVG gallery) | `./gradlew :catalog:installDebug` then open **ComposeCraft Catalog** on device/emulator |
| Full demo app (onboarding → auth → home/shop/search) | `./gradlew :sample:installDebug` |
| Use in your app | JitPack / Maven — see [README](README.md#install) |
| Find any resource in IDE | Search `ComposeCraftIndex`, `ComposeCraftSvgIndex`, `ComposeCraftUtilitiesIndex`, `CatalogRepository` |
| Raw SVG files | [`composecraft/src/main/assets/svg/`](composecraft/src/main/assets/svg/) |
| Android vector drawables | [`composecraft/src/main/res/drawable/cc_ic_*.xml`](composecraft/src/main/res/drawable/) |
| Themes | `ThemePreset` in `composecraft-theme` |

---

## At a glance

| Area | Count |
|------|------:|
| UI components | 119 |
| SVG icons | 134 |
| Screen templates | 24 |
| Theme presets | 100 |
| Core utilities | 180 |
| Modules | 5 (`composecraft`, `composecraft-core`, `composecraft-theme`, `catalog`, `sample`) |

---

## UI components

### Buttons
`PrimaryGradientButton` · `SecondaryOutlinedButton` · `IconCircleButton` · `FloatingActionPill` · `SegmentedControl` · `GhostOutlineButton` · `GlassmorphismButton` · `NeonGlowButton` · `BohoClayButton` · `MaximalElevatedButton` · `RatingBar` · `SocialLoginButton` · `LoadingIconButton` · `ToggleChip` · `LinkTextButton`

### Inputs
`SearchTextField` · `LabeledTextField` · `OtpInputField` · `UnderlineTextField` · `FilledPillTextField` · `PasswordTextField` · `StepperInput` · `SwitchRow` · `SliderField` · `MultilineTextField` · `CreditCardField` · `ImagePickerRow`

### Lists
`SettingsListItem` · `NotificationListItem` · `SelectableListItem` · `SwipeToDismissListItem` · `TimelineItem` · `RankListItem` · `CheckboxListItem` · `ExpandableListItem`

### Cards
`ProfileCard` · `StatsCard` · `ImageOverlayCard` · `GlassmorphismCard` · `BentoGridCard` · `NeumorphicCard` · `GradientBorderCard` · `LuxuryGoldCard` · `ProductCard` · `MetricCard` · `AlertCard` · `TestimonialCard` · `PromoBannerCard` · `ComparisonCard`

### Layout
`SectionHeader` · `EmptyStateView` · `LoadingShimmerRow` · `ImageCarousel` · `FeatureGrid` · `DotPageIndicator` · `AvatarBadge` · `ExpandableCard` · `GradientDivider` · `PriceTag` · `CartSummaryBar` · `StepProgressBar` · `CountdownDisplay` · `DividerWithText` · `BadgeIcon` · `SkeletonBox` · `ChipGroup` · `PullToRefreshContainer` · `CopyTextRow` · `ComposeCraftTokens` · `ShareSheetRow`

### Navigation
`CraftBottomBar` · `CraftScrollableTabs` · `CraftNavigationDrawer` · `CraftNavHost`

### Feedback
`InfoBanner` · `ConfirmationDialog` · `CraftSnackbarHost` · `StatusChip` · `LinearProgressStrip` · `CraftModalBottomSheet` · `SuccessDialog` · `ErrorStateView` · `OfflineBanner` · `PermissionRationaleDialog` · `BiometricPromptHost` · `InAppUpdateBanner`

### Chat
`ChatBubble` · `TypingIndicator` · `DateSeparator` · `MessageInputBar`

### Animation
`CrossfadeContent` · `FadeSlideIn` · `ScaleBounceIn` · `ShakeOnError` · `RotatingLoader` · `AnimatedCounter`

### Gestures
`SwipeableBox` · `PinchZoomContainer`

### Pagination
`PaginatedLazyColumn` · `LoadMoreButton`

### Architecture helpers
`FormStateHolder` · `PaginationViewModel` · `OptimisticUiHelper` · `OfflineQueue` · `DeepLinkHandler` · `A11yUtilities` · `minimumTouchTarget`

Package root: `com.composecraft.ui.*`

---

## Screen templates (24)

| Template | Description | File |
|----------|-------------|------|
| Login | Email/password sign-in | `ui/templates/LoginScreen.kt` |
| Onboarding | Multi-page first-run | `ui/templates/OnboardingScreen.kt` |
| Settings | Grouped preferences | `ui/templates/SettingsScreen.kt` |
| Profile | Profile + stats | `ui/templates/ProfileScreen.kt` |
| Auth Flow | Login → Sign Up → Forgot Password | `ui/templates/AuthFlowHost.kt` |
| Sign Up | Registration form | `ui/templates/SignUpScreen.kt` |
| Forgot Password | Reset email form | `ui/templates/ForgotPasswordScreen.kt` |
| Home Dashboard | Carousel + feature grid | `ui/templates/HomeDashboardScreen.kt` |
| App Flow | Onboarding → Auth → Home | `ui/templates/AppFlowHost.kt` |
| Shop | Product catalog + cart bar | `ui/templates/ShopScreen.kt` |
| Checkout | Shipping + order summary | `ui/templates/CheckoutScreen.kt` |
| E-commerce Flow | Shop → Checkout | `ui/templates/EcommerceFlowHost.kt` |
| Search & Filter | Search + chips + results | `ui/templates/SearchFilterScreen.kt` |
| Master App Flow | Onboarding → Auth → Home/Shop/Search | `ui/templates/MasterAppFlowHost.kt` |
| Splash | Launch screen | `ui/templates/SplashScreen.kt` |
| Error | 404 / error page | `ui/templates/ErrorScreen.kt` |
| Notifications | Inbox list | `ui/templates/NotificationsScreen.kt` |
| About | App info | `ui/templates/AboutScreen.kt` |
| Edit Profile | Profile edit form | `ui/templates/EditProfileScreen.kt` |
| Media Player | Now playing | `ui/templates/MediaPlayerScreen.kt` |
| Social Feed | Post feed | `ui/templates/SocialFeedScreen.kt` |
| Booking | Appointment picker | `ui/templates/BookingScreen.kt` |
| Finance | Wallet dashboard | `ui/templates/FinanceDashboardScreen.kt` |
| Chat Thread | Full chat screen | `ui/templates/ChatThreadScreen.kt` |

---

## SVG icons (134)

Use in Compose:

```kotlin
CraftSvgIcon(iconId = "home", contentDescription = "Home")
// or
CraftSvgIcon(resId = R.drawable.cc_ic_home, contentDescription = "Home")
```

| Category | Count | Icons |
|----------|------:|-------|
| actions | 19 | copy, download, edit, filter, minus, more_horizontal, more_vertical, plus, refresh, save, search, settings, share, sort_asc, sort_desc, trash, upload, zoom_in, zoom_out |
| commerce | 10 | credit_card, dollar_sign, gift, percent, receipt, shopping_bag, shopping_cart, tag, tags, wallet |
| communication | 10 | at_sign, bell, bell_off, mail, message_circle, message_square, phone, phone_call, send, video |
| data | 9 | activity, bar_chart, bar_chart_2, cpu, database, pie_chart, server, trending_down, trending_up |
| files | 10 | archive, clipboard, file, file_plus, file_text, folder, folder_open, link, link_2, paperclip |
| media | 12 | camera, film, image, mic, mic_off, pause, play, skip_back, skip_forward, stop, volume, volume_x |
| navigation | 12 | arrow_down, arrow_left, arrow_right, arrow_up, chevron_down, chevron_left, chevron_right, chevron_up, close, external_link, home, menu |
| social | 8 | award, bookmark, flag, globe, heart, star, thumbs_down, thumbs_up |
| status | 12 | alert_circle, alert_triangle, check, check_circle, eye, eye_off, help_circle, info, minus_circle, plus_circle, x, x_circle |
| system | 12 | battery, bluetooth, calendar, clock, cloud, compass, map_pin, moon, navigation, sun, wifi, wifi_off |
| tools | 10 | code, grid, layers, layout, list, pen, scissors, terminal, tool, wrench |
| user | 10 | lock, log_in, log_out, shield, unlock, user, user_check, user_minus, user_plus, users |

Full sheet: [docs/screenshots/svg-icons-sheet.svg](docs/screenshots/svg-icons-sheet.svg)  
Index: `ComposeCraftSvgIndex`

---

## Themes (100)

```kotlin
ComposeCraftTheme(preset = ThemePreset.SAPPHIRE) { /* … */ }
```

Examples: `DEFAULT`, `MIDNIGHT`, `PURE_WHITE`, `MINIMAL_GRAY`, `FLOWERY`, `BOHO`, `MAXIMALIST`, `NEON`, `OCEAN`, `FOREST`, `SUNSET`, `DESERT`, `ARCTIC`, `SAKURA`, `CANDY`, `ROYAL`, `LUXURY`, `CORPORATE`, `VINTAGE`, `MONOCHROME`, … (+80 more in `ThemePreset`).

Browse in catalog → **Theme Gallery**.

---

## Core utilities (180)

Modules under `com.composecraft.core.*`: text, math, collection, time, format, validation, network, security, json, coroutines, result, id, color, compose, byte, geo, lorem, paging, email, version, random, a11y, deeplink, offline, state, viewmodel, room, datastore, and more.

Index: `ComposeCraftUtilitiesIndex` (`FUNCTION_COUNT = 180`).

---

## Repo map

```
composecraft/          UI components, templates, SVG + drawables
composecraft-core/     180 utilities + data helpers
composecraft-theme/    100 ThemePreset values
catalog/               Interactive browse app  ← start here
sample/                End-to-end demo
docs/screenshots/      README previews
CATALOGUE.md           This file
```
