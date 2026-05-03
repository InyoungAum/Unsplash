package com.bc.unsplash.presentation.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.bc.unsplash.common.domain.error.DomainError
import com.bc.unsplash.common.domain.model.PhotoDetail
import com.bc.unsplash.common.domain.model.PhotoExif
import com.bc.unsplash.common.domain.model.PhotoLocation
import com.bc.unsplash.common.presentation.R
import com.bc.unsplash.common.presentation.error.domainErrorText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun DetailScreen(
    onAction: (DetailUiAction) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DetailViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    val networkErrorMessage = stringResource(R.string.error_network)
    LaunchedEffect(viewModel) {
        viewModel.events.collect { event ->
            when (event) {
                DetailUiEvent.NetworkError ->
                    Toast.makeText(context, networkErrorMessage, Toast.LENGTH_SHORT).show()
            }
        }
    }

    val handleAction: (DetailUiAction) -> Unit = { action ->
        when (action) {
            DetailUiAction.Back -> onAction(action)
            DetailUiAction.ToggleLike -> viewModel.toggleLike()
            DetailUiAction.Retry -> viewModel.retry()
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconButton(onClick = { handleAction(DetailUiAction.Back) }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.cd_back)
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = { handleAction(DetailUiAction.ToggleLike) },
                        enabled = !state.likeInFlight && state.content is DetailUiState.Content.Success
                    ) {
                        Icon(
                            imageVector = if (state.isLiked) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                            contentDescription = stringResource(
                                if (state.isLiked) R.string.cd_unlike else R.string.cd_like
                            ),
                            tint = if (state.isLiked) Color.Red else androidx.compose.material3.LocalContentColor.current
                        )
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (val content = state.content) {
                DetailUiState.Content.Loading -> CenteredProgress()
                is DetailUiState.Content.Error -> ErrorContent(
                    error = content.error,
                    onRetry = { handleAction(DetailUiAction.Retry) }
                )
                is DetailUiState.Content.Success -> DetailContent(photo = content.photo)
            }
        }
    }
}

@Composable
private fun DetailContent(photo: PhotoDetail) {
    val ratio = (photo.width.toFloat() / photo.height.toFloat()).coerceAtLeast(0.1f)
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        AsyncImage(
            model = photo.urls.regular,
            contentDescription = photo.user.name,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(ratio)
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(text = photo.user.name, fontWeight = FontWeight.Bold)
            photo.description?.let { Text(text = it) }

            HorizontalDivider()

            StatRow(stringResource(R.string.detail_stat_views), photo.views.toString())
            StatRow(stringResource(R.string.detail_stat_downloads), photo.downloads.toString())
            StatRow(stringResource(R.string.detail_stat_likes), photo.likes.toString())

            photo.exif?.let {
                HorizontalDivider()
                Text(text = stringResource(R.string.detail_section_exif), fontWeight = FontWeight.Bold)
                ExifSection(it)
            }

            photo.location?.let {
                HorizontalDivider()
                Text(text = stringResource(R.string.detail_section_location), fontWeight = FontWeight.Bold)
                LocationSection(it)
            }

            if (photo.tags.isNotEmpty()) {
                HorizontalDivider()
                Text(text = stringResource(R.string.detail_section_tags), fontWeight = FontWeight.Bold)
                Text(text = photo.tags.joinToString(", "))
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun StatRow(label: String, value: String) {
    Box(modifier = Modifier.fillMaxWidth()) {
        Text(text = label, modifier = Modifier.align(Alignment.CenterStart))
        Text(text = value, modifier = Modifier.align(Alignment.CenterEnd))
    }
}

@Composable
private fun ExifSection(exif: PhotoExif) {
    exif.make?.let { StatRow(stringResource(R.string.detail_exif_make), it) }
    exif.model?.let { StatRow(stringResource(R.string.detail_exif_model), it) }
    exif.exposureTime?.let { StatRow(stringResource(R.string.detail_exif_exposure), it) }
    exif.aperture?.let { StatRow(stringResource(R.string.detail_exif_aperture), it) }
    exif.focalLength?.let { StatRow(stringResource(R.string.detail_exif_focal_length), it) }
    exif.iso?.let { StatRow(stringResource(R.string.detail_exif_iso), it.toString()) }
}

@Composable
private fun LocationSection(location: PhotoLocation) {
    location.name?.let { StatRow(stringResource(R.string.detail_location_name), it) }
    location.city?.let { StatRow(stringResource(R.string.detail_location_city), it) }
    location.country?.let { StatRow(stringResource(R.string.detail_location_country), it) }
    val lat = location.latitude
    val lng = location.longitude
    if (lat != null && lng != null) {
        StatRow(stringResource(R.string.detail_location_coords), "$lat, $lng")
    }
}

@Composable
private fun CenteredProgress() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator()
    }
}

@Composable
private fun ErrorContent(error: DomainError, onRetry: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = domainErrorText(error))
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = onRetry) { Text(stringResource(R.string.action_retry)) }
    }
}