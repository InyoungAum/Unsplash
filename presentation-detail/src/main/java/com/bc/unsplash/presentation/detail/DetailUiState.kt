package com.bc.unsplash.presentation.detail

import com.bc.unsplash.common.domain.error.DomainError
import com.bc.unsplash.common.domain.model.PhotoDetail

internal data class DetailUiState(
    val content: Content = Content.Loading,
    val isLiked: Boolean = false,
    val likeInFlight: Boolean = false
) {
    sealed interface Content {
        data object Loading : Content
        data class Success(val photo: PhotoDetail) : Content
        data class Error(val error: DomainError) : Content
    }
}