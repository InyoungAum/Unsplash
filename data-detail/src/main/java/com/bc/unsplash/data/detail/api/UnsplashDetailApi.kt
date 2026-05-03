package com.bc.unsplash.data.detail.api

import com.bc.unsplash.data.detail.dto.PhotoDetailDto
import retrofit2.http.GET
import retrofit2.http.Path

internal interface UnsplashDetailApi {

    @GET("photos/{id}")
    suspend fun getPhotoDetail(@Path("id") id: String): PhotoDetailDto
}