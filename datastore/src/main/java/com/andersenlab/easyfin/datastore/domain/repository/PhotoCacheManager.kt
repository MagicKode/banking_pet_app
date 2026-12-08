package com.andersenlab.easyfin.datastore.domain.repository

import com.andersenlab.easyfin.core.domain.model.Photo
import com.andersenlab.easyfin.datastore.data.database.entitiy.PhotoType

interface PhotoCacheManager {
    suspend fun getCachedPhotoByType(photoType: PhotoType): Photo?
    suspend fun savePhotoToCache(photo: Photo)
    suspend fun clearCachedPhotos()
}
