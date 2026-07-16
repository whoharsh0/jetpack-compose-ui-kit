package com.composecraft.ui.templates

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.composecraft.ui.feedback.ErrorStateView
import com.composecraft.ui.theme.ComposeCraftTheme

@Composable
fun ErrorScreen(
    modifier: Modifier = Modifier,
    onRetry: () -> Unit = {},
) {
    ErrorStateView(
        title = "Page not found",
        message = "The page you're looking for doesn't exist or was moved.",
        actionLabel = "Go back",
        onAction = onRetry,
        modifier = modifier.fillMaxSize(),
    )
}

@Preview(showBackground = true)
@Composable
private fun ErrorScreenPreview() {
    ComposeCraftTheme { ErrorScreen() }
}
