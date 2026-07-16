package com.composecraft.core.room

import kotlinx.coroutines.flow.Flow

/**
 * Room-backed repository template — wire [SampleItemDao] from [ComposeCraftDatabase].
 */
class SampleItemRoomRepository(private val dao: SampleItemDao) {

    fun observeAll(): Flow<List<SampleItemEntity>> = dao.observeAll()

    fun observeById(id: String): Flow<SampleItemEntity?> = dao.observeById(id)

    suspend fun save(item: SampleItemEntity) = dao.upsert(item)

    suspend fun delete(id: String) = dao.deleteById(id)

    suspend fun clear() = dao.deleteAll()
}
