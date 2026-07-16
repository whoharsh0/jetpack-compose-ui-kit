package com.composecraft.core.email

object EmailUtilities {
    private val EMAIL_REGEX = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

    fun isValid(email: String): Boolean = email.matches(EMAIL_REGEX)

    fun extractDomain(email: String): String? = email.substringAfter("@", "").takeIf { it.isNotBlank() }

    fun extractLocalPart(email: String): String? = email.substringBefore("@").takeIf { it.isNotBlank() }

    fun normalize(email: String): String = email.trim().lowercase()

    fun isCorporate(email: String, freeDomains: Set<String> = DEFAULT_FREE): Boolean {
        val domain = extractDomain(normalize(email)) ?: return false
        return domain !in freeDomains
    }

    private val DEFAULT_FREE = setOf(
        "gmail.com", "yahoo.com", "hotmail.com", "outlook.com", "icloud.com",
    )
}
