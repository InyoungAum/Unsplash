package com.bc.unsplash.domain.detail.repository

import com.bc.unsplash.domain.detail.model.PhotoDetail
import kotlinx.coroutines.flow.Flow

interface PhotoDetailRepository {
    suspend fun getPhotoDetail(id: String): PhotoDetail
    suspend fun likePhoto(detail: PhotoDetail)
    suspend fun unlikePhoto(id: String)
    fun observeIsLiked(id: String): Flow<Boolean>
}