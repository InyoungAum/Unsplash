package com.bc.unsplash.common.data.repository

import com.bc.unsplash.common.data.api.UnsplashDownloadApi
import com.bc.unsplash.common.data.db.LikedPhotoDao
import com.bc.unsplash.common.data.image.ImageDownloader
import com.bc.unsplash.common.data.mapper.toLikedEntity
import com.bc.unsplash.common.data.mapper.toLikedPhoto
import com.bc.unsplash.common.data.mapper.toPhotoDetail
import com.bc.unsplash.common.domain.model.LikedPhoto
import com.bc.unsplash.common.domain.model.PhotoDetail
import com.bc.unsplash.common.domain.repository.LikedPhotoRepository
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

internal class LikedPhotoRepositoryImpl @Inject constructor(
    private val downloadApi: UnsplashDownloadApi,
    private val dao: LikedPhotoDao,
    private val imageDownloader: ImageDownloader
) : LikedPhotoRepository {

    override suspend fun like(detail: PhotoDetail) {
        val downloadUrl = downloadApi.getDownloadLink(detail.id).url
        val localPath = imageDownloader.download(downloadUrl, detail.id)
        try {
            withContext(NonCancellable) {
                dao.insert(
                    detail.toLikedEntity(
                        localImagePath = localPath,
                        likedAt = System.currentTimeMillis()
                    )
                )
            }
        } catch (t: Throwable) {
            imageDownloader.delete(localPath)
            throw t
        }
    }

    override suspend fun unlike(id: String) {
        dao.findById(id)?.let { imageDownloader.delete(it.localImagePath) }
        dao.deleteById(id)
    }

    override suspend fun getLikedDetail(id: String): PhotoDetail? =
        dao.findById(id)?.toPhotoDetail()

    override fun observeIsLiked(id: String): Flow<Boolean> = dao.observeExists(id)

    override fun observeLikedPhotos(): Flow<List<LikedPhoto>> =
        dao.observeAll().map { list -> list.map { it.toLikedPhoto() } }

    override fun observeLikedIds(): Flow<Set<String>> =
        dao.observeAllIds().map { it.toSet() }
}