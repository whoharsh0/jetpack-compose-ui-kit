package com.composecraft.core.validation

object ValidationUtilities {
    private val URL_REGEX = Regex("^https?://[\\w\\-]+(\\.[\\w\\-]+)+[/#?]?.*$", RegexOption.IGNORE_CASE)
    private val USERNAME_REGEX = Regex("^[a-zA-Z0-9_]{3,20}$")
    private val HEX_COLOR_REGEX = Regex("^#?[0-9A-Fa-f]{6}$")
    private val POSTAL_US_REGEX = Regex("^\\d{5}(-\\d{4})?$")

    fun isValidUrl(url: String): Boolean = url.matches(URL_REGEX)
    fun isValidUsername(username: String): Boolean = username.matches(USERNAME_REGEX)
    fun isValidHexColor(color: String): Boolean = color.matches(HEX_COLOR_REGEX)
    fun isValidUsPostalCode(code: String): Boolean = code.matches(POSTAL_US_REGEX)

    fun minLength(text: String, min: Int): Boolean = text.length >= min
    fun maxLength(text: String, max: Int): Boolean = text.length <= max
    fun lengthInRange(text: String, min: Int, max: Int): Boolean = text.length in min..max

    fun isAlphanumeric(text: String): Boolean = text.all { it.isLetterOrDigit() }
    fun isNumeric(text: String): Boolean = text.isNotEmpty() && text.all { it.isDigit() }

    fun isValidCreditCardLuhn(number: String): Boolean {
        val digits = number.filter { it.isDigit() }.map { it.digitToInt() }
        if (digits.size < 13) return false
        var sum = 0
        digits.reversed().forEachIndexed { index, digit ->
            var d = digit
            if (index % 2 == 1) {
                d *= 2
                if (d > 9) d -= 9
            }
            sum += d
        }
        return sum % 10 == 0
    }

    fun creditCardBrand(number: String): String {
        val n = number.filter { it.isDigit() }
        return when {
            n.startsWith("4") -> "Visa"
            n.startsWith("34") || n.startsWith("37") -> "Amex"
            n.startsWith("51") || n.startsWith("52") || n.startsWith("53") ||
                n.startsWith("54") || n.startsWith("55") -> "Mastercard"
            else -> "Unknown"
        }
    }

    fun isValidIpv4(ip: String): Boolean {
        val parts = ip.split(".")
        if (parts.size != 4) return false
        return parts.all { part ->
            part.toIntOrNull()?.let { it in 0..255 } ?: false
        }
    }

    fun isValidJsonStructure(text: String): Boolean =
        (text.trimStart().startsWith("{") && text.trimEnd().endsWith("}")) ||
            (text.trimStart().startsWith("[") && text.trimEnd().endsWith("]"))

    fun hasUppercase(text: String): Boolean = text.any { it.isUpperCase() }
    fun hasLowercase(text: String): Boolean = text.any { it.isLowerCase() }
    fun hasDigit(text: String): Boolean = text.any { it.isDigit() }
    fun hasSpecialChar(text: String): Boolean = text.any { !it.isLetterOrDigit() }
}
