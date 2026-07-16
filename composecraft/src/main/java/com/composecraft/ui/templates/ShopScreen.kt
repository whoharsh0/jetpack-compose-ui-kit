package com.composecraft.ui.templates

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composecraft.ui.cards.ProductCard
import com.composecraft.ui.cards.ProductItem
import com.composecraft.ui.layout.CartSummaryBar
import com.composecraft.ui.theme.ComposeCraftTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShopScreen(
    products: List<ProductItem>,
    onCheckout: () -> Unit,
    modifier: Modifier = Modifier,
    onProductClick: (ProductItem) -> Unit = {},
) {
    var cartCount by remember { mutableIntStateOf(0) }

    Scaffold(
        modifier = modifier,
        topBar = { TopAppBar(title = { Text("Shop") }) },
        bottomBar = {
            if (cartCount > 0) {
                CartSummaryBar(
                    itemCount = cartCount,
                    total = "$${cartCount * 129}",
                    onCheckout = onCheckout,
                )
            }
        },
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item { Text("Featured products", modifier = Modifier.padding(vertical = 8.dp)) }
            items(products) { product ->
                ProductCard(
                    product = product,
                    onAddToCart = { cartCount++ },
                    onClick = { onProductClick(product) },
                )
            }
        }
    }
}

fun defaultShopProducts() = listOf(
    ProductItem("Wireless Earbuds", "Noise cancelling, 24h battery", "$129", "🎧"),
    ProductItem("Smart Watch", "Health tracking, GPS", "$249", "⌚"),
    ProductItem("Portable Speaker", "360° sound, waterproof", "$89", "🔊"),
    ProductItem("Phone Case", "MagSafe compatible", "$24", "📱"),
)

@Preview(showBackground = true)
@Composable
private fun ShopScreenPreview() {
    ComposeCraftTheme {
        ShopScreen(products = defaultShopProducts(), onCheckout = {})
    }
}
