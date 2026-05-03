package com.bc.unsplash.data.detail.repository

import com.bc.unsplash.data.detail.api.UnsplashDetailApi
import com.bc.unsplash.data.detail.mapper.toDomain
import com.bc.unsplash.domain.detail.model.PhotoDetail
import com.bc.unsplash.domain.detail.repository.PhotoDetailRepository
import javax.inject.Inject

internal class PhotoDetailRepositoryImpl @Inject constructor(
    private val api: UnsplashDetailApi
) : PhotoDetailRepository {

    override suspend fun getPhotoDetail(id: String): PhotoDetail =
        api.getPhotoDetail(id).toDomain()
}