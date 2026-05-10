package com.bc.unsplash.presentation.list

import app.cash.turbine.test
import com.bc.unsplash.common.domain.model.LikedPhoto
import com.bc.unsplash.common.domain.repository.LikedPhotoRepository
import com.bc.unsplash.common.domain.usecase.ObserveLikedPhotosUseCase
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class LikedListViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `success exposes liked photos from use case`() = runTest {
        val photo = LikedPhoto(
            id = "p1",
            width = 100,
            height = 100,
            localImagePath = "/tmp/p1",
            regularUrl = "https://example.com/p1",
            description = null,
            userName = "User",
            likedAt = 0L
        )
        val source = MutableStateFlow(listOf(photo))
        val repository = mockk<LikedPhotoRepository> {
            every { observeLikedPhotos() } returns source
        }
        val viewModel = LikedListViewModel(ObserveLikedPhotosUseCase(repository))

        viewModel.likedPhotos.test {
            var latest = awaitItem()
            while (latest.isEmpty()) latest = awaitItem()
            assertEquals(listOf(photo), latest)
            cancelAndIgnoreRemainingEvents()
        }
    }
}