package com.composecraft.catalog.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.composecraft.ui.platform.BiometricPromptHost
import com.composecraft.ui.platform.InAppUpdateBanner
import com.composecraft.ui.platform.ShareSheetRow
import com.composecraft.ui.templates.BookingScreen
import com.composecraft.ui.templates.ChatThreadScreen
import com.composecraft.ui.templates.FinanceDashboardScreen
import com.composecraft.ui.templates.MediaPlayerScreen
import com.composecraft.ui.templates.SocialFeedScreen

@Composable
fun FeatureBatchV3Preview(componentId: String) {
    when (componentId) {
        "media_player_screen" -> MediaPlayerScreen(modifier = Modifier.padding(8.dp))
        "social_feed_screen" -> SocialFeedScreen(modifier = Modifier.padding(8.dp))
        "booking_screen" -> BookingScreen(modifier = Modifier.padding(8.dp))
        "finance_dashboard_screen" -> FinanceDashboardScreen(modifier = Modifier.padding(8.dp))
        "chat_thread_screen" -> ChatThreadScreen(modifier = Modifier.padding(8.dp))
        "craft_nav_graph" -> Text("CraftNavHost(startDestination = \"home\") { … }")
        "compose_craft_tokens" -> Text("Spacing.md = 16.dp · Motion.normalMs = 300")
        "a11y_utilities" -> Text("A11yUtilities.meetsWcagAa(foreground, background)")
        "minimum_touch_target" -> Text("Modifier.minimumTouchTarget(\"Action\")")
        "form_state_holder" -> Text("FormStateHolder(data) { validate(it) }")
        "pagination_viewmodel" -> Text("Extend PaginationViewModel<T> for paginated lists")
        "optimistic_ui_helper" -> Text("OptimisticUiHelper(initial).applyOptimistic(value)")
        "offline_queue" -> Text("OfflineQueue<Action>().enqueue(action)")
        "biometric_prompt_host" -> BiometricPromptHost(onAuthenticate = {})
        "share_sheet_row" -> ShareSheetRow("Share demo", "ComposeCraft v3")
        "deep_link_handler" -> Text("DeepLinkHandler.parse(\"composecraft://product/42\")")
        "in_app_update_banner" -> InAppUpdateBanner("3.0.0", onUpdate = {}, onDismiss = {})
        else -> Text("Preview not available", color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
