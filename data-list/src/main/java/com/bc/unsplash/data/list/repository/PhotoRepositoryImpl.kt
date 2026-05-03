package com.bc.unsplash.data.list.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.bc.unsplash.data.list.api.UnsplashApi
import com.bc.unsplash.data.list.paging.PhotoPagingSource
import com.bc.unsplash.domain.list.model.Photo
import com.bc.unsplash.domain.list.repository.PhotoRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

internal class PhotoRepositoryImpl @Inject constructor(
    private val api: UnsplashApi
) : PhotoRepository {

    override fun getPhotos(): Flow<PagingData<Photo>> = Pager(
        config = PagingConfig(
            pageSize = PAGE_SIZE,
            prefetchDistance = PREFETCH_DISTANCE,
            enablePlaceholders = false
        ),
        pagingSourceFactory = { PhotoPagingSource(api) }
    ).flow

    private companion object {
        const val PAGE_SIZE = 20
        const val PREFETCH_DISTANCE = 5
    }
}