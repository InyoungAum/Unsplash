package com.bc.unsplash.presentation.list.navigation

import com.bc.unsplash.core.navigation.Navigator
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
internal abstract class ListNavigationModule {
    @Binds
    @ListNavigatorQualifier
    abstract fun bindListNavigator(impl: ListNavigator): Navigator
}