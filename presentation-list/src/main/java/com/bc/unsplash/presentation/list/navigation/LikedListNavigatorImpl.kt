package com.bc.unsplash.presentation.list.navigation

import android.content.Context
import com.bc.unsplash.presentation.list.LikedListActivity
import javax.inject.Inject

internal class LikedListNavigatorImpl @Inject constructor() : LikedListNavigator {
    override fun navigateToLikedList(context: Context) {
        context.startActivity(LikedListActivity.newIntent(context))
    }
}