package com.bc.unsplash.presentation.detail

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

const val DETAIL_ARG_PHOTO_ID = "photoId"

@Composable
fun DetailRoute(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    DetailScreen(
        modifier = modifier,
        onAction = { action ->
            when (action) {
                DetailUiAction.Back -> onBack()
                else -> Unit
            }
        }
    )
}