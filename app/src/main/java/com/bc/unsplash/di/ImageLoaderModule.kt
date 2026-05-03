package com.bc.unsplash.di

import android.content.Context
import coil3.ImageLoader
import coil3.disk.DiskCache
import coil3.disk.directory
import coil3.memory.MemoryCache
import coil3.network.okhttp.OkHttpNetworkFetcherFactory
import com.bc.unsplash.core.network.di.PlainOkHttpClient
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ImageLoaderModule {

    @Provides
    @Singleton
    fun provideImageLoader(
        @ApplicationContext context: Context,
        @PlainOkHttpClient client: OkHttpClient
    ): ImageLoader = ImageLoader.Builder(context)
        .memoryCache {
            MemoryCache.Builder()
                .maxSizePercent(context, MEMORY_CACHE_PERCENT)
                .build()
        }
        .diskCache {
            DiskCache.Builder()
                .directory(context.cacheDir.resolve(DISK_CACHE_DIR))
                .maxSizePercent(DISK_CACHE_PERCENT)
                .build()
        }
        .components { add(OkHttpNetworkFetcherFactory(callFactory = { client })) }
        .build()

    private const val DISK_CACHE_DIR = "image_cache"
    private const val MEMORY_CACHE_PERCENT = 0.25
    private const val DISK_CACHE_PERCENT = 0.02
}