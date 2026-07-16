package com.composecraft.ui.feedback

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.tooling.preview.Preview
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

/**
 * Styled snackbar host matching ComposeCraft theme.
 */
@Composable
fun CraftSnackbarHost(
    hostState: SnackbarHostState,
) {
    SnackbarHost(hostState = hostState) { data ->
        Snackbar(
            snackbarData = data,
            containerColor = MaterialTheme.colorScheme.inverseSurface,
            contentColor = MaterialTheme.colorScheme.inverseOnSurface,
            actionColor = MaterialTheme.colorScheme.primary,
            shape = com.composecraft.ui.theme.ComposeCraftShapes.Medium,
        )
    }
}

class CraftSnackbarController internal constructor(
    private val hostState: SnackbarHostState,
    private val scope: CoroutineScope,
) {
    fun show(message: String, actionLabel: String? = null, onAction: (() -> Unit)? = null) {
        scope.launch {
            val result = hostState.showSnackbar(
                message = message,
                actionLabel = actionLabel,
                withDismissAction = actionLabel == null,
                duration = SnackbarDuration.Short,
            )
            if (result == SnackbarResult.ActionPerformed) {
                onAction?.invoke()
            }
        }
    }
}

/**
 * Remember a snackbar controller for easy one-liner messages.
 *
 * ```
 * val snackbar = rememberCraftSnackbarController()
 * snackbar.show("Saved!", actionLabel = "Undo") { undo() }
 * ```
 */
@Composable
fun rememberCraftSnackbarController(
    hostState: SnackbarHostState = remember { SnackbarHostState() },
): Pair<SnackbarHostState, CraftSnackbarController> {
    val scope = rememberCoroutineScope()
    return hostState to CraftSnackbarController(hostState, scope)
}

@Preview
@Composable
private fun CraftSnackbarHostPreview() {
    com.composecraft.ui.theme.ComposeCraftTheme {
        CraftSnackbarHost(
            hostState = remember {
                SnackbarHostState()
            },
        )
    }
}
