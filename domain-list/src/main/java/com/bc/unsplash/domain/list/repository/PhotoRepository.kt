package com.bc.unsplash.domain.list.repository

import androidx.paging.PagingData
import com.bc.unsplash.domain.list.model.Photo
import kotlinx.coroutines.flow.Flow

interface PhotoRepository {
    fun getPhotos(): Flow<PagingData<Photo>>
}