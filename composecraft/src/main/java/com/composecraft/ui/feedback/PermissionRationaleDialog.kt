package com.composecraft.ui.feedback

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.composecraft.ui.theme.ComposeCraftTheme

@Composable
fun PermissionRationaleDialog(
    title: String,
    message: String,
    onAllow: () -> Unit,
    onDeny: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDeny,
        title = { Text(title, style = MaterialTheme.typography.titleLarge) },
        text = { Text(message, style = MaterialTheme.typography.bodyMedium) },
        confirmButton = { TextButton(onClick = onAllow) { Text("Allow") } },
        dismissButton = { TextButton(onClick = onDeny) { Text("Not now") } },
    )
}

@Preview
@Composable
private fun PermissionRationaleDialogPreview() {
    ComposeCraftTheme {
        PermissionRationaleDialog("Camera access", "We need camera access to scan QR codes.", onAllow = {}, onDeny = {})
    }
}
