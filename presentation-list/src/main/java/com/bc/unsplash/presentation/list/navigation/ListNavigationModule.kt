package com.bc.unsplash.presentation.list.navigation

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
internal abstract class ListNavigationModule {
    @Binds
    @ListNavigatorQualifier
    abstract fun bindListNavigator(impl: ListNavigatorImpl): ListNavigator

    @Binds
    @LikedListNavigatorQualifier
    abstract fun bindLikedListNavigator(impl: LikedListNavigatorImpl): LikedListNavigator
}