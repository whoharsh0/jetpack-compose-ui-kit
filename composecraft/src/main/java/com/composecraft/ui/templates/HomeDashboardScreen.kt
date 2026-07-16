package com.composecraft.ui.templates

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Analytics
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.ShoppingCart
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composecraft.ui.cards.StatsCard
import com.composecraft.ui.cards.variants.BentoGridCard
import com.composecraft.ui.layout.FeatureGrid
import com.composecraft.ui.layout.FeatureGridItem
import com.composecraft.ui.layout.ImageCarousel
import com.composecraft.ui.layout.CarouselSlide
import com.composecraft.ui.layout.SectionHeader
import com.composecraft.ui.theme.ComposeCraftTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeDashboardScreen(
    userName: String,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        topBar = { TopAppBar(title = { Text("Hello, $userName") }) },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState()),
        ) {
            ImageCarousel(
                slides = listOf(
                    CarouselSlide("Welcome back", "Your dashboard at a glance"),
                    CarouselSlide("New components", "24 themes available"),
                ),
            )
            SectionHeader(title = "Quick actions", actionLabel = "See all", onActionClick = {})
            FeatureGrid(
                items = listOf(
                    FeatureGridItem("Analytics", Icons.Rounded.Analytics),
                    FeatureGridItem("Orders", Icons.Rounded.ShoppingCart),
                    FeatureGridItem("Alerts", Icons.Rounded.Notifications),
                    FeatureGridItem("Saved", Icons.Rounded.Favorite),
                ),
                modifier = Modifier.height(280.dp),
            )
            SectionHeader(title = "Overview")
            BentoGridCard(
                largeTitle = "This week",
                largeSubtitle = "Performance summary",
                smallItems = listOf("Users" to "12.4K", "Revenue" to "$48K"),
                modifier = Modifier.padding(20.dp),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeDashboardScreenPreview() {
    ComposeCraftTheme { HomeDashboardScreen(userName = "Alex") }
}
