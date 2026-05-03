package com.bc.unsplash.data.detail.di

import com.bc.unsplash.data.detail.api.UnsplashDetailApi
import com.bc.unsplash.data.detail.repository.PhotoDetailRepositoryImpl
import com.bc.unsplash.domain.detail.repository.PhotoDetailRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object DataDetailApiModule {

    @Provides
    @Singleton
    fun provideUnsplashDetailApi(retrofit: Retrofit): UnsplashDetailApi =
        retrofit.create(UnsplashDetailApi::class.java)
}

@Module
@InstallIn(SingletonComponent::class)
internal abstract class DataDetailRepositoryModule {

    @Binds
    @Singleton
    abstract fun bindPhotoDetailRepository(impl: PhotoDetailRepositoryImpl): PhotoDetailRepository
}