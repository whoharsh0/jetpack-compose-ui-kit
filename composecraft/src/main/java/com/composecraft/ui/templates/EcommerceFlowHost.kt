package com.composecraft.ui.templates

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.composecraft.ui.theme.ComposeCraftTheme
import com.composecraft.ui.theme.presets.ThemePreset

private object ShopRoutes {
    const val SHOP = "shop/catalog"
    const val CHECKOUT = "shop/checkout"
}

/**
 * E-commerce starter flow: Shop catalog → Checkout.
 */
@Composable
fun EcommerceFlowHost(
    modifier: Modifier = Modifier,
    preset: ThemePreset = ThemePreset.DEFAULT,
    products: List<com.composecraft.ui.cards.ProductItem> = defaultShopProducts(),
    onOrderPlaced: () -> Unit = {},
) {
    ComposeCraftTheme(preset = preset) {
        val navController = rememberNavController()

        NavHost(
            navController = navController,
            startDestination = ShopRoutes.SHOP,
            modifier = modifier,
        ) {
            composable(ShopRoutes.SHOP) {
                ShopScreen(
                    products = products,
                    onCheckout = { navController.navigate(ShopRoutes.CHECKOUT) },
                )
            }
            composable(ShopRoutes.CHECKOUT) {
                CheckoutScreen(
                    items = listOf(
                        CheckoutLineItem("Wireless Earbuds", 1, "$129"),
                        CheckoutLineItem("Phone Case", 1, "$24"),
                    ),
                    subtotal = "$153",
                    shipping = "$5",
                    total = "$158",
                    onPlaceOrder = {
                        onOrderPlaced()
                        navController.popBackStack(ShopRoutes.SHOP, inclusive = false)
                    },
                )
            }
        }
    }
}
