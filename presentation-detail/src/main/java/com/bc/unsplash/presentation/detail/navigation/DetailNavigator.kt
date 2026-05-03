package com.bc.unsplash.presentation.detail.navigation

import android.content.Context
import com.bc.unsplash.core.navigation.Navigator

interface DetailNavigator : Navigator {
    fun navigateToDetail(context: Context, photoId: String)
}