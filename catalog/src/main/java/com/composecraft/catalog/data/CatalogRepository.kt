package com.composecraft.catalog.data

data class ComponentCategory(
    val id: String,
    val title: String,
    val description: String,
    val emoji: String,
)

data class CatalogComponent(
    val id: String,
    val categoryId: String,
    val name: String,
    val description: String,
    val filePath: String,
    val usageSnippet: String,
)

data class ScreenTemplate(
    val id: String,
    val name: String,
    val description: String,
    val filePath: String,
    val usageSnippet: String,
)

object CatalogRepository {
    val categories = listOf(
        ComponentCategory("buttons", "Buttons", "CTAs, icons, pills, and segmented controls", "🔘"),
        ComponentCategory("inputs", "Inputs", "Search, labeled fields, and OTP input", "⌨️"),
        ComponentCategory("lists", "Lists", "Settings rows, notifications, and selectable items", "📋"),
        ComponentCategory("cards", "Cards", "Profile, stats, and hero overlay cards", "🃏"),
        ComponentCategory("layout", "Layout", "Headers, grids, carousels, and loaders", "📐"),
        ComponentCategory("navigation", "Navigation", "Bottom bar, tabs, and drawer", "🧭"),
        ComponentCategory("feedback", "Feedback", "Banners, dialogs, and snackbars", "💬"),
        ComponentCategory("chat", "Chat", "Message bubbles for messaging UIs", "💭"),
        ComponentCategory("animation", "Animation", "Crossfade and entrance animations", "✨"),
        ComponentCategory("gestures", "Gestures", "Swipe, pinch, and zoom utilities", "👆"),
        ComponentCategory("pagination", "Pagination", "Infinite scroll and page indicators", "📄"),
        FeatureBatch50Catalog.category,
        CoreUtilitiesCatalog.category,
        SvgCatalog.category,
        ComponentCategory("templates", "Templates", "Full screen layouts ready to paste", "📱"),
    )

    val components = listOf(
        CatalogComponent(
            id = "primary_gradient_button",
            categoryId = "buttons",
            name = "PrimaryGradientButton",
            description = "Full-width gradient CTA with loading state.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/buttons/PrimaryGradientButton.kt",
            usageSnippet = """
                PrimaryGradientButton(
                    text = "Get Started",
                    onClick = { /* action */ },
                    loading = false,
                )
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "secondary_outlined_button",
            categoryId = "buttons",
            name = "SecondaryOutlinedButton",
            description = "Outlined secondary action button.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/buttons/SecondaryOutlinedButton.kt",
            usageSnippet = """
                SecondaryOutlinedButton(
                    text = "Learn More",
                    onClick = { },
                )
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "icon_circle_button",
            categoryId = "buttons",
            name = "IconCircleButton",
            description = "Circular icon button with tinted background.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/buttons/IconCircleButton.kt",
            usageSnippet = """
                IconCircleButton(
                    icon = Icons.Rounded.Add,
                    contentDescription = "Add",
                    onClick = { },
                )
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "floating_action_pill",
            categoryId = "buttons",
            name = "FloatingActionPill",
            description = "Pill-shaped floating action with icon + label.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/buttons/FloatingActionPill.kt",
            usageSnippet = """
                FloatingActionPill(
                    text = "New Post",
                    icon = Icons.Rounded.Edit,
                    onClick = { },
                )
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "segmented_control",
            categoryId = "buttons",
            name = "SegmentedControl",
            description = "Segmented tab switcher for 2–4 options.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/buttons/SegmentedControl.kt",
            usageSnippet = """
                SegmentedControl(
                    options = listOf("Day", "Week", "Month"),
                    selectedIndex = selected,
                    onSelectionChange = { selected = it },
                )
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "search_text_field",
            categoryId = "inputs",
            name = "SearchTextField",
            description = "Rounded search field with clear action.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/inputs/SearchTextField.kt",
            usageSnippet = """
                SearchTextField(
                    value = query,
                    onValueChange = { query = it },
                    placeholder = "Search components…",
                )
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "labeled_text_field",
            categoryId = "inputs",
            name = "LabeledTextField",
            description = "Labeled input with supporting text and error state.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/inputs/LabeledTextField.kt",
            usageSnippet = """
                LabeledTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = "Email",
                    supportingText = "We'll never share your email.",
                )
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "settings_list_item",
            categoryId = "lists",
            name = "SettingsListItem",
            description = "Settings row with icon, subtitle, and chevron.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/lists/SettingsListItem.kt",
            usageSnippet = """
                SettingsListItem(
                    title = "Notifications",
                    subtitle = "Push and email alerts",
                    icon = Icons.Rounded.Notifications,
                    onClick = { },
                )
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "notification_list_item",
            categoryId = "lists",
            name = "NotificationListItem",
            description = "Inbox row with avatar, body, and unread dot.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/lists/NotificationListItem.kt",
            usageSnippet = """
                NotificationListItem(
                    initials = "SK",
                    title = "Sarah invited you",
                    body = "Join the workspace to collaborate.",
                    timestamp = "2m",
                    unread = true,
                )
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "selectable_list_item",
            categoryId = "lists",
            name = "SelectableListItem",
            description = "Checkbox row for multi-select lists.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/lists/SelectableListItem.kt",
            usageSnippet = """
                SelectableListItem(
                    title = "Dark mode",
                    checked = enabled,
                    onCheckedChange = { enabled = it },
                )
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "profile_card",
            categoryId = "cards",
            name = "ProfileCard",
            description = "Profile card with avatar initials and verified badge.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/cards/ProfileCard.kt",
            usageSnippet = """
                ProfileCard(
                    name = "Alex Morgan",
                    role = "Android Developer",
                    initials = "AM",
                    verified = true,
                )
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "stats_card",
            categoryId = "cards",
            name = "StatsCard",
            description = "Dashboard metric card with trend line.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/cards/StatsCard.kt",
            usageSnippet = """
                StatsCard(
                    label = "Active users",
                    value = "12.4K",
                    trend = "+18% this week",
                    icon = Icons.Rounded.TrendingUp,
                )
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "image_overlay_card",
            categoryId = "cards",
            name = "ImageOverlayCard",
            description = "Gradient hero card for featured content.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/cards/ImageOverlayCard.kt",
            usageSnippet = """
                ImageOverlayCard(
                    title = "ComposeCraft",
                    subtitle = "Ready-to-use Compose components.",
                )
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "section_header",
            categoryId = "layout",
            name = "SectionHeader",
            description = "Section title with optional See all action.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/layout/SectionHeader.kt",
            usageSnippet = """
                SectionHeader(
                    title = "Popular",
                    actionLabel = "See all",
                    onActionClick = { },
                )
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "empty_state_view",
            categoryId = "layout",
            name = "EmptyStateView",
            description = "Empty state with icon, copy, and CTA.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/layout/EmptyStateView.kt",
            usageSnippet = """
                EmptyStateView(
                    title = "No messages yet",
                    message = "Start a conversation to see messages here.",
                    actionLabel = "Compose",
                    onActionClick = { },
                )
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "loading_shimmer_row",
            categoryId = "layout",
            name = "LoadingShimmerRow",
            description = "Skeleton shimmer placeholder row.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/layout/LoadingShimmerRow.kt",
            usageSnippet = """
                LoadingShimmerRow()
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "info_banner",
            categoryId = "feedback",
            name = "InfoBanner",
            description = "Inline info banner for tips and alerts.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/feedback/InfoBanner.kt",
            usageSnippet = """
                InfoBanner(
                    message = "Each component lives in its own Kotlin file.",
                )
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "confirmation_dialog",
            categoryId = "feedback",
            name = "ConfirmationDialog",
            description = "Confirm / dismiss alert dialog.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/feedback/ConfirmationDialog.kt",
            usageSnippet = """
                ConfirmationDialog(
                    title = "Delete item?",
                    message = "This cannot be undone.",
                    confirmLabel = "Delete",
                    dismissLabel = "Cancel",
                    onConfirm = { },
                    onDismiss = { },
                )
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "chat_bubble",
            categoryId = "chat",
            name = "ChatBubble",
            description = "Sent and received chat message bubbles.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/chat/ChatBubble.kt",
            usageSnippet = """
                ChatBubble(
                    message = "Hello!",
                    isSent = true,
                    timestamp = "10:24 AM",
                )
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "otp_input_field",
            categoryId = "inputs",
            name = "OtpInputField",
            description = "OTP / PIN digit boxes, paste-friendly.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/inputs/OtpInputField.kt",
            usageSnippet = """
                OtpInputField(
                    value = code,
                    onValueChange = { code = it },
                    digitCount = 6,
                )
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "image_carousel",
            categoryId = "layout",
            name = "ImageCarousel",
            description = "Swipeable carousel with dot indicators.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/layout/ImageCarousel.kt",
            usageSnippet = """
                ImageCarousel(
                    slides = listOf(
                        CarouselSlide("Title", "Subtitle"),
                    ),
                )
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "feature_grid",
            categoryId = "layout",
            name = "FeatureGrid",
            description = "Two-column feature icon grid.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/layout/FeatureGrid.kt",
            usageSnippet = """
                FeatureGrid(
                    items = listOf(
                        FeatureGridItem("Analytics", Icons.Rounded.Analytics),
                    ),
                )
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "craft_bottom_bar",
            categoryId = "navigation",
            name = "CraftBottomBar",
            description = "Material 3 bottom navigation bar.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/navigation/CraftBottomBar.kt",
            usageSnippet = """
                CraftBottomBar(
                    items = navItems,
                    selectedRoute = currentRoute,
                    onItemSelected = { /* navigate */ },
                )
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "craft_scrollable_tabs",
            categoryId = "navigation",
            name = "CraftScrollableTabs",
            description = "Horizontally scrollable top tabs.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/navigation/CraftScrollableTabs.kt",
            usageSnippet = """
                CraftScrollableTabs(
                    tabs = listOf("All", "Popular", "New"),
                    selectedIndex = selected,
                    onTabSelected = { selected = it },
                )
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "craft_navigation_drawer",
            categoryId = "navigation",
            name = "CraftNavigationDrawer",
            description = "Drawer panel with user header and menu rows.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/navigation/CraftNavigationDrawer.kt",
            usageSnippet = """
                CraftNavigationDrawer(
                    userName = "Alex Morgan",
                    userEmail = "alex@example.com",
                    items = drawerItems,
                    onItemClick = { },
                    onSignOutClick = { },
                )
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "craft_snackbar_host",
            categoryId = "feedback",
            name = "CraftSnackbarHost",
            description = "Themed snackbar host with helper controller.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/feedback/CraftSnackbarHost.kt",
            usageSnippet = """
                val (hostState, snackbar) = rememberCraftSnackbarController()
                Scaffold(snackbarHost = { CraftSnackbarHost(hostState) }) {
                    snackbar.show("Saved!")
                }
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "login_screen",
            categoryId = "templates",
            name = "LoginScreen",
            description = "Full login screen template.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/templates/LoginScreen.kt",
            usageSnippet = """
                LoginScreen(
                    onSignInClick = { email, password -> },
                    onForgotPasswordClick = { },
                    onSignUpClick = { },
                )
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "onboarding_screen",
            categoryId = "templates",
            name = "OnboardingScreen",
            description = "Multi-step onboarding flow.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/templates/OnboardingScreen.kt",
            usageSnippet = """
                OnboardingScreen(
                    pages = listOf(
                        OnboardingPage("Build faster", "Copy-paste components."),
                    ),
                    onFinish = { navController.navigate("home") },
                )
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "settings_screen",
            categoryId = "templates",
            name = "SettingsScreen",
            description = "Settings screen with toggles and rows.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/templates/SettingsScreen.kt",
            usageSnippet = """
                SettingsScreen(onNavigate = { route -> })
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "profile_screen",
            categoryId = "templates",
            name = "ProfileScreen",
            description = "Profile screen with stats row.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/templates/ProfileScreen.kt",
            usageSnippet = """
                ProfileScreen(
                    name = "Alex Morgan",
                    role = "Android Developer",
                    initials = "AM",
                    stats = listOf(ProfileStat("Projects", "24")),
                )
            """.trimIndent(),
        ),
        CatalogComponent(
            id = "auth_flow",
            categoryId = "templates",
            name = "AuthFlowHost",
            description = "Wired auth navigation host.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/templates/AuthFlowHost.kt",
            usageSnippet = "AuthFlowHost(onAuthenticated = { })",
        ),
        CatalogComponent(
            id = "underline_text_field",
            categoryId = "inputs",
            name = "UnderlineTextField",
            description = "Minimal underline-only input.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/inputs/variants/UnderlineTextField.kt",
            usageSnippet = "UnderlineTextField(value, onValueChange, label = \"Email\")",
        ),
        CatalogComponent(
            id = "filled_pill_text_field",
            categoryId = "inputs",
            name = "FilledPillTextField",
            description = "Pill-shaped filled input.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/inputs/variants/FilledPillTextField.kt",
            usageSnippet = "FilledPillTextField(value, onValueChange, placeholder = \"Message…\")",
        ),
        CatalogComponent(
            id = "ghost_outline_button",
            categoryId = "buttons",
            name = "GhostOutlineButton",
            description = "Transparent ghost outline button.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/buttons/variants/GhostOutlineButton.kt",
            usageSnippet = "GhostOutlineButton(text = \"Cancel\", onClick = {})",
        ),
        CatalogComponent(
            id = "dot_page_indicator",
            categoryId = "layout",
            name = "DotPageIndicator",
            description = "Carousel dot page indicator.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/pagination/DotPageIndicator.kt",
            usageSnippet = "DotPageIndicator(pageCount = 5, currentPage = 2)",
        ),
        CatalogComponent(
            id = "status_chip",
            categoryId = "feedback",
            name = "StatusChip",
            description = "Status badge chip — primary, success, warning, error.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/feedback/StatusChip.kt",
            usageSnippet = "StatusChip(text = \"Active\", style = ChipStyle.Success)",
        ),
        CatalogComponent(
            id = "linear_progress_strip",
            categoryId = "feedback",
            name = "LinearProgressStrip",
            description = "Thin linear progress bar for uploads and downloads.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/feedback/LinearProgressStrip.kt",
            usageSnippet = "LinearProgressStrip(progress = 0.65f)",
        ),
        CatalogComponent(
            id = "avatar_badge",
            categoryId = "layout",
            name = "AvatarBadge",
            description = "Initials avatar with optional online badge.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/layout/AvatarBadge.kt",
            usageSnippet = "AvatarBadge(initials = \"AM\", showOnlineBadge = true)",
        ),
        CatalogComponent(
            id = "expandable_card",
            categoryId = "layout",
            name = "ExpandableCard",
            description = "Accordion card with animated expand/collapse.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/layout/ExpandableCard.kt",
            usageSnippet = "ExpandableCard(title = \"Details\") { /* content */ }",
        ),
        CatalogComponent(
            id = "gradient_divider",
            categoryId = "layout",
            name = "GradientDivider",
            description = "Gradient horizontal section divider.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/layout/GradientDivider.kt",
            usageSnippet = "GradientDivider()",
        ),
        CatalogComponent(
            id = "crossfade_content",
            categoryId = "animation",
            name = "CrossfadeContent",
            description = "Crossfade between two composable states.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/animation/CrossfadeContent.kt",
            usageSnippet = "CrossfadeContent(targetState = tab) { state -> /* content */ }",
        ),
        CatalogComponent(
            id = "app_flow",
            categoryId = "templates",
            name = "AppFlowHost",
            description = "Full app flow: Onboarding → Auth → Dashboard.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/templates/AppFlowHost.kt",
            usageSnippet = "AppFlowHost(onAuthenticated = { })",
        ),
        CatalogComponent(
            id = "glassmorphism_button",
            categoryId = "buttons",
            name = "GlassmorphismButton",
            description = "Frosted glass morphism CTA button.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/buttons/variants/GlassmorphismButton.kt",
            usageSnippet = "GlassmorphismButton(text = \"Continue\", onClick = {})",
        ),
        CatalogComponent(
            id = "neon_glow_button",
            categoryId = "buttons",
            name = "NeonGlowButton",
            description = "Cyberpunk neon glow button.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/buttons/variants/NeonGlowButton.kt",
            usageSnippet = "NeonGlowButton(text = \"Enter\", onClick = {})",
        ),
        CatalogComponent(
            id = "boho_clay_button",
            categoryId = "buttons",
            name = "BohoClayButton",
            description = "Soft clay-style boho button.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/buttons/variants/BohoClayButton.kt",
            usageSnippet = "BohoClayButton(text = \"Explore\", onClick = {})",
        ),
        CatalogComponent(
            id = "maximal_elevated_button",
            categoryId = "buttons",
            name = "MaximalElevatedButton",
            description = "Bold elevated maximalist button.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/buttons/variants/MaximalElevatedButton.kt",
            usageSnippet = "MaximalElevatedButton(text = \"Go big\", onClick = {})",
        ),
        CatalogComponent(
            id = "glassmorphism_card",
            categoryId = "cards",
            name = "GlassmorphismCard",
            description = "Frosted glass card with blur border.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/cards/variants/GlassmorphismCard.kt",
            usageSnippet = "GlassmorphismCard(title = \"Premium\", subtitle = \"Glass effect\")",
        ),
        CatalogComponent(
            id = "bento_grid_card",
            categoryId = "cards",
            name = "BentoGridCard",
            description = "Bento-style asymmetric grid card.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/cards/variants/BentoGridCard.kt",
            usageSnippet = "BentoGridCard(largeTitle, largeSubtitle, smallItems)",
        ),
        CatalogComponent(
            id = "neumorphic_card",
            categoryId = "cards",
            name = "NeumorphicCard",
            description = "Soft neumorphic shadow card.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/cards/variants/NeumorphicCard.kt",
            usageSnippet = "NeumorphicCard(title = \"Balance\", body = \"$4,280 available\")",
        ),
        CatalogComponent(
            id = "gradient_border_card",
            categoryId = "cards",
            name = "GradientBorderCard",
            description = "Card with gradient border ring.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/cards/variants/GradientBorderCard.kt",
            usageSnippet = "GradientBorderCard(title = \"Pro plan\", body = \"Upgrade now\")",
        ),
        CatalogComponent(
            id = "luxury_gold_card",
            categoryId = "cards",
            name = "LuxuryGoldCard",
            description = "Black and gold luxury card.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/cards/variants/LuxuryGoldCard.kt",
            usageSnippet = "LuxuryGoldCard(title = \"VIP\", subtitle = \"Exclusive access\")",
        ),
        CatalogComponent(
            id = "product_card",
            categoryId = "cards",
            name = "ProductCard",
            description = "E-commerce product row with add-to-cart.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/cards/ProductCard.kt",
            usageSnippet = "ProductCard(product = ProductItem(...), onAddToCart = {})",
        ),
        CatalogComponent(
            id = "price_tag",
            categoryId = "layout",
            name = "PriceTag",
            description = "Styled price label with optional strikethrough.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/layout/PriceTag.kt",
            usageSnippet = "PriceTag(price = \"$129\", originalPrice = \"$159\")",
        ),
        CatalogComponent(
            id = "cart_summary_bar",
            categoryId = "layout",
            name = "CartSummaryBar",
            description = "Sticky cart total and checkout bar.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/layout/CartSummaryBar.kt",
            usageSnippet = "CartSummaryBar(itemCount = 3, total = \"$387\", onCheckout = {})",
        ),
        CatalogComponent(
            id = "craft_modal_bottom_sheet",
            categoryId = "feedback",
            name = "CraftModalBottomSheet",
            description = "Material 3 modal bottom sheet wrapper.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/feedback/CraftModalBottomSheet.kt",
            usageSnippet = "CraftModalBottomSheet(title = \"Filters\", onDismiss = {}) { }",
        ),
        CatalogComponent(
            id = "shop_screen",
            categoryId = "templates",
            name = "ShopScreen",
            description = "Product catalog with cart summary.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/templates/ShopScreen.kt",
            usageSnippet = "ShopScreen(products = defaultShopProducts(), onCheckout = {})",
        ),
        CatalogComponent(
            id = "checkout_screen",
            categoryId = "templates",
            name = "CheckoutScreen",
            description = "Checkout with shipping and order summary.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/templates/CheckoutScreen.kt",
            usageSnippet = "CheckoutScreen(items, subtotal, shipping, total, onPlaceOrder = {})",
        ),
        CatalogComponent(
            id = "ecommerce_flow",
            categoryId = "templates",
            name = "EcommerceFlowHost",
            description = "Shop → Checkout wired navigation.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/templates/EcommerceFlowHost.kt",
            usageSnippet = "EcommerceFlowHost(onOrderPlaced = { })",
        ),
        CatalogComponent(
            id = "fade_slide_in",
            categoryId = "animation",
            name = "FadeSlideIn",
            description = "Fade + slide entrance animation wrapper.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/animation/FadeSlideIn.kt",
            usageSnippet = "FadeSlideIn(visible = true) { Content() }",
        ),
        CatalogComponent(
            id = "scale_bounce_in",
            categoryId = "animation",
            name = "ScaleBounceIn",
            description = "Bouncy scale-in emphasis animation.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/animation/ScaleBounceIn.kt",
            usageSnippet = "ScaleBounceIn(trigger = true) { mod -> Box(mod) { } }",
        ),
        CatalogComponent(
            id = "shake_on_error",
            categoryId = "animation",
            name = "ShakeOnError",
            description = "Horizontal shake for validation errors.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/animation/ShakeOnError.kt",
            usageSnippet = "ShakeOnError(shake = hasError) { TextField(...) }",
        ),
        CatalogComponent(
            id = "swipeable_box",
            categoryId = "gestures",
            name = "SwipeableBox",
            description = "Detect swipe in four directions.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/gestures/SwipeableBox.kt",
            usageSnippet = "SwipeableBox(onSwipeLeft = { }) { CardContent() }",
        ),
        CatalogComponent(
            id = "pinch_zoom_container",
            categoryId = "gestures",
            name = "PinchZoomContainer",
            description = "Pinch-to-zoom and pan container.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/gestures/PinchZoomContainer.kt",
            usageSnippet = "PinchZoomContainer { Image(...) }",
        ),
        CatalogComponent(
            id = "paginated_lazy_column",
            categoryId = "pagination",
            name = "PaginatedLazyColumn",
            description = "LazyColumn with automatic load-more.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/pagination/PaginatedLazyColumn.kt",
            usageSnippet = "PaginatedLazyColumn(items, paginationState, onLoadMore = { }) { }",
        ),
        CatalogComponent(
            id = "swipe_to_dismiss_list_item",
            categoryId = "lists",
            name = "SwipeToDismissListItem",
            description = "Swipe-to-dismiss list row.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/lists/SwipeToDismissListItem.kt",
            usageSnippet = "SwipeToDismissListItem(onDismiss = { }) { RowContent() }",
        ),
        CatalogComponent(
            id = "search_filter_screen",
            categoryId = "templates",
            name = "SearchFilterScreen",
            description = "Search bar, filter chips, and results list.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/templates/SearchFilterScreen.kt",
            usageSnippet = "SearchFilterScreen(results = defaultSearchResults())",
        ),
        CatalogComponent(
            id = "master_app_flow",
            categoryId = "templates",
            name = "MasterAppFlowHost",
            description = "Onboarding → Auth → Home + Shop + Search.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/templates/MasterAppFlowHost.kt",
            usageSnippet = "MasterAppFlowHost(onAuthenticated = { }, onOrderPlaced = { })",
        ),
    ) + FeatureBatch50Catalog.components + CoreUtilitiesCatalog.components + FeatureBatchV3Catalog.components

    val templates = listOf(
        ScreenTemplate(
            id = "login_screen",
            name = "Login",
            description = "Email/password sign-in with forgot password and sign-up.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/templates/LoginScreen.kt",
            usageSnippet = "LoginScreen(onSignInClick = { e, p -> }, onForgotPasswordClick = {}, onSignUpClick = {})",
        ),
        ScreenTemplate(
            id = "onboarding_screen",
            name = "Onboarding",
            description = "Multi-page first-run experience with skip and get started.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/templates/OnboardingScreen.kt",
            usageSnippet = "OnboardingScreen(pages = onboardingPages, onFinish = {})",
        ),
        ScreenTemplate(
            id = "settings_screen",
            name = "Settings",
            description = "Grouped preferences, toggles, and navigation rows.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/templates/SettingsScreen.kt",
            usageSnippet = "SettingsScreen(onNavigate = { route -> })",
        ),
        ScreenTemplate(
            id = "profile_screen",
            name = "Profile",
            description = "User profile with stats carousel and bio.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/templates/ProfileScreen.kt",
            usageSnippet = "ProfileScreen(name, role, initials, stats)",
        ),
        ScreenTemplate(
            id = "auth_flow",
            name = "Auth Flow",
            description = "Wired Login → Sign Up → Forgot Password navigation.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/templates/AuthFlowHost.kt",
            usageSnippet = "AuthFlowHost(onAuthenticated = { navController.navigate(\"home\") })",
        ),
        ScreenTemplate(
            id = "signup_screen",
            name = "Sign Up",
            description = "Registration form template.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/templates/SignUpScreen.kt",
            usageSnippet = "SignUpScreen(onSignUpClick = { n, e, p -> }, onSignInClick = {})",
        ),
        ScreenTemplate(
            id = "forgot_password_screen",
            name = "Forgot Password",
            description = "Password reset email form.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/templates/ForgotPasswordScreen.kt",
            usageSnippet = "ForgotPasswordScreen(onResetClick = {}, onBackToLogin = {})",
        ),
        ScreenTemplate(
            id = "home_dashboard_screen",
            name = "Home Dashboard",
            description = "Dashboard with carousel, feature grid, and bento card.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/templates/HomeDashboardScreen.kt",
            usageSnippet = "HomeDashboardScreen(userName = \"Alex\")",
        ),
        ScreenTemplate(
            id = "app_flow",
            name = "Full App Flow",
            description = "Onboarding → Auth → Home Dashboard mega-template.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/templates/AppFlowHost.kt",
            usageSnippet = "AppFlowHost(preset = ThemePreset.DEFAULT, onAuthenticated = { })",
        ),
        ScreenTemplate(
            id = "shop_screen",
            name = "Shop",
            description = "Product catalog with cart summary bar.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/templates/ShopScreen.kt",
            usageSnippet = "ShopScreen(products = defaultShopProducts(), onCheckout = {})",
        ),
        ScreenTemplate(
            id = "checkout_screen",
            name = "Checkout",
            description = "Shipping form and order summary checkout.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/templates/CheckoutScreen.kt",
            usageSnippet = "CheckoutScreen(items, subtotal, shipping, total, onPlaceOrder = {})",
        ),
        ScreenTemplate(
            id = "ecommerce_flow",
            name = "E-commerce Flow",
            description = "Wired Shop → Checkout navigation host.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/templates/EcommerceFlowHost.kt",
            usageSnippet = "EcommerceFlowHost(onOrderPlaced = { })",
        ),
        ScreenTemplate(
            id = "search_filter_screen",
            name = "Search & Filter",
            description = "Search bar with filter chips and results.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/templates/SearchFilterScreen.kt",
            usageSnippet = "SearchFilterScreen(results = defaultSearchResults())",
        ),
        ScreenTemplate(
            id = "master_app_flow",
            name = "Master App Flow",
            description = "Onboarding → Auth → Home + Shop + Search.",
            filePath = "composecraft/src/main/java/com/composecraft/ui/templates/MasterAppFlowHost.kt",
            usageSnippet = "MasterAppFlowHost(onAuthenticated = { }, onOrderPlaced = { })",
        ),
    ) + FeatureBatch50Catalog.templates + FeatureBatchV3Catalog.templates

    fun category(id: String): ComponentCategory? = categories.find { it.id == id }

    fun componentsForCategory(categoryId: String): List<CatalogComponent> =
        components.filter { it.categoryId == categoryId }

    fun categoryItemCount(categoryId: String): Int = when (categoryId) {
        "svg_icons" -> SvgCatalog.assets.size
        else -> componentsForCategory(categoryId).size
    }

    fun component(id: String): CatalogComponent? = components.find { it.id == id }

    fun template(id: String): ScreenTemplate? = templates.find { it.id == id }
}
