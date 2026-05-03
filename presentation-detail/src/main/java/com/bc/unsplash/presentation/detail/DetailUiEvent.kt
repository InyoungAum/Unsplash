package com.bc.unsplash.presentation.detail

internal sealed interface DetailUiEvent {
    data object NetworkError : DetailUiEvent
}