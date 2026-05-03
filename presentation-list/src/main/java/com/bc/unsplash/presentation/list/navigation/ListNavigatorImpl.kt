package com.bc.unsplash.presentation.list.navigation

import android.content.Context
import android.content.Intent
import com.bc.unsplash.presentation.list.ListActivity
import javax.inject.Inject

internal class ListNavigatorImpl @Inject constructor() : ListNavigator {
    override fun navigateToList(context: Context) {
        context.startActivity(Intent(context, ListActivity::class.java))
    }
}