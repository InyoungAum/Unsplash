package com.bc.unsplash.presentation.list

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.bc.unsplash.presentation.detail.navigation.DetailNavigator
import com.bc.unsplash.presentation.detail.navigation.DetailNavigatorQualifier
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class LikedListActivity : ComponentActivity() {

    @Inject
    @DetailNavigatorQualifier
    lateinit var detailNavigator: DetailNavigator

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    LikedListScreen(
                        onBack = ::finish,
                        onPhotoClick = { id ->
                            detailNavigator.navigateToDetail(this@LikedListActivity, id)
                        }
                    )
                }
            }
        }
    }

    companion object {
        fun newIntent(context: Context): Intent =
            Intent(context, LikedListActivity::class.java)
    }
}