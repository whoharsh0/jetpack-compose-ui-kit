package com.composecraft.catalog.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Analytics
import androidx.compose.material.icons.rounded.Help
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.automirrored.rounded.TrendingUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Button
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import com.composecraft.catalog.data.CatalogRepository
import com.composecraft.catalog.data.FeatureBatchV3Catalog
import com.composecraft.catalog.util.copyText
import androidx.compose.ui.platform.LocalClipboardManager
import com.composecraft.ui.buttons.FloatingActionPill
import com.composecraft.ui.buttons.IconCircleButton
import com.composecraft.ui.buttons.PrimaryGradientButton
import com.composecraft.ui.buttons.SecondaryOutlinedButton
import com.composecraft.ui.buttons.SegmentedControl
import com.composecraft.ui.cards.ImageOverlayCard
import com.composecraft.ui.cards.ProfileCard
import com.composecraft.ui.cards.StatsCard
import com.composecraft.ui.chat.ChatBubble
import com.composecraft.ui.feedback.CraftSnackbarHost
import com.composecraft.ui.feedback.InfoBanner
import com.composecraft.ui.inputs.LabeledTextField
import com.composecraft.ui.inputs.OtpInputField
import com.composecraft.ui.inputs.SearchTextField
import com.composecraft.ui.layout.CarouselSlide
import com.composecraft.ui.layout.EmptyStateView
import com.composecraft.ui.layout.FeatureGrid
import com.composecraft.ui.layout.FeatureGridItem
import com.composecraft.ui.layout.ImageCarousel
import com.composecraft.ui.layout.LoadingShimmerRow
import com.composecraft.ui.layout.SectionHeader
import com.composecraft.ui.lists.NotificationListItem
import com.composecraft.ui.lists.SelectableListItem
import com.composecraft.ui.lists.SettingsListItem
import com.composecraft.ui.navigation.BottomNavItem
import com.composecraft.ui.navigation.CraftBottomBar
import com.composecraft.ui.navigation.CraftNavigationDrawer
import com.composecraft.ui.navigation.CraftScrollableTabs
import com.composecraft.ui.navigation.DrawerNavItem
import com.composecraft.ui.buttons.variants.GhostOutlineButton
import com.composecraft.ui.inputs.variants.FilledPillTextField
import com.composecraft.ui.inputs.variants.UnderlineTextField
import com.composecraft.ui.pagination.DotPageIndicator
import com.composecraft.ui.animation.CrossfadeContent
import com.composecraft.ui.animation.FadeSlideIn
import com.composecraft.ui.animation.ScaleBounceIn
import com.composecraft.ui.animation.ShakeOnError
import com.composecraft.ui.gestures.PinchZoomContainer
import com.composecraft.ui.gestures.SwipeableBox
import com.composecraft.ui.pagination.PaginatedLazyColumn
import com.composecraft.ui.pagination.rememberPaginationState
import com.composecraft.ui.lists.SwipeToDismissListItem
import com.composecraft.ui.templates.MasterAppFlowHost
import com.composecraft.ui.templates.SearchFilterScreen
import com.composecraft.ui.feedback.LinearProgressStrip
import com.composecraft.ui.feedback.StatusChip
import com.composecraft.ui.feedback.ChipStyle
import com.composecraft.ui.layout.AvatarBadge
import com.composecraft.ui.layout.ExpandableCard
import com.composecraft.ui.layout.GradientDivider
import com.composecraft.ui.buttons.variants.BohoClayButton
import com.composecraft.ui.buttons.variants.GlassmorphismButton
import com.composecraft.ui.buttons.variants.MaximalElevatedButton
import com.composecraft.ui.buttons.variants.NeonGlowButton
import com.composecraft.ui.cards.ProductCard
import com.composecraft.ui.cards.ProductItem
import com.composecraft.ui.cards.variants.BentoGridCard
import com.composecraft.ui.cards.variants.GlassmorphismCard
import com.composecraft.ui.cards.variants.GradientBorderCard
import com.composecraft.ui.cards.variants.LuxuryGoldCard
import com.composecraft.ui.cards.variants.NeumorphicCard
import com.composecraft.ui.feedback.CraftModalBottomSheet
import com.composecraft.ui.layout.CartSummaryBar
import com.composecraft.ui.layout.PriceTag
import com.composecraft.ui.templates.AppFlowHost
import com.composecraft.ui.templates.CheckoutScreen
import com.composecraft.ui.templates.CheckoutLineItem
import com.composecraft.ui.templates.EcommerceFlowHost
import com.composecraft.ui.templates.ShopScreen
import com.composecraft.ui.templates.defaultShopProducts
import com.composecraft.ui.theme.presets.ThemePreset
import com.composecraft.ui.theme.ComposeCraftTheme
import com.composecraft.ui.templates.AuthFlowHost
import com.composecraft.ui.templates.LoginScreen
import com.composecraft.ui.templates.OnboardingPage
import com.composecraft.ui.templates.OnboardingScreen
import com.composecraft.ui.templates.ProfileScreen
import com.composecraft.ui.templates.ProfileStat
import com.composecraft.ui.templates.SettingsScreen
import com.composecraft.ui.theme.ComposeCraftShapes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComponentDetailScreen(
    componentId: String,
    onBack: () -> Unit,
) {
    val component = CatalogRepository.component(componentId)
    val clipboard = LocalClipboardManager.current
    val snackbarHostState = remember { SnackbarHostState() }
    var copied by remember { mutableStateOf(false) }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text(component?.name ?: "Component") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Back",
                        )
                    }
                },
            )
        },
    ) { padding ->
        if (component == null) {
            Text(
                text = "Component not found",
                modifier = Modifier.padding(padding).padding(20.dp),
            )
            return@Scaffold
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            Text(
                text = component.description,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = ComposeCraftShapes.Large,
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f),
                ),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Text(
                        text = "Live preview",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    ComponentPreview(componentId = componentId)
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "Copy & paste",
                    style = MaterialTheme.typography.titleMedium,
                )
                Text(
                    text = component.filePath,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary,
                )
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = ComposeCraftShapes.Medium,
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                    ),
                ) {
                    Text(
                        text = component.usageSnippet,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontFamily = FontFamily.Monospace,
                        ),
                        modifier = Modifier.padding(16.dp),
                    )
                }
                Button(
                    onClick = {
                        clipboard.copyText(component.usageSnippet)
                        copied = true
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(if (copied) "Copied!" else "Copy snippet")
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ComponentPreview(componentId: String) {
    when (componentId) {
        "primary_gradient_button" -> PrimaryGradientButton(
            text = "Get Started",
            onClick = {},
        )
        "secondary_outlined_button" -> SecondaryOutlinedButton(
            text = "Learn More",
            onClick = {},
        )
        "icon_circle_button" -> IconCircleButton(
            icon = Icons.Rounded.Add,
            contentDescription = "Add",
            onClick = {},
        )
        "floating_action_pill" -> FloatingActionPill(
            text = "New Post",
            icon = Icons.Rounded.Edit,
            onClick = {},
        )
        "segmented_control" -> {
            var selected by remember { mutableIntStateOf(1) }
            SegmentedControl(
                options = listOf("Day", "Week", "Month"),
                selectedIndex = selected,
                onSelectionChange = { selected = it },
            )
        }
        "search_text_field" -> {
            var query by remember { mutableStateOf("Compose") }
            SearchTextField(value = query, onValueChange = { query = it })
        }
        "labeled_text_field" -> {
            var email by remember { mutableStateOf("alex@example.com") }
            LabeledTextField(
                value = email,
                onValueChange = { email = it },
                label = "Email",
                supportingText = "We'll never share your email.",
            )
        }
        "settings_list_item" -> SettingsListItem(
            title = "Notifications",
            subtitle = "Push, email, and in-app alerts",
            icon = Icons.Rounded.Notifications,
            onClick = {},
        )
        "notification_list_item" -> NotificationListItem(
            initials = "SK",
            title = "Sarah invited you",
            body = "Join the Design Systems workspace.",
            timestamp = "2m",
            unread = true,
        )
        "selectable_list_item" -> {
            var checked by remember { mutableStateOf(true) }
            SelectableListItem(
                title = "Dark mode",
                subtitle = "System default",
                checked = checked,
                onCheckedChange = { checked = it },
            )
        }
        "profile_card" -> ProfileCard(
            name = "Alex Morgan",
            role = "Android Developer",
            initials = "AM",
            verified = true,
        )
        "stats_card" -> StatsCard(
            label = "Active users",
            value = "12.4K",
            trend = "+18% this week",
            icon = Icons.AutoMirrored.Rounded.TrendingUp,
        )
        "image_overlay_card" -> ImageOverlayCard(
            title = "ComposeCraft",
            subtitle = "Beautiful components, ready to paste.",
        )
        "section_header" -> SectionHeader(
            title = "Popular components",
            actionLabel = "See all",
            onActionClick = {},
        )
        "empty_state_view" -> EmptyStateView(
            title = "No messages yet",
            message = "When you receive messages, they'll show up here.",
            actionLabel = "Compose message",
            onActionClick = {},
        )
        "loading_shimmer_row" -> LoadingShimmerRow()
        "info_banner" -> InfoBanner(
            message = "Each component lives in its own Kotlin file — copy and go.",
        )
        "confirmation_dialog" -> Text(
            text = "Tap outside preview to see dialog in your app.",
            style = MaterialTheme.typography.bodyMedium,
        )
        "chat_bubble" -> Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            ChatBubble(
                message = "Did you try ComposeCraft?",
                isSent = false,
                timestamp = "10:24 AM",
            )
            ChatBubble(
                message = "Yes — looks great!",
                isSent = true,
                timestamp = "10:25 AM",
            )
        }
        "otp_input_field" -> {
            var code by remember { mutableStateOf("123") }
            OtpInputField(value = code, onValueChange = { code = it })
        }
        "image_carousel" -> ImageCarousel(
            slides = listOf(
                CarouselSlide("ComposeCraft", "Beautiful UI"),
                CarouselSlide("Copy & paste", "One file per component"),
            ),
        )
        "feature_grid" -> FeatureGrid(
            items = listOf(
                FeatureGridItem("Analytics", Icons.Rounded.Analytics),
                FeatureGridItem("Search", Icons.Rounded.Search),
            ),
            modifier = Modifier.height(200.dp),
        )
        "craft_bottom_bar" -> CraftBottomBar(
            items = listOf(
                BottomNavItem("Home", Icons.Rounded.Home, "home"),
                BottomNavItem("Search", Icons.Rounded.Search, "search"),
                BottomNavItem("Profile", Icons.Rounded.Person, "profile"),
            ),
            selectedRoute = "home",
            onItemSelected = {},
        )
        "craft_scrollable_tabs" -> {
            var tab by remember { mutableIntStateOf(0) }
            CraftScrollableTabs(
                tabs = listOf("All", "Buttons", "Inputs"),
                selectedIndex = tab,
                onTabSelected = { tab = it },
            )
        }
        "craft_navigation_drawer" -> CraftNavigationDrawer(
            userName = "Alex Morgan",
            userEmail = "alex@example.com",
            items = listOf(
                DrawerNavItem("Profile", Icons.Rounded.Person, "profile"),
                DrawerNavItem("Settings", Icons.Rounded.Settings, "settings"),
                DrawerNavItem("Help", Icons.Rounded.Help, "help"),
            ),
            onItemClick = {},
            onSignOutClick = {},
        )
        "craft_snackbar_host" -> CraftSnackbarHost(hostState = remember { SnackbarHostState() })
        "login_screen" -> LoginScreen(
            onSignInClick = { _, _ -> },
            onForgotPasswordClick = {},
            onSignUpClick = {},
        )
        "onboarding_screen" -> OnboardingScreen(
            pages = listOf(OnboardingPage("Welcome", "Get started with ComposeCraft.")),
            onFinish = {},
        )
        "settings_screen" -> SettingsScreen(onNavigate = {})
        "profile_screen" -> ProfileScreen(
            name = "Alex Morgan",
            role = "Android Developer",
            initials = "AM",
            stats = listOf(ProfileStat("Projects", "24")),
        )
        "auth_flow" -> AuthFlowHost(onAuthenticated = {})
        "underline_text_field" -> {
            var v by remember { mutableStateOf("hello@composecraft.dev") }
            UnderlineTextField(value = v, onValueChange = { v = it }, label = "Email")
        }
        "filled_pill_text_field" -> {
            var v by remember { mutableStateOf("") }
            FilledPillTextField(value = v, onValueChange = { v = it }, placeholder = "Message…")
        }
        "ghost_outline_button" -> GhostOutlineButton(text = "Ghost", onClick = {})
        "dot_page_indicator" -> DotPageIndicator(pageCount = 5, currentPage = 2)
        "status_chip" -> Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            StatusChip(text = "Active", style = ChipStyle.Success)
            StatusChip(text = "Pending", style = ChipStyle.Warning)
        }
        "linear_progress_strip" -> LinearProgressStrip(progress = 0.65f)
        "avatar_badge" -> AvatarBadge(initials = "AM", showOnlineBadge = true)
        "expandable_card" -> ExpandableCard(title = "Account details", initiallyExpanded = true) {
            Text("Email: alex@example.com")
        }
        "gradient_divider" -> GradientDivider()
        "crossfade_content" -> {
            var showAlt by remember { mutableStateOf(false) }
            CrossfadeContent(targetState = showAlt) { alt ->
                Text(if (alt) "State B" else "State A — tap ghost button")
            }
            GhostOutlineButton(text = "Toggle", onClick = { showAlt = !showAlt })
        }
        "app_flow" -> AppFlowHost(onAuthenticated = {})
        "glassmorphism_button" -> ComposeCraftTheme(preset = ThemePreset.DEFAULT) {
            androidx.compose.foundation.layout.Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(androidx.compose.ui.graphics.Color(0xFF6366F1))
                    .padding(8.dp),
            ) {
                GlassmorphismButton(text = "Continue", onClick = {})
            }
        }
        "neon_glow_button" -> ComposeCraftTheme(preset = ThemePreset.NEON) {
            NeonGlowButton(text = "Enter", onClick = {})
        }
        "boho_clay_button" -> ComposeCraftTheme(preset = ThemePreset.BOHO) {
            BohoClayButton(text = "Explore", onClick = {})
        }
        "maximal_elevated_button" -> ComposeCraftTheme(preset = ThemePreset.MAXIMALIST) {
            MaximalElevatedButton(text = "Go big", onClick = {})
        }
        "glassmorphism_card" -> ComposeCraftTheme(preset = ThemePreset.DEFAULT) {
            androidx.compose.foundation.layout.Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(androidx.compose.ui.graphics.Color(0xFF6366F1))
                    .padding(8.dp),
            ) {
                GlassmorphismCard(title = "Premium", subtitle = "Glass effect")
            }
        }
        "bento_grid_card" -> BentoGridCard(
            largeTitle = "This week",
            largeSubtitle = "Performance summary",
            smallItems = listOf("Users" to "12.4K", "Revenue" to "$48K"),
        )
        "neumorphic_card" -> NeumorphicCard(title = "Balance", body = "$4,280 available")
        "gradient_border_card" -> GradientBorderCard(title = "Pro plan", body = "Upgrade now")
        "luxury_gold_card" -> ComposeCraftTheme(preset = ThemePreset.LUXURY) {
            LuxuryGoldCard(title = "VIP", subtitle = "Exclusive access")
        }
        "product_card" -> ProductCard(
            product = ProductItem("Wireless Earbuds", "Noise cancelling", "$129", "🎧"),
            onAddToCart = {},
        )
        "price_tag" -> PriceTag(price = "$129", originalPrice = "$159")
        "cart_summary_bar" -> CartSummaryBar(itemCount = 3, total = "$387", onCheckout = {})
        "craft_modal_bottom_sheet" -> {
            var showSheet by remember { mutableStateOf(false) }
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                GhostOutlineButton(text = "Show bottom sheet", onClick = { showSheet = true })
                if (showSheet) {
                    CraftModalBottomSheet(title = "Filter options", onDismiss = { showSheet = false }) {
                        Text("Sort by price, rating, or newest.")
                    }
                }
            }
        }
        "shop_screen" -> ShopScreen(
            products = defaultShopProducts().take(2),
            onCheckout = {},
            modifier = Modifier.height(400.dp),
        )
        "checkout_screen" -> CheckoutScreen(
            items = listOf(CheckoutLineItem("Earbuds", 1, "$129")),
            subtotal = "$129",
            shipping = "$5",
            total = "$134",
            onPlaceOrder = {},
            modifier = Modifier.height(500.dp),
        )
        "ecommerce_flow" -> EcommerceFlowHost(onOrderPlaced = {}, modifier = Modifier.height(450.dp))
        "fade_slide_in" -> {
            var visible by remember { mutableStateOf(true) }
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                FadeSlideIn(visible = visible) {
                    Text("Animated content", style = MaterialTheme.typography.titleMedium)
                }
                GhostOutlineButton(text = "Toggle", onClick = { visible = !visible })
            }
        }
        "scale_bounce_in" -> {
            var trigger by remember { mutableStateOf(true) }
            ScaleBounceIn(trigger = trigger) { mod ->
                Text("Bounce!", modifier = mod, style = MaterialTheme.typography.headlineSmall)
            }
            GhostOutlineButton(text = "Replay", onClick = { trigger = !trigger })
        }
        "shake_on_error" -> {
            var error by remember { mutableStateOf(false) }
            ShakeOnError(trigger = error) { mod ->
                Text("Shake me", modifier = mod, style = MaterialTheme.typography.titleMedium)
            }
            GhostOutlineButton(text = "Trigger error", onClick = { error = !error })
        }
        "swipeable_box" -> SwipeableBox(
            onSwipeLeft = {},
            modifier = Modifier.height(80.dp),
        ) {
            Text("Swipe left/right", style = MaterialTheme.typography.bodyLarge)
        }
        "pinch_zoom_container" -> PinchZoomContainer(modifier = Modifier.height(120.dp)) {
            Text("Pinch to zoom", style = MaterialTheme.typography.headlineSmall)
        }
        "paginated_lazy_column" -> {
            val state = rememberPaginationState(pageSize = 10)
            PaginatedLazyColumn(
                items = listOf("Item 1", "Item 2", "Item 3"),
                paginationState = state,
                onLoadMore = { state.finishPage(hasMorePages = false) },
                modifier = Modifier.height(200.dp),
            ) { item ->
                Text(item, modifier = Modifier.padding(16.dp))
            }
        }
        "swipe_to_dismiss_list_item" -> SwipeToDismissListItem(onDismiss = {}) {
            SettingsListItem(
                title = "Swipe to dismiss",
                subtitle = "Drag horizontally",
                icon = Icons.Rounded.Notifications,
                onClick = {},
            )
        }
        "search_filter_screen" -> SearchFilterScreen(modifier = Modifier.height(450.dp))
        "master_app_flow" -> MasterAppFlowHost(modifier = Modifier.height(500.dp))
        else -> when {
            componentId.startsWith("core_") -> CoreUtilitiesPreview(componentId)
            FeatureBatchV3Catalog.components.any { it.id == componentId } -> FeatureBatchV3Preview(componentId)
            else -> FeatureBatch50Preview(componentId)
        }
    }
}
