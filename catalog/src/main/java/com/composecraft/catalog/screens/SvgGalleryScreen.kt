package com.composecraft.catalog.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.composecraft.ComposeCraftSvgIndex
import com.composecraft.catalog.data.SvgCatalog
import com.composecraft.ui.icons.CraftSvgIcon
import com.composecraft.ui.theme.ComposeCraftShapes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SvgGalleryScreen(
    onBack: () -> Unit,
    onIconClick: (ComposeCraftSvgIndex.SvgIcon) -> Unit = {},
) {
    var filter by remember { mutableStateOf<String?>(null) }
    val icons = remember(filter) {
        if (filter == null) ComposeCraftSvgIndex.icons else ComposeCraftSvgIndex.byCategory(filter!!)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("${ComposeCraftSvgIndex.SVG_COUNT} SVG Icons") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, "Back")
                    }
                },
            )
        },
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp),
        ) {
            androidx.compose.foundation.layout.Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .padding(vertical = 8.dp)
                    .horizontalScroll(rememberScrollState()),
            ) {
                FilterChip(selected = filter == null, onClick = { filter = null }, label = { Text("All") })
                ComposeCraftSvgIndex.categories.forEach { cat ->
                    FilterChip(
                        selected = filter == cat,
                        onClick = { filter = if (filter == cat) null else cat },
                        label = { Text(cat.replaceFirstChar { it.uppercase() }) },
                    )
                }
            }
            LazyVerticalGrid(
                columns = GridCells.Adaptive(96.dp),
                contentPadding = PaddingValues(bottom = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(icons, key = { it.id }) { icon ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onIconClick(icon) },
                        shape = ComposeCraftShapes.Medium,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            CraftSvgIcon(
                                resId = icon.drawableRes,
                                contentDescription = icon.id,
                                modifier = Modifier.size(28.dp),
                                tint = MaterialTheme.colorScheme.primary,
                            )
                            Text(
                                text = icon.id.replace('_', ' '),
                                style = MaterialTheme.typography.labelSmall,
                                textAlign = TextAlign.Center,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SvgIconDetailScreen(
    iconId: String,
    onBack: () -> Unit,
) {
    val icon = ComposeCraftSvgIndex.find(iconId)
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(icon?.id?.replace('_', ' ') ?: "Icon") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, "Back")
                    }
                },
            )
        },
    ) { padding ->
        if (icon == null) {
            Text("Icon not found", modifier = Modifier.padding(padding).padding(20.dp))
            return@Scaffold
        }
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)),
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    CraftSvgIcon(icon.drawableRes, icon.id, Modifier.size(64.dp))
                }
            }
            Text("Category: ${icon.category}", style = MaterialTheme.typography.bodyLarge)
            Text("Drawable: ${icon.drawableName}", style = MaterialTheme.typography.bodyMedium)
            Text(
                text = "CraftSvgIcon(iconId = \"${icon.id}\", contentDescription = null)",
                style = MaterialTheme.typography.bodyMedium.copy(fontFamily = FontFamily.Monospace),
            )
            Text(
                text = SvgCatalog.assets.find { it.id == icon.id }?.svgPath ?: "",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
