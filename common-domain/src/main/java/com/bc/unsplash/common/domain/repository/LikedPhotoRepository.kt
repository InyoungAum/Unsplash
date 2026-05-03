package com.bc.unsplash.common.domain.repository

import com.bc.unsplash.common.domain.model.LikedPhoto
import com.bc.unsplash.common.domain.model.PhotoDetail
import kotlinx.coroutines.flow.Flow

interface LikedPhotoRepository {
    suspend fun like(detail: PhotoDetail)
    suspend fun unlike(id: String)
    suspend fun getLikedDetail(id: String): PhotoDetail?
    fun observeIsLiked(id: String): Flow<Boolean>
    fun observeLikedPhotos(): Flow<List<LikedPhoto>>
    fun observeLikedIds(): Flow<Set<String>>
}