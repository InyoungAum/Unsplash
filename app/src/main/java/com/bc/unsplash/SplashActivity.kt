package com.bc.unsplash

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.bc.unsplash.presentation.list.navigation.ListNavigator
import com.bc.unsplash.presentation.list.navigation.ListNavigatorQualifier
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import javax.inject.Inject

@AndroidEntryPoint
class SplashActivity : ComponentActivity() {

    @Inject
    @ListNavigatorQualifier
    lateinit var listNavigator: ListNavigator

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(
                            text = "Unsplash",
                            style = MaterialTheme.typography.headlineLarge
                        )
                    }
                    LaunchedEffect(Unit) {
                        delay(800)
                        listNavigator.navigateToList(this@SplashActivity)
                        finish()
                    }
                }
            }
        }
    }
}