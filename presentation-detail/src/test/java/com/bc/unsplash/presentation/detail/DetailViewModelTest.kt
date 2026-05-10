package com.bc.unsplash.presentation.detail

import androidx.lifecycle.SavedStateHandle
import app.cash.turbine.test
import com.bc.unsplash.common.domain.error.DomainError
import com.bc.unsplash.common.domain.model.PhotoDetail
import com.bc.unsplash.common.domain.model.PhotoDetailUrls
import com.bc.unsplash.common.domain.model.PhotoDetailUser
import com.bc.unsplash.common.domain.repository.LikedPhotoRepository
import com.bc.unsplash.common.domain.usecase.LikePhotoUseCase
import com.bc.unsplash.common.domain.usecase.ObserveIsLikedUseCase
import com.bc.unsplash.common.domain.usecase.UnlikePhotoUseCase
import com.bc.unsplash.domain.detail.repository.PhotoDetailRepository
import com.bc.unsplash.domain.detail.usecase.GetPhotoDetailUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import java.io.IOException

@OptIn(ExperimentalCoroutinesApi::class)
class DetailViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `load success exposes Success content`() = runTest {
        val detail = photoDetail("p1")
        val viewModel = createViewModel(
            photoDetailRepo = mockk {
                coEvery { getPhotoDetail("p1") } returns detail
            }
        )

        viewModel.uiState.test {
            val state = awaitUntil { it.content is DetailUiState.Content.Success }
            assertEquals(detail, (state.content as DetailUiState.Content.Success).photo)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `load failure exposes Error content with mapped DomainError`() = runTest {
        val viewModel = createViewModel(
            photoDetailRepo = mockk {
                coEvery { getPhotoDetail(any()) } throws IOException("net")
            }
        )

        viewModel.uiState.test {
            val state = awaitUntil { it.content is DetailUiState.Content.Error }
            assertEquals(
                DomainError.Network,
                (state.content as DetailUiState.Content.Error).error
            )
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `toggleLike success calls like repository`() = runTest {
        val detail = photoDetail("p1")
        val likedRepo = mockk<LikedPhotoRepository>(relaxed = true) {
            every { observeIsLiked(any()) } returns MutableStateFlow(false)
        }
        val viewModel = createViewModel(
            photoDetailRepo = mockk {
                coEvery { getPhotoDetail("p1") } returns detail
            },
            likedRepo = likedRepo
        )

        viewModel.uiState.test {
            awaitUntil { it.content is DetailUiState.Content.Success }
            cancelAndIgnoreRemainingEvents()
        }

        viewModel.toggleLike()

        coVerify(exactly = 1) { likedRepo.like(detail) }
    }

    @Test
    fun `toggleLike failure emits NetworkError event`() = runTest {
        val detail = photoDetail("p1")
        val likedRepo = mockk<LikedPhotoRepository> {
            every { observeIsLiked(any()) } returns MutableStateFlow(false)
            coEvery { like(any()) } throws IOException("net")
        }
        val viewModel = createViewModel(
            photoDetailRepo = mockk {
                coEvery { getPhotoDetail("p1") } returns detail
            },
            likedRepo = likedRepo
        )

        viewModel.uiState.test {
            awaitUntil { it.content is DetailUiState.Content.Success }
            cancelAndIgnoreRemainingEvents()
        }

        viewModel.events.test {
            viewModel.toggleLike()
            assertEquals(DetailUiEvent.NetworkError, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    private fun createViewModel(
        photoDetailRepo: PhotoDetailRepository,
        likedRepo: LikedPhotoRepository = defaultLikedRepo()
    ): DetailViewModel = DetailViewModel(
        savedStateHandle = SavedStateHandle(mapOf(DETAIL_ARG_PHOTO_ID to "p1")),
        getPhotoDetailUseCase = GetPhotoDetailUseCase(photoDetailRepo, likedRepo),
        likePhotoUseCase = LikePhotoUseCase(likedRepo),
        unlikePhotoUseCase = UnlikePhotoUseCase(likedRepo),
        observeIsLikedUseCase = ObserveIsLikedUseCase(likedRepo)
    )

    private fun defaultLikedRepo(): LikedPhotoRepository = mockk(relaxed = true) {
        every { observeIsLiked(any()) } returns emptyFlow()
        coEvery { getLikedDetail(any()) } returns null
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

private suspend fun <T> app.cash.turbine.ReceiveTurbine<T>.awaitUntil(
    predicate: (T) -> Boolean
): T {
    while (true) {
        val item = awaitItem()
        if (predicate(item)) return item
    }
}