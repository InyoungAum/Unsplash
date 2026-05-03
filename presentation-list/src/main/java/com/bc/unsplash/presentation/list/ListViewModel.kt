package com.bc.unsplash.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.bc.unsplash.domain.list.model.Photo
import com.bc.unsplash.domain.list.usecase.GetPhotosUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

@HiltViewModel
internal class ListViewModel @Inject constructor(
    getPhotosUseCase: GetPhotosUseCase
) : ViewModel() {

    val photos: Flow<PagingData<Photo>> = getPhotosUseCase()
        .cachedIn(viewModelScope)
}