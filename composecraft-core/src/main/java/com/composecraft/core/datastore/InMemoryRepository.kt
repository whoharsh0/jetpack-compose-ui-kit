package com.composecraft.core.datastore

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/**
 * In-memory repository template for prototyping before Room/API wiring.
 */
abstract class InMemoryRepository<T> {
    protected val cache = mutableListOf<T>()

    fun getAll(): Flow<List<T>> = flowOf(cache.toList())

    fun getById(id: String, idSelector: (T) -> String): Flow<T?> =
        flowOf(cache.find { idSelector(it) == id })

    fun insert(item: T) {
        cache.add(item)
    }

    fun update(id: String, idSelector: (T) -> String, transform: (T) -> T) {
        val index = cache.indexOfFirst { idSelector(it) == id }
        if (index >= 0) cache[index] = transform(cache[index])
    }

    fun delete(id: String, idSelector: (T) -> String) {
        cache.removeAll { idSelector(it) == id }
    }

    fun clear() = cache.clear()
}

/** Example entity for copy-paste. */
data class SampleItem(
    val id: String,
    val title: String,
    val subtitle: String,
)

class SampleItemRepository : InMemoryRepository<SampleItem>()
