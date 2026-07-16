package com.composecraft.core.room

import androidx.room.Entity
import androidx.room.PrimaryKey

/** Example Room entity — copy and customize for your app. */
@Entity(tableName = "sample_items")
data class SampleItemEntity(
    @PrimaryKey val id: String,
    val title: String,
    val subtitle: String,
    val createdAt: Long = System.currentTimeMillis(),
)
