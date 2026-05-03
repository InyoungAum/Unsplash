package com.bc.unsplash.data.list.dto

import com.bc.unsplash.core.data.Dto
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class PhotoDto(
    val id: String,
    val width: Int,
    val height: Int,
    val description: String? = null,
    @SerialName("alt_description") val altDescription: String? = null,
    val urls: PhotoUrlsDto,
    val user: PhotoUserDto
) : Dto

@Serializable
data class PhotoUrlsDto(
    val raw: String,
    val full: String,
    val regular: String,
    val small: String,
    val thumb: String
) : Dto

@Serializable
data class PhotoUserDto(
    val id: String,
    val username: String,
    val name: String,
    @SerialName("profile_image") val profileImage: ProfileImageDto? = null
) : Dto

@Serializable
data class ProfileImageDto(
    val small: String? = null,
    val medium: String? = null,
    val large: String? = null
) : Dto