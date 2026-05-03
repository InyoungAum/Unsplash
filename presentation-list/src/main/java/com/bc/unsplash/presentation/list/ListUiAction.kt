package com.bc.unsplash.presentation.list

internal sealed interface ListUiAction {
    data class PhotoClick(val id: String) : ListUiAction
    data object LikedListClick : ListUiAction
}