package com.composecraft.core.security

import java.security.MessageDigest

object SecurityUtilities {
    fun md5(input: String): String = digest(input, "MD5")
    fun sha256(input: String): String = digest(input, "SHA-256")

    private fun digest(input: String, algorithm: String): String {
        val bytes = MessageDigest.getInstance(algorithm).digest(input.toByteArray())
        return bytes.joinToString("") { "%02x".format(it) }
    }

    fun maskApiKey(key: String, visible: Int = 4): String {
        if (key.length <= visible * 2) return "*".repeat(key.length)
        return key.take(visible) + "*".repeat(key.length - visible * 2) + key.takeLast(visible)
    }

    fun maskCreditCard(number: String): String {
        val digits = number.filter { it.isDigit() }
        if (digits.length < 4) return number
        return "*".repeat(digits.length - 4) + digits.takeLast(4)
    }

    fun generatePin(length: Int = 6): String =
        (1..length).joinToString("") { (0..9).random().toString() }

    fun constantTimeEquals(a: String, b: String): Boolean {
        if (a.length != b.length) return false
        var result = 0
        for (i in a.indices) result = result or (a[i].code xor b[i].code)
        return result == 0
    }

    fun sanitizeInput(input: String): String =
        input.replace(Regex("[<>\"'&]"), "")

    fun isProbablyBase64(value: String): Boolean =
        value.matches(Regex("^[A-Za-z0-9+/=]+$")) && value.length % 4 == 0
}
