package com.composecraft.catalog

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.composecraft.catalog.navigation.CatalogDestination
import com.composecraft.catalog.screens.CategoryScreen
import com.composecraft.catalog.screens.ComponentDetailScreen
import com.composecraft.catalog.screens.HomeScreen
import com.composecraft.catalog.screens.SearchScreen
import com.composecraft.catalog.screens.SvgGalleryScreen
import com.composecraft.catalog.screens.SvgIconDetailScreen
import com.composecraft.catalog.screens.TemplatePreviewScreen
import com.composecraft.catalog.screens.ThemeGalleryScreen
import com.composecraft.ui.theme.ComposeCraftTheme

@Composable
fun CatalogApp() {
    ComposeCraftTheme {
        val navController = rememberNavController()

        Scaffold(modifier = Modifier.fillMaxSize()) { padding ->
            NavHost(
                navController = navController,
                startDestination = CatalogDestination.Home.route,
                modifier = Modifier.padding(padding),
            ) {
                composable(CatalogDestination.Home.route) {
                    HomeScreen(
                        onCategoryClick = { category ->
                            if (category.id == "svg_icons") {
                                navController.navigate(CatalogDestination.SvgGallery.route)
                            } else {
                                navController.navigate(CatalogDestination.Category.createRoute(category.id))
                            }
                        },
                        onTemplateClick = { template ->
                            navController.navigate(CatalogDestination.Template.createRoute(template.id))
                        },
                        onThemeGalleryClick = {
                            navController.navigate(CatalogDestination.ThemeGallery.route)
                        },
                        onSvgGalleryClick = {
                            navController.navigate(CatalogDestination.SvgGallery.route)
                        },
                        onSearchClick = {
                            navController.navigate(CatalogDestination.Search.route)
                        },
                    )
                }
                composable(CatalogDestination.Search.route) {
                    SearchScreen(
                        onComponentClick = { id ->
                            navController.navigate(CatalogDestination.Component.createRoute(id))
                        },
                        onTemplateClick = { id ->
                            navController.navigate(CatalogDestination.Template.createRoute(id))
                        },
                        onBack = { navController.popBackStack() },
                    )
                }
                composable(CatalogDestination.Category.route) { entry ->
                    val categoryId = entry.arguments?.getString(CatalogDestination.Category.ARG_ID).orEmpty()
                    CategoryScreen(
                        categoryId = categoryId,
                        onComponentClick = { component ->
                            navController.navigate(
                                CatalogDestination.Component.createRoute(component.id),
                            )
                        },
                        onBack = { navController.popBackStack() },
                    )
                }
                composable(CatalogDestination.Component.route) { entry ->
                    val componentId = entry.arguments?.getString(CatalogDestination.Component.ARG_ID).orEmpty()
                    ComponentDetailScreen(
                        componentId = componentId,
                        onBack = { navController.popBackStack() },
                    )
                }
                composable(CatalogDestination.ThemeGallery.route) {
                    ThemeGalleryScreen(onBack = { navController.popBackStack() })
                }
                composable(CatalogDestination.SvgGallery.route) {
                    SvgGalleryScreen(
                        onBack = { navController.popBackStack() },
                        onIconClick = { icon ->
                            navController.navigate(CatalogDestination.SvgIcon.createRoute(icon.id))
                        },
                    )
                }
                composable(CatalogDestination.SvgIcon.route) { entry ->
                    val iconId = entry.arguments?.getString(CatalogDestination.SvgIcon.ARG_ID).orEmpty()
                    SvgIconDetailScreen(
                        iconId = iconId,
                        onBack = { navController.popBackStack() },
                    )
                }
                composable(CatalogDestination.Template.route) { entry ->
                    val templateId = entry.arguments?.getString(CatalogDestination.Template.ARG_ID).orEmpty()
                    TemplatePreviewScreen(
                        templateId = templateId,
                        onBack = { navController.popBackStack() },
                    )
                }
            }
        }
    }
}
