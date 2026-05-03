package com.bc.unsplash.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bc.unsplash.common.domain.model.LikedPhoto
import com.bc.unsplash.common.domain.usecase.ObserveLikedPhotosUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

internal sealed interface LikedListUiAction {
    data object Back : LikedListUiAction
    data class PhotoClick(val id: String) : LikedListUiAction
}

@HiltViewModel
internal class LikedListViewModel @Inject constructor(
    observeLikedPhotosUseCase: ObserveLikedPhotosUseCase
) : ViewModel() {

    val likedPhotos: StateFlow<List<LikedPhoto>> = observeLikedPhotosUseCase()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
}