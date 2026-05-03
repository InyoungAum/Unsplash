package com.bc.unsplash.presentation.list.navigation

import android.content.Context
import android.content.Intent
import com.bc.unsplash.core.navigation.Navigator
import com.bc.unsplash.presentation.list.ListActivity
import javax.inject.Inject

internal class ListNavigator @Inject constructor() : Navigator {
    override fun navigate(context: Context) {
        context.startActivity(Intent(context, ListActivity::class.java))
    }
}