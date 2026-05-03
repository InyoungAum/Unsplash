package com.bc.unsplash.presentation.list

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.bc.unsplash.common.domain.model.LikedPhoto
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun LikedListScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: LikedListViewModel = hiltViewModel()
) {
    val photos by viewModel.likedPhotos.collectAsStateWithLifecycle()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Liked") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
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
                Text(text = "No liked photos yet")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                items(items = photos, key = { it.id }) { photo ->
                    LikedPhotoItem(photo = photo)
                }
            }
        }
    }
}

@Composable
private fun LikedPhotoItem(photo: LikedPhoto) {
    val ratio = (photo.width.toFloat() / photo.height.toFloat()).coerceAtLeast(0.1f)
    Box(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        AsyncImage(
            model = File(photo.localImagePath),
            contentDescription = photo.userName,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(ratio)
        )
    }
}