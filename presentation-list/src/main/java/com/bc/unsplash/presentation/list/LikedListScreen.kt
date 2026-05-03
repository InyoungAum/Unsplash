package com.bc.unsplash.presentation.list

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.bc.unsplash.common.presentation.R
import com.bc.unsplash.common.presentation.component.PhotoListItem
import com.bc.unsplash.common.presentation.mapper.toListItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun LikedListScreen(
    onAction: (LikedListUiAction) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: LikedListViewModel = hiltViewModel()
) {
    val photos by viewModel.likedPhotos.collectAsStateWithLifecycle()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.liked_title)) },
                navigationIcon = {
                    IconButton(onClick = { onAction(LikedListUiAction.Back) }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.cd_back)
                        )
                    }
                }
            )
        }
    ) { padding ->
        if (photos.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text(text = stringResource(R.string.liked_empty))
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                items(items = photos, key = { it.id }) { photo ->
                    PhotoListItem(
                        item = photo.toListItem(),
                        onClick = { onAction(LikedListUiAction.PhotoClick(photo.id)) }
                    )
                }
            }
        }
    }
}