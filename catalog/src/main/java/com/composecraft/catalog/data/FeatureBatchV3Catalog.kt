package com.composecraft.catalog.data

/** v3.0 batch — templates, platform, architecture, a11y, design tokens */
object FeatureBatchV3Catalog {
    val components: List<CatalogComponent> = listOf(
        c("media_player_screen", "templates", "MediaPlayerScreen", "Audio/podcast player UI.", "ui/templates/MediaPlayerScreen.kt", "MediaPlayerScreen(title = \"Track\", artist = \"Artist\")"),
        c("social_feed_screen", "templates", "SocialFeedScreen", "Social feed with posts.", "ui/templates/SocialFeedScreen.kt", "SocialFeedScreen(posts = defaultFeedPosts())"),
        c("booking_screen", "templates", "BookingScreen", "Appointment booking slots.", "ui/templates/BookingScreen.kt", "BookingScreen(onBook = { slot -> })"),
        c("finance_dashboard_screen", "templates", "FinanceDashboardScreen", "Wallet and transactions.", "ui/templates/FinanceDashboardScreen.kt", "FinanceDashboardScreen()"),
        c("chat_thread_screen", "templates", "ChatThreadScreen", "Full messaging thread.", "ui/templates/ChatThreadScreen.kt", "ChatThreadScreen(contactName = \"Alex\")"),
        c("craft_nav_graph", "navigation", "CraftNavHost", "Typed navigation host.", "ui/navigation/graph/CraftNavGraph.kt", "CraftNavHost(startDestination = \"home\") { … }"),
        c("compose_craft_tokens", "layout", "ComposeCraftTokens", "Spacing, elevation, motion tokens.", "ui/theme/ComposeCraftTokens.kt", "ComposeCraftTokens.Spacing.md"),
        c("a11y_utilities", "core_utilities", "A11yUtilities", "WCAG contrast checks.", "core/a11y/A11yUtilities.kt", "A11yUtilities.meetsWcagAa(fg, bg)"),
        c("minimum_touch_target", "core_utilities", "minimumTouchTarget", "48dp touch target modifier.", "core/a11y/MinimumTouchTarget.kt", "Modifier.minimumTouchTarget(\"Label\")"),
        c("form_state_holder", "core_utilities", "FormStateHolder", "Form validation state.", "core/state/FormStateHolder.kt", "FormStateHolder(initial) { validate(it) }"),
        c("pagination_viewmodel", "core_utilities", "PaginationViewModel", "Paginated list VM base.", "core/viewmodel/PaginationViewModel.kt", "class MyVm : PaginationViewModel<Item>()"),
        c("optimistic_ui_helper", "core_utilities", "OptimisticUiHelper", "Optimistic UI rollback.", "core/state/OptimisticUiHelper.kt", "OptimisticUiHelper(initial)"),
        c("offline_queue", "core_utilities", "OfflineQueue", "Offline action queue.", "core/offline/OfflineQueue.kt", "OfflineQueue<Action>()"),
        c("biometric_prompt_host", "feedback", "BiometricPromptHost", "Biometric unlock UI.", "ui/platform/BiometricPromptHost.kt", "BiometricPromptHost(onAuthenticate = { })"),
        c("share_sheet_row", "layout", "ShareSheetRow", "System share sheet row.", "ui/platform/ShareSheetRow.kt", "ShareSheetRow(\"Share\", text)"),
        c("deep_link_handler", "core_utilities", "DeepLinkHandler", "Parse composecraft:// links.", "core/deeplink/DeepLinkHandler.kt", "DeepLinkHandler.parse(url)"),
        c("in_app_update_banner", "feedback", "InAppUpdateBanner", "Update available banner.", "ui/platform/InAppUpdateBanner.kt", "InAppUpdateBanner(\"2.0\", onUpdate = {}, onDismiss = {})"),
    )

    val templates: List<ScreenTemplate> = listOf(
        t("media_player_screen", "Media Player", "Now playing controls.", "ui/templates/MediaPlayerScreen.kt", "MediaPlayerScreen()"),
        t("social_feed_screen", "Social Feed", "Post feed template.", "ui/templates/SocialFeedScreen.kt", "SocialFeedScreen()"),
        t("booking_screen", "Booking", "Appointment picker.", "ui/templates/BookingScreen.kt", "BookingScreen()"),
        t("finance_dashboard_screen", "Finance", "Wallet dashboard.", "ui/templates/FinanceDashboardScreen.kt", "FinanceDashboardScreen()"),
        t("chat_thread_screen", "Chat Thread", "Full chat screen.", "ui/templates/ChatThreadScreen.kt", "ChatThreadScreen()"),
    )

    private fun c(id: String, cat: String, name: String, desc: String, path: String, snippet: String) =
        CatalogComponent(id, cat, name, desc, "composecraft/src/main/java/com/composecraft/$path", snippet)

    private fun t(id: String, name: String, desc: String, path: String, snippet: String) =
        ScreenTemplate(id, name, desc, "composecraft/src/main/java/com/composecraft/$path", snippet)
}
