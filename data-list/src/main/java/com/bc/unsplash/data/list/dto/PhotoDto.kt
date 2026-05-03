package com.bc.unsplash.data.list.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class PhotoDto(
    val id: String,
    val width: Int,
    val height: Int,
    val urls: PhotoUrlsDto,
    val user: PhotoUserDto
)

@Serializable
internal data class PhotoUrlsDto(
    val raw: String,
    val full: String,
    val regular: String,
    val small: String,
    val thumb: String
)

@Serializable
internal data class PhotoUserDto(
    val id: String,
    val username: String,
    val name: String,
    @SerialName("profile_image") val profileImage: ProfileImageDto? = null
)

@Serializable
internal data class ProfileImageDto(
    val small: String? = null,
    val medium: String? = null,
    val large: String? = null
)