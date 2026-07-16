package com.composecraft.ui.inputs.variants

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composecraft.ui.theme.ComposeCraftTheme

/** Filled pill-shaped input — modern search / chat style. */
@Composable
fun FilledPillTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        placeholder = { Text(placeholder) },
        shape = RoundedCornerShape(50),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
            focusedIndicatorColor = MaterialTheme.colorScheme.primary.copy(alpha = 0f),
            unfocusedIndicatorColor = MaterialTheme.colorScheme.outline.copy(alpha = 0f),
        ),
        singleLine = true,
        keyboardOptions = KeyboardOptions.Default,
    )
}

@Preview(showBackground = true)
@Composable
private fun FilledPillTextFieldPreview() {
    ComposeCraftTheme {
        FilledPillTextField(
            value = "",
            onValueChange = {},
            placeholder = "Type a message…",
            modifier = Modifier.padding(16.dp),
        )
    }
}
