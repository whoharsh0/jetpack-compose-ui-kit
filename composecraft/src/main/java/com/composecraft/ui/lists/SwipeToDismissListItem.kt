package com.composecraft.ui.lists

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/** Scroll LazyColumn to top — call from FAB or toolbar action. */
suspend fun LazyListState.scrollToTop() {
    animateScrollToItem(0)
}

@Composable
fun rememberCraftLazyListState(): LazyListState = rememberLazyListState()

/**
 * Swipe-to-dismiss list row — RecyclerView ItemTouchHelper equivalent in Compose.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SwipeToDismissListItem(
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    background: @Composable () -> Unit = {},
    content: @Composable () -> Unit,
) {
    val state = rememberSwipeToDismissBoxState(
        confirmValueChange = { value ->
            if (value == SwipeToDismissBoxValue.EndToStart || value == SwipeToDismissBoxValue.StartToEnd) {
                onDismiss()
                true
            } else {
                false
            }
        },
    )

    SwipeToDismissBox(
        state = state,
        modifier = modifier.fillMaxWidth(),
        backgroundContent = { background() },
        content = { content() },
    )
}
