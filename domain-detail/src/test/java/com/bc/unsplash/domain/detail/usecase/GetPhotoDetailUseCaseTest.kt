package com.bc.unsplash.domain.detail.usecase

import com.bc.unsplash.common.domain.model.PhotoDetail
import com.bc.unsplash.common.domain.model.PhotoDetailUrls
import com.bc.unsplash.common.domain.model.PhotoDetailUser
import com.bc.unsplash.common.domain.repository.LikedPhotoRepository
import com.bc.unsplash.domain.detail.repository.PhotoDetailRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test
import java.io.IOException

class GetPhotoDetailUseCaseTest {

    @Test
    fun `success returns remote detail`() = runTest {
        val expected = photoDetail("p1")
        val remote = mockk<PhotoDetailRepository> {
            coEvery { getPhotoDetail("p1") } returns expected
        }
        val liked = mockk<LikedPhotoRepository> {
            coEvery { getLikedDetail(any()) } returns null
        }
        val useCase = GetPhotoDetailUseCase(remote, liked)

        val actual = useCase("p1")

        assertEquals(expected, actual)
    }

    @Test
    fun `failure rethrows when remote fails and no cache`() = runTest {
        val remote = mockk<PhotoDetailRepository> {
            coEvery { getPhotoDetail(any()) } throws IOException("network")
        }
        val liked = mockk<LikedPhotoRepository> {
            coEvery { getLikedDetail(any()) } returns null
        }
        val useCase = GetPhotoDetailUseCase(remote, liked)

        try {
            useCase("p1")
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