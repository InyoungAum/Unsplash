package com.bc.unsplash.common.domain.usecase

import com.bc.unsplash.common.domain.repository.LikedPhotoRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveIsLikedUseCase @Inject constructor(
    private val repository: LikedPhotoRepository
) {
    operator fun invoke(id: String): Flow<Boolean> = repository.observeIsLiked(id)
}