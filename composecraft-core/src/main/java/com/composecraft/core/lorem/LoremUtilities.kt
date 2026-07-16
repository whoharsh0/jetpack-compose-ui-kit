package com.composecraft.core.lorem

object LoremUtilities {
    private val words = listOf(
        "lorem", "ipsum", "dolor", "sit", "amet", "consectetur", "adipiscing", "elit",
        "sed", "do", "eiusmod", "tempor", "incididunt", "ut", "labore", "et", "dolore",
        "magna", "aliqua", "enim", "ad", "minim", "veniam", "quis", "nostrud",
    )

    fun word(): String = words.random()
    fun words(count: Int): String = (1..count.coerceAtLeast(0)).map { word() }.joinToString(" ")

    fun sentence(minWords: Int = 6, maxWords: Int = 12): String {
        val count = (minWords..maxWords).random()
        val body = words(count)
        return body.replaceFirstChar { it.uppercaseChar() } + "."
    }

    fun paragraph(sentences: Int = 3): String =
        (1..sentences.coerceAtLeast(1)).joinToString(" ") { sentence() }
}
