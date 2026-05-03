package com.bc.unsplash.domain.detail.usecase

import com.bc.unsplash.common.domain.model.PhotoDetail
import com.bc.unsplash.common.domain.repository.LikedPhotoRepository
import com.bc.unsplash.domain.detail.repository.PhotoDetailRepository
import javax.inject.Inject

class GetPhotoDetailUseCase @Inject constructor(
    private val repository: PhotoDetailRepository,
    private val likedPhotoRepository: LikedPhotoRepository
) {
    suspend operator fun invoke(id: String): PhotoDetail = try {
        repository.getPhotoDetail(id)
    } catch (e: Exception) {
        likedPhotoRepository.getLikedDetail(id) ?: throw e
    }
}