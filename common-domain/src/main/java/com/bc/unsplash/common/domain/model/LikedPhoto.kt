package com.bc.unsplash.common.domain.model

data class LikedPhoto(
    val id: String,
    val width: Int,
    val height: Int,
    val localImagePath: String,
    val regularUrl: String,
    val description: String?,
    val userName: String,
    val likedAt: Long
)