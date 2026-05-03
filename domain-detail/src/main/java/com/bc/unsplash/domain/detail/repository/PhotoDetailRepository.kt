package com.bc.unsplash.domain.detail.repository

import com.bc.unsplash.common.domain.model.PhotoDetail

interface PhotoDetailRepository {
    suspend fun getPhotoDetail(id: String): PhotoDetail
}