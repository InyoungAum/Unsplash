package com.bc.unsplash.common.data.mapper

import com.bc.unsplash.common.data.db.LikedPhotoEntity
import com.bc.unsplash.common.domain.model.LikedPhoto
import com.bc.unsplash.common.domain.model.PhotoDetail

internal fun PhotoDetail.toLikedEntity(localImagePath: String, likedAt: Long): LikedPhotoEntity =
    LikedPhotoEntity(
        id = id,
        width = width,
        height = height,
        description = description,
        views = views,
        downloads = downloads,
        likes = likes,
        localImagePath = localImagePath,
        rawUrl = urls.raw,
        fullUrl = urls.full,
        regularUrl = urls.regular,
        smallUrl = urls.small,
        thumbUrl = urls.thumb,
        userId = user.id,
        username = user.username,
        userDisplayName = user.name,
        userProfileImageUrl = user.profileImageUrl,
        exifMake = exif?.make,
        exifModel = exif?.model,
        exifExposureTime = exif?.exposureTime,
        exifAperture = exif?.aperture,
        exifFocalLength = exif?.focalLength,
        exifIso = exif?.iso,
        locationName = location?.name,
        locationCity = location?.city,
        locationCountry = location?.country,
        locationLatitude = location?.latitude,
        locationLongitude = location?.longitude,
        tags = tags,
        likedAt = likedAt
    )

internal fun LikedPhotoEntity.toLikedPhoto(): LikedPhoto = LikedPhoto(
    id = id,
    width = width,
    height = height,
    localImagePath = localImagePath,
    regularUrl = regularUrl,
    description = description,
    userName = userDisplayName,
    likedAt = likedAt
)