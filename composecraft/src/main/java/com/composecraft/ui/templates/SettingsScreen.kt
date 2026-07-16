package com.composecraft.ui.templates

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.composecraft.ui.layout.SectionHeader
import com.composecraft.ui.lists.SelectableListItem
import com.composecraft.ui.lists.SettingsListItem
import com.composecraft.ui.theme.ComposeCraftTheme

/**
 * Settings screen template with grouped list items and toggles.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var darkMode by remember { mutableStateOf(true) }
    var notifications by remember { mutableStateOf(true) }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(title = { Text("Settings") })
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState()),
        ) {
            SectionHeader(title = "Preferences")
            SelectableListItem(
                title = "Dark mode",
                subtitle = "Use dark theme",
                checked = darkMode,
                onCheckedChange = { darkMode = it },
            )
            SelectableListItem(
                title = "Notifications",
                subtitle = "Push alerts",
                checked = notifications,
                onCheckedChange = { notifications = it },
            )
            SectionHeader(title = "Account")
            SettingsListItem(
                title = "Language",
                subtitle = "English (US)",
                icon = Icons.Rounded.Language,
                onClick = { onNavigate("language") },
            )
            SettingsListItem(
                title = "Privacy & security",
                subtitle = "Password, 2FA, sessions",
                icon = Icons.Rounded.Security,
                onClick = { onNavigate("security") },
            )
            SettingsListItem(
                title = "Notification settings",
                icon = Icons.Rounded.Notifications,
                onClick = { onNavigate("notifications") },
                showDivider = false,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SettingsScreenPreview() {
    ComposeCraftTheme {
        SettingsScreen(onNavigate = {})
    }
}
