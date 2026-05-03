package com.bc.unsplash.common.presentation.model

data class PhotoListItemUiModel(
    val id: String,
    val imageModel: Any,
    val width: Int,
    val height: Int,
    val description: String?,
    val authorName: String,
    val isLiked: Boolean
)