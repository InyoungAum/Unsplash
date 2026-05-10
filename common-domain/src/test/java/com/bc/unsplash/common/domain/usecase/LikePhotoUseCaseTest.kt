package com.bc.unsplash.common.domain.usecase

import com.bc.unsplash.common.domain.model.PhotoDetail
import com.bc.unsplash.common.domain.model.PhotoDetailUrls
import com.bc.unsplash.common.domain.model.PhotoDetailUser
import com.bc.unsplash.common.domain.repository.LikedPhotoRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test
import java.io.IOException

class LikePhotoUseCaseTest {

    @Test
    fun `success delegates to repository`() = runTest {
        val repository = mockk<LikedPhotoRepository>(relaxed = true)
        val useCase = LikePhotoUseCase(repository)
        val detail = photoDetail("p1")

        useCase(detail)

        coVerify(exactly = 1) { repository.like(detail) }
    }

    @Test
    fun `failure propagates repository exception`() = runTest {
        val repository = mockk<LikedPhotoRepository> {
            coEvery { like(any()) } throws IOException("disk")
        }
        val useCase = LikePhotoUseCase(repository)

        try {
            useCase(photoDetail("p1"))
            fail("expected IOException")
        } catch (e: IOException) {
            assertTrue(true)
        }
    }

    private fun photoDetail(id: String) = PhotoDetail(
        id = id,
        width = 100,
        height = 100,
        description = null,
        views = 0,
        downloads = 0,
        likes = 0,
        urls = PhotoDetailUrls("r", "f", "reg", "s", "t"),
        user = PhotoDetailUser("u1", "user", "User", null),
        exif = null,
        location = null,
        tags = emptyList()
    )
}