package com.bc.unsplash.presentation.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bc.unsplash.common.domain.model.PhotoDetail
import com.bc.unsplash.common.domain.usecase.LikePhotoUseCase
import com.bc.unsplash.common.domain.usecase.ObserveIsLikedUseCase
import com.bc.unsplash.common.domain.usecase.UnlikePhotoUseCase
import com.bc.unsplash.domain.detail.usecase.GetPhotoDetailUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.io.IOException
import javax.inject.Inject

internal data class DetailUiState(
    val content: Content = Content.Loading,
    val isLiked: Boolean = false,
    val likeInFlight: Boolean = false
) {
    sealed interface Content {
        data object Loading : Content
        data class Success(val photo: PhotoDetail) : Content
        data class Error(val message: String?) : Content
    }
}

internal sealed interface DetailUiEvent {
    data object NetworkError : DetailUiEvent
}

internal sealed interface DetailUiAction {
    data object Back : DetailUiAction
    data object ToggleLike : DetailUiAction
    data object Retry : DetailUiAction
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

    private val _content = MutableStateFlow<DetailUiState.Content>(DetailUiState.Content.Loading)
    private val _likeInFlight = MutableStateFlow(false)
    private val isLikedFlow: StateFlow<Boolean> = observeIsLikedUseCase(photoId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    val uiState: StateFlow<DetailUiState> = combine(
        _content, isLikedFlow, _likeInFlight
    ) { content, isLiked, inFlight ->
        DetailUiState(content = content, isLiked = isLiked, likeInFlight = inFlight)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), DetailUiState())

    private val _events = Channel<DetailUiEvent>(Channel.BUFFERED)
    val events: Flow<DetailUiEvent> = _events.receiveAsFlow()

    init {
        load()
    }

    fun retry() {
        load()
    }

    fun toggleLike() {
        val current = _content.value as? DetailUiState.Content.Success ?: return
        if (_likeInFlight.value) return

        viewModelScope.launch {
            _likeInFlight.value = true
            try {
                if (isLikedFlow.value) {
                    unlikePhotoUseCase(current.photo.id)
                } else {
                    likePhotoUseCase(current.photo)
                }
            } catch (_: IOException) {
                _events.send(DetailUiEvent.NetworkError)
            } catch (_: Exception) {
                // Other errors silently ignored; DB flow keeps isLiked correct
            } finally {
                _likeInFlight.value = false
            }
        }
    }

    private fun load() {
        _content.value = DetailUiState.Content.Loading
        viewModelScope.launch {
            _content.value = try {
                DetailUiState.Content.Success(getPhotoDetailUseCase(photoId))
            } catch (e: Exception) {
                DetailUiState.Content.Error(e.message)
            }
        }
    }
}