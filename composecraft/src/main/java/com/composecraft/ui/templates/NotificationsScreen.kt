package com.composecraft.ui.templates

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.composecraft.ui.lists.NotificationListItem
import com.composecraft.ui.theme.ComposeCraftTheme

data class AppNotification(val initials: String, val title: String, val body: String, val time: String, val unread: Boolean)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationsScreen(
    notifications: List<AppNotification> = defaultNotifications(),
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        topBar = { TopAppBar(title = { Text("Notifications") }) },
    ) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding)) {
            items(notifications) { n ->
                NotificationListItem(
                    initials = n.initials,
                    title = n.title,
                    body = n.body,
                    timestamp = n.time,
                    unread = n.unread,
                )
            }
        }
    }
}

fun defaultNotifications() = listOf(
    AppNotification("SK", "Sarah liked your project", "Design System v2", "2m", true),
    AppNotification("JD", "New follower", "Jordan started following you", "1h", false),
    AppNotification("CC", "ComposeCraft update", "50 new features added", "3h", true),
)

@Preview(showBackground = true)
@Composable
private fun NotificationsScreenPreview() {
    ComposeCraftTheme { NotificationsScreen() }
}
