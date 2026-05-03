package com.bc.unsplash.data.detail.mapper

import com.bc.unsplash.common.domain.model.PhotoDetail
import com.bc.unsplash.common.domain.model.PhotoDetailUrls
import com.bc.unsplash.common.domain.model.PhotoDetailUser
import com.bc.unsplash.common.domain.model.PhotoExif
import com.bc.unsplash.common.domain.model.PhotoLocation
import com.bc.unsplash.data.detail.dto.PhotoDetailDto
import com.bc.unsplash.data.detail.dto.PhotoDetailUrlsDto
import com.bc.unsplash.data.detail.dto.PhotoDetailUserDto
import com.bc.unsplash.data.detail.dto.PhotoExifDto
import com.bc.unsplash.data.detail.dto.PhotoLocationDto

internal fun PhotoDetailDto.toDomain(): PhotoDetail = PhotoDetail(
    id = id,
    width = width,
    height = height,
    description = description ?: altDescription,
    views = views,
    downloads = downloads,
    likes = likes,
    urls = urls.toDomain(),
    user = user.toDomain(),
    exif = exif?.toDomain(),
    location = location?.toDomain(),
    tags = tags.map { it.title }
)

internal fun PhotoDetailUrlsDto.toDomain(): PhotoDetailUrls = PhotoDetailUrls(
    raw = raw,
    full = full,
    regular = regular,
    small = small,
    thumb = thumb
)

internal fun PhotoDetailUserDto.toDomain(): PhotoDetailUser = PhotoDetailUser(
    id = id,
    username = username,
    name = name,
    profileImageUrl = profileImage?.medium ?: profileImage?.small ?: profileImage?.large
)

internal fun PhotoExifDto.toDomain(): PhotoExif = PhotoExif(
    make = make,
    model = model,
    exposureTime = exposureTime,
    aperture = aperture,
    focalLength = focalLength,
    iso = iso
)

internal fun PhotoLocationDto.toDomain(): PhotoLocation = PhotoLocation(
    name = name,
    city = city,
    country = country,
    latitude = position?.latitude,
    longitude = position?.longitude
)