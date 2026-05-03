package com.bc.unsplash.data.detail.dto

import com.bc.unsplash.core.data.Dto
import kotlinx.serialization.Serializable

@Serializable
data class DownloadLinkDto(
    val url: String
) : Dto