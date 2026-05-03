package com.bc.unsplash.data.detail.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(entities = [LikedPhotoEntity::class], version = 1, exportSchema = false)
@TypeConverters(StringListConverter::class)
internal abstract class LikedPhotoDatabase : RoomDatabase() {
    abstract fun likedPhotoDao(): LikedPhotoDao
}