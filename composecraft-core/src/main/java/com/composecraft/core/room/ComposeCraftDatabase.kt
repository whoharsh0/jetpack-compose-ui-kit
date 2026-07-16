package com.composecraft.core.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [SampleItemEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class ComposeCraftDatabase : RoomDatabase() {
    abstract fun sampleItemDao(): SampleItemDao

    companion object {
        private const val DB_NAME = "composecraft.db"

        fun create(context: Context): ComposeCraftDatabase =
            Room.databaseBuilder(context.applicationContext, ComposeCraftDatabase::class.java, DB_NAME)
                .fallbackToDestructiveMigration()
                .build()
    }
}
