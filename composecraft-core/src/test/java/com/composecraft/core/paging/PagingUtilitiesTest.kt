package com.composecraft.core.paging

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PagingUtilitiesTest {
    @Test fun offset() = assertEquals(20, PagingUtilities.offset(2, 10))
    @Test fun totalPages() = assertEquals(10, PagingUtilities.totalPages(95, 10))
    @Test fun hasNextPage() = assertTrue(PagingUtilities.hasNextPage(0, 10, 25))
    @Test fun hasPreviousPage() = assertFalse(PagingUtilities.hasPreviousPage(0))
    @Test fun paginate() = assertEquals((11..20).toList(), PagingUtilities.paginate((1..20).toList(), 1, 10))
}
