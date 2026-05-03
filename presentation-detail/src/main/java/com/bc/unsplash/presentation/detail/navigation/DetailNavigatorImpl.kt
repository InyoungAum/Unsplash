package com.bc.unsplash.presentation.detail.navigation

import android.content.Context
import com.bc.unsplash.presentation.detail.DetailActivity
import javax.inject.Inject

internal class DetailNavigatorImpl @Inject constructor() : DetailNavigator {
    override fun navigateToDetail(context: Context, photoId: String) {
        context.startActivity(DetailActivity.newIntent(context, photoId))
    }
}