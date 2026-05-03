package com.bc.unsplash.domain.detail.usecase

import com.bc.unsplash.domain.detail.repository.PhotoDetailRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveIsLikedUseCase @Inject constructor(
    private val repository: PhotoDetailRepository
) {
    operator fun invoke(id: String): Flow<Boolean> = repository.observeIsLiked(id)
}