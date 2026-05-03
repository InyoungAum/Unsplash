package com.bc.unsplash.common.domain.model

data class PhotoDetail(
    val id: String,
    val width: Int,
    val height: Int,
    val description: String?,
    val views: Int,
    val downloads: Int,
    val likes: Int,
    val urls: PhotoDetailUrls,
    val user: PhotoDetailUser,
    val exif: PhotoExif?,
    val location: PhotoLocation?,
    val tags: List<String>
)

data class PhotoDetailUrls(
    val raw: String,
    val full: String,
    val regular: String,
    val small: String,
    val thumb: String
)

data class PhotoDetailUser(
    val id: String,
    val username: String,
    val name: String,
    val profileImageUrl: String?
)

data class PhotoExif(
    val make: String?,
    val model: String?,
    val exposureTime: String?,
    val aperture: String?,
    val focalLength: String?,
    val iso: Int?
)

data class PhotoLocation(
    val name: String?,
    val city: String?,
    val country: String?,
    val latitude: Double?,
    val longitude: Double?
)