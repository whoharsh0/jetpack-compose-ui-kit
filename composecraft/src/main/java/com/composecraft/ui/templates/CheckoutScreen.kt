package com.composecraft.ui.templates

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composecraft.ui.buttons.PrimaryGradientButton
import com.composecraft.ui.inputs.LabeledTextField
import com.composecraft.ui.layout.SectionHeader
import com.composecraft.ui.theme.ComposeCraftTheme

data class CheckoutLineItem(
    val name: String,
    val quantity: Int,
    val price: String,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(
    items: List<CheckoutLineItem>,
    subtotal: String,
    shipping: String,
    total: String,
    onPlaceOrder: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        topBar = { TopAppBar(title = { Text("Checkout") }) },
        bottomBar = {
            PrimaryGradientButton(
                text = "Place order · $total",
                onClick = onPlaceOrder,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
            )
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            SectionHeader(title = "Shipping")
            LabeledTextField(
                value = "Alex Morgan",
                onValueChange = {},
                label = "Full name",
                readOnly = true,
            )
            LabeledTextField(
                value = "123 Market St, SF",
                onValueChange = {},
                label = "Address",
                readOnly = true,
            )
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            SectionHeader(title = "Order summary")
            items.forEach { item ->
                CheckoutRow(item = item)
            }
            SummaryRow(label = "Subtotal", value = subtotal)
            SummaryRow(label = "Shipping", value = shipping)
            SummaryRow(label = "Total", value = total, bold = true)
        }
    }
}

@Composable
private fun CheckoutRow(item: CheckoutLineItem) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(item.name, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
        Text(
            "${item.quantity} × ${item.price}",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun SummaryRow(label: String, value: String, bold: Boolean = false) {
    androidx.compose.foundation.layout.Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge)
        Text(
            value,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun CheckoutScreenPreview() {
    ComposeCraftTheme {
        CheckoutScreen(
            items = listOf(
                CheckoutLineItem("Wireless Earbuds", 1, "$129"),
                CheckoutLineItem("Phone Case", 2, "$24"),
            ),
            subtotal = "$177",
            shipping = "$5",
            total = "$182",
            onPlaceOrder = {},
        )
    }
}
