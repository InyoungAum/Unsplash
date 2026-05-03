package com.bc.unsplash.presentation.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bc.unsplash.domain.detail.model.PhotoDetail
import com.bc.unsplash.domain.detail.usecase.GetPhotoDetailUseCase
import com.bc.unsplash.domain.detail.usecase.LikePhotoUseCase
import com.bc.unsplash.domain.detail.usecase.ObserveIsLikedUseCase
import com.bc.unsplash.domain.detail.usecase.UnlikePhotoUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

internal sealed interface DetailUiState {
    data object Loading : DetailUiState
    data class Success(val photo: PhotoDetail) : DetailUiState
    data class Error(val message: String?) : DetailUiState
}

@HiltViewModel
internal class DetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getPhotoDetailUseCase: GetPhotoDetailUseCase,
    private val likePhotoUseCase: LikePhotoUseCase,
    private val unlikePhotoUseCase: UnlikePhotoUseCase,
    observeIsLikedUseCase: ObserveIsLikedUseCase
) : ViewModel() {

    private val photoId: String = checkNotNull(savedStateHandle[DetailActivity.EXTRA_PHOTO_ID]) {
        "DetailActivity must be started with EXTRA_PHOTO_ID"
    }

    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    val isLiked: StateFlow<Boolean> = observeIsLikedUseCase(photoId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    private val _likeInFlight = MutableStateFlow(false)
    val likeInFlight: StateFlow<Boolean> = _likeInFlight.asStateFlow()

    init {
        load()
    }

    fun retry() {
        load()
    }

    fun toggleLike() {
        val current = _uiState.value as? DetailUiState.Success ?: return
        if (_likeInFlight.value) return

        viewModelScope.launch {
            _likeInFlight.value = true
            try {
                if (isLiked.value) {
                    unlikePhotoUseCase(current.photo.id)
                } else {
                    likePhotoUseCase(current.photo)
                }
            } catch (_: Exception) {
                // Swallow for now; UI keeps prior state since DB flow drives isLiked
            } finally {
                _likeInFlight.value = false
            }
        }
    }

    private fun load() {
        _uiState.value = DetailUiState.Loading
        viewModelScope.launch {
            _uiState.value = try {
                DetailUiState.Success(getPhotoDetailUseCase(photoId))
            } catch (e: Exception) {
                DetailUiState.Error(e.message)
            }
        }
    }
}