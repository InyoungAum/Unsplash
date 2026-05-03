package com.bc.unsplash.presentation.list

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import com.bc.unsplash.common.domain.error.toDomainError
import com.bc.unsplash.common.presentation.R
import com.bc.unsplash.common.presentation.component.PhotoListItem
import com.bc.unsplash.common.presentation.error.domainErrorText
import com.bc.unsplash.common.presentation.model.PhotoListItemUiModel
import com.bc.unsplash.domain.list.model.Photo

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun ListScreen(
    onAction: (ListUiAction) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ListViewModel = hiltViewModel()
) {
    val photos: LazyPagingItems<Photo> = viewModel.photos.collectAsLazyPagingItems()
    val likedIds by viewModel.likedIds.collectAsStateWithLifecycle()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.list_title)) },
                actions = {
                    IconButton(onClick = { onAction(ListUiAction.LikedListClick) }) {
                        Icon(
                            imageVector = Icons.Filled.Favorite,
                            contentDescription = stringResource(R.string.cd_liked_photos)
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
                PhotoListItem(
                    item = photo.toListItem(isLiked = photo.id in likedIds),
                    onClick = { onAction(ListUiAction.PhotoClick(photo.id)) }
                )
            }

            when (val appendState = photos.loadState.append) {
                is LoadState.Loading -> item { LoadingItem() }
                is LoadState.Error -> item { ErrorItem(error = appendState.error) }
                else -> Unit
            }

            when (val refreshState = photos.loadState.refresh) {
                is LoadState.Loading -> item { LoadingItem() }
                is LoadState.Error -> item { ErrorItem(error = refreshState.error) }
                else -> Unit
            }
        }
    }
}

private fun Photo.toListItem(isLiked: Boolean): PhotoListItemUiModel = PhotoListItemUiModel(
    id = id,
    imageModel = urls.regular,
    width = width,
    height = height,
    description = description,
    authorName = user.name,
    isLiked = isLiked
)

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
private fun ErrorItem(error: Throwable) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(text = domainErrorText(error.toDomainError()))
    }
}