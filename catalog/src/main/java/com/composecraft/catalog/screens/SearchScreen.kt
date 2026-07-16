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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.composecraft.catalog.data.CatalogRepository
import com.composecraft.ui.inputs.SearchTextField
import com.composecraft.ui.theme.ComposeCraftShapes

private enum class SearchFilter { All, Components, Utilities, Templates }

data class SearchResult(
    val id: String,
    val title: String,
    val subtitle: String,
    val type: String,
    val isTemplate: Boolean,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    onComponentClick: (String) -> Unit,
    onTemplateClick: (String) -> Unit,
    onBack: () -> Unit,
) {
    var query by remember { mutableStateOf("") }
    var filter by remember { mutableStateOf(SearchFilter.All) }

    val results = remember(query, filter) {
        val q = query.trim().lowercase()
        val componentResults = CatalogRepository.components
            .filter { filter == SearchFilter.All || filter == SearchFilter.Components || (filter == SearchFilter.Utilities && (it.categoryId == "utilities" || it.categoryId == "core_utilities")) }
            .filter { q.isEmpty() || it.name.lowercase().contains(q) || it.description.lowercase().contains(q) || it.id.lowercase().contains(q) }
            .map { SearchResult(it.id, it.name, it.description, it.categoryId, false) }
        val templateResults = CatalogRepository.templates
            .filter { filter == SearchFilter.All || filter == SearchFilter.Templates }
            .filter { q.isEmpty() || it.name.lowercase().contains(q) || it.description.lowercase().contains(q) }
            .map { SearchResult(it.id, it.name, it.description, "template", true) }
        (componentResults + templateResults).distinctBy { it.id }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Search") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, "Back")
                    }
                },
            )
        },
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            SearchTextField(
                value = query,
                onValueChange = { query = it },
                placeholder = "Components, utilities, templates…",
            )
            if (query.isNotEmpty()) {
                TextButton(onClick = { query = "" }) { Text("Clear search") }
            }
            androidx.compose.foundation.layout.Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                SearchFilter.entries.forEach { f ->
                    FilterChip(
                        selected = filter == f,
                        onClick = { filter = f },
                        label = { Text(f.name) },
                    )
                }
            }
            Text("${results.size} results", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
            LazyColumn(contentPadding = PaddingValues(bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(results, key = { it.id }) { result ->
                    Card(
                        modifier = Modifier.fillMaxWidth().clickable {
                            if (result.isTemplate) onTemplateClick(result.id) else onComponentClick(result.id)
                        },
                        shape = ComposeCraftShapes.Large,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(result.title, fontWeight = FontWeight.SemiBold)
                            Text(result.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text(result.type, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(top = 4.dp))
                        }
                    }
                }
            }
        }
    }
}
