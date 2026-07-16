package com.composecraft.ui.templates

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composecraft.ui.feedback.ChipStyle
import com.composecraft.ui.feedback.StatusChip
import com.composecraft.ui.inputs.SearchTextField
import com.composecraft.ui.lists.NotificationListItem
import com.composecraft.ui.theme.ComposeCraftTheme

data class SearchResultItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val initials: String,
)

/** Search + filter chips + results list — discovery screen template. */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun SearchFilterScreen(
    modifier: Modifier = Modifier,
    results: List<SearchResultItem> = defaultSearchResults(),
    filters: List<String> = listOf("All", "Components", "Templates", "Themes"),
    onResultClick: (SearchResultItem) -> Unit = {},
) {
    var query by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("All") }

    val filtered = results.filter { item ->
        (query.isBlank() || item.title.contains(query, ignoreCase = true) ||
            item.subtitle.contains(query, ignoreCase = true))
    }

    Scaffold(
        modifier = modifier,
        topBar = { TopAppBar(title = { Text("Search") }) },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp),
        ) {
            SearchTextField(
                value = query,
                onValueChange = { query = it },
                placeholder = "Search components, templates…",
                modifier = Modifier.padding(vertical = 12.dp),
            )
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(bottom = 16.dp),
            ) {
                filters.forEach { filter ->
                    StatusChip(
                        text = filter,
                        style = if (filter == selectedFilter) ChipStyle.Primary else ChipStyle.Neutral,
                        modifier = Modifier.clickable { selectedFilter = filter },
                    )
                }
            }
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(filtered, key = { it.id }) { item ->
                    NotificationListItem(
                        initials = item.initials,
                        title = item.title,
                        body = item.subtitle,
                        timestamp = "",
                        unread = false,
                        modifier = Modifier.clickable { onResultClick(item) },
                    )
                }
            }
        }
    }
}

fun defaultSearchResults() = listOf(
    SearchResultItem("1", "PrimaryGradientButton", "Full-width gradient CTA", "PG"),
    SearchResultItem("2", "LoginScreen", "Auth screen template", "LS"),
    SearchResultItem("3", "ThemePreset.BOHO", "Earth tone theme preset", "TH"),
    SearchResultItem("4", "ProductCard", "E-commerce product row", "PC"),
)

@Preview(showBackground = true)
@Composable
private fun SearchFilterScreenPreview() {
    ComposeCraftTheme {
        SearchFilterScreen()
    }
}
