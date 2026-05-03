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
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.bc.unsplash.domain.detail.model.PhotoDetail
import com.bc.unsplash.domain.detail.model.PhotoExif
import com.bc.unsplash.domain.detail.model.PhotoLocation

@Composable
internal fun DetailScreen(
    modifier: Modifier = Modifier,
    viewModel: DetailViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Box(modifier = modifier.fillMaxSize()) {
        when (val s = state) {
            DetailUiState.Loading -> CenteredProgress()
            is DetailUiState.Error -> ErrorContent(message = s.message, onRetry = viewModel::retry)
            is DetailUiState.Success -> DetailContent(photo = s.photo)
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

            StatRow("Views", photo.views.toString())
            StatRow("Downloads", photo.downloads.toString())
            StatRow("Likes", photo.likes.toString())

            photo.exif?.let {
                HorizontalDivider()
                Text(text = "EXIF", fontWeight = FontWeight.Bold)
                ExifSection(it)
            }

            photo.location?.let {
                HorizontalDivider()
                Text(text = "Location", fontWeight = FontWeight.Bold)
                LocationSection(it)
            }

            if (photo.tags.isNotEmpty()) {
                HorizontalDivider()
                Text(text = "Tags", fontWeight = FontWeight.Bold)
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
    exif.make?.let { StatRow("Make", it) }
    exif.model?.let { StatRow("Model", it) }
    exif.exposureTime?.let { StatRow("Exposure", it) }
    exif.aperture?.let { StatRow("Aperture", it) }
    exif.focalLength?.let { StatRow("Focal length", it) }
    exif.iso?.let { StatRow("ISO", it.toString()) }
}

@Composable
private fun LocationSection(location: PhotoLocation) {
    location.name?.let { StatRow("Name", it) }
    location.city?.let { StatRow("City", it) }
    location.country?.let { StatRow("Country", it) }
    val lat = location.latitude
    val lng = location.longitude
    if (lat != null && lng != null) {
        StatRow("Coords", "$lat, $lng")
    }
}

@Composable
private fun CenteredProgress() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator()
    }
}

@Composable
private fun ErrorContent(message: String?, onRetry: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = message ?: "Failed to load")
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = onRetry) { Text("Retry") }
    }
}