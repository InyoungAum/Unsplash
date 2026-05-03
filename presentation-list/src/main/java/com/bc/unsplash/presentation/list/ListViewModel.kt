package com.bc.unsplash.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.bc.unsplash.common.domain.usecase.ObserveLikedIdsUseCase
import com.bc.unsplash.domain.list.model.Photo
import com.bc.unsplash.domain.list.usecase.GetPhotosUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

internal sealed interface ListUiAction {
    data class PhotoClick(val id: String) : ListUiAction
    data object LikedListClick : ListUiAction
}

@HiltViewModel
internal class ListViewModel @Inject constructor(
    getPhotosUseCase: GetPhotosUseCase,
    observeLikedIdsUseCase: ObserveLikedIdsUseCase
) : ViewModel() {

    val photos: Flow<PagingData<Photo>> = getPhotosUseCase()
        .cachedIn(viewModelScope)

    val likedIds: StateFlow<Set<String>> = observeLikedIdsUseCase()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptySet())
}