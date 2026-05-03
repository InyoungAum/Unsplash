package com.bc.unsplash.data.list.mapper

import com.bc.unsplash.data.list.dto.PhotoDto
import com.bc.unsplash.data.list.dto.PhotoUrlsDto
import com.bc.unsplash.data.list.dto.PhotoUserDto
import com.bc.unsplash.domain.list.model.Photo
import com.bc.unsplash.domain.list.model.PhotoUrls
import com.bc.unsplash.domain.list.model.PhotoUser

internal fun PhotoDto.toDomain(): Photo = Photo(
    id = id,
    width = width,
    height = height,
    description = description ?: altDescription,
    urls = urls.toDomain(),
    user = user.toDomain()
)

internal fun PhotoUrlsDto.toDomain(): PhotoUrls = PhotoUrls(
    raw = raw,
    full = full,
    regular = regular,
    small = small,
    thumb = thumb
)

internal fun PhotoUserDto.toDomain(): PhotoUser = PhotoUser(
    id = id,
    username = username,
    name = name,
    profileImageUrl = profileImage?.medium ?: profileImage?.small ?: profileImage?.large
)