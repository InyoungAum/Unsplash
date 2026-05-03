package com.bc.unsplash.domain.detail.usecase

import com.bc.unsplash.domain.detail.repository.PhotoDetailRepository
import javax.inject.Inject

class UnlikePhotoUseCase @Inject constructor(
    private val repository: PhotoDetailRepository
) {
    suspend operator fun invoke(id: String) = repository.unlikePhoto(id)
}