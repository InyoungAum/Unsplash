package com.bc.unsplash.presentation.list

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.bc.unsplash.presentation.detail.navigation.DetailNavigator
import com.bc.unsplash.presentation.detail.navigation.DetailNavigatorQualifier
import com.bc.unsplash.presentation.list.navigation.LikedListNavigator
import com.bc.unsplash.presentation.list.navigation.LikedListNavigatorQualifier
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class ListActivity : ComponentActivity() {

    @Inject
    @DetailNavigatorQualifier
    lateinit var detailNavigator: DetailNavigator

    @Inject
    @LikedListNavigatorQualifier
    lateinit var likedListNavigator: LikedListNavigator

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ListScreen(
                        onAction = { action ->
                            when (action) {
                                is ListUiAction.PhotoClick ->
                                    detailNavigator.navigateToDetail(this@ListActivity, action.id)
                                ListUiAction.LikedListClick ->
                                    likedListNavigator.navigateToLikedList(this@ListActivity)
                            }
                        }
                    )
                }
            }
        }
    }
}