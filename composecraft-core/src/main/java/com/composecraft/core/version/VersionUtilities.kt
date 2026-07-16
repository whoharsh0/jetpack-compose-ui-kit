package com.composecraft.core.version

object VersionUtilities {
    fun compare(a: String, b: String): Int {
        val partsA = a.split(".").map { it.toIntOrNull() ?: 0 }
        val partsB = b.split(".").map { it.toIntOrNull() ?: 0 }
        val max = maxOf(partsA.size, partsB.size)
        for (i in 0 until max) {
            val va = partsA.getOrElse(i) { 0 }
            val vb = partsB.getOrElse(i) { 0 }
            if (va != vb) return va.compareTo(vb)
        }
        return 0
    }

    fun isNewer(current: String, other: String): Boolean = compare(current, other) > 0
    fun isOlder(current: String, other: String): Boolean = compare(current, other) < 0
    fun isSame(current: String, other: String): Boolean = compare(current, other) == 0

    fun parseMajor(version: String): Int = version.split(".").firstOrNull()?.toIntOrNull() ?: 0
}
