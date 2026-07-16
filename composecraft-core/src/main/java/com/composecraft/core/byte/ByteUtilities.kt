package com.composecraft.core.byte

object ByteUtilities {
    fun toHex(bytes: ByteArray): String = bytes.joinToString("") { "%02x".format(it) }

    fun fromHex(hex: String): ByteArray {
        val clean = hex.filter { it.isDigit() || it in 'a'..'f' || it in 'A'..'F' }
        return ByteArray(clean.length / 2) { i ->
            clean.substring(i * 2, i * 2 + 2).toInt(16).toByte()
        }
    }

    fun kbToBytes(kb: Long): Long = kb * 1024
    fun mbToBytes(mb: Long): Long = mb * 1024 * 1024
    fun gbToBytes(gb: Long): Long = gb * 1024 * 1024 * 1024

    fun bytesToKb(bytes: Long): Double = bytes / 1024.0
    fun bytesToMb(bytes: Long): Double = bytes / (1024.0 * 1024.0)
}
