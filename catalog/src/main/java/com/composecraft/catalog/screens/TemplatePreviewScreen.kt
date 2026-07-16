package com.composecraft.catalog.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import com.composecraft.catalog.data.CatalogRepository
import com.composecraft.ui.templates.AppFlowHost
import com.composecraft.ui.templates.AuthFlowHost
import com.composecraft.ui.templates.ForgotPasswordScreen
import com.composecraft.ui.templates.HomeDashboardScreen
import com.composecraft.ui.templates.LoginScreen
import com.composecraft.ui.templates.OnboardingPage
import com.composecraft.ui.templates.OnboardingScreen
import com.composecraft.ui.templates.ProfileScreen
import com.composecraft.ui.templates.ProfileStat
import com.composecraft.ui.templates.SettingsScreen
import com.composecraft.ui.templates.SignUpScreen
import com.composecraft.ui.templates.CheckoutLineItem
import com.composecraft.ui.templates.CheckoutScreen
import com.composecraft.ui.templates.EcommerceFlowHost
import com.composecraft.ui.templates.ErrorScreen
import com.composecraft.ui.templates.ShopScreen
import com.composecraft.ui.templates.MasterAppFlowHost
import com.composecraft.ui.templates.SearchFilterScreen
import com.composecraft.ui.templates.NotificationsScreen
import com.composecraft.ui.templates.SplashScreen
import com.composecraft.ui.templates.AboutScreen
import com.composecraft.ui.templates.BookingScreen
import com.composecraft.ui.templates.ChatThreadScreen
import com.composecraft.ui.templates.EditProfileScreen
import com.composecraft.ui.templates.FinanceDashboardScreen
import com.composecraft.ui.templates.MediaPlayerScreen
import com.composecraft.ui.templates.SocialFeedScreen
import com.composecraft.ui.templates.defaultShopProducts
import com.composecraft.ui.theme.ComposeCraftShapes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TemplatePreviewScreen(
    templateId: String,
    onBack: () -> Unit,
) {
    val template = CatalogRepository.template(templateId)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(template?.name ?: "Template") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
            )
        },
    ) { padding ->
        if (template == null) {
            Text("Template not found", modifier = Modifier.padding(padding).padding(20.dp))
            return@Scaffold
        }

        androidx.compose.foundation.layout.Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
        ) {
            TemplateLivePreview(templateId = templateId, modifier = Modifier.weight(1f))
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = ComposeCraftShapes.Medium,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            ) {
                Text(
                    text = template.usageSnippet,
                    style = MaterialTheme.typography.bodyMedium.copy(fontFamily = FontFamily.Monospace),
                    modifier = Modifier.padding(16.dp),
                )
            }
        }
    }
}

@Composable
private fun TemplateLivePreview(
    templateId: String,
    modifier: Modifier = Modifier,
) {
    when (templateId) {
        "login_screen" -> LoginScreen(
            modifier = modifier,
            onSignInClick = { _, _ -> },
            onForgotPasswordClick = {},
            onSignUpClick = {},
        )
        "onboarding_screen" -> OnboardingScreen(
            modifier = modifier,
            pages = listOf(
                OnboardingPage("Build faster", "Copy-paste beautiful Compose components."),
                OnboardingPage("Ship confidently", "Production-ready templates included."),
            ),
            onFinish = {},
        )
        "settings_screen" -> SettingsScreen(modifier = modifier, onNavigate = {})
        "profile_screen" -> ProfileScreen(
            modifier = modifier,
            name = "Alex Morgan",
            role = "Android Developer",
            initials = "AM",
            verified = true,
            stats = listOf(
                ProfileStat("Projects", "24"),
                ProfileStat("Stars", "1.2K"),
            ),
        )
        "auth_flow" -> AuthFlowHost(modifier = modifier, onAuthenticated = {})
        "signup_screen" -> SignUpScreen(
            modifier = modifier,
            onSignUpClick = { _, _, _ -> },
            onSignInClick = {},
        )
        "forgot_password_screen" -> ForgotPasswordScreen(
            modifier = modifier,
            onResetClick = {},
            onBackToLogin = {},
        )
        "home_dashboard_screen" -> HomeDashboardScreen(modifier = modifier, userName = "Alex")
        "app_flow" -> AppFlowHost(modifier = modifier, onAuthenticated = {})
        "shop_screen" -> ShopScreen(
            modifier = modifier,
            products = defaultShopProducts(),
            onCheckout = {},
        )
        "checkout_screen" -> CheckoutScreen(
            modifier = modifier,
            items = listOf(
                CheckoutLineItem("Wireless Earbuds", 1, "$129"),
                CheckoutLineItem("Phone Case", 1, "$24"),
            ),
            subtotal = "$153",
            shipping = "$5",
            total = "$158",
            onPlaceOrder = {},
        )
        "ecommerce_flow" -> EcommerceFlowHost(modifier = modifier, onOrderPlaced = {})
        "search_filter_screen" -> SearchFilterScreen(modifier = modifier)
        "master_app_flow" -> MasterAppFlowHost(modifier = modifier)
        "splash_screen" -> SplashScreen(appName = "ComposeCraft", modifier = modifier)
        "error_screen" -> ErrorScreen(modifier = modifier)
        "notifications_screen" -> NotificationsScreen(modifier = modifier)
        "about_screen" -> AboutScreen("ComposeCraft", "2.0.0", "UI component library.", modifier = modifier)
        "edit_profile_screen" -> EditProfileScreen(modifier = modifier)
        "media_player_screen" -> MediaPlayerScreen(modifier = modifier)
        "social_feed_screen" -> SocialFeedScreen(modifier = modifier)
        "booking_screen" -> BookingScreen(modifier = modifier)
        "finance_dashboard_screen" -> FinanceDashboardScreen(modifier = modifier)
        "chat_thread_screen" -> ChatThreadScreen(modifier = modifier)
    }
}
