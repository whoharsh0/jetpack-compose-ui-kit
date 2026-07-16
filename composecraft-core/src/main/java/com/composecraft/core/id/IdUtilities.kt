package com.composecraft.core.id

import java.util.UUID
import kotlin.random.Random

object IdUtilities {
    fun uuid(): String = UUID.randomUUID().toString()

    fun shortId(length: Int = 8): String {
        val chars = "abcdefghijklmnopqrstuvwxyz0123456789"
        return (1..length).map { chars.random() }.joinToString("")
    }

    fun randomNumericId(length: Int = 6): String =
        (1..length).map { Random.nextInt(0, 10) }.joinToString("")

    fun prefixedId(prefix: String): String = "$prefix-${shortId()}"

    fun timestampId(): String = "${System.currentTimeMillis()}-${shortId(4)}"

    fun hashCodeId(input: String): String = input.hashCode().toUInt().toString(16)
}
