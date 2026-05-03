package com.bc.unsplash.common.domain.usecase

import com.bc.unsplash.common.domain.model.PhotoDetail
import com.bc.unsplash.common.domain.repository.LikedPhotoRepository
import javax.inject.Inject

class LikePhotoUseCase @Inject constructor(
    private val repository: LikedPhotoRepository
) {
    suspend operator fun invoke(detail: PhotoDetail) = repository.like(detail)
}