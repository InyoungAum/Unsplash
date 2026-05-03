package com.bc.unsplash.presentation.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bc.unsplash.domain.detail.model.PhotoDetail
import com.bc.unsplash.domain.detail.usecase.GetPhotoDetailUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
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
    private val getPhotoDetailUseCase: GetPhotoDetailUseCase
) : ViewModel() {

    private val photoId: String = checkNotNull(savedStateHandle[DetailActivity.EXTRA_PHOTO_ID]) {
        "DetailActivity must be started with EXTRA_PHOTO_ID"
    }

    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    private val _isLiked = MutableStateFlow(false)
    val isLiked: StateFlow<Boolean> = _isLiked.asStateFlow()

    init {
        load()
    }

    fun retry() {
        load()
    }

    fun toggleLike() {
        _isLiked.value = !_isLiked.value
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