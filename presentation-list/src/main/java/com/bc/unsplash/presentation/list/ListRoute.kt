package com.bc.unsplash.presentation.list

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun ListRoute(
    onPhotoClick: (String) -> Unit,
    onLikedListClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    ListScreen(
        modifier = modifier,
        onAction = { action ->
            when (action) {
                is ListUiAction.PhotoClick -> onPhotoClick(action.id)
                ListUiAction.LikedListClick -> onLikedListClick()
            }
        }
    )
}

@Composable
fun LikedListRoute(
    onPhotoClick: (String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    LikedListScreen(
        modifier = modifier,
        onAction = { action ->
            when (action) {
                LikedListUiAction.Back -> onBack()
                is LikedListUiAction.PhotoClick -> onPhotoClick(action.id)
            }
        }
    )
}