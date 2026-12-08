package com.andersenlab.easyfin.datastore.data.database.di

import android.content.Context
import androidx.room.Room
import com.andersenlab.easyfin.datastore.data.database.db.LocalDatabaseProvider
import com.andersenlab.easyfin.datastore.data.database.db.LocalDatabase
import com.andersenlab.easyfin.datastore.data.repository.PhotoCacheManagerImpl
import com.andersenlab.easyfin.datastore.domain.repository.PhotoCacheManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
class DatabaseModule {

    companion object {
        private const val EASY_FIN_DATABASE = "easy_fin_database"
    }

    @Provides
    @Singleton
    fun provideLocalDatabase(@ApplicationContext context: Context): LocalDatabase {
        return Room.databaseBuilder(
            context,
            LocalDatabase::class.java,
            EASY_FIN_DATABASE
        ).fallbackToDestructiveMigration().build()
    }

    @Provides
    @Singleton
    fun provideLocalDatabaseProvider(localDatabase: LocalDatabase): LocalDatabaseProvider {
        return LocalDatabaseProvider(localDatabase)
    }

    @Provides
    fun providePhotoCacheManager(localDatabaseProvider: LocalDatabaseProvider): PhotoCacheManager {
        return PhotoCacheManagerImpl(
            localDatabaseProvider = localDatabaseProvider,
        )
    }
}
