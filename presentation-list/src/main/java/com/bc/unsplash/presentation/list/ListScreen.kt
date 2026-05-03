package com.bc.unsplash.presentation.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import coil3.compose.AsyncImage
import com.bc.unsplash.domain.list.model.Photo

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun ListScreen(
    onPhotoClick: (String) -> Unit,
    onLikedListClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ListViewModel = hiltViewModel()
) {
    val photos: LazyPagingItems<Photo> = viewModel.photos.collectAsLazyPagingItems()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Photos") },
                actions = {
                    IconButton(onClick = onLikedListClick) {
                        Icon(
                            imageVector = Icons.Filled.Favorite,
                            contentDescription = "Liked photos"
                        )
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            items(
                count = photos.itemCount,
                key = photos.itemKey { it.id }
            ) { index ->
                val photo = photos[index] ?: return@items
                PhotoItem(photo = photo, onClick = { onPhotoClick(photo.id) })
            }

            when (val appendState = photos.loadState.append) {
                is LoadState.Loading -> item { LoadingItem() }
                is LoadState.Error -> item { ErrorItem(message = appendState.error.message) }
                else -> Unit
            }

            when (val refreshState = photos.loadState.refresh) {
                is LoadState.Loading -> item { LoadingItem() }
                is LoadState.Error -> item { ErrorItem(message = refreshState.error.message) }
                else -> Unit
            }
        }
    }
}

@Composable
private fun PhotoItem(photo: Photo, onClick: () -> Unit) {
    val ratio = (photo.width.toFloat() / photo.height.toFloat()).coerceAtLeast(0.1f)
    AsyncImage(
        model = photo.urls.regular,
        contentDescription = photo.user.name,
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(ratio)
            .clickable(onClick = onClick)
    )
}

@Composable
private fun LoadingItem() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
private fun ErrorItem(message: String?) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(text = message ?: "Failed to load")
    }
}