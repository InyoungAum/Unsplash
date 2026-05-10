package com.bc.unsplash.common.domain.usecase

import com.bc.unsplash.common.domain.repository.LikedPhotoRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test
import java.io.IOException

class UnlikePhotoUseCaseTest {

    @Test
    fun `success delegates to repository`() = runTest {
        val repository = mockk<LikedPhotoRepository>(relaxed = true)
        val useCase = UnlikePhotoUseCase(repository)

        useCase("p1")

        coVerify(exactly = 1) { repository.unlike("p1") }
    }

    @Test
    fun `failure propagates repository exception`() = runTest {
        val repository = mockk<LikedPhotoRepository> {
            coEvery { unlike(any()) } throws IOException("disk")
        }
        val useCase = UnlikePhotoUseCase(repository)

        try {
            useCase("p1")
            fail("expected IOException")
        } catch (e: IOException) {
            assertTrue(true)
        }
    }
}