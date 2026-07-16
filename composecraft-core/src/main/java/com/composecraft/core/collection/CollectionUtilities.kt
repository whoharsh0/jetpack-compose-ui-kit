package com.composecraft.core.collection

object CollectionUtilities {
    fun <T> List<T>.safeGet(index: Int): T? = getOrNull(index)

    fun <T> List<T>.swap(i: Int, j: Int): List<T> {
        if (i !in indices || j !in indices) return this
        return toMutableList().also { it[i] = it[j].also { _ -> it[j] = this[i] } }
    }

    fun <T> List<T>.nullIfEmpty(): List<T>? = if (isEmpty()) null else this

    fun <T> List<T>.rotate(steps: Int): List<T> {
        if (isEmpty()) return this
        val n = ((steps % size) + size) % size
        return drop(n) + take(n)
    }

    fun <T> List<T>.findDuplicates(): List<T> =
        groupingBy { it }.eachCount().filter { it.value > 1 }.keys.toList()

    fun <T, K> List<T>.distinctByLast(selector: (T) -> K): List<T> =
        reversed().distinctBy(selector).reversed()

    fun <T> List<T>.chunkSafe(size: Int): List<List<T>> =
        if (size <= 0) listOf(this) else chunked(size)

    fun <T> List<T>.partitionBy(predicate: (T) -> Boolean): Pair<List<T>, List<T>> = partition(predicate)

    fun <K, V> Map<K, V>.mergeWith(other: Map<K, V>): Map<K, V> = this + other

    fun <K, V> Map<K, V>.filterNotNullValues(): Map<K, V> = filterValues { it != null }

    fun <T> List<T>.groupSortedBy(selector: (T) -> Comparable<*>?): List<List<T>> =
        groupBy(selector).toSortedMap(compareBy { it.toString() }).values.toList()

    fun <T> Iterable<T>.secondOrNull(): T? = drop(1).firstOrNull()

    fun <T> List<T>.replaceAt(index: Int, item: T): List<T> =
        if (index !in indices) this else toMutableList().apply { this[index] = item }

    fun <T> List<T>.removeAtSafe(index: Int): List<T> =
        if (index !in indices) this else filterIndexed { i, _ -> i != index }
}
