package com.composecraft.ui.templates

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composecraft.ui.cards.ProfileCard
import com.composecraft.ui.cards.StatsCard
import com.composecraft.ui.layout.SectionHeader
import com.composecraft.ui.theme.ComposeCraftTheme

data class ProfileStat(
    val label: String,
    val value: String,
)

/**
 * Profile screen template with header card and horizontal stats row.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    name: String,
    role: String,
    initials: String,
    stats: List<ProfileStat>,
    modifier: Modifier = Modifier,
    verified: Boolean = false,
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(title = { Text("Profile") })
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            ProfileCard(
                name = name,
                role = role,
                initials = initials,
                verified = verified,
            )
            SectionHeader(title = "Stats")
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(horizontal = 4.dp),
            ) {
                items(stats) { stat ->
                    StatsCard(
                        label = stat.label,
                        value = stat.value,
                        modifier = Modifier.fillMaxWidth(0.45f),
                    )
                }
            }
            Text(
                text = "About",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold,
            )
            Text(
                text = "Android developer building beautiful apps with Jetpack Compose. " +
                    "Passionate about design systems and developer experience.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ProfileScreenPreview() {
    ComposeCraftTheme {
        ProfileScreen(
            name = "Alex Morgan",
            role = "Android Developer",
            initials = "AM",
            verified = true,
            stats = listOf(
                ProfileStat("Projects", "24"),
                ProfileStat("Components", "28"),
                ProfileStat("Stars", "1.2K"),
            ),
        )
    }
}
