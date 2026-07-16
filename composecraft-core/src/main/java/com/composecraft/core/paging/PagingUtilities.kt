package com.composecraft.core.paging

object PagingUtilities {
    fun offset(page: Int, pageSize: Int): Int = (page.coerceAtLeast(0)) * pageSize.coerceAtLeast(1)

    fun totalPages(totalItems: Int, pageSize: Int): Int {
        if (pageSize <= 0 || totalItems <= 0) return 0
        return (totalItems + pageSize - 1) / pageSize
    }

    fun hasNextPage(page: Int, pageSize: Int, totalItems: Int): Boolean =
        offset(page + 1, pageSize) < totalItems

    fun hasPreviousPage(page: Int): Boolean = page > 0

    fun pageRange(current: Int, total: Int, window: Int = 2): List<Int> {
        if (total <= 0) return emptyList()
        val start = (current - window).coerceAtLeast(0)
        val end = (current + window).coerceAtMost(total - 1)
        return (start..end).toList()
    }

    fun <T> paginate(items: List<T>, page: Int, pageSize: Int): List<T> {
        val start = offset(page, pageSize)
        if (start >= items.size) return emptyList()
        return items.subList(start, minOf(start + pageSize, items.size))
    }
}
