package com.bc.unsplash.common.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
internal interface LikedPhotoDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: LikedPhotoEntity)

    @Query("DELETE FROM liked_photos WHERE id = :id")
    suspend fun deleteById(id: String)

    @Query("SELECT * FROM liked_photos WHERE id = :id LIMIT 1")
    suspend fun findById(id: String): LikedPhotoEntity?

    @Query("SELECT EXISTS(SELECT 1 FROM liked_photos WHERE id = :id)")
    fun observeExists(id: String): Flow<Boolean>

    @Query("SELECT * FROM liked_photos ORDER BY likedAt DESC")
    fun observeAll(): Flow<List<LikedPhotoEntity>>

    @Query("SELECT id FROM liked_photos")
    fun observeAllIds(): Flow<List<String>>
}