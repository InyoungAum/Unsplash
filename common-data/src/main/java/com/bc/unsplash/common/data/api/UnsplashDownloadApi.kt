package com.bc.unsplash.common.data.api

import com.bc.unsplash.common.data.dto.DownloadLinkDto
import retrofit2.http.GET
import retrofit2.http.Path

internal interface UnsplashDownloadApi {

    @GET("photos/{id}/download")
    suspend fun getDownloadLink(@Path("id") id: String): DownloadLinkDto
}