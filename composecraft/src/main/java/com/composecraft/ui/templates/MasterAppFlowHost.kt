package com.composecraft.ui.templates

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.ShoppingCart
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.composecraft.ui.navigation.BottomNavItem
import com.composecraft.ui.navigation.CraftBottomBar
import com.composecraft.ui.theme.ComposeCraftTheme
import com.composecraft.ui.theme.presets.ThemePreset

private object MasterRoutes {
    const val ONBOARDING = "master/onboarding"
    const val AUTH = "master/auth"
    const val MAIN = "master/main"
    const val HOME = "master/main/home"
    const val SHOP = "master/main/shop"
    const val SEARCH = "master/main/search"
    const val CHECKOUT = "master/main/checkout"
}

/**
 * Ultimate starter flow: Onboarding → Auth → Main app (Home + Shop + Search).
 */
@Composable
fun MasterAppFlowHost(
    modifier: Modifier = Modifier,
    preset: ThemePreset = ThemePreset.DEFAULT,
    userName: String = "Alex",
    onboardingPages: List<OnboardingPage> = defaultOnboardingPages(),
    onAuthenticated: () -> Unit = {},
    onOrderPlaced: () -> Unit = {},
) {
    ComposeCraftTheme(preset = preset) {
        val navController = rememberNavController()

        NavHost(
            navController = navController,
            startDestination = MasterRoutes.ONBOARDING,
            modifier = modifier,
        ) {
            composable(MasterRoutes.ONBOARDING) {
                OnboardingScreen(
                    pages = onboardingPages,
                    onFinish = { navController.navigate(MasterRoutes.AUTH) },
                )
            }
            composable(MasterRoutes.AUTH) {
                AuthFlowHost(
                    preset = preset,
                    onAuthenticated = {
                        onAuthenticated()
                        navController.navigate(MasterRoutes.MAIN) {
                            popUpTo(MasterRoutes.ONBOARDING) { inclusive = true }
                        }
                    },
                )
            }
            composable(MasterRoutes.MAIN) {
                MasterMainShell(
                    userName = userName,
                    onOrderPlaced = onOrderPlaced,
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MasterMainShell(
    userName: String,
    onOrderPlaced: () -> Unit,
) {
    var selectedRoute by remember { mutableStateOf(MasterRoutes.HOME) }
    var showCheckout by remember { mutableStateOf(false) }

    val navItems = listOf(
        BottomNavItem("Home", Icons.Rounded.Home, MasterRoutes.HOME),
        BottomNavItem("Shop", Icons.Rounded.ShoppingCart, MasterRoutes.SHOP),
        BottomNavItem("Search", Icons.Rounded.Search, MasterRoutes.SEARCH),
    )

    if (showCheckout) {
        CheckoutScreen(
            items = listOf(
                CheckoutLineItem("Wireless Earbuds", 1, "$129"),
            ),
            subtotal = "$129",
            shipping = "$5",
            total = "$134",
            onPlaceOrder = {
                onOrderPlaced()
                showCheckout = false
            },
        )
        return
    }

    Scaffold(
        bottomBar = {
            CraftBottomBar(
                items = navItems,
                selectedRoute = selectedRoute,
                onItemSelected = { selectedRoute = it.route },
            )
        },
    ) { padding ->
        when (selectedRoute) {
            MasterRoutes.HOME -> HomeDashboardScreen(
                userName = userName,
                modifier = Modifier.padding(padding),
            )
            MasterRoutes.SHOP -> ShopScreen(
                products = defaultShopProducts(),
                onCheckout = { showCheckout = true },
                modifier = Modifier.padding(padding),
            )
            MasterRoutes.SEARCH -> SearchFilterScreen(modifier = Modifier.padding(padding))
        }
    }
}
