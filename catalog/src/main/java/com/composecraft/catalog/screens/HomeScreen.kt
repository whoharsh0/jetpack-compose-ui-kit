package com.composecraft.catalog.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.composecraft.ComposeCraftIndex
import com.composecraft.ComposeCraftSvgIndex
import com.composecraft.catalog.data.CatalogRepository
import com.composecraft.catalog.data.ComponentCategory
import com.composecraft.catalog.data.ScreenTemplate
import com.composecraft.ui.cards.ImageOverlayCard
import com.composecraft.ui.layout.SectionHeader
import com.composecraft.ui.theme.ComposeCraftShapes

@Composable
fun HomeScreen(
    onCategoryClick: (ComponentCategory) -> Unit,
    onTemplateClick: (ScreenTemplate) -> Unit,
    onThemeGalleryClick: () -> Unit,
    onSvgGalleryClick: () -> Unit = {},
    onSearchClick: () -> Unit = {},
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        item {
            ImageOverlayCard(
                title = "ComposeCraft",
                subtitle = "${CatalogRepository.components.size} components · ${ComposeCraftSvgIndex.SVG_COUNT} SVG icons · ${ComposeCraftIndex.UTILITY_COUNT} utilities · ${CatalogRepository.templates.size} templates",
                modifier = Modifier.padding(20.dp),
            )
        }
        item {
            SectionHeader(
                title = "Search catalog",
                actionLabel = "Open",
                onActionClick = onSearchClick,
            )
        }
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .clickable(onClick = onSearchClick),
                shape = ComposeCraftShapes.Large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)),
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("🔍  Search", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    Text(
                        "Find components, utilities, and templates",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp),
                    )
                }
            }
        }
        item {
            SectionHeader(
                title = "${ComposeCraftIndex.THEME_COUNT} theme presets",
                actionLabel = "Browse all",
                onActionClick = onThemeGalleryClick,
            )
        }
        item {
            androidx.compose.material3.Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .clickable(onClick = onThemeGalleryClick),
                shape = ComposeCraftShapes.Large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer),
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("🎨  Theme Gallery", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    Text(
                        "Dark, Boho, Neon, Obsidian, Sapphire & ${ComposeCraftIndex.THEME_COUNT - 5} more",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp),
                    )
                }
            }
        }
        item {
            SectionHeader(
                title = "${ComposeCraftSvgIndex.SVG_COUNT} SVG icons",
                actionLabel = "Browse all",
                onActionClick = onSvgGalleryClick,
            )
        }
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .clickable(onClick = onSvgGalleryClick),
                shape = ComposeCraftShapes.Large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)),
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("🎨  SVG Icon Library", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    Text(
                        "Navigation, actions, media, commerce & ${ComposeCraftSvgIndex.SVG_COUNT - 20}+ more — SVG + vector drawable",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp),
                    )
                }
            }
        }
        item {
            SectionHeader(title = "Screen templates")
        }
        items(CatalogRepository.templates) { template ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .clickable { onTemplateClick(template) },
                shape = ComposeCraftShapes.Large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)),
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "📱  ${template.name}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                    )
                    Text(
                        text = template.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp),
                    )
                }
            }
        }
        item {
            SectionHeader(title = "Browse by category")
        }
        items(CatalogRepository.categories.filter { it.id != "templates" }) { category ->
            val count = CatalogRepository.categoryItemCount(category.id)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .clickable { onCategoryClick(category) },
                shape = ComposeCraftShapes.Large,
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "${category.emoji}  ${category.title}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                    )
                    Text(
                        text = category.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp),
                    )
                    Text(
                        text = if (category.id == "svg_icons") "$count icons" else "$count components",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(top = 8.dp),
                    )
                }
            }
        }
    }
}
