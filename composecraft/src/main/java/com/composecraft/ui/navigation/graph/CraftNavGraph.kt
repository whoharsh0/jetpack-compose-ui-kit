package com.composecraft.ui.navigation.graph

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

/** Typed route definition for Compose Navigation. */
interface TypedRoute {
    val route: String
}

/** Build a NavHost with access to the controller in the builder. */
@Composable
fun CraftNavHost(
    startDestination: String,
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    builder: NavGraphBuilder.(NavHostController) -> Unit,
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier,
    ) {
        builder(navController)
    }
}

fun NavGraphBuilder.craftRoute(route: String, content: @Composable () -> Unit) {
    composable(route) { content() }
}

/** Bottom sheet / dialog destination marker. */
data class SheetDestination(val route: String, val skipPartiallyExpanded: Boolean = true)

fun NavHostController.navigateSheet(route: String) = navigate(route)
