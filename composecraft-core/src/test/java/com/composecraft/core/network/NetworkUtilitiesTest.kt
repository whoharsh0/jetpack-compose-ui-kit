package com.composecraft.core.network

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class NetworkUtilitiesTest {
    @Test fun buildUrl() = assertEquals("https://api.com/v1/users", NetworkUtilities.buildUrl("https://api.com", "v1", "users"))
    @Test fun isSuccessCode() = assertTrue(NetworkUtilities.isSuccessCode(200))
    @Test fun parseQuery() = assertEquals("test", NetworkUtilities.parseQueryParams("https://x.com?q=test")["q"])
    @Test fun bearerHeader() = assertEquals("Bearer tok", NetworkUtilities.bearerHeader("tok"))
}
