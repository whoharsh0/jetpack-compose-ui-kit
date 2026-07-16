package com.composecraft.core.format

import java.text.DecimalFormat
import java.text.NumberFormat
import java.util.Locale

object FormatUtilities {
    fun formatDecimal(value: Double, decimals: Int = 2, locale: Locale = Locale.getDefault()): String {
        val pattern = "0." + "0".repeat(decimals)
        return DecimalFormat(pattern).format(value)
    }

    fun formatInteger(value: Long, locale: Locale = Locale.getDefault()): String =
        NumberFormat.getIntegerInstance(locale).format(value)

    fun pluralize(count: Int, singular: String, plural: String = "${singular}s"): String =
        if (count == 1) singular else plural

    fun pluralizeWithCount(count: Int, singular: String, plural: String = "${singular}s"): String =
        "$count ${pluralize(count, singular, plural)}"

    fun ordinal(n: Int): String {
        if (n in 11..13) return "${n}th"
        return when (n % 10) {
            1 -> "${n}st"
            2 -> "${n}nd"
            3 -> "${n}rd"
            else -> "${n}th"
        }
    }

    fun formatPhone(raw: String): String {
        val digits = raw.filter { it.isDigit() }.takeLast(10)
        if (digits.length < 10) return raw
        return "(${digits.take(3)}) ${digits.drop(3).take(3)}-${digits.takeLast(4)}"
    }

    fun formatFileSize(bytes: Long): String {
        if (bytes < 1024) return "$bytes B"
        val kb = bytes / 1024.0
        if (kb < 1024) return "${formatDecimal(kb, 1)} KB"
        val mb = kb / 1024.0
        if (mb < 1024) return "${formatDecimal(mb, 1)} MB"
        return "${formatDecimal(mb / 1024.0, 1)} GB"
    }

    fun formatPercent(value: Double, decimals: Int = 0): String = "${formatDecimal(value, decimals)}%"

    fun formatList(items: List<String>, separator: String = ", ", lastSeparator: String = " and "): String =
        when (items.size) {
            0 -> ""
            1 -> items[0]
            else -> items.dropLast(1).joinToString(separator) + lastSeparator + items.last()
        }

    fun maskEmail(email: String): String {
        val parts = email.split("@")
        if (parts.size != 2) return email
        val name = parts[0]
        val masked = if (name.length <= 2) "*".repeat(name.length) else name.first() + "*".repeat(name.length - 2) + name.last()
        return "$masked@${parts[1]}"
    }

    fun maskPhone(phone: String): String {
        val digits = phone.filter { it.isDigit() }
        if (digits.length < 4) return phone
        return "*".repeat(digits.length - 4) + digits.takeLast(4)
    }

    fun truncateMiddle(text: String, maxLength: Int): String {
        if (text.length <= maxLength) return text
        val keep = (maxLength - 3) / 2
        return text.take(keep) + "..." + text.takeLast(keep)
    }

    fun formatCreditCard(number: String): String =
        number.filter { it.isDigit() }.chunked(4).joinToString(" ")
}
