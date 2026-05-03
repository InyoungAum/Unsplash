package com.bc.unsplash.common.data.db

import androidx.room.PrimaryKey
import com.bc.unsplash.core.data.Entity

@androidx.room.Entity(tableName = "liked_photos")
data class LikedPhotoEntity(
    @PrimaryKey val id: String,
    val width: Int,
    val height: Int,
    val description: String?,
    val views: Int,
    val downloads: Int,
    val likes: Int,
    val localImagePath: String,
    val rawUrl: String,
    val fullUrl: String,
    val regularUrl: String,
    val smallUrl: String,
    val thumbUrl: String,
    val userId: String,
    val username: String,
    val userDisplayName: String,
    val userProfileImageUrl: String?,
    val exifMake: String?,
    val exifModel: String?,
    val exifExposureTime: String?,
    val exifAperture: String?,
    val exifFocalLength: String?,
    val exifIso: Int?,
    val locationName: String?,
    val locationCity: String?,
    val locationCountry: String?,
    val locationLatitude: Double?,
    val locationLongitude: Double?,
    val tags: List<String>,
    val likedAt: Long
) : Entity