package com.composecraft.core.deeplink

import android.net.Uri

object DeepLinkHandler {
    fun parse(uri: Uri): DeepLink? {
        val host = uri.host ?: return null
        val segments = uri.pathSegments
        return when (host) {
            "product" -> segments.firstOrNull()?.let { DeepLink.Product(it) }
            "profile" -> segments.firstOrNull()?.let { DeepLink.Profile(it) }
            "settings" -> DeepLink.Settings
            else -> DeepLink.Unknown(uri.toString())
        }
    }

    fun parse(url: String): DeepLink? = runCatching { parse(Uri.parse(url)) }.getOrNull()

    fun buildProduct(id: String, scheme: String = "composecraft"): String = "$scheme://product/$id"
    fun buildProfile(id: String, scheme: String = "composecraft"): String = "$scheme://profile/$id"
}

sealed class DeepLink {
    data class Product(val id: String) : DeepLink()
    data class Profile(val id: String) : DeepLink()
    data object Settings : DeepLink()
    data class Unknown(val raw: String) : DeepLink()
}
