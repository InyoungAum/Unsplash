package com.bc.unsplash.presentation.detail.navigation

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
internal abstract class DetailNavigationModule {
    @Binds
    @DetailNavigatorQualifier
    abstract fun bindDetailNavigator(impl: DetailNavigatorImpl): DetailNavigator
}