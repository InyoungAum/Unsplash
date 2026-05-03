package com.bc.unsplash.domain.list.usecase

import androidx.paging.PagingData
import com.bc.unsplash.domain.list.model.Photo
import com.bc.unsplash.domain.list.repository.PhotoRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetPhotosUseCase @Inject constructor(
    private val repository: PhotoRepository
) {
    operator fun invoke(): Flow<PagingData<Photo>> = repository.getPhotos()
}