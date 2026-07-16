package com.composecraft.ui.inputs

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import com.composecraft.ui.theme.ComposeCraftTheme

@Composable
fun CreditCardField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    LabeledTextField(
        value = value,
        onValueChange = { onValueChange(it.filter { c -> c.isDigit() || c == ' ' }.take(19)) },
        label = "Card number",
        placeholder = "4242 4242 4242 4242",
        modifier = modifier,
        keyboardType = KeyboardType.Number,
    )
}

@Preview(showBackground = true)
@Composable
private fun CreditCardFieldPreview() {
    ComposeCraftTheme {
        var v by remember { mutableStateOf("4242") }
        CreditCardField(value = v, onValueChange = { v = it })
    }
}
