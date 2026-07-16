package com.composecraft.core.random

import kotlin.random.Random

object RandomUtilities {
    fun boolean(probability: Float = 0.5f): Boolean = Random.nextFloat() < probability

    fun intInRange(min: Int, max: Int): Int = Random.nextInt(min, max + 1)

    fun pickOne(items: List<String>): String? = items.randomOrNull()

    fun pickMany(items: List<String>, count: Int): List<String> = items.shuffled().take(count.coerceAtMost(items.size))

    fun hexColor(): String = "#%06X".format(Random.nextInt(0, 0xFFFFFF + 1))

    fun alphanumeric(length: Int): String {
        val chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789"
        return (1..length).map { chars.random() }.joinToString("")
    }
}
