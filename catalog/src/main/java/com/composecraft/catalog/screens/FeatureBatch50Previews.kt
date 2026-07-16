package com.composecraft.catalog.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.composecraft.core.format.CurrencyFormatter
import com.composecraft.core.format.RelativeTimeFormatter
import com.composecraft.core.state.ResourceState
import com.composecraft.core.validation.Validators
import com.composecraft.ui.animation.AnimatedCounter
import com.composecraft.ui.animation.RotatingLoader
import com.composecraft.ui.buttons.LinkTextButton
import com.composecraft.ui.buttons.LoadingIconButton
import com.composecraft.ui.buttons.RatingBar
import com.composecraft.ui.buttons.SocialLoginButton
import com.composecraft.ui.buttons.ToggleChip
import com.composecraft.ui.buttons.variants.GhostOutlineButton
import com.composecraft.ui.cards.AlertCard
import com.composecraft.ui.cards.ComparisonCard
import com.composecraft.ui.cards.ComparisonColumn
import com.composecraft.ui.cards.MetricCard
import com.composecraft.ui.cards.PromoBannerCard
import com.composecraft.ui.cards.TestimonialCard
import com.composecraft.ui.chat.DateSeparator
import com.composecraft.ui.chat.MessageInputBar
import com.composecraft.ui.chat.TypingIndicator
import com.composecraft.ui.feedback.ErrorStateView
import com.composecraft.ui.feedback.OfflineBanner
import com.composecraft.ui.feedback.PermissionRationaleDialog
import com.composecraft.ui.feedback.SuccessDialog
import com.composecraft.ui.inputs.CreditCardField
import com.composecraft.ui.inputs.ImagePickerRow
import com.composecraft.ui.inputs.MultilineTextField
import com.composecraft.ui.inputs.PasswordTextField
import com.composecraft.ui.inputs.SliderField
import com.composecraft.ui.inputs.StepperInput
import com.composecraft.ui.inputs.SwitchRow
import com.composecraft.ui.layout.BadgeIcon
import com.composecraft.ui.layout.ChipGroup
import com.composecraft.ui.layout.CopyTextRow
import com.composecraft.ui.layout.CountdownDisplay
import com.composecraft.ui.layout.DividerWithText
import com.composecraft.ui.layout.SkeletonBox
import com.composecraft.ui.layout.StepProgressBar
import com.composecraft.ui.lists.CheckboxListItem
import com.composecraft.ui.lists.ExpandableListItem
import com.composecraft.ui.lists.RankListItem
import com.composecraft.ui.lists.SettingsListItem
import com.composecraft.ui.lists.TimelineItem
import com.composecraft.ui.pagination.LoadMoreButton
import com.composecraft.ui.templates.AboutScreen
import com.composecraft.ui.templates.EditProfileScreen
import com.composecraft.ui.templates.ErrorScreen
import com.composecraft.ui.templates.NotificationsScreen
import com.composecraft.ui.templates.SplashScreen

@Composable
fun FeatureBatch50Preview(componentId: String) {
    when (componentId) {
        "rating_bar" -> { var r by remember { mutableIntStateOf(4) }; RatingBar(r, { r = it }) }
        "social_login_button" -> SocialLoginButton("Google", {})
        "loading_icon_button" -> LoadingIconButton(Icons.Rounded.Refresh, "Refresh", {}, loading = true)
        "toggle_chip" -> ToggleChip("Design", selected = true, onClick = {})
        "link_text_button" -> LinkTextButton("Learn more", {})
        "password_text_field" -> { var v by remember { mutableStateOf("secret") }; PasswordTextField(v, { v = it }, "Password") }
        "stepper_input" -> { var v by remember { mutableIntStateOf(2) }; StepperInput(v, { v = it }) }
        "switch_row" -> SwitchRow("Notifications", checked = true, onCheckedChange = {})
        "slider_field" -> { var v by remember { mutableStateOf(65f) }; SliderField("Volume", v, { v = it }) }
        "multiline_text_field" -> { var v by remember { mutableStateOf("Bio text") }; MultilineTextField(v, { v = it }, "Bio") }
        "credit_card_field" -> { var v by remember { mutableStateOf("4242") }; CreditCardField(v, { v = it }) }
        "image_picker_row" -> ImagePickerRow("Profile photo", {})
        "timeline_item" -> TimelineItem("Shipped", "Left warehouse", "10:30 AM")
        "rank_list_item" -> RankListItem(1, "Alex Morgan", "12.4K")
        "checkbox_list_item" -> CheckboxListItem("Newsletter", checked = true, onCheckedChange = {})
        "expandable_list_item" -> ExpandableListItem("Details", initiallyExpanded = true) { Text("More info here.") }
        "metric_card" -> MetricCard("Revenue", "$48K", delta = "+12%")
        "alert_card" -> AlertCard("Warning", "Please verify your email.")
        "testimonial_card" -> TestimonialCard("ComposeCraft is amazing.", "Alex", "Developer")
        "promo_banner_card" -> PromoBannerCard("Sale", "30% off", "Shop", {})
        "comparison_card" -> ComparisonCard(listOf(ComparisonColumn("Free", listOf("Basic")), ComparisonColumn("Pro", listOf("All features"))))
        "step_progress_bar" -> StepProgressBar(2, 4, label = "Checkout")
        "countdown_display" -> CountdownDisplay(90)
        "divider_with_text" -> DividerWithText("or")
        "badge_icon" -> BadgeIcon(Icons.Rounded.Notifications, "Alerts", 5)
        "skeleton_box" -> SkeletonBox(height = 48.dp)
        "chip_group" -> ChipGroup(listOf("All", "UI", "Code"), setOf("UI"), {})
        "pull_to_refresh_container" -> Text("Pull down to refresh (use in scroll content)")
        "copy_text_row" -> CopyTextRow("API Key", "cc_live_abc", {})
        "success_dialog" -> SuccessDialog("Saved!", "Changes saved.", onConfirm = {}, onDismiss = {})
        "error_state_view" -> ErrorStateView("Error", "Something failed.", "Retry", {})
        "offline_banner" -> OfflineBanner()
        "permission_rationale_dialog" -> PermissionRationaleDialog("Camera", "Needed for QR scan.", {}, {})
        "typing_indicator" -> TypingIndicator()
        "date_separator" -> DateSeparator("Today")
        "message_input_bar" -> MessageInputBar(onSend = {})
        "rotating_loader" -> RotatingLoader()
        "animated_counter" -> AnimatedCounter(1284, suffix = " users")
        "load_more_button" -> LoadMoreButton(loading = false, hasMore = true, onLoadMore = {})
        "validators" -> Text("isValidEmail: ${Validators.isValidEmail("a@b.com")}")
        "currency_formatter" -> Text(CurrencyFormatter.format(48.99))
        "relative_time_formatter" -> Text(RelativeTimeFormatter.format(System.currentTimeMillis() - 120_000))
        "resource_state" -> Text("State: ${ResourceState.Success("data")}")
        "debounce_effect" -> Text("Use rememberDebounced(value) in composables")
        "simple_event_bus" -> Text("SimpleEventBus<T>() for decoupled events")
        "splash_screen" -> SplashScreen("ComposeCraft", modifier = Modifier.height(300.dp))
        "error_screen" -> ErrorScreen(modifier = Modifier.height(350.dp))
        "notifications_screen" -> NotificationsScreen(modifier = Modifier.height(400.dp))
        "about_screen" -> AboutScreen("ComposeCraft", "2.0.0", "UI component library.", modifier = Modifier.height(300.dp))
        "edit_profile_screen" -> EditProfileScreen(modifier = Modifier.height(450.dp))
        else -> Text("Preview not available", style = MaterialTheme.typography.bodyMedium)
    }
}
