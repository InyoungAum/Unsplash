package com.bc.unsplash

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.bc.unsplash.presentation.detail.DETAIL_ARG_PHOTO_ID
import com.bc.unsplash.presentation.detail.DetailRoute
import com.bc.unsplash.presentation.list.LikedListRoute
import com.bc.unsplash.presentation.list.ListRoute

private const val ROUTE_LIST = "list"
private const val ROUTE_LIKED = "liked"
private const val ROUTE_DETAIL = "detail"

@Composable
fun UnsplashNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = ROUTE_LIST) {
        composable(ROUTE_LIST) {
            ListRoute(
                onPhotoClick = { id -> navController.navigate("$ROUTE_DETAIL/$id") },
                onLikedListClick = { navController.navigate(ROUTE_LIKED) }
            )
        }
        composable(ROUTE_LIKED) {
            LikedListRoute(
                onPhotoClick = { id -> navController.navigate("$ROUTE_DETAIL/$id") },
                onBack = { navController.popBackStack() }
            )
        }
        composable(
            route = "$ROUTE_DETAIL/{$DETAIL_ARG_PHOTO_ID}",
            arguments = listOf(
                navArgument(DETAIL_ARG_PHOTO_ID) { type = NavType.StringType }
            )
        ) {
            DetailRoute(onBack = { navController.popBackStack() })
        }
    }
}