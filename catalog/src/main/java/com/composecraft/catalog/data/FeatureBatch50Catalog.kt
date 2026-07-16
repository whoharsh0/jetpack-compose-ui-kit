package com.composecraft.catalog.data

/** Batch of 50 non-theme features added in v2.0.0 */
object FeatureBatch50Catalog {
    val category = ComponentCategory("utilities", "Utilities", "Validators, formatters, and state helpers", "🛠️")

    val components: List<CatalogComponent> = listOf(
        c("rating_bar", "buttons", "RatingBar", "Interactive star rating control.", "ui/buttons/RatingBar.kt", "RatingBar(rating = 4, onRatingChange = {})"),
        c("social_login_button", "buttons", "SocialLoginButton", "OAuth-style provider button.", "ui/buttons/SocialLoginButton.kt", "SocialLoginButton(provider = \"Google\", onClick = {})"),
        c("loading_icon_button", "buttons", "LoadingIconButton", "Icon button with loading spinner.", "ui/buttons/LoadingIconButton.kt", "LoadingIconButton(icon, \"Refresh\", onClick = {}, loading = true)"),
        c("toggle_chip", "buttons", "ToggleChip", "Selectable filter chip.", "ui/buttons/ToggleChip.kt", "ToggleChip(label = \"Design\", selected = true, onClick = {})"),
        c("link_text_button", "buttons", "LinkTextButton", "Text link styled as button.", "ui/buttons/LinkTextButton.kt", "LinkTextButton(text = \"Learn more\", onClick = {})"),
        c("password_text_field", "inputs", "PasswordTextField", "Password input field.", "ui/inputs/PasswordTextField.kt", "PasswordTextField(value, onValueChange, label = \"Password\")"),
        c("stepper_input", "inputs", "StepperInput", "Numeric stepper +/- control.", "ui/inputs/StepperInput.kt", "StepperInput(value = 1, onValueChange = {})"),
        c("switch_row", "inputs", "SwitchRow", "Settings-style switch row.", "ui/inputs/SwitchRow.kt", "SwitchRow(title = \"Notifications\", checked = true, onCheckedChange = {})"),
        c("slider_field", "inputs", "SliderField", "Labeled slider input.", "ui/inputs/SliderField.kt", "SliderField(label = \"Volume\", value = 65f, onValueChange = {})"),
        c("multiline_text_field", "inputs", "MultilineTextField", "Multi-line text area.", "ui/inputs/MultilineTextField.kt", "MultilineTextField(value, onValueChange, label = \"Bio\")"),
        c("credit_card_field", "inputs", "CreditCardField", "Card number input.", "ui/inputs/CreditCardField.kt", "CreditCardField(value, onValueChange)"),
        c("image_picker_row", "inputs", "ImagePickerRow", "Tap-to-pick image row.", "ui/inputs/ImagePickerRow.kt", "ImagePickerRow(label = \"Photo\", onClick = {})"),
        c("timeline_item", "lists", "TimelineItem", "Vertical timeline row.", "ui/lists/TimelineItem.kt", "TimelineItem(\"Shipped\", \"Left warehouse\", \"10:30 AM\")"),
        c("rank_list_item", "lists", "RankListItem", "Leaderboard rank row.", "ui/lists/RankListItem.kt", "RankListItem(rank = 1, title = \"Alex\", value = \"12.4K\")"),
        c("checkbox_list_item", "lists", "CheckboxListItem", "Checkbox selection row.", "ui/lists/CheckboxListItem.kt", "CheckboxListItem(title, checked, onCheckedChange)"),
        c("expandable_list_item", "lists", "ExpandableListItem", "Accordion list row.", "ui/lists/ExpandableListItem.kt", "ExpandableListItem(title = \"Details\") { }"),
        c("metric_card", "cards", "MetricCard", "Dashboard metric card.", "ui/cards/MetricCard.kt", "MetricCard(label = \"Revenue\", value = \"$48K\")"),
        c("alert_card", "cards", "AlertCard", "Error/warning alert card.", "ui/cards/AlertCard.kt", "AlertCard(title, message)"),
        c("testimonial_card", "cards", "TestimonialCard", "Customer quote card.", "ui/cards/TestimonialCard.kt", "TestimonialCard(quote, author, role)"),
        c("promo_banner_card", "cards", "PromoBannerCard", "Gradient promo CTA banner.", "ui/cards/PromoBannerCard.kt", "PromoBannerCard(title, subtitle, actionLabel, onAction)"),
        c("comparison_card", "cards", "ComparisonCard", "Feature comparison columns.", "ui/cards/ComparisonCard.kt", "ComparisonCard(columns = listOf(...))"),
        c("step_progress_bar", "layout", "StepProgressBar", "Multi-step progress indicator.", "ui/layout/StepProgressBar.kt", "StepProgressBar(currentStep = 2, totalSteps = 4)"),
        c("countdown_display", "layout", "CountdownDisplay", "MM:SS countdown timer.", "ui/layout/CountdownDisplay.kt", "CountdownDisplay(totalSeconds = 125)"),
        c("divider_with_text", "layout", "DividerWithText", "Or-divider with label.", "ui/layout/DividerWithText.kt", "DividerWithText(\"or continue with\")"),
        c("badge_icon", "layout", "BadgeIcon", "Icon with notification badge.", "ui/layout/BadgeIcon.kt", "BadgeIcon(icon, \"Alerts\", count = 3)"),
        c("skeleton_box", "layout", "SkeletonBox", "Shimmer skeleton placeholder.", "ui/layout/SkeletonBox.kt", "SkeletonBox(height = 48.dp)"),
        c("chip_group", "layout", "ChipGroup", "Multi-select chip group.", "ui/layout/ChipGroup.kt", "ChipGroup(options, selected, onSelectionChange)"),
        c("pull_to_refresh_container", "layout", "PullToRefreshContainer", "Pull-to-refresh wrapper.", "ui/layout/PullToRefreshContainer.kt", "PullToRefreshContainer(isRefreshing, onRefresh) { }"),
        c("copy_text_row", "layout", "CopyTextRow", "Copy-to-clipboard row.", "ui/layout/CopyTextRow.kt", "CopyTextRow(\"API Key\", value, onCopy)"),
        c("success_dialog", "feedback", "SuccessDialog", "Success confirmation dialog.", "ui/feedback/SuccessDialog.kt", "SuccessDialog(title, message, onConfirm, onDismiss)"),
        c("error_state_view", "feedback", "ErrorStateView", "Full error state with retry.", "ui/feedback/ErrorStateView.kt", "ErrorStateView(title, message, actionLabel, onAction)"),
        c("offline_banner", "feedback", "OfflineBanner", "Offline connectivity banner.", "ui/feedback/OfflineBanner.kt", "OfflineBanner()"),
        c("permission_rationale_dialog", "feedback", "PermissionRationaleDialog", "Permission rationale dialog.", "ui/feedback/PermissionRationaleDialog.kt", "PermissionRationaleDialog(title, message, onAllow, onDeny)"),
        c("typing_indicator", "chat", "TypingIndicator", "Chat typing dots.", "ui/chat/TypingIndicator.kt", "TypingIndicator()"),
        c("date_separator", "chat", "DateSeparator", "Chat date divider.", "ui/chat/DateSeparator.kt", "DateSeparator(\"Today\")"),
        c("message_input_bar", "chat", "MessageInputBar", "Chat compose bar with send.", "ui/chat/MessageInputBar.kt", "MessageInputBar(onSend = { })"),
        c("rotating_loader", "animation", "RotatingLoader", "Spinning progress loader.", "ui/animation/RotatingLoader.kt", "RotatingLoader()"),
        c("animated_counter", "animation", "AnimatedCounter", "Animated number counter.", "ui/animation/AnimatedCounter.kt", "AnimatedCounter(count = 1284)"),
        c("load_more_button", "pagination", "LoadMoreButton", "Paginated load-more button.", "ui/pagination/LoadMoreButton.kt", "LoadMoreButton(loading, hasMore, onLoadMore)"),
        c("validators", "utilities", "Validators", "Email, phone, password validators.", "core/validation/Validators.kt", "Validators.isValidEmail(email)"),
        c("currency_formatter", "utilities", "CurrencyFormatter", "Locale-aware currency formatting.", "core/format/CurrencyFormatter.kt", "CurrencyFormatter.format(48.99)"),
        c("relative_time_formatter", "utilities", "RelativeTimeFormatter", "Relative time strings.", "core/format/RelativeTimeFormatter.kt", "RelativeTimeFormatter.format(epochMillis)"),
        c("resource_state", "utilities", "ResourceState", "Idle/Loading/Success/Error state.", "core/state/ResourceState.kt", "ResourceState.Success(data)"),
        c("debounce_effect", "utilities", "rememberDebounced", "Debounced Compose value.", "core/compose/DebounceEffect.kt", "val query = rememberDebounced(searchText)"),
        c("simple_event_bus", "utilities", "SimpleEventBus", "In-app event bus.", "core/event/SimpleEventBus.kt", "SimpleEventBus<AppEvent>()"),
        c("splash_screen", "templates", "SplashScreen", "App launch splash screen.", "ui/templates/SplashScreen.kt", "SplashScreen(appName = \"ComposeCraft\")"),
        c("error_screen", "templates", "ErrorScreen", "404 / error page template.", "ui/templates/ErrorScreen.kt", "ErrorScreen(onRetry = { })"),
        c("notifications_screen", "templates", "NotificationsScreen", "Notification inbox screen.", "ui/templates/NotificationsScreen.kt", "NotificationsScreen()"),
        c("about_screen", "templates", "AboutScreen", "About / version info screen.", "ui/templates/AboutScreen.kt", "AboutScreen(appName, version, description)"),
        c("edit_profile_screen", "templates", "EditProfileScreen", "Edit profile form screen.", "ui/templates/EditProfileScreen.kt", "EditProfileScreen(onSave = { n, b -> })"),
    )

    val templates: List<ScreenTemplate> = listOf(
        t("splash_screen", "Splash", "App launch screen with loader.", "ui/templates/SplashScreen.kt", "SplashScreen(appName = \"ComposeCraft\")"),
        t("error_screen", "Error", "404 / error page.", "ui/templates/ErrorScreen.kt", "ErrorScreen(onRetry = { })"),
        t("notifications_screen", "Notifications", "Notification inbox list.", "ui/templates/NotificationsScreen.kt", "NotificationsScreen()"),
        t("about_screen", "About", "App info and version.", "ui/templates/AboutScreen.kt", "AboutScreen(appName, version, description)"),
        t("edit_profile_screen", "Edit Profile", "Profile editing form.", "ui/templates/EditProfileScreen.kt", "EditProfileScreen(onSave = { n, b -> })"),
    )

    private fun c(id: String, cat: String, name: String, desc: String, path: String, snippet: String) =
        CatalogComponent(id, cat, name, desc, "composecraft/src/main/java/com/composecraft/$path", snippet)

    private fun t(id: String, name: String, desc: String, path: String, snippet: String) =
        ScreenTemplate(id, name, desc, "composecraft/src/main/java/com/composecraft/$path", snippet)
}
