package com.bc.unsplash.data.list.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.bc.unsplash.data.list.api.UnsplashApi
import com.bc.unsplash.data.list.mapper.toDomain
import com.bc.unsplash.domain.list.model.Photo
import retrofit2.HttpException
import java.io.IOException

internal class PhotoPagingSource(
    private val api: UnsplashApi
) : PagingSource<Int, Photo>() {

    override fun getRefreshKey(state: PagingState<Int, Photo>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            val anchorPage = state.closestPageToPosition(anchorPosition)
            anchorPage?.prevKey?.plus(1) ?: anchorPage?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Photo> {
        val page = params.key ?: STARTING_PAGE
        return try {
            val response = api.getPhotos(page = page, perPage = params.loadSize)
            val photos = response.map { it.toDomain() }
            LoadResult.Page(
                data = photos,
                prevKey = if (page == STARTING_PAGE) null else page - 1,
                nextKey = if (photos.isEmpty()) null else page + 1
            )
        } catch (e: IOException) {
            LoadResult.Error(e)
        } catch (e: HttpException) {
            LoadResult.Error(e)
        }
    }

    private companion object {
        const val STARTING_PAGE = 1
    }
}