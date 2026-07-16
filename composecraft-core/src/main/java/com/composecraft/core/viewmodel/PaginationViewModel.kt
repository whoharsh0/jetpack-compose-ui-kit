package com.composecraft.core.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.composecraft.core.paging.PagingUtilities
import com.composecraft.core.state.ResourceState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/** Generic paginated list ViewModel. */
abstract class PaginationViewModel<T>(
    private val pageSize: Int = 20,
) : ViewModel() {
    private val _items = MutableStateFlow<List<T>>(emptyList())
    val items: StateFlow<List<T>> = _items.asStateFlow()

    private val _state = MutableStateFlow<ResourceState<Unit>>(ResourceState.Idle)
    val state: StateFlow<ResourceState<Unit>> = _state.asStateFlow()

    private var currentPage = 0
    private var totalItems = 0

    val hasMore: Boolean
        get() = PagingUtilities.hasNextPage(currentPage, pageSize, totalItems)

    fun loadInitial() {
        currentPage = 0
        _items.value = emptyList()
        loadPage(0, replace = true)
    }

    fun loadMore() {
        if (_state.value is ResourceState.Loading || !hasMore) return
        loadPage(currentPage + 1, replace = false)
    }

    private fun loadPage(page: Int, replace: Boolean) {
        viewModelScope.launch {
            _state.value = ResourceState.Loading
            runCatching { fetchPage(page, pageSize) }
                .onSuccess { result ->
                    totalItems = result.totalCount
                    currentPage = page
                    _items.value = if (replace) result.items else _items.value + result.items
                    _state.value = ResourceState.Success(Unit)
                }
                .onFailure { e ->
                    _state.value = ResourceState.Error(e.message ?: "Load failed")
                }
        }
    }

    protected abstract suspend fun fetchPage(page: Int, pageSize: Int): PageResult<T>

    data class PageResult<T>(val items: List<T>, val totalCount: Int)
}
