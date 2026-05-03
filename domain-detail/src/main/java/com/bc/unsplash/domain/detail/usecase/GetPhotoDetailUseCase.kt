package com.bc.unsplash.domain.detail.usecase

import com.bc.unsplash.common.domain.model.PhotoDetail
import com.bc.unsplash.domain.detail.repository.PhotoDetailRepository
import javax.inject.Inject

class GetPhotoDetailUseCase @Inject constructor(
    private val repository: PhotoDetailRepository
) {
    suspend operator fun invoke(id: String): PhotoDetail = repository.getPhotoDetail(id)
}