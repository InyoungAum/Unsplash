package com.bc.unsplash.presentation.detail

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DetailActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    DetailScreen(
                        onAction = { action ->
                            when (action) {
                                DetailUiAction.Back -> finish()
                                else -> Unit
                            }
                        }
                    )
                }
            }
        }
    }

    companion object {
        internal const val EXTRA_PHOTO_ID = "extra_photo_id"

        fun newIntent(context: Context, photoId: String): Intent =
            Intent(context, DetailActivity::class.java).putExtra(EXTRA_PHOTO_ID, photoId)
    }
}