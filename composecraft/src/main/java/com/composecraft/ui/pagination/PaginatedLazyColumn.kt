package com.composecraft.ui.pagination

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Pagination state — tracks page, loading, and end-of-list.
 */
class PaginationState(
    initialPage: Int = 0,
    val pageSize: Int = 20,
) {
    var currentPage: Int = initialPage
        private set
    var isLoading: Boolean = false
        private set
    var hasMore: Boolean = true
        private set

    fun startLoading() {
        isLoading = true
    }

    fun finishPage(hasMorePages: Boolean) {
        isLoading = false
        hasMore = hasMorePages
        if (hasMorePages) currentPage++
    }

    fun reset() {
        currentPage = 0
        isLoading = false
        hasMore = true
    }
}

@Composable
fun rememberPaginationState(pageSize: Int = 20): PaginationState {
    return remember { PaginationState(pageSize = pageSize) }
}

/**
 * LazyColumn with automatic load-more when scrolling near the bottom.
 */
@Composable
fun <T> PaginatedLazyColumn(
    items: List<T>,
    paginationState: PaginationState,
    onLoadMore: (page: Int) -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp),
    itemContent: @Composable (T) -> Unit,
) {
    val listState = rememberLazyListState()
    val shouldLoadMore by remember {
        derivedStateOf {
            val lastVisible = listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0
            lastVisible >= items.size - 3 && paginationState.hasMore && !paginationState.isLoading
        }
    }

    LaunchedEffect(shouldLoadMore) {
        if (shouldLoadMore) {
            paginationState.startLoading()
            onLoadMore(paginationState.currentPage)
        }
    }

    LazyColumn(
        state = listState,
        modifier = modifier.fillMaxSize(),
        contentPadding = contentPadding,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(items) { item -> itemContent(item) }
        if (paginationState.isLoading) {
            item {
                PaginationFooter(loading = true)
            }
        } else if (!paginationState.hasMore && items.isNotEmpty()) {
            item {
                PaginationFooter(loading = false, endReached = true)
            }
        }
    }
}

@Composable
fun PaginationFooter(
    loading: Boolean,
    endReached: Boolean = false,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(24.dp),
        contentAlignment = Alignment.Center,
    ) {
        when {
            loading -> CircularProgressIndicator()
            endReached -> Text(
                "End of list",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
