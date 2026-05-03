package com.bc.unsplash.domain.detail.repository

import com.bc.unsplash.domain.detail.model.PhotoDetail

interface PhotoDetailRepository {
    suspend fun getPhotoDetail(id: String): PhotoDetail
}