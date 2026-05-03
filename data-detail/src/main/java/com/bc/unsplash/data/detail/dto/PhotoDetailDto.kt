package com.bc.unsplash.data.detail.dto

import com.bc.unsplash.core.data.Dto
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PhotoDetailDto(
    val id: String,
    val width: Int,
    val height: Int,
    val description: String? = null,
    @SerialName("alt_description") val altDescription: String? = null,
    val views: Int = 0,
    val downloads: Int = 0,
    val likes: Int = 0,
    val urls: PhotoDetailUrlsDto,
    val user: PhotoDetailUserDto,
    val exif: PhotoExifDto? = null,
    val location: PhotoLocationDto? = null,
    val tags: List<PhotoTagDto> = emptyList()
) : Dto

@Serializable
data class PhotoDetailUrlsDto(
    val raw: String,
    val full: String,
    val regular: String,
    val small: String,
    val thumb: String
) : Dto

@Serializable
data class PhotoDetailUserDto(
    val id: String,
    val username: String,
    val name: String,
    @SerialName("profile_image") val profileImage: PhotoDetailProfileImageDto? = null
) : Dto

@Serializable
data class PhotoDetailProfileImageDto(
    val small: String? = null,
    val medium: String? = null,
    val large: String? = null
) : Dto

@Serializable
data class PhotoExifDto(
    val make: String? = null,
    val model: String? = null,
    @SerialName("exposure_time") val exposureTime: String? = null,
    val aperture: String? = null,
    @SerialName("focal_length") val focalLength: String? = null,
    val iso: Int? = null
) : Dto

@Serializable
data class PhotoLocationDto(
    val name: String? = null,
    val city: String? = null,
    val country: String? = null,
    val position: PhotoPositionDto? = null
) : Dto

@Serializable
data class PhotoPositionDto(
    val latitude: Double? = null,
    val longitude: Double? = null
) : Dto

@Serializable
data class PhotoTagDto(
    val title: String
) : Dto