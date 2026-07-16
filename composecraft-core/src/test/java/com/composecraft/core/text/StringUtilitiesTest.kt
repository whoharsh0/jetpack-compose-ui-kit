package com.composecraft.core.text

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class StringUtilitiesTest {
    @Test fun capitalize_firstChar() = assertEquals("Hello", StringUtilities.capitalize("hello"))
    @Test fun slugify() = assertEquals("hello-world", StringUtilities.slugify("Hello World!"))
    @Test fun initials() = assertEquals("AM", StringUtilities.initials("Alex Morgan"))
    @Test fun truncate() = assertEquals("ComposeCr…", StringUtilities.truncate("ComposeCraft", 10))
    @Test fun wordCount() = assertEquals(3, StringUtilities.wordCount("one two three"))
    @Test fun camelToSnake() = assertEquals("my_var_name", StringUtilities.camelToSnake("myVarName"))
    @Test fun isBlankOrEmpty() {
        assertTrue(StringUtilities.isBlankOrEmpty(null))
        assertFalse(StringUtilities.isBlankOrEmpty("x"))
    }
}
