package com.bc.unsplash.presentation.list

internal sealed interface LikedListUiAction {
    data object Back : LikedListUiAction
    data class PhotoClick(val id: String) : LikedListUiAction
}