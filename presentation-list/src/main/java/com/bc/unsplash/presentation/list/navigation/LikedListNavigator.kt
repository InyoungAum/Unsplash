package com.bc.unsplash.presentation.list.navigation

import android.content.Context
import com.bc.unsplash.core.navigation.Navigator

interface LikedListNavigator : Navigator {
    fun navigateToLikedList(context: Context)
}