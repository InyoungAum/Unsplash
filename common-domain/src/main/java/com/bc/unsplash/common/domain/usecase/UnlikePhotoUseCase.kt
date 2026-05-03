package com.bc.unsplash.common.domain.usecase

import com.bc.unsplash.common.domain.repository.LikedPhotoRepository
import javax.inject.Inject

class UnlikePhotoUseCase @Inject constructor(
    private val repository: LikedPhotoRepository
) {
    suspend operator fun invoke(id: String) = repository.unlike(id)
}