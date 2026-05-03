package com.bc.unsplash.common.data.di

import android.content.Context
import androidx.room.Room
import com.bc.unsplash.common.data.api.UnsplashDownloadApi
import com.bc.unsplash.common.data.db.LikedPhotoDao
import com.bc.unsplash.common.data.db.LikedPhotoDatabase
import com.bc.unsplash.common.data.repository.LikedPhotoRepositoryImpl
import com.bc.unsplash.common.domain.repository.LikedPhotoRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object CommonDataApiModule {

    @Provides
    @Singleton
    fun provideUnsplashDownloadApi(retrofit: Retrofit): UnsplashDownloadApi =
        retrofit.create(UnsplashDownloadApi::class.java)
}

@Module
@InstallIn(SingletonComponent::class)
internal object CommonDataDatabaseModule {

    @Provides
    @Singleton
    fun provideLikedPhotoDatabase(@ApplicationContext context: Context): LikedPhotoDatabase =
        Room.databaseBuilder(context, LikedPhotoDatabase::class.java, "liked_photos.db")
            .build()

    @Provides
    fun provideLikedPhotoDao(database: LikedPhotoDatabase): LikedPhotoDao =
        database.likedPhotoDao()
}

@Module
@InstallIn(SingletonComponent::class)
internal abstract class CommonDataRepositoryModule {

    @Binds
    @Singleton
    abstract fun bindLikedPhotoRepository(impl: LikedPhotoRepositoryImpl): LikedPhotoRepository
}