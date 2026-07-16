package com.composecraft.catalog.navigation

sealed class CatalogDestination(val route: String) {
    data object Home : CatalogDestination("home")

    data object Category : CatalogDestination("category/{categoryId}") {
        const val ARG_ID = "categoryId"
        fun createRoute(categoryId: String) = "category/$categoryId"
    }

    data object Component : CatalogDestination("component/{componentId}") {
        const val ARG_ID = "componentId"
        fun createRoute(componentId: String) = "component/$componentId"
    }

    data object SvgGallery : CatalogDestination("svg")

    data object SvgIcon : CatalogDestination("svg/{iconId}") {
        const val ARG_ID = "iconId"
        fun createRoute(iconId: String) = "svg/$iconId"
    }

    data object ThemeGallery : CatalogDestination("themes")

    data object Search : CatalogDestination("search")

    data object Template : CatalogDestination("template/{templateId}") {
        const val ARG_ID = "templateId"
        fun createRoute(templateId: String) = "template/$templateId"
    }
}
