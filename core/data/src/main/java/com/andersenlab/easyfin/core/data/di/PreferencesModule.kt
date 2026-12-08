package com.andersenlab.easyfin.core.data.di

import android.content.Context
import com.andersenlab.easyfin.core.domain.PreferencesManager
import com.andersenlab.easyfin.core.data.PreferencesManagerImpl

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module(includes = [PreferencesBindsModule::class])
class PreferencesModule {

    @Provides
    @Singleton
    fun providePreferencesManager(
        @ApplicationContext context: Context
    ): PreferencesManager = PreferencesManagerImpl(context)
}
