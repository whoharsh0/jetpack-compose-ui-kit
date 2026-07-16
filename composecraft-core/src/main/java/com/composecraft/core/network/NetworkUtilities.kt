package com.composecraft.core.network

import java.net.URLEncoder
import java.nio.charset.StandardCharsets

object NetworkUtilities {
    fun buildUrl(base: String, vararg paths: String): String {
        val cleanBase = base.trimEnd('/')
        val path = paths.joinToString("/") { it.trim('/') }
        return if (path.isEmpty()) cleanBase else "$cleanBase/$path"
    }

    fun appendQuery(url: String, params: Map<String, String>): String {
        if (params.isEmpty()) return url
        val separator = if (url.contains("?")) "&" else "?"
        val query = params.entries.joinToString("&") { (k, v) ->
            "${encode(k)}=${encode(v)}"
        }
        return url + separator + query
    }

    fun extractDomain(url: String): String? =
        Regex("https?://([^/?:#]+)").find(url)?.groupValues?.getOrNull(1)

    fun encode(value: String): String = URLEncoder.encode(value, StandardCharsets.UTF_8.toString())

    fun bearerHeader(token: String): String = "Bearer $token"

    fun basicAuthHeader(username: String, password: String): String {
        val creds = android.util.Base64.encodeToString(
            "$username:$password".toByteArray(),
            android.util.Base64.NO_WRAP,
        )
        return "Basic $creds"
    }

    fun isSuccessCode(code: Int): Boolean = code in 200..299
    fun isClientError(code: Int): Boolean = code in 400..499
    fun isServerError(code: Int): Boolean = code in 500..599

    fun parseQueryParams(url: String): Map<String, String> {
        val query = url.substringAfter('?', "")
        if (query.isEmpty()) return emptyMap()
        return query.split("&").mapNotNull { pair ->
            val parts = pair.split("=", limit = 2)
            if (parts.isEmpty()) null else parts[0] to parts.getOrElse(1) { "" }
        }.toMap()
    }

    fun stripQuery(url: String): String = url.substringBefore('?')
}
