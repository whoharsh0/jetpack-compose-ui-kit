package com.composecraft.ui.layout

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composecraft.ui.buttons.PrimaryGradientButton
import com.composecraft.ui.theme.ComposeCraftTheme

/** Sticky cart summary bar — item count, total, checkout CTA. */
@Composable
fun CartSummaryBar(
    itemCount: Int,
    total: String,
    onCheckout: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .padding(20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column {
            Text(
                text = "$itemCount items",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
                text = total,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
        }
        PrimaryGradientButton(
            text = "Checkout",
            onClick = onCheckout,
            modifier = Modifier.fillMaxWidth(0.45f),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun CartSummaryBarPreview() {
    ComposeCraftTheme {
        CartSummaryBar(itemCount = 3, total = "$387", onCheckout = {})
    }
}
