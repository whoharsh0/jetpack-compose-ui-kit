package com.composecraft.core.text

object StringUtilities {
    fun capitalize(text: String): String =
        text.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }

    fun capitalizeWords(text: String): String =
        text.split(" ").joinToString(" ") { word -> capitalize(word.lowercase()) }

    fun truncate(text: String, maxLength: Int, ellipsis: String = "…"): String =
        if (text.length <= maxLength) text else text.take(maxLength - ellipsis.length) + ellipsis

    fun slugify(text: String): String =
        text.lowercase().trim().replace(Regex("[^a-z0-9\\s-]"), "").replace(Regex("\\s+"), "-")

    fun initials(name: String, max: Int = 2): String =
        name.trim().split(Regex("\\s+")).filter { it.isNotBlank() }.take(max).joinToString("") { it.first().uppercaseChar().toString() }

    fun removeExtraWhitespace(text: String): String = text.trim().replace(Regex("\\s+"), " ")

    fun wordCount(text: String): Int = text.trim().split(Regex("\\s+")).count { it.isNotBlank() }

    fun reverse(text: String): String = text.reversed()

    fun containsIgnoreCase(text: String, query: String): Boolean =
        text.lowercase().contains(query.lowercase())

    fun padCenter(text: String, length: Int, padChar: Char = ' '): String {
        if (text.length >= length) return text
        val total = length - text.length
        val left = total / 2
        return padChar.toString().repeat(left) + text + padChar.toString().repeat(total - left)
    }

    fun isBlankOrEmpty(text: String?): Boolean = text.isNullOrBlank()

    fun orDefault(text: String?, default: String): String = if (text.isNullOrBlank()) default else text

    fun repeatSafe(text: String, times: Int): String = if (times <= 0) "" else text.repeat(times)

    fun removePrefixIgnoreCase(text: String, prefix: String): String =
        if (text.lowercase().startsWith(prefix.lowercase())) text.drop(prefix.length) else text

    fun camelToSnake(text: String): String =
        text.replace(Regex("([a-z0-9])([A-Z])"), "$1_$2").lowercase()
}
