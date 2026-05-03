package com.bc.unsplash.data.list.api

import com.bc.unsplash.data.list.dto.PhotoDto
import retrofit2.http.GET
import retrofit2.http.Query

internal interface UnsplashApi {

    @GET("photos")
    suspend fun getPhotos(
        @Query("page") page: Int,
        @Query("per_page") perPage: Int
    ): List<PhotoDto>
}