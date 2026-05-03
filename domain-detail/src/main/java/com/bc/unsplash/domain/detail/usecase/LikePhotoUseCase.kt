package com.bc.unsplash.domain.detail.usecase

import com.bc.unsplash.domain.detail.model.PhotoDetail
import com.bc.unsplash.domain.detail.repository.PhotoDetailRepository
import javax.inject.Inject

class LikePhotoUseCase @Inject constructor(
    private val repository: PhotoDetailRepository
) {
    suspend operator fun invoke(detail: PhotoDetail) = repository.likePhoto(detail)
}