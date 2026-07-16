package com.composecraft.ui.inputs

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composecraft.ui.theme.ComposeCraftShapes
import com.composecraft.ui.theme.ComposeCraftTheme

/**
 * OTP / PIN input with individual digit boxes. Paste-friendly.
 */
@Composable
fun OtpInputField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    digitCount: Int = 6,
) {
    require(digitCount in 4..8) { "OtpInputField supports 4 to 8 digits." }

    val focusRequester = remember { FocusRequester() }
    val sanitized = value.filter { it.isDigit() }.take(digitCount)

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    BasicTextField(
        value = sanitized,
        onValueChange = { input ->
            onValueChange(input.filter { it.isDigit() }.take(digitCount))
        },
        modifier = modifier.focusRequester(focusRequester),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
        decorationBox = {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                repeat(digitCount) { index ->
                    val char = sanitized.getOrNull(index)?.toString().orEmpty()
                    val focused = index == sanitized.length.coerceAtMost(digitCount - 1)
                    OtpDigitBox(
                        digit = char,
                        focused = focused && sanitized.length < digitCount,
                    )
                }
            }
        },
    )
}

@Composable
private fun OtpDigitBox(
    digit: String,
    focused: Boolean,
) {
    Surface(
        modifier = Modifier.size(48.dp),
        shape = ComposeCraftShapes.Medium,
        color = if (focused) {
            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)
        } else {
            MaterialTheme.colorScheme.surfaceVariant
        },
        border = BorderStroke(
            width = if (focused) 2.dp else 1.dp,
            color = if (focused) {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
            },
        ),
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = digit,
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun OtpInputFieldPreview() {
    ComposeCraftTheme {
        OtpInputField(value = "123", onValueChange = {})
    }
}
