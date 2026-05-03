package com.bc.unsplash.common.domain.usecase

import com.bc.unsplash.common.domain.model.LikedPhoto
import com.bc.unsplash.common.domain.repository.LikedPhotoRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveLikedPhotosUseCase @Inject constructor(
    private val repository: LikedPhotoRepository
) {
    operator fun invoke(): Flow<List<LikedPhoto>> = repository.observeLikedPhotos()
}