package com.bc.unsplash.domain.list.model

data class Photo(
    val id: String,
    val width: Int,
    val height: Int,
    val description: String?,
    val urls: PhotoUrls,
    val user: PhotoUser
)

data class PhotoUrls(
    val raw: String,
    val full: String,
    val regular: String,
    val small: String,
    val thumb: String
)

data class PhotoUser(
    val id: String,
    val username: String,
    val name: String,
    val profileImageUrl: String?
)