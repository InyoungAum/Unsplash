package com.bc.unsplash.common.presentation.mapper

import com.bc.unsplash.common.domain.model.LikedPhoto
import com.bc.unsplash.common.presentation.model.PhotoListItemUiModel
import java.io.File

fun LikedPhoto.toListItem(): PhotoListItemUiModel = PhotoListItemUiModel(
    id = id,
    imageModel = File(localImagePath),
    width = width,
    height = height,
    description = description,
    authorName = userName,
    isLiked = true
)