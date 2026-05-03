package com.bc.unsplash.common.data.mapper

import com.bc.unsplash.common.data.db.LikedPhotoEntity
import com.bc.unsplash.common.domain.model.LikedPhoto
import com.bc.unsplash.common.domain.model.PhotoDetail
import com.bc.unsplash.common.domain.model.PhotoDetailUrls
import com.bc.unsplash.common.domain.model.PhotoDetailUser
import com.bc.unsplash.common.domain.model.PhotoExif
import com.bc.unsplash.common.domain.model.PhotoLocation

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

internal fun LikedPhotoEntity.toPhotoDetail(): PhotoDetail = PhotoDetail(
    id = id,
    width = width,
    height = height,
    description = description,
    views = views,
    downloads = downloads,
    likes = likes,
    urls = PhotoDetailUrls(
        raw = rawUrl,
        full = fullUrl,
        regular = regularUrl,
        small = smallUrl,
        thumb = thumbUrl
    ),
    user = PhotoDetailUser(
        id = userId,
        username = username,
        name = userDisplayName,
        profileImageUrl = userProfileImageUrl
    ),
    exif = takeIf { hasExif() }?.let {
        PhotoExif(
            make = exifMake,
            model = exifModel,
            exposureTime = exifExposureTime,
            aperture = exifAperture,
            focalLength = exifFocalLength,
            iso = exifIso
        )
    },
    location = takeIf { hasLocation() }?.let {
        PhotoLocation(
            name = locationName,
            city = locationCity,
            country = locationCountry,
            latitude = locationLatitude,
            longitude = locationLongitude
        )
    },
    tags = tags
)

private fun LikedPhotoEntity.hasExif(): Boolean =
    exifMake != null || exifModel != null || exifExposureTime != null ||
        exifAperture != null || exifFocalLength != null || exifIso != null

private fun LikedPhotoEntity.hasLocation(): Boolean =
    locationName != null || locationCity != null || locationCountry != null ||
        locationLatitude != null || locationLongitude != null