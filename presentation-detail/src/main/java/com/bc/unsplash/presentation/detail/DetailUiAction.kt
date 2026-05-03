package com.bc.unsplash.presentation.detail

internal sealed interface DetailUiAction {
    data object Back : DetailUiAction
    data object ToggleLike : DetailUiAction
    data object Retry : DetailUiAction
}