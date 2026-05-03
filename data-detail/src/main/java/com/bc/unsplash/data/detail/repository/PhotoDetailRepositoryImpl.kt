package com.bc.unsplash.data.detail.repository

import com.bc.unsplash.data.detail.api.UnsplashDetailApi
import com.bc.unsplash.data.detail.db.LikedPhotoDao
import com.bc.unsplash.data.detail.image.ImageDownloader
import com.bc.unsplash.data.detail.mapper.toDomain
import com.bc.unsplash.data.detail.mapper.toLikedEntity
import com.bc.unsplash.domain.detail.model.PhotoDetail
import com.bc.unsplash.domain.detail.repository.PhotoDetailRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

internal class PhotoDetailRepositoryImpl @Inject constructor(
    private val api: UnsplashDetailApi,
    private val dao: LikedPhotoDao,
    private val imageDownloader: ImageDownloader
) : PhotoDetailRepository {

    override suspend fun getPhotoDetail(id: String): PhotoDetail =
        api.getPhotoDetail(id).toDomain()

    override suspend fun likePhoto(detail: PhotoDetail) {
        val downloadUrl = api.getDownloadLink(detail.id).url
        val localPath = imageDownloader.download(downloadUrl, detail.id)
        dao.insert(detail.toLikedEntity(localImagePath = localPath, likedAt = System.currentTimeMillis()))
    }

    override suspend fun unlikePhoto(id: String) {
        dao.findById(id)?.let { imageDownloader.delete(it.localImagePath) }
        dao.deleteById(id)
    }

    override fun observeIsLiked(id: String): Flow<Boolean> = dao.observeExists(id)
}