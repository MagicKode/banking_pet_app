package com.andersenlab.easyfin.datastore.data.repository

import com.andersenlab.easyfin.core.domain.model.Photo
import com.andersenlab.easyfin.datastore.data.database.db.LocalDatabaseProvider
import com.andersenlab.easyfin.datastore.data.database.entitiy.PhotoType
import com.andersenlab.easyfin.datastore.data.mapper.toDomain
import com.andersenlab.easyfin.datastore.data.mapper.toEntity
import com.andersenlab.easyfin.datastore.domain.repository.PhotoCacheManager
import javax.inject.Inject

internal class PhotoCacheManagerImpl @Inject constructor(
    private val localDatabaseProvider: LocalDatabaseProvider,
) : PhotoCacheManager {

    override suspend fun getCachedPhotoByType(photoType: PhotoType): Photo? =
        localDatabaseProvider.getPhotoDao().getPhotoByType(photoType)?.let { photo ->
            return photo.toDomain()
        } ?: run {
            return null
        }

    override suspend fun savePhotoToCache(photo: Photo) =
        localDatabaseProvider.getPhotoDao().insertPhoto(
            photo.toEntity()
        )

    override suspend fun clearCachedPhotos() = localDatabaseProvider.getPhotoDao().deleteAllPhotos()
}
