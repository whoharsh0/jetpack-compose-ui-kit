package com.composecraft.core.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SampleItemDao {
    @Query("SELECT * FROM sample_items ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<SampleItemEntity>>

    @Query("SELECT * FROM sample_items WHERE id = :id LIMIT 1")
    fun observeById(id: String): Flow<SampleItemEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: SampleItemEntity)

    @Query("DELETE FROM sample_items WHERE id = :id")
    suspend fun deleteById(id: String)

    @Query("DELETE FROM sample_items")
    suspend fun deleteAll()
}
