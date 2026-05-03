package com.bc.unsplash.data.list.di

import com.bc.unsplash.data.list.api.UnsplashApi
import com.bc.unsplash.data.list.repository.PhotoRepositoryImpl
import com.bc.unsplash.domain.list.repository.PhotoRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object DataListApiModule {

    @Provides
    @Singleton
    fun provideUnsplashApi(retrofit: Retrofit): UnsplashApi =
        retrofit.create(UnsplashApi::class.java)
}

@Module
@InstallIn(SingletonComponent::class)
internal abstract class DataListRepositoryModule {

    @Binds
    @Singleton
    abstract fun bindPhotoRepository(impl: PhotoRepositoryImpl): PhotoRepository
}