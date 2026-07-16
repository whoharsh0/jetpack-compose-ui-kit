package com.composecraft.core.validation

object Validators {
    private val EMAIL_REGEX = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
    private val PHONE_REGEX = Regex("^\\+?[0-9]{10,15}$")

    fun isValidEmail(email: String): Boolean = email.matches(EMAIL_REGEX)
    fun isValidPhone(phone: String): Boolean = phone.replace(" ", "").matches(PHONE_REGEX)
    fun isStrongPassword(password: String): Boolean =
        password.length >= 8 && password.any { it.isUpperCase() } && password.any { it.isDigit() }
}
