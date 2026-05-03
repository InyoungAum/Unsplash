package com.bc.unsplash.data.detail.di

import android.content.Context
import androidx.room.Room
import com.bc.unsplash.data.detail.api.UnsplashDetailApi
import com.bc.unsplash.data.detail.db.LikedPhotoDao
import com.bc.unsplash.data.detail.db.LikedPhotoDatabase
import com.bc.unsplash.data.detail.repository.PhotoDetailRepositoryImpl
import com.bc.unsplash.domain.detail.repository.PhotoDetailRepository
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
internal object DataDetailApiModule {

    @Provides
    @Singleton
    fun provideUnsplashDetailApi(retrofit: Retrofit): UnsplashDetailApi =
        retrofit.create(UnsplashDetailApi::class.java)
}

@Module
@InstallIn(SingletonComponent::class)
internal object DataDetailDatabaseModule {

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
internal abstract class DataDetailRepositoryModule {

    @Binds
    @Singleton
    abstract fun bindPhotoDetailRepository(impl: PhotoDetailRepositoryImpl): PhotoDetailRepository
}